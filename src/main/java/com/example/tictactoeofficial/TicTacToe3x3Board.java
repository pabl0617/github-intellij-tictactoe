// In this class we build the board for the tictactoe game
// We set the rows and columns

package com.example.tictactoeofficial;

// The public class for the game board

public class TicTacToe3x3Board {

    // We start by defining a char method for the letters "X" and "O"
    // [3][3] because we have 3 rows and 3 columns in total (3x3 grid)

    private char[][] boardCells = new char[3][3];

    // We initialize the class with a constructor

    public TicTacToe3x3Board() {

        reset(); // This method resets the game board by eliminating the previous placed letters
    }

    // This method sets the letters placed on the board

    public void setLetter(int row, int col, char letter) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
            boardCells[row][col] = letter; // Places the letter in the position set by the user
        }
    }

    // This method uses getters to stored the letter placed on the grid

    public char getLetter(int row, int col) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
            return boardCells[row][col]; // Returns the placed letter
        }

        return ' '; // If the position is already full, it returns an empty space
    }

    // This boolean verifies if there are empty spaces

    public boolean isItEmpty(int row, int col) {return getLetter(row, col) == ' ';}

    // Declare reset method that clears all spaces in the board

        public void reset () {
            for (int a = 0; a < 3; a++) {
                for (int b = 0; b < 3; b++) {
                    boardCells[a][b] = ' ';
                }
            }
        }
    }
