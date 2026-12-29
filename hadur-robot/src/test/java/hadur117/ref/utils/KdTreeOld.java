// REF-35 test reference: the ported tree as it was before REF-35 (after Rednaxela via BeepBoop 2.0, Kevin Clark); credit: package-info.java of hadur117.ref.
package hadur117.ref.utils;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * K-nearest-neighbour KD-tree with the Manhattan (sum of absolute differences) distance and an optional
 * FIFO size limit, the tree the ported movement uses where BeepBoop 2.0 (by Kevin Clark) uses Rednaxela's
 * {@code KdTree.Manhattan}. The tree itself follows Rednaxela's design (the bucket-and-split KD-tree that
 * Diamond's and BeepBoop's neighbour searches share, zlib-style licence on the RoboWiki: open source,
 * credit kept); {@code hadur117.core.knn.KdTree} is the same tree under a Manhattan distance.
 *
 * <p>A search stores its progress in the nodes, so one tree must not be searched by two callers at once.
 * The entries come back in the heap's array order, not sorted by distance.</p>
 *
 * @param <T> the value stored with each point
 */
public class KdTreeOld<T> {

    /** Points a leaf holds before it splits. */
    private static final int BUCKET_SIZE = 24;

    private final int dimensions;
    private final KdTreeOld<T> root;
    /** Null at the root. */
    private KdTreeOld<T> parent;
    /** Root only, and only with a size limit: every point's location, oldest first. */
    private final LinkedList<double[]> locationStack;
    /** Root only, with a size limit: every point's value, parallel to {@link #locationStack}. */
    private final LinkedList<Object> valueStack;
    /** Root only, with a size limit: points added since the tree was last built from its points. */
    private long addsSinceRebuild;
    /** Root only: the most points kept, or null for no limit. */
    private final Integer sizeLimit;
    /**
     * REF-20: root only, with a size limit: the tree the next rebuild will swap in, fed each new point over
     * the last {@code sizeLimit} adds before it; null outside that stretch.
     */
    private KdTreeOld<T> shadow;
    /** REF-20: root only, for tests: rebuild in one go at the rebuild point, as before the shadow tree. */
    boolean oneShotRebuild;
    /** REF-20: root only, for tests: rebuilds done in one go since the tree was made. */
    int wholeRebuilds;

    /** A leaf's points; null once the node has split. */
    private double[][] locations;
    /**
     * REF-24: a leaf's coordinates once more, point after point in one array in the order of
     * {@link #locations}, for the search to read: the points themselves lie scattered over the heap, and a
     * search that visits most leaves spent its time fetching them.
     */
    private double[] packed;
    /** A leaf's values, parallel to {@link #locations}. */
    private Object[] data;
    /** Points in this node's subtree (in its bucket, for a leaf). */
    private int locationCount;
    private KdTreeOld<T> left;
    private KdTreeOld<T> right;
    /** The axis an internal node splits on: points above {@link #splitValue} go right. */
    private int splitDimension;
    private double splitValue;
    /**
     * The bounding box of every point added below this node. Eviction does not shrink it,
     * so it may be larger than the points still held, which only makes pruning cautious.
     */
    private double[] minLimit;
    private double[] maxLimit;
    /** True while every point added below this node has had the same location. */
    private boolean singularity;
    /** Search progress at this node; see {@link Status}. */
    private Status status;

    /**
     * An empty tree.
     *
     * @param dimensions the length of every point
     * @param sizeLimit the most points kept, the oldest evicted first; null for no limit
     */
    public KdTreeOld(int dimensions, Integer sizeLimit) {
        this.dimensions = dimensions;
        this.locations = new double[BUCKET_SIZE][];
        this.packed = new double[BUCKET_SIZE * dimensions];
        this.data = new Object[BUCKET_SIZE];
        this.locationCount = 0;
        this.singularity = true;
        this.root = this;
        this.parent = null;
        this.sizeLimit = sizeLimit;
        this.locationStack = sizeLimit != null ? new LinkedList<>() : null;
        this.valueStack = sizeLimit != null ? new LinkedList<>() : null;
    }

    /**
     * A child made by a split. Its bucket is sized to take all of the parent's points, in
     * case they all fall on one side.
     */
    private KdTreeOld(KdTreeOld<T> parent) {
        this.dimensions = parent.dimensions;
        this.locations = new double[Math.max(BUCKET_SIZE, parent.locationCount)][];
        this.packed = new double[this.locations.length * this.dimensions];
        this.data = new Object[Math.max(BUCKET_SIZE, parent.locationCount)];
        this.locationCount = 0;
        this.singularity = true;
        this.root = parent.root;
        this.parent = parent;
        this.locationStack = null;
        this.valueStack = null;
        this.sizeLimit = null;
    }

    /**
     * REF-20: the root of a shadow tree: an empty leaf as a new tree's root is, whose nodes answer to
     * {@code owner} as their root, so that the owner can take the built tree over as its own.
     */
    private KdTreeOld(KdTreeOld<T> owner, boolean shadowRoot) {
        this.dimensions = owner.dimensions;
        this.locations = new double[BUCKET_SIZE][];
        this.packed = new double[BUCKET_SIZE * this.dimensions];
        this.data = new Object[BUCKET_SIZE];
        this.locationCount = 0;
        this.singularity = true;
        this.root = owner;
        this.parent = null;
        this.locationStack = null;
        this.valueStack = null;
        this.sizeLimit = null;
    }

    /** The number of points held, after any eviction. */
    public int size() {
        return this.locationCount;
    }

    /**
     * Adds a point, splitting full leaves on the way down, and evicts the oldest point if the
     * tree is then over its size limit.
     *
     * @param location the point; kept by reference, so it must not be changed or reused
     * @param value the value returned with the point by a search
     */
    @SuppressWarnings("unchecked")
    public void addPoint(double[] location, T value) {
        insert(this, location, value);
        this.afterAdd(location, value);
    }

    /** Puts a point in the tree under {@code top}, splitting full leaves on the way down. */
    private static <T> void insert(KdTreeOld<T> top, double[] location, T value) {
        KdTreeOld<T> cursor = top;
        // Walk down to a leaf with room. A full leaf met on the way is split first and
        // then walked through like any internal node.
        while (cursor.locations == null || cursor.locationCount >= cursor.locations.length) {
            if (cursor.locations != null) {
                // A full leaf: split at the middle of its widest weighted axis.
                cursor.splitDimension = cursor.findWidestAxis();
                cursor.splitValue = (cursor.minLimit[cursor.splitDimension]
                        + cursor.maxLimit[cursor.splitDimension]) * 0.5;
                // Infinite or NaN bounds give an infinite or NaN midpoint; pull it back to a
                // finite value so the comparisons below still divide the points.
                if (cursor.splitValue == Double.POSITIVE_INFINITY) {
                    cursor.splitValue = Double.MAX_VALUE;
                } else if (cursor.splitValue == Double.NEGATIVE_INFINITY) {
                    cursor.splitValue = -Double.MAX_VALUE;
                } else if (Double.isNaN(cursor.splitValue)) {
                    cursor.splitValue = 0.0;
                }
                // The widest axis has no width, so every point is the same on it, and as it
                // is the widest no other axis has any weighted width either: no split would
                // separate the points. Double the bucket instead and stop here.
                // A NaN bound (from a NaN coordinate) is no width either: NaN == NaN is false, so
                // testing for equality alone let such a leaf split forever, every point going to
                // the left child, which was as full as the parent.
                if (!(cursor.maxLimit[cursor.splitDimension]
                        - cursor.minLimit[cursor.splitDimension] > 0.0)) {
                    double[][] newLoc = new double[cursor.locations.length * 2][];
                    System.arraycopy(cursor.locations, 0, newLoc, 0, cursor.locationCount);
                    cursor.locations = newLoc;
                    cursor.packed = Arrays.copyOf(cursor.packed, newLoc.length * cursor.dimensions);
                    Object[] newData = new Object[newLoc.length];
                    System.arraycopy(cursor.data, 0, newData, 0, cursor.locationCount);
                    cursor.data = newData;
                    break;
                }
                // When min and max are adjacent doubles the midpoint can round up to max,
                // which would put every point on the left. Splitting at min instead leaves
                // the points equal to min on the left and the rest on the right.
                if (cursor.splitValue == cursor.maxLimit[cursor.splitDimension]) {
                    cursor.splitValue = cursor.minLimit[cursor.splitDimension];
                }
                KdTreeOld<T> newLeft = new KdTreeOld<>(cursor);
                KdTreeOld<T> newRight = new KdTreeOld<>(cursor);
                for (int i = 0; i < cursor.locationCount; i++) {
                    double[] oldLoc = cursor.locations[i];
                    Object oldData = cursor.data[i];
                    if (oldLoc[cursor.splitDimension] > cursor.splitValue) {
                        newRight.locations[newRight.locationCount] = oldLoc;
                        newRight.pack(newRight.locationCount, oldLoc);
                        newRight.data[newRight.locationCount] = oldData;
                        newRight.locationCount++;
                        newRight.extendBounds(oldLoc);
                    } else {
                        newLeft.locations[newLeft.locationCount] = oldLoc;
                        newLeft.pack(newLeft.locationCount, oldLoc);
                        newLeft.data[newLeft.locationCount] = oldData;
                        newLeft.locationCount++;
                        newLeft.extendBounds(oldLoc);
                    }
                }
                cursor.left = newLeft;
                cursor.right = newRight;
                cursor.locations = null;
                cursor.packed = null;
                cursor.data = null;
            }
            // An internal node counts and bounds the new point, then passes it down.
            cursor.locationCount++;
            cursor.extendBounds(location);
            cursor = location[cursor.splitDimension] > cursor.splitValue
                    ? cursor.right : cursor.left;
        }
        cursor.locations[cursor.locationCount] = location;
        cursor.pack(cursor.locationCount, location);
        cursor.data[cursor.locationCount] = value;
        cursor.locationCount++;
        cursor.extendBounds(location);
    }

    /** The size limit's work after an add: eviction (RES-2), the shadow tree and the rebuild (REF-20). */
    private void afterAdd(double[] location, T value) {
        // RES-2: over the limit, the oldest point goes.
        if (this.sizeLimit != null) {
            this.locationStack.add(location);
            this.valueStack.add(value);
            if (this.locationCount > this.sizeLimit) {
                this.removeOld();
            }
            // REF-3: eviction leaves emptied leaves and stale bounds behind, so a tree that keeps evicting
            // grows in nodes and search time while its point count stays capped. Once twice its limit has
            // been added since the last build, it is built again from the points it holds.
            long adds = ++this.addsSinceRebuild;
            long every = rebuildEvery(this.sizeLimit);
            // REF-20: the points held at the rebuild are the last sizeLimit added, and the rebuild adds them
            // to an empty tree oldest first. A shadow tree given each new point over those adds is that same
            // tree, node for node, so the rebuild's cost is spread over them and no turn pays for it whole.
            if (!this.oneShotRebuild && adds > every - this.sizeLimit) {
                if (adds == every - this.sizeLimit + 1) {
                    this.shadow = new KdTreeOld<>(this, true);
                }
                if (this.shadow != null) {
                    insert(this.shadow, location, value);
                }
            }
            if (adds >= every) {
                if (this.shadow != null && this.shadow.locationCount == this.locationCount
                        && this.locationCount == this.locationStack.size()) {
                    this.adoptShadow();
                } else {
                    this.rebuild();
                }
            }
        }
    }

    /** REF-20: makes the shadow tree this root's own: its nodes already name this root as theirs. */
    private void adoptShadow() {
        KdTreeOld<T> s = this.shadow;
        this.shadow = null;
        this.locations = s.locations;
        this.packed = s.packed;
        this.data = s.data;
        this.locationCount = s.locationCount;
        this.left = s.left;
        this.right = s.right;
        this.splitDimension = s.splitDimension;
        this.splitValue = s.splitValue;
        this.minLimit = s.minLimit;
        this.maxLimit = s.maxLimit;
        this.singularity = s.singularity;
        this.status = null;
        if (this.left != null) this.left.parent = this;
        if (this.right != null) this.right.parent = this;
        this.addsSinceRebuild = 0;
    }

