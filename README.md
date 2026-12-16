# Petri Lab

## 1. What the program does
The program simulates a colony of microbes in a Petri dish. A microbe eats, burns energy, divides when it has at least 80 energy and dies when its energy reaches 0. The dish stores microbes in a fixed-size array and moves time forward one tick at a time. Invalid values are replaced or rejected, so they never get into the objects.

## 2. How to compile and run
Run src/Main.java for main and tests in src/PetriTest.java

## 3. Screenshots
![Main output, part 1](docs/screenshots/main1.png)
![Main output, part 2](docs/screenshots/main2.png)
![All tests passing](docs/screenshots/tests.png)

Class diagram:

![Class diagram](docs/classes.png)

## 4. Questions
1  
There are no setters for species, energy and generation because these values are not supposed to be changebable for other programms.  
2  
Tick saves before because we do not want it to look at newborn daughters.  
3  
forgot a semi colon :3 (nothing much really, atleast cant remember it)
## 5. AI use
none.
