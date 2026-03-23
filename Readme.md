# Snake and Ladder Game

A simple console-based Snake and Ladder game implementation using Java and Object-Oriented principles.


## How the Game Works
- The board is nxn (you can choose the size).
- There are $n$ snakes and $n$ ladders placed randomly.
- No two jumps overlap (no cell is a start and an end at the same time), which avoids any infinite loops or cycles.
- Multi-player support is included.
- **Difficulty Levels**:
    - **Easy**: Snakes and ladders are placed completely randomly.
    - **Hard**: Snakes are more likely to be placed near the end of the board (top 30%), making it harder to finish.

## Class Structure
- `Player`: Stores the name and current position.
- `Board`: Handles the random generation of snakes and ladders and looks up new positions.
- `Dice`: A simple 1-6 random number generator.
- `Game`: Contains the main game loop and manages player turns.
- `Main`: Takes user input and starts the game.

## How to Run
1. Open your terminal and go to the `src` folder:
   ```bash
   cd src
   ```
2. Compile all the java files:
   ```bash
   javac com/snakeladder/*.java
   ```
3. Run the game:
   ```bash
   java com.snakeladder.Main
   ```

## Requirements
- Java installed on your system.
- Standard console for input/output.