    /**
     * REF-3: how many points a size-limited tree takes between rebuilds.
     *
     * @param sizeLimit the tree's size limit
     * @return twice the limit plus one bucket, in long arithmetic so no limit overflows it; each rebuild
     *         re-adds the points held in one go, at most one in that many adds
     */
    static long rebuildEvery(int sizeLimit) {
        return 2L * sizeLimit + BUCKET_SIZE;
    }

    /**
     * REF-3: builds this root again from the points it holds, oldest first. The point set and its order of
     * eviction are unchanged, so every search finds the same neighbours up to equal-distance ties, which
     * may come back in another order; only the emptied nodes and stale bounds go.
     */
    @SuppressWarnings("unchecked")
    private void rebuild() {
        this.wholeRebuilds++;
        this.shadow = null;
        List<double[]> locs = new ArrayList<>(this.locationStack);
        List<Object> vals = new ArrayList<>(this.valueStack);
        this.locationStack.clear();
        this.valueStack.clear();
        this.locations = new double[BUCKET_SIZE][];
        this.packed = new double[BUCKET_SIZE * this.dimensions];
        this.data = new Object[BUCKET_SIZE];
        this.locationCount = 0;
        this.left = null;
        this.right = null;
        this.minLimit = null;
        this.maxLimit = null;
        this.singularity = true;
        this.status = null;
        // Re-adding counts no adds toward the next rebuild.
        this.addsSinceRebuild = Long.MIN_VALUE;
        for (int i = 0; i < locs.size(); i++) {
            this.addPoint(locs.get(i), (T) vals.get(i));
        }
        this.addsSinceRebuild = 0;
    }

    /**
     * REF-20, for tests: this subtree written out node by node, with every split, count, bound and point, so
     * that two trees can be compared for being the same tree.
     *
     * @param out where the description goes
     */
    void describe(StringBuilder out) {
        out.append('[').append(this.locationCount).append(' ').append(this.singularity).append(' ')
            .append(Arrays.toString(this.minLimit)).append(Arrays.toString(this.maxLimit));
        if (this.locations != null) {
            out.append(" leaf ").append(this.locations.length);
            for (int i = 0; i < this.locationCount; i++) {
                out.append(' ').append(this.data[i]).append(Arrays.toString(this.locations[i]));
            }
        } else {
            out.append(" split ").append(this.splitDimension).append(' ')
                .append(Double.doubleToLongBits(this.splitValue));
            this.left.describe(out);
            this.right.describe(out);
        }
        out.append(']');
    }

    /**
     * The nodes in this subtree, for tests: a tree built from its points has about one leaf a bucket.
     *
     * @return the node count, this one included
     */
    int nodeCount() {
        return 1 + (this.left == null ? 0 : this.left.nodeCount())
                + (this.right == null ? 0 : this.right.nodeCount());
    }

    /**
     * Grows this node's bounding box to take {@code location}, and clears
     * {@link #singularity} once two different locations have been seen. A NaN coordinate
     * makes that axis's bounds NaN, which {@link #findWidestAxis()} then reads as no width.
     */
    private void extendBounds(double[] location) {
        if (this.minLimit == null) {
            this.minLimit = new double[this.dimensions];
            System.arraycopy(location, 0, this.minLimit, 0, this.dimensions);
            this.maxLimit = new double[this.dimensions];
            System.arraycopy(location, 0, this.maxLimit, 0, this.dimensions);
            return;
        }
        for (int i = 0; i < this.dimensions; i++) {
            if (Double.isNaN(location[i])) {
                this.minLimit[i] = Double.NaN;
                this.maxLimit[i] = Double.NaN;
                this.singularity = false;
            } else if (this.minLimit[i] > location[i]) {
                this.minLimit[i] = location[i];
                this.singularity = false;
            } else if (this.maxLimit[i] < location[i]) {
                this.maxLimit[i] = location[i];
                this.singularity = false;
            }
        }
    }

