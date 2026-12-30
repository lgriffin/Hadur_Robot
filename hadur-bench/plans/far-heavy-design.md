# Far end-point on heavy waves (`mov.far-heavy`)

Cause (ledger C7, heavy-shot rows): on three different guns (Incognito, Saguaro, DumDum 1.7) the hit rate of a
heavy shot (power 1 or more) falls steeply with how far the guess factor sits from the head-on line, while light
shots do not show it. Pricing the head-on band higher (`mov.head-on`, a surf price) was flat, and the C7 rows say
prices do not predict hits, so this is not a price.

Design: on a wave of bullet power 1 or more, among the three surf options (clockwise, stop, counter-clockwise)
take the one whose end point lies furthest from the head-on line (largest |guess factor| of its destination),
provided its price is within a share `mov.far-heavy` above the cheapest option. Light waves are untouched.
The knob is that tolerance: 0.5 lets a far end cost half as much again, 3 lets it cost four times.

Screen: DumDum 1.7, Incognito 1.1 and Saguaro 1.1.4, 6 seeds each, arms master / 0.5 / 3.0, all under the plain
name. Lock the leader on 12 fresh seeds against master and its A/A copy before any credit.
