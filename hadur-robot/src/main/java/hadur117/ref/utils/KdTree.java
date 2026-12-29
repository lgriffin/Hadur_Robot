// Manhattan KD-tree after Rednaxela (ags.utils.KdTree), as used by BeepBoop 2.0 (Kevin Clark); credit: package-info.java of hadur117.ref.
package hadur117.ref.utils;


import java.util.ArrayList;
import java.util.Arrays;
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
 * <p>REF-35: a point's coordinates are kept once, in its leaf's packed array; a size-limited tree finds its
 * oldest point through a ring of leaves by point number instead of a list of the points, and a leaf's arrays
 * hold its points with a little room rather than its whole bucket. The tree's shape, every split and every
 * search are the same as before; only where the numbers are kept changed.</p>
 *
 * @param <T> the value stored with each point
 */
public class KdTree<T> {

    /** Points a leaf holds before it splits. */
    private static final int BUCKET_SIZE = 24;

    private final int dimensions;
    private final KdTree<T> root;
    /** Null at the root. */
    private KdTree<T> parent;
    /**
     * REF-35: root only, with a size limit: the leaf that holds each point, by its slot (its number of adds,
     * modulo the ring's length). The oldest point's slot follows the newest's by the number held.
     */
    private KdTree<T>[] leafOf;
    /** REF-35: root only, with a size limit: the shadow tree's leaf for each slot while one is fed. */
    private KdTree<T>[] shadowLeafOf;
    /** REF-35: root only, with a size limit: the slot of the oldest point held. */
    private int oldestSlot;
    /** REF-35: root only, with a size limit: the slot the next point takes. */
    private int nextSlot;
    /** REF-35: root only, with a size limit: the points the ring holds (every point the tree holds). */
    private int ringCount;
    /** Root only, with a size limit: points added since the tree was last built from its points. */
    private long addsSinceRebuild;
    /** Root only: the most points kept, or null for no limit. */
    private final Integer sizeLimit;
    /**
     * REF-20: root only, with a size limit: the tree the next rebuild will swap in, fed each new point over
     * the last {@code sizeLimit} adds before it; null outside that stretch.
     */
    private KdTree<T> shadow;
    /** REF-20: root only, for tests: rebuild in one go at the rebuild point, as before the shadow tree. */
    boolean oneShotRebuild;
    /** REF-20: root only, for tests: rebuilds done in one go since the tree was made. */
    int wholeRebuilds;

    /**
     * REF-24: a leaf's coordinates, point after point in one array, for the search to read. REF-35: the only
     * copy of a point's coordinates; its length is the leaf's room times the dimensions, which may be less
     * than its {@link #capacity}.
     */
    private double[] packed;
    /** A leaf's values, in the order of {@link #packed}; null once the node has split (the leaf mark). */
    private Object[] data;
    /** REF-35: with a size limit, a leaf's point slots, in the order of {@link #packed}; else null. */
    private int[] slots;
    /** REF-35: the points a leaf takes before it splits (its bucket), whatever room its arrays have now. */
    private int capacity;
    /** Points in this node's subtree (in its bucket, for a leaf). */
    private int locationCount;
    private KdTree<T> left;
    private KdTree<T> right;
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
    @SuppressWarnings("unchecked")
    public KdTree(int dimensions, Integer sizeLimit) {
        this.dimensions = dimensions;
        this.root = this;
        this.parent = null;
        this.sizeLimit = sizeLimit;
        if (sizeLimit != null) {
            // The tree holds one point over its limit for a moment before the oldest goes.
            this.leafOf = (KdTree<T>[]) new KdTree[sizeLimit + 2];
        }
        this.makeLeaf(BUCKET_SIZE, Math.min(BUCKET_SIZE, sizeLimit != null ? sizeLimit + 1 : BUCKET_SIZE));
    }

    /** A child made by a split, its bucket sized to take all of the parent's points (they may all go one way). */
    private KdTree(KdTree<T> parent, int room) {
        this.dimensions = parent.dimensions;
        this.root = parent.root;
        this.parent = parent;
        this.sizeLimit = null;
        this.makeLeaf(Math.max(BUCKET_SIZE, parent.locationCount), room);
    }