    /**
     * The axis with the largest extent, {@code max - min}; the first such
     * axis on a tie. Splitting there divides the points where distances vary most.
     */
    private int findWidestAxis() {
        int widest = 0;
        double width = this.maxLimit[0] - this.minLimit[0];
        if (Double.isNaN(width)) width = 0.0;
        for (int i = 1; i < this.dimensions; i++) {
            double nw = this.maxLimit[i] - this.minLimit[i];
            if (Double.isNaN(nw)) nw = 0.0;
            if (nw > width) {
                widest = i;
                width = nw;
            }
        }
        return widest;
    }

    /**
     * Evicts the oldest point (RES-2): follows it down by the same split rule
     * {@link #addPoint} used, removes it from its leaf by array identity, and takes one off
     * the count of every node above. Bounds are left as they are (see {@link #minLimit}).
     */
    private void removeOld() {
        double[] location = this.locationStack.removeFirst();
        this.valueStack.removeFirst();
        KdTreeOld<T> cursor = this;
        while (cursor.locations == null) {
            cursor = location[cursor.splitDimension] > cursor.splitValue
                    ? cursor.right : cursor.left;
        }
        for (int i = 0; i < cursor.locationCount; i++) {
            if (cursor.locations[i] == location) {
                // Close the gap so the bucket stays packed from index 0.
                System.arraycopy(cursor.locations, i + 1, cursor.locations, i,
                        cursor.locationCount - i - 1);
                cursor.locations[cursor.locationCount - 1] = null;
                System.arraycopy(cursor.packed, (i + 1) * cursor.dimensions, cursor.packed,
                        i * cursor.dimensions, (cursor.locationCount - i - 1) * cursor.dimensions);
                System.arraycopy(cursor.data, i + 1, cursor.data, i,
                        cursor.locationCount - i - 1);
                cursor.data[cursor.locationCount - 1] = null;
                cursor.locationCount--;
                while (cursor.parent != null) {
                    cursor = cursor.parent;
                    cursor.locationCount--;
                }
                return;
            }
        }
    }

    /** REF-24: writes {@code location} as this leaf's point {@code index} in {@link #packed}. */
    private void pack(int index, double[] location) {
        System.arraycopy(location, 0, this.packed, index * this.dimensions, this.dimensions);
    }

    /**
     * REF-24: {@link #pointDist} from the point that starts at {@code offset} of a leaf's packed coordinates:
     * the same terms added in the same order, so the same distance to the last bit.
     */
    private static double packedDist(double[] packed, int offset, double[] p2) {
        double d = 0.0;
        for (int i = 0; i < p2.length; i++) {
            double diff = packed[offset + i] - p2[i];
            if (!Double.isNaN(diff)) {
                d += Math.abs(diff);
            }
        }
        return d;
    }

    /** The Manhattan distance between two points; NaN axes are skipped. */
    private double pointDist(double[] p1, double[] p2) {
        double d = 0.0;
        for (int i = 0; i < p1.length; i++) {
            double diff = p1[i] - p2[i];
            if (!Double.isNaN(diff)) {
                d += Math.abs(diff);
            }
        }
        return d;
    }

    /**
     * The Manhattan distance from {@code point} to the nearest point of the box {@code [min, max]}: zero on
     * an axis where the point lies within the box. A box further than the current k-th best is skipped.
     */
    private double pointRegionDist(double[] point, double[] min, double[] max) {
        double d = 0.0;
        for (int i = 0; i < point.length; i++) {
            double diff = 0.0;
            if (point[i] > max[i]) {
                diff = point[i] - max[i];
            } else if (point[i] < min[i]) {
                diff = min[i] - point[i];
            }
            if (!Double.isNaN(diff)) {
                d += diff;
            }
        }
        return d;
    }

