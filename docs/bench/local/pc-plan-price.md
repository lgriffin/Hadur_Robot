# Plan price calibration (ctr v plt)

Flights: ctr 380074, plt 365244


## By price decile (pooled cuts)

| bin | arm | flights | mean price | hit rate | hit rate / price |
|---|---|---:|---:|---:|---:|
| d1 | ctr | 20710 | 0.0234 | 0.0163 | 0.70 |
| d1 | plt | 53806 | 0.0238 | 0.0674 | 2.84 |
| d2 | ctr | 39806 | 0.0466 | 0.0626 | 1.34 |
| d2 | plt | 34710 | 0.0453 | 0.0943 | 2.08 |
| d3 | ctr | 46677 | 0.0654 | 0.0983 | 1.50 |
| d3 | plt | 27868 | 0.0653 | 0.1033 | 1.58 |
| d4 | ctr | 45060 | 0.0936 | 0.1141 | 1.22 |
| d4 | plt | 29479 | 0.0945 | 0.1105 | 1.17 |
| d5 | ctr | 34059 | 0.1642 | 0.0987 | 0.60 |
| d5 | plt | 40483 | 0.1736 | 0.0776 | 0.45 |
| d6 | ctr | 26835 | 0.3396 | 0.0578 | 0.17 |
| d6 | plt | 47693 | 0.3382 | 0.0635 | 0.19 |
| d7 | ctr | 31577 | 0.5508 | 0.0633 | 0.11 |
| d7 | plt | 42957 | 0.5434 | 0.0763 | 0.14 |
| d8 | ctr | 40635 | 0.8036 | 0.0748 | 0.09 |
| d8 | plt | 33898 | 0.7933 | 0.0874 | 0.11 |
| d9 | ctr | 46946 | 1.1343 | 0.0816 | 0.07 |
| d9 | plt | 27586 | 1.1285 | 0.0893 | 0.08 |
| d10 | ctr | 47769 | 1.8546 | 0.0850 | 0.05 |
| d10 | plt | 26764 | 1.8715 | 0.0812 | 0.04 |

## By distance at fire

| bin | arm | flights | mean price | hit rate | hit rate / price |
|---|---|---:|---:|---:|---:|
| <300 px | ctr | 13614 | 1.3681 | 0.0915 | 0.07 |
| <300 px | plt | 23531 | 0.8991 | 0.0835 | 0.09 |
| 300-500 px | ctr | 157589 | 0.8148 | 0.0808 | 0.10 |
| 300-500 px | plt | 192138 | 0.5506 | 0.0845 | 0.15 |
| >500 px | ctr | 208871 | 0.3312 | 0.0787 | 0.24 |
| >500 px | plt | 149575 | 0.2348 | 0.0795 | 0.34 |

## By our wall distance at fire

| bin | arm | flights | mean price | hit rate | hit rate / price |
|---|---|---:|---:|---:|---:|
| <100 px | ctr | 197520 | 0.6257 | 0.0822 | 0.13 |
| <100 px | plt | 140069 | 0.4846 | 0.0855 | 0.18 |
| 100-200 px | ctr | 152529 | 0.4971 | 0.0786 | 0.16 |
| 100-200 px | plt | 170508 | 0.4170 | 0.0818 | 0.20 |
| >200 px | ctr | 30025 | 0.5596 | 0.0725 | 0.13 |
| >200 px | plt | 54667 | 0.4225 | 0.0760 | 0.18 |

## Plan arm: reversal plans priced under the best steady plan against flights where the steady plan stood

| class | flights | mean price | mean steady price | hit rate | hit rate / price |
|---|---:|---:|---:|---:|---:|
| reversal plan cheaper by 2%+ | 21416 | 0.1911 | 0.2232 | 0.0658 | 0.34 |
| steady plan stood | 343828 | 0.4595 | 0.4570 | 0.0834 | 0.18 |
| distance <300: reversal / steady hit rate | 1782 / 21749 | | | 0.0657 / 0.0849 | |
| distance 300-500: reversal / steady hit rate | 11527 / 180611 | | | 0.0672 / 0.0856 | |
| distance >500: reversal / steady hit rate | 8107 / 141468 | | | 0.0638 / 0.0804 | |
| wall <100: reversal / steady hit rate | 8453 / 131616 | | | 0.0705 / 0.0865 | |
| wall >200: reversal / steady hit rate | 3288 / 51379 | | | 0.0657 / 0.0767 | |
