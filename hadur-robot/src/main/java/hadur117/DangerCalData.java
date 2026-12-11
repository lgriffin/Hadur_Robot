package hadur117;

/**
 * MOVE-102: the fitted price recalibration table, one {@code "<price floor> <hit rate>"} row per band.
 * A class, not a resource, for the reason {@link ShieldListData} gives. Written by
 * {@code hadur-bench/tools/danger_cal_class.py} from shadow-table-11dec.tsv; the table is in use only where a config
 * line sets {@code mov.cal=1}.
 */
final class DangerCalData {

    private DangerCalData() {
    }

    /**
     * The table's rows.
     *
     * @return a fresh array of rows
     */
    static String[] rows() {
        return new String[] {
            "0 0.0341041",
            "0.0441 0.0784532",
            "0.06242 0.101878",
            "0.08069 0.117759",
            "0.10544 0.12277",
            "0.160085 0.0846082",
            "0.404652 0.0765646",
            "0.70538 0.0833106",
            "1.00586 0.0864742",
            "1.40306 0.0788325",
        };
    }
}
