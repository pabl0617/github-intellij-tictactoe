// This is the TicTacToeLogic class
// This controls the logic of the game

package com.example.tictactoeofficial;

// Public class

public class TicTacToeLogic {

    private TicTacToe3x3Board board; // Instance object of the TicTacToe3X3Board

    // Instance object of the WinChecker class

    private WinChecker winChecker = new WinChecker();

    // This tracks "X" turn

    private boolean xTurn = true;

    // Verifies the game's continuity if it is running

    private boolean isGameRunning = true;

    // Constructor for the TicTacToe logic class

    public TicTacToeLogic() {
        this.board = new TicTacToe3x3Board();
        reset();
    }

    // This public method "move" returns a placed letter

    public char move(int row, int col) {

        // This validates the movement
        if (!isGameRunning || row < 0 || row > 2 || col < 0 || col > 2 || !board.isItEmpty(row, col)) {
            return ' '; // return empty space if invalid
        }

        // Letter equals XTurn: X, ? operator return O value or as an if-else statement

        char letter = xTurn ? 'x' : 'o';

        // This updates the data in the board as the user keeps placing the letters

        board.setLetter(row, col, letter);

        xTurn = !xTurn; // Switches player turn, in this case from "X" it goes to "O"

        // This method tracks the game state

        String gameState = getGameState(letter);

        // This validates if the game continues, if not some of the players have already won

        if (!"ongoing".equals(gameState)) {

            isGameRunning = false; // This equals false, means that the game is over.
        }

        return letter; // Returns a letter
    }

    // This public method verifies the board when a move is done to see the possible outcome

    public String getGameState(char lastLetterPlaced) {

        // Validates the winning player

        if (WinChecker.checkForWin(board, lastLetterPlaced)) {
            return (lastLetterPlaced == 'x') ? "X wins!" : "O wins!"; // Returns one these outcomes depending on the last letter placed
        }

        // This validates a possible draw during the game

        if (winChecker.checkForDraw(board)) {
            return "tie!"; // If true, returns a tie message
        }

        return "ongoing"; // Keeps the game running
    }

    // This method gets a letter or space of a specific board position

    public char getLetter(int row, int col) { return board.getLetter(row, col); }

    // This method gets a letter for the next player

    public char getNextLetter() {

        return xTurn ? 'x' : 'o'; // Returns "X" or "O"
    }

    // This method is used to reset the game board

    public void reset() {
        board.reset();

        // For XTurn and isGameRunning we equal to true, this resets these boolean variables

        xTurn = true;

        isGameRunning = true;
    }

    // This verifies if the game is still ongoing

    public boolean isGameStillRunning() {
        return isGameRunning;
    }
}