    /**
     * REF-20: the root of a shadow tree: an empty leaf as a new tree's root is, whose nodes answer to
     * {@code owner} as their root, so that the owner can take the built tree over as its own.
     */
    private KdTree(KdTree<T> owner, boolean shadowRoot) {
        this.dimensions = owner.dimensions;
        this.root = owner;
        this.parent = null;
        this.sizeLimit = null;
        this.makeLeaf(BUCKET_SIZE, BUCKET_SIZE);
    }

    /** REF-35: makes this node an empty leaf with the given bucket and room for {@code room} points. */
    private void makeLeaf(int bucket, int room) {
        this.capacity = bucket;
        this.packed = new double[room * this.dimensions];
        this.data = new Object[room];
        this.slots = this.root.sizeLimit != null ? new int[room] : null;
        this.locationCount = 0;
        this.singularity = true;
    }

    /** The number of points held, after any eviction. */
    public int size() {
        return this.locationCount;
    }

    /**
     * Adds a point, splitting full leaves on the way down, and evicts the oldest point if the
     * tree is then over its size limit.
     *
     * @param location the point; its coordinates are copied, so the array may be reused
     * @param value the value returned with the point by a search
     */
    public void addPoint(double[] location, T value) {
        int slot = -1;
        if (this.sizeLimit != null) {
            slot = this.nextSlot;
            this.nextSlot = slot + 1 == this.leafOf.length ? 0 : slot + 1;
            this.ringCount++;
        }
        insert(this, location, value, slot, this.leafOf);
        this.afterAdd(location, value, slot);
    }

