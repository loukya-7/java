# Magical Arena

Magical Arena is a simple turn-based combat game implemented in Java.

## Project Description

In this game, two players with attributes of health, strength, and attack engage in combat. The game uses dice rolls to determine the outcome of attacks and defense.

## How to Run

To run the Magical Arena game:

1. Ensure you have Java Development Kit (JDK) installed on your system.

2. Clone this repository:
3. Navigate to the src directory:
4. Compile the Java files:
5. Run the game:
## Game Rules

- Players take turns attacking each other.
- The player with lower health attacks first.
- Damage is calculated as: (attacker's attack * attack roll) - (defender's strength * defend roll)
- The game ends when one player's health reaches 0.

## Project Structure

- `src/`: Contains the main source code files
- `MagicalArenaGame.java`: Main class to run the game
- `Arena.java`: Handles the game logic
- `Player.java`: Defines the Player class
- `Dice.java`: Handles dice rolling

- `test/`: Contains unit tests
- `ArenaTest.java`
- `PlayerTest.java`
- `DiceTest.java`

## Running Tests

To run the unit tests:

1. Ensure you have JUnit 5 in your classpath.
2. Compile the test files:
