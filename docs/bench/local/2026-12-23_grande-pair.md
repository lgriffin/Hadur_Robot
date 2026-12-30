# Grande 1.8: reference pair lock (23 Dec 2026, cloud)

Live 3.27 has `legrande.Grande 1.8` at 59.3 over 5 battles. Bench (10 seeds, master and A/A): 58.7 and 57.6. Master already ships
`pow.cap=0.3` on it. Cloud, live constant 3272413, Robocode 1.13.0, 35 rounds.

Screen (10 arms, 8 seeds from 2960000, share): pair `mov.ref=1,mov.ref-aim=1` 76.4; mover `mov.ref=1` 65.8; peak-k 7 63.0; peak-k 5 61.0;
master 60.3; A/A 60.3; hard fire 57.5; race-power cap 56.1; shield list 53.8; shipped cap dropped 47.7.

Lock (12 fresh seeds from 2970000): master 58.7, A/A 59.0, pair 74.6, mover 65.3. Share points v master / v A/A (95% low end):
pair +15.9 (+12.9) / +15.6 (+11.9); mover +6.6 (+1.6) / +6.2 (+2.2); A/A v master +0.4 (-3.0).

Card `hadur-bench/plans/pc-grande.queue` ran on 48 PC seeds (PR 2526): pair +14.6 (low +13.3) v master, +14.8 (+13.6) v A/A; banked. Ledger C8 has the row.
