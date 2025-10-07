// This class verifies the winner by checking the placement of the letter
// In the tictactoe game board

package com.example.tictactoeofficial;

public class WinChecker {

    // This boolean class verifies the game logic to determine the win by calling board and letter method

    public static boolean checkForWin(TicTacToe3x3Board board, char letter) {

        if (letter == ' ') return false; // This verifies that there is no victory count with empty spaces

        // Verifies that the letter placed correspond to that specific column
        // There is a total of 3 column so we start from 0 to 2

        for (int a = 0; a < 3; a++) {
            if (board.getLetter(a, 0) == letter && board.getLetter(a, 1) == letter && board.getLetter(a, 2) == letter) {

                return true;
            }
        }

        // Here we do the same process as we did with the columns but for the rows of the board
        // We have 3 row so we start from 0 to 2

        for (int b = 0; b < 3; b++) {
            if (board.getLetter(0, b) == letter && board.getLetter(1, b) == letter && board.getLetter(2, b) == letter) {

                return true;
            }
        }

        // Here we verify that each letter placed correspond to a diagonal combination
        // The numbers corresponds to the gridpane in Scenebuilder

        if (board.getLetter(0, 0) == letter && board.getLetter(1, 1) == letter && board.getLetter(2, 2) == letter) {

            return true;
        }

        if (board.getLetter(0, 2) == letter && board.getLetter(1, 1) == letter && board.getLetter(2, 0) == letter) {
            return true;
        }
        return false; // Returns false if there is no matching combination
    }

    // This boolean verifies if there is a draw with the board is full, but there is no matching combination

    public boolean checkForDraw(TicTacToe3x3Board board) {
        for (int a = 0; a < 3; a++) { // For columns
            for (int b = 0; b < 3; b++) { // For rows
                if (board.isItEmpty(a, b)) { // Verifies if the board is still left with empty spaces and not full
                    return false; // Board is still not full, returns false
                }
            }
        }

        return true; // Board is full, returns true
    }
}