    /**
     * The {@code count} points nearest {@code location}; see
     * {@link #nearestNeighbor(double[], int, boolean)}.
     *
     * @param location the query point
     * @param count the most neighbours returned
     * @return up to {@code count} entries, fewer when the tree holds fewer points
     */
    @SuppressWarnings("unchecked")
    public List<Entry<T>> nearestNeighbor(double[] location, int count) {
        return nearestNeighbor(location, count, false);
    }

    /**
     * The {@code count} points nearest {@code location} by Manhattan distance.
     *
     * <p>The search is depth-first without recursion: it goes down the side of each split
     * the query falls on, scans the leaf, and on the way back up visits a node's other child
     * only if that child's bounding box could hold a point nearer than the current k-th
     * best. The k best so far are kept in a max-heap, so the worst of them is at hand.</p>
     *
     * <p>The entries come back in the heap's array order, not sorted by distance. Ties
     * between equal distances are settled by the tree's layout, which depends only on
     * insertion order, so the result is deterministic (CORE-2).</p>
     *
     * @param location the query point
     * @param count the most neighbours returned
     * @param ordered not read: the result is never sorted, whatever its value
     * @return up to {@code count} entries, fewer when the tree holds fewer points
     */
    @SuppressWarnings("unchecked")
    public List<Entry<T>> nearestNeighbor(double[] location, int count, boolean ordered) {
        return search(location, count, true);
    }

    /** The search that fetches every point itself, as before REF-24: the reference for its test. */
    List<Entry<T>> nearestNeighborFromPoints(double[] location, int count) {
        return search(location, count, false);
    }

    private List<Entry<T>> search(double[] location, int count, boolean fromPacked) {
        KdTreeOld<T> cursor = this;
        cursor.status = Status.NONE;
        // The k-th best distance so far; infinite until the heap holds count points.
        double range = Double.POSITIVE_INFINITY;
        // TIME-12: the root keeps one heap per k and reuses it; the search is never re-entered.
        ResultHeap resultHeap = root.heap;
        if (resultHeap == null || resultHeap.size != count) {
            resultHeap = new ResultHeap(count);
            root.heap = resultHeap;
        } else {
            resultHeap.values = 0;
        }

        do {
            // Both children done: back up.
            if (cursor.status == Status.ALLVISITED) {
                cursor = cursor.parent;
                continue;
            }
            // A leaf just reached: scan its bucket, then back up.
            if (cursor.status == Status.NONE && cursor.locations != null) {
                if (cursor.locationCount > 0) {
                    if (cursor.singularity) {
                        // Every point here is at the same location: one distance serves all.
                        double dist = root.pointDist(cursor.locations[0], location);
                        if (dist <= range) {
                            for (int i = 0; i < cursor.locationCount; i++) {
                                resultHeap.addValue(dist, cursor.data[i]);
                            }
                        }
                    } else {
                        for (int i = 0; i < cursor.locationCount; i++) {
                            double dist = fromPacked
                                    ? packedDist(cursor.packed, i * cursor.dimensions, location)
                                    : root.pointDist(cursor.locations[i], location);
                            resultHeap.addValue(dist, cursor.data[i]);
                        }
                    }
                    range = resultHeap.getMaxDist();
                }
                // The whole tree is one leaf.
                if (cursor.parent == null) break;
                cursor = cursor.parent;
                continue;
            }
            // An internal node: first visit goes to the query's side, the second to the
            // other side.
            KdTreeOld<T> nextCursor = null;
            if (cursor.status == Status.NONE) {
                if (location[cursor.splitDimension] > cursor.splitValue) {
                    nextCursor = cursor.right;
                    cursor.status = Status.RIGHTVISITED;
                } else {
                    nextCursor = cursor.left;
                    cursor.status = Status.LEFTVISITED;
                }
            } else if (cursor.status == Status.LEFTVISITED) {
                nextCursor = cursor.right;
                cursor.status = Status.ALLVISITED;
            } else if (cursor.status == Status.RIGHTVISITED) {
                nextCursor = cursor.left;
                cursor.status = Status.ALLVISITED;
            }
            // Prune the far side when it is empty or its box lies beyond the k-th best. A
            // singular subtree is not pruned here; its leaf compares the one distance.
            if (cursor.status == Status.ALLVISITED
                    && (nextCursor.locationCount == 0
                    || (!nextCursor.singularity
                    && root.pointRegionDist(location, nextCursor.minLimit,
                    nextCursor.maxLimit) > range))) {
                continue;
            }
            cursor = nextCursor;
            cursor.status = Status.NONE;
        } while (cursor.parent != null || cursor.status != Status.ALLVISITED);

        ArrayList<Entry<T>> results = new ArrayList<>(resultHeap.values);
        for (int i = 0; i < resultHeap.values; i++) {
            results.add(new Entry<>((double) resultHeap.distance[i],
                    (T) resultHeap.data[i]));
            resultHeap.data[i] = null;
        }
        return results;
    }

