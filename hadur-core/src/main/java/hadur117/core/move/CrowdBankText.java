package hadur117.core.move;

/**
 * CROWD-18: the danger crowd's second bank ({@code mov.bank=1}), a table of settings, member weights and bands
 * fitted by Kevin Clark for the danger models of BeepBoop 2.0 (kc.mega, RWPCL), which publishes its source,
 * and used here with credit. The numbers are his; the members that read them, the inputs they are read on
 * ({@link CrowdInputs}) and the engine that runs them ({@link DangerCrowd}) are our own code, and no BeepBoop
 * code is copied. The lines are in {@link CrowdBank}'s format; {@code hadur-bench/tools/crowd_bank.py reference}
 * writes them from the published source. {@link CrowdBank#OURS} stays the bank used unless the setting is on.
 */
final class CrowdBankText {

    private CrowdBankText() {
    }

    /** The bank's lines. */
    static final String[] REFERENCE = {
        "crowd settings bins=151 lambda=13 trust=0.98 renorm=1 keep=0.98 power=3 proven=1.33 floor=0.0001 gain=2 body=1.414 scale=reach metric=block margin=1.282,0.842,50 idle=0",
        "aim hot band=0:1 factor=0.5 open=2 spread=0 centre=0.01 say=head-on@1:2,head-on@0:0.5",
        "aim linear band=0:0.07 factor=0.15 spread=20 say=walk@1:1",
        "aim linear-walls band=0:0.07 factor=0.3 spread=20 say=walk-stop@1:1",
        "aim circular band=0:0.07 factor=0.25 spread=20 say=arc-stop@1:1",
        "aim average-linear band=1:1 factor=0.3 spread=20 say=walk-mean@1:1",
        "aim simple-linear band=0:0.07 factor=0.2 spread=20 say=fixed-linear@1:1",
        "here here band=1:1 factor=0.3 mirror=0.5",
        "knn simple taught=bullets band=0:1 factor=0.75 k=50 least=5 over=2 cap=3000 fall=2 in=flight:0.5,speed:2,lateral:6,advance:1,escape-ahead:2",
        "knn simple2 taught=bullets band=0.06:1 factor=0.75 k=50 least=5 over=2 cap=3000 fall=0.5 in=flight:1,accel:1,speed:2,advance:1,escape-ahead:1,stick-ahead:1",
        "knn thorn taught=bullets band=0.06:1 factor=2 k=50 least=5 over=2 cap=3000 fall=1.6325 in=flight:10.3438,accel:1.6888,speed:2.1116,orbit-ahead:1.725,orbit-behind:0.9364,escape-ahead:1.4386,escape-behind:2.1662,shots:3.1504",
        "knn druss taught=bullets band=0.08:1 factor=2 k=50 least=5 over=2 cap=3000 fall=0.2199 in=flight:7.4265,accel:3.2607,speed:0.3331,lateral:3.0054,advance:4.567,speed-change:0.6459,brake:2.3745,moved-10:2.8849,escape-ahead:4.1025,escape-behind:1.2191,stick-ahead:0.1208,stick-behind:0.3755,shots:0.5554",
        "knn diamond taught=bullets band=0.07:1 factor=1.5 k=50 least=5 over=2 cap=3000 fall=0.4383 in=flight:10.4572,accel:1.5877,lateral:0.2986,advance:6.102,speed-change:3.0055,orbit-ahead:2.1124,orbit-behind:2.6054,escape-ahead:2.5548,escape-behind:2.0901,shots:0.3814",
        "knn komarious taught=bullets band=0.05:1 factor=1 k=50 least=5 over=2 cap=3000 fall=1.0133 in=flight:2.2555,accel:1.6461,lateral:2.4056,advance:2.4558,speed-change:2.4851,orbit-ahead:2.9594,orbit-behind:1.4271,stick-ahead:1.6963,stick-behind:1.8807,shots:4.0817",
        "knn splinter taught=bullets band=0:1 factor=0.5 k=50 least=5 over=2 cap=3000 fall=2.7087 in=flight:5.5207,lateral:2.1004,escape-ahead:0.9032",
        "knn waveShark taught=bullets band=0.03:1 factor=3.5 k=50 least=5 over=2 cap=3000 fall=0.1762 in=flight:4.7128,accel:2.9091,lateral:3.6226,advance:1.7127,reversal:1.6968,brake:3.5238,moved-20:0.9638,orbit-ahead:1.0648,orbit-behind:0.7448,escape-ahead:2.4531,escape-behind:1.12",
        "knn microAspid taught=bullets band=0.03:1 factor=1.5 k=50 least=5 over=2 cap=3000 fall=0.1865 in=flight:7.0838,accel:0.0026,lateral:5.496,speed-change:1.7377,brake:1.1942,orbit-ahead:0.4861,orbit-behind:0.4431,stick-ahead:2.5026,stick-behind:1.7946",
        "knn sedan taught=bullets band=0.08:1 factor=1.5 k=50 least=5 over=2 cap=3000 fall=2.4324 in=flight:7.8667,accel:0.7579,lateral:1.3128,escape-ahead:1.1977,shots:3.9877",
        "knn flattener1 taught=visits band=0.09:1 factor=2 k=50 least=5 over=5 cap=5000 fall=0.0956 in=virtuality:2.8498,flight:3.2063,accel:2.8554,speed:4.024,escape-ahead:6.0501,shots:3.9666",
        "knn flattener2 taught=visits band=0.09:1 factor=2 k=50 least=5 over=5 cap=5000 fall=0.1651 in=virtuality:2.7282,flight:2.8465,accel:1.3839,speed:5.0453,advance:3.4051,escape-ahead:2.175,escape-behind:1.2043,stick-ahead:1.7921,shots:5.7242",
        "knn flattener3 taught=visits band=0.02:1 factor=2.5 k=50 least=5 over=5 cap=5000 fall=0.6058 in=virtuality:2.1865,flight:4.9589,accel:0.8323,speed:1.045,advance:2.2741,reversal:0.6626,escape-ahead:0.7798,escape-behind:0.7008,stick-ahead:1.3206,stick-behind:1.2121,shots:2.0052",
        "knn flattener4 taught=visits band=0.02:1 factor=3 k=50 least=5 over=5 cap=5000 fall=0.5052 in=virtuality:2.1167,flight:2.3384,accel:0.5146,speed:1.5453,advance:2.2296,reversal:1.0241,escape-ahead:2.3923,escape-behind:1.1432,shots:4.4724",
        "pattern pattern band=0.06:1 factor=0.5 ahead=64 longest=40 places=10 cap=30000"
    };
}
