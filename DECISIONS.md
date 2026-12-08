# Project 5: Coffee Crisis

Name: Deeksha Dachepalli

## Extra Feature 

My extra feature is a customer patience and reputation system where each customer comes in with a different patience level, and the player's service quality affects the cafe's reputation/ratings. This extra feature adds strategy because it forces players to prioritize orders on more than just when customers arrived while also avoiding obstacles. My tests will check that the patience slowly reduces, the reputation gets updated based on service, and reputation and customer patience have a clear relation.

## Decomposition

| # | Step | Oracle |
|---|---|---|
| 1 | Create the cafe environment and barista character | Eyes |
| 2 | Implement player movement and collision detection | Test + run |
| 3 | Implement two opponents with different behaviors | Eyes + test |
| 4 | Implement interactive world objects, drink pickup, and customer order delivery | Test + run |
| 5 | Twist 1: Implement customer patience and departure | Test + run |
| 6 | Twist 2: Implement reputation changes based on customer service | Test |
| 7 | Implement three stages with increasing difficulty | Test + run |
| 8 | Implement player health, win, loss, and restart functionality | Test + run |
| 9 | Create the title screen and live status indicators | Eyes + run |
| 10 | Animate the barista and distracted coworker and the angry customer | Eyes |
| 11 | Make visuals enhanced, allow user to skip stages (for grading), final balances for smooth run| Eyes + test + run |

## Grader Tour

- Two kinds of opponents: Impatient customer that chases the player (barista) and a distracted coworker 
- Three things in world: Furniture blocks you, coffee machines allow you to pick up drinks for orders, and coffee spills temporarily slow down the player when stepped on
- Three stages: Morning, lunch, and rush hour shifts with increasing difficulty
- Animation: Barista has a walk cycle with alternating leg and arm positions and when taking damage there is a brief flash of red
- Twist: Customer patience meters that differ and a cafe reputation system that changes based on customer service 