    /**
     * One search result.
     *
     * @param <T> the stored value's type
     */
    public static class Entry<T> {
        /** The Manhattan distance from the query (no square root taken). */
        public final double distance;
        /** The value stored with the point. */
        public final T value;

        /**
         * A result.
         *
         * @param distance the Manhattan distance from the query
         * @param value the value stored with the point
         */
        public Entry(double distance, T value) {
            this.distance = distance;
            this.value = value;
        }
    }

    /** TIME-12: the search heap the root reuses, sized for the last k asked for. */
    private ResultHeap heap;

    /**
     * A node's progress in the current search: not entered, one child (the query's side)
     * visited, or both visited.
     */
    private enum Status {
        NONE, LEFTVISITED, RIGHTVISITED, ALLVISITED
    }

    /**
     * A fixed-size binary max-heap on distance holding the best {@code size} candidates
     * seen: the root (index 0) is the worst of them, so a new candidate either fills a free
     * slot or replaces the root when it is strictly nearer.
     */
    private static class ResultHeap {
        final Object[] data;
        final double[] distance;
        final int size;
        int values;

        ResultHeap(int size) {
            this.data = new Object[size];
            this.distance = new double[size];
            this.size = size;
            this.values = 0;
        }

        void addValue(double dist, Object value) {
            if (this.values < this.size) {
                this.data[this.values] = value;
                this.distance[this.values] = dist;
                upHeapify(this.values);
                this.values++;
            } else if (dist < this.distance[0]) {
                this.data[0] = value;
                this.distance[0] = dist;
                downHeapify(0);
            }
        }

        /** The worst distance kept, or infinity while the heap still has room. */
        double getMaxDist() {
            if (this.values < this.size) return Double.POSITIVE_INFINITY;
            return this.distance[0];
        }

        /** Moves the entry at {@code c} up while it is further than its parent. */
        private void upHeapify(int c) {
            int p = (c - 1) / 2;
            while (c != 0 && this.distance[c] > this.distance[p]) {
                Object pd = this.data[p]; double dd = this.distance[p];
                this.data[p] = this.data[c]; this.distance[p] = this.distance[c];
                this.data[c] = pd; this.distance[c] = dd;
                c = p;
                p = (c - 1) / 2;
            }
        }

        /** Moves the entry at {@code p} down below any child further than it. */
        private void downHeapify(int p) {
            int c = p * 2 + 1;
            while (c < this.values) {
                if (c + 1 < this.values && this.distance[c] < this.distance[c + 1]) c++;
                if (this.distance[p] >= this.distance[c]) break;
                Object pd = this.data[p]; double dd = this.distance[p];
                this.data[p] = this.data[c]; this.distance[p] = this.distance[c];
                this.data[c] = pd; this.distance[c] = dd;
                p = c;
                c = p * 2 + 1;
            }
        }
    }

    /**
     * The tree under the Manhattan distance (the only distance this class computes), kept as a nested class so
     * the ported code reads as it did in the original.
     *
     * @param <T> the stored value's type
     */
    public static class Manhattan<T> extends KdTreeOld<T> {
        /**
         * An empty tree.
         *
         * @param dimensions the length of every point
         * @param sizeLimit the most points kept, the oldest evicted first; null for no limit
         */
        public Manhattan(int dimensions, Integer sizeLimit) {
            super(dimensions, sizeLimit);
        }
    }
}