    /** Puts a point in the tree under {@code top}, splitting full leaves on the way down; {@code map} learns its leaf. */
    private static <T> void insert(KdTree<T> top, double[] location, Object value, int slot, KdTree<T>[] map) {
        KdTree<T> cursor = top;
        int dims = top.dimensions;
        // Walk down to a leaf with room. A full leaf met on the way is split first and
        // then walked through like any internal node.
        while (cursor.data == null || cursor.locationCount >= cursor.capacity) {
            if (cursor.data != null) {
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
                    cursor.capacity *= 2;
                    break;
                }
                // When min and max are adjacent doubles the midpoint can round up to max,
                // which would put every point on the left. Splitting at min instead leaves
                // the points equal to min on the left and the rest on the right.
                if (cursor.splitValue == cursor.maxLimit[cursor.splitDimension]) {
                    cursor.splitValue = cursor.minLimit[cursor.splitDimension];
                }
                int sd = cursor.splitDimension;
                double sv = cursor.splitValue;
                int toRight = 0;
                for (int i = 0; i < cursor.locationCount; i++) {
                    if (cursor.packed[i * dims + sd] > sv) toRight++;
                }
                int toLeft = cursor.locationCount - toRight;
                // REF-35: each child gets room for what it takes now and one more (the point on its way).
                KdTree<T> newLeft = new KdTree<>(cursor, toLeft + 1);
                KdTree<T> newRight = new KdTree<>(cursor, toRight + 1);
                for (int i = 0; i < cursor.locationCount; i++) {
                    int off = i * dims;
                    KdTree<T> to = cursor.packed[off + sd] > sv ? newRight : newLeft;
                    int j = to.locationCount;
                    System.arraycopy(cursor.packed, off, to.packed, j * dims, dims);
                    to.data[j] = cursor.data[i];
                    if (map != null) {
                        to.slots[j] = cursor.slots[i];
                        map[cursor.slots[i]] = to;
                    }
                    to.locationCount++;
                    to.extendBounds(cursor.packed, off);
                }
                cursor.left = newLeft;
                cursor.right = newRight;
                cursor.packed = null;
                cursor.data = null;
                cursor.slots = null;
            }
            // An internal node counts and bounds the new point, then passes it down.
            cursor.locationCount++;
            cursor.extendBounds(location, 0);
            cursor = location[cursor.splitDimension] > cursor.splitValue
                    ? cursor.right : cursor.left;
        }
        int j = cursor.locationCount;
        if (j == cursor.data.length) cursor.grow();
        System.arraycopy(location, 0, cursor.packed, j * dims, dims);
        cursor.data[j] = value;
        if (map != null) {
            cursor.slots[j] = slot;
            map[slot] = cursor;
        }
        cursor.locationCount++;
        cursor.extendBounds(location, 0);
    }

    /** REF-35: more room in a full leaf's arrays, half as much again and at least four, never past its bucket. */
    private void grow() {
        int room = this.data.length;
        int more = Math.min(Math.max(this.capacity, room + 1), Math.max(room + 4, room + (room >> 1)));
        this.packed = Arrays.copyOf(this.packed, more * this.dimensions);
        this.data = Arrays.copyOf(this.data, more);
        if (this.slots != null) this.slots = Arrays.copyOf(this.slots, more);
    }

    /** REF-35: less room in a leaf whose points fell to a quarter of it, keeping a little to grow into. */
    private void shrinkIfSparse() {
        int room = this.data.length;
        if (room <= 8 || this.locationCount > room / 4) return;
        int less = Math.max(4, this.locationCount * 2);
        this.packed = Arrays.copyOf(this.packed, less * this.dimensions);
        this.data = Arrays.copyOf(this.data, less);
        if (this.slots != null) this.slots = Arrays.copyOf(this.slots, less);
    }

    /** The size limit's work after an add: eviction (RES-2), the shadow tree and the rebuild (REF-20). */
    @SuppressWarnings("unchecked")
    private void afterAdd(double[] location, T value, int slot) {
        // RES-2: over the limit, the oldest point goes.
        if (this.sizeLimit != null) {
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
                    this.shadow = new KdTree<>(this, true);
                    this.shadowLeafOf = (KdTree<T>[]) new KdTree[this.leafOf.length];
                }
                if (this.shadow != null) {
                    insert(this.shadow, location, value, slot, this.shadowLeafOf);
                }
            }
            if (adds >= every) {
                if (this.shadow != null && this.shadow.locationCount == this.locationCount
                        && this.locationCount == this.ringCount) {
                    this.adoptShadow();
                } else {
                    this.rebuild();
                }
            }
        }
    }

    /** REF-20: makes the shadow tree this root's own: its nodes already name this root as theirs. */
    private void adoptShadow() {
        KdTree<T> s = this.shadow;
        this.shadow = null;
        this.packed = s.packed;
        this.data = s.data;
        this.slots = s.slots;
        this.capacity = s.capacity;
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
        // REF-35: the shadow's leaf ring becomes the tree's; a shadow that is still one leaf is now this node.
        KdTree<T>[] map = this.shadowLeafOf;
        this.shadowLeafOf = null;
        if (this.data != null) {
            for (int i = 0; i < this.locationCount; i++) map[this.slots[i]] = this;
        }
        this.leafOf = map;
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
        this.shadowLeafOf = null;
        int n = this.ringCount;
        double[][] locs = new double[n][];
        Object[] vals = new Object[n];
        int slot = this.oldestSlot;
        for (int i = 0; i < n; i++) {
            KdTree<T> leaf = this.leafOf[slot];
            int at = leaf.indexOf(slot);
            locs[i] = Arrays.copyOfRange(leaf.packed, at * this.dimensions, (at + 1) * this.dimensions);
            vals[i] = leaf.data[at];
            slot = slot + 1 == this.leafOf.length ? 0 : slot + 1;
        }
        Arrays.fill(this.leafOf, null);
        this.oldestSlot = 0;
        this.nextSlot = 0;
        this.ringCount = 0;
        this.left = null;
        this.right = null;
        this.minLimit = null;
        this.maxLimit = null;
        this.status = null;
        this.makeLeaf(BUCKET_SIZE, BUCKET_SIZE);
        // Re-adding counts no adds toward the next rebuild.
        this.addsSinceRebuild = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            this.addPoint(locs[i], (T) vals[i]);
        }
        this.addsSinceRebuild = 0;
    }

    /** REF-35: where the point in {@code slot} sits in this leaf's arrays, or -1. */
    private int indexOf(int slot) {
        for (int i = 0; i < this.locationCount; i++) {
            if (this.slots[i] == slot) return i;
        }
        return -1;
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
        if (this.data != null) {
            out.append(" leaf ").append(this.capacity);
            for (int i = 0; i < this.locationCount; i++) {
                out.append(' ').append(this.data[i]).append(Arrays.toString(
                    Arrays.copyOfRange(this.packed, i * this.dimensions, (i + 1) * this.dimensions)));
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
     * Grows this node's bounding box to take the point at {@code off} of {@code src}, and clears
     * {@link #singularity} once two different locations have been seen. A NaN coordinate
     * makes that axis's bounds NaN, which {@link #findWidestAxis()} then reads as no width.
     */
    private void extendBounds(double[] src, int off) {
        if (this.minLimit == null) {
            this.minLimit = new double[this.dimensions];
            System.arraycopy(src, off, this.minLimit, 0, this.dimensions);
            this.maxLimit = new double[this.dimensions];
            System.arraycopy(src, off, this.maxLimit, 0, this.dimensions);
            return;
        }
        for (int i = 0; i < this.dimensions; i++) {
            double v = src[off + i];
            if (Double.isNaN(v)) {
                this.minLimit[i] = Double.NaN;
                this.maxLimit[i] = Double.NaN;
                this.singularity = false;
            } else if (this.minLimit[i] > v) {
                this.minLimit[i] = v;
                this.singularity = false;
            } else if (this.maxLimit[i] < v) {
                this.maxLimit[i] = v;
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
     * Evicts the oldest point (RES-2): REF-35 finds its leaf through the ring, removes it there, and takes
     * one off the count of every node above. Bounds are left as they are (see {@link #minLimit}).
     */
    private void removeOld() {
        int slot = this.oldestSlot;
        this.oldestSlot = slot + 1 == this.leafOf.length ? 0 : slot + 1;
        this.ringCount--;
        KdTree<T> cursor = this.leafOf[slot];
        this.leafOf[slot] = null;
        int i = cursor.indexOf(slot);
        int dims = this.dimensions;
        // Close the gap so the bucket stays packed from index 0.
        System.arraycopy(cursor.packed, (i + 1) * dims, cursor.packed, i * dims,
                (cursor.locationCount - i - 1) * dims);
        System.arraycopy(cursor.data, i + 1, cursor.data, i, cursor.locationCount - i - 1);
        System.arraycopy(cursor.slots, i + 1, cursor.slots, i, cursor.locationCount - i - 1);
        cursor.data[cursor.locationCount - 1] = null;
        cursor.locationCount--;
        cursor.shrinkIfSparse();
        while (cursor.parent != null) {
            cursor = cursor.parent;
            cursor.locationCount--;
        }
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
        KdTree<T> cursor = this;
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
            if (cursor.status == Status.NONE && cursor.data != null) {
                if (cursor.locationCount > 0) {
                    if (cursor.singularity) {
                        // Every point here is at the same location: one distance serves all.
                        double dist = packedDist(cursor.packed, 0, location);
                        if (dist <= range) {
                            for (int i = 0; i < cursor.locationCount; i++) {
                                resultHeap.addValue(dist, cursor.data[i]);
                            }
                        }
                    } else {
                        for (int i = 0; i < cursor.locationCount; i++) {
                            double dist = fromPacked
                                    ? packedDist(cursor.packed, i * cursor.dimensions, location)
                                    : root.pointDist(Arrays.copyOfRange(cursor.packed, i * cursor.dimensions,
                                        (i + 1) * cursor.dimensions), location);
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
            KdTree<T> nextCursor = null;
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
    public static class Manhattan<T> extends KdTree<T> {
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
