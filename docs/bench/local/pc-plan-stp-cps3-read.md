# CPS stage 3 truth read (pla, 175878 flights)

## 1. Cheap flights (price < 0.05) against the rest

| cut | flights | share of all | mean price | hit rate |
|---|---:|---:|---:|---:|
| all cheap | 40299 | 22.9% | 0.0299 | 7.5% |
| all >= 0.05 | 135579 | 77.1% | 0.5492 | 8.5% |
| cheap, ended on the stop | 31442 | 17.9% | 0.0305 | 1.8% |
| >=0.05, ended on the stop | 106451 | 60.5% | 0.5530 | 0.6% |
| cheap, ended moving | 8857 | 5.0% | 0.0281 | 27.9% |
| >=0.05, ended moving | 29128 | 16.6% | 0.5353 | 37.4% |
| cheap, stood still >= 30% of flight | 3091 | 1.8% | 0.0261 | 13.1% |
| >=0.05, stood still >= 30% of flight | 9537 | 5.4% | 0.5843 | 13.0% |
| cheap, stood still < 30% | 37208 | 21.2% | 0.0303 | 7.1% |
| >=0.05, stood still < 30% | 126042 | 71.7% | 0.5465 | 8.2% |
| cheap, dist < 300 | 186 | 0.1% | 0.0271 | 5.4% |
| >=0.05, dist < 300 | 10679 | 6.1% | 0.9017 | 7.7% |
| cheap, dist 300-500 | 11652 | 6.6% | 0.0306 | 8.2% |
| >=0.05, dist 300-500 | 80857 | 46.0% | 0.6093 | 8.4% |
| cheap, dist >= 500 | 28461 | 16.2% | 0.0297 | 7.3% |
| >=0.05, dist >= 500 | 44043 | 25.0% | 0.3534 | 8.9% |
| cheap, incumbent kept all flight | 30918 | 17.6% | 0.0303 | 7.6% |
| >=0.05, incumbent kept all flight | 93451 | 53.1% | 0.5359 | 9.1% |
| cheap, incumbent replaced | 9381 | 5.3% | 0.0286 | 7.5% |
| >=0.05, incumbent replaced | 42128 | 24.0% | 0.5788 | 7.1% |

## 2. Price v hit by data support (proxy: enemy bullets seen so far in the battle)

| support | price band | flights | mean price | hit rate |
|---|---|---:|---:|---:|
| <100 | <0.03 | 680 | 0.0167 | 4.9% |
| <100 | 0.03-0.05 | 423 | 0.0394 | 6.9% |
| <100 | 0.05-0.1 | 809 | 0.0732 | 5.2% |
| <100 | 0.1-0.3 | 2765 | 0.1970 | 6.5% |
| <100 | >=0.3 | 6428 | 0.8710 | 7.6% |
| 100-400 | <0.03 | 1108 | 0.0190 | 4.8% |
| 100-400 | 0.03-0.05 | 1080 | 0.0397 | 6.4% |
| 100-400 | 0.05-0.1 | 2055 | 0.0731 | 6.5% |
| 100-400 | 0.1-0.3 | 7106 | 0.2007 | 4.5% |
| 100-400 | >=0.3 | 19742 | 0.8285 | 7.3% |
| 400-1000 | <0.03 | 1720 | 0.0197 | 5.3% |
| 400-1000 | 0.03-0.05 | 1700 | 0.0395 | 8.4% |
| 400-1000 | 0.05-0.1 | 2799 | 0.0728 | 9.6% |
| 400-1000 | 0.1-0.3 | 8392 | 0.2012 | 5.4% |
| 400-1000 | >=0.3 | 32205 | 0.8823 | 8.1% |
| >=1000 | <0.03 | 16578 | 0.0208 | 6.1% |
| >=1000 | 0.03-0.05 | 17010 | 0.0393 | 9.5% |
| >=1000 | 0.05-0.1 | 21891 | 0.0703 | 11.8% |
| >=1000 | 0.1-0.3 | 12105 | 0.1639 | 11.7% |
| >=1000 | >=0.3 | 19282 | 0.8553 | 8.3% |

## 3. Shrinkage sweep: price' = (n*price + k*prior)/(n + k)

| k | AUC of price' for hits | hit rate, cheapest decile by price' | hit rate, dearest decile |
|---:|---:|---:|---:|
| 0 | 0.5005 | 5.6% | 8.6% |
| 1 | 0.5001 | 5.6% | 8.6% |
| 2 | 0.4998 | 5.6% | 8.6% |
| 4 | 0.4993 | 5.7% | 8.6% |
| 8 | 0.4985 | 5.8% | 8.6% |
| 12 | 0.4978 | 5.8% | 8.6% |
| 24 | 0.4964 | 5.9% | 8.6% |
| 50 | 0.4944 | 6.0% | 8.6% |
| 100 | 0.4923 | 6.2% | 8.6% |

## 4. Stop ticks from the trace (STP records; flights with a plan or stop record)

| cut | flights | hit rate | mean price |
|---|---:|---:|---:|
| no stop tick | 29093 | 7.1% | 0.3974 |
| stop share 0-30% | 109809 | 8.1% | 0.4486 |
| stop share 30-70% | 30801 | 9.6% | 0.3917 |
| stop share > 70% | 9304 | 9.9% | 0.4497 |
| stopped flights, plan price 0.00-0.05 | 34219 | 8.6% | 0.0305 |
| stopped flights, plan price 0.05-0.30 | 44744 | 9.5% | 0.1353 |
| stopped flights, plan price 0.30-up | 67822 | 7.8% | 0.8405 |

Mean over stop ticks of (best candidate's raw price minus the stop's raw price; negative when the stop won only through the retained plan or the floor): 0.0178
