// This is the controller class
// We call the method of the button
// And we print the winning and tie messages once the game is done

package com.example.tictactoeofficial;

import javafx.fxml.FXML; // To access the ids from the TicTacToeGame.fxml file
import javafx.scene.control.Button; // Needed for the button actions
import javafx.scene.text.Text; // Needed for text button that showcases the game's outcomes

// Declare public class

public class TicTacToeController {

    // We create a method for the TicTacToeLogic class

    private final TicTacToeLogic game = new TicTacToeLogic();

    // These are the methods to call from the fxml file to access the buttons functions

    @FXML
    private Button notekey1; // For button 1

    @FXML
    private Button notekey2; // For button 2

    @FXML
    private Button notekey3; // For button 3

    @FXML
    private Button notekey4; // For button 4

    @FXML
    private Button notekey5; // For button 5

    @FXML
    private Button notekey6; // For button 6

    @FXML
    private Button notekey7; // For button 7

    @FXML
    private Button notekey8; // For button 8

    @FXML
    private Button notekey9; // For button 9

    @FXML
    private Text checkWinner; // This method calls from the fxml fx:id from SceneBuilder to display the winner or tie

    @FXML
    private void initialize() {

        checkWinner.setText("TIC-TAC-TOE"); // Sets Initial Title

        // Here we define the board structure and the number corresponding to the rows and the columns
        // Set with the corresponding button key

        setupButton(notekey1, 0,0);
        setupButton(notekey2, 0,1);
        setupButton(notekey3, 0,2);
        setupButton(notekey4, 1,0);
        setupButton(notekey5, 1,1);
        setupButton(notekey6, 1,2);
        setupButton(notekey7, 2,0);
        setupButton(notekey8, 2,1);
        setupButton(notekey9, 2,2);
    }

    // This method sets the buttons for both the rows and columms of the gridpane
    // It sets the the text, then it enables the buttons then we assign an action
    // To the button with the handleMove method for button, row and column to ensure
    // its functioning

    private void setupButton(Button button, int row, int column) {
        button.setText("");
        button.setDisable(false);
        button.setOnAction(event -> handleMove(button, row, column));

    }

    // This is the handleMove method
    // It allows the user to manage the button keys
    // Wether it is located in a row or column

    private void handleMove(Button button, int row, int column) {
        if (!game.isGameStillRunning() || !button.getText().isEmpty()) {
            return;
        }

        // Char variable that allows letter placement in the button keys

        char placedLetter = game.move(row, column);

        // Validation of input, it disables the button if true

        if (placedLetter != ' ') {
            button.setText(String.valueOf(Character.toUpperCase(placedLetter)));
            button.setDisable(true);
        }

        // String variable to determine the state of the game

        String state = game.getGameState(placedLetter);
        switch (state) {

            // X or O outcomes, either of the players wins!

            case "X wins!":
            case "O wins!":

                // This prints the winning message for X or O

                checkWinner.setText(state);

                // This disables all the buttons after a match is finished
                // To prevent the user from altering the grid inputs

                disableAllTheButtons();
                break;

                // For a tie outcome

            case "tie!":

                checkWinner.setText("Tie!"); // Prints tie message
                disableAllTheButtons(); // Same as with the winning outcome
                break;

            default:

                // This determines the player turn
                // For X and O

                char next = game.getNextLetter();
                checkWinner.setText("Next: " + Character.toUpperCase(next)); // This prints the message and gets the letter X or O
                break;

        }
    }

    // This method disables the buttons from the grid

    private void disableAllTheButtons() {

        notekey1.setDisable(true);
        notekey2.setDisable(true);
        notekey3.setDisable(true);
        notekey4.setDisable(true);
        notekey5.setDisable(true);
        notekey6.setDisable(true);
        notekey7.setDisable(true);
        notekey8.setDisable(true);
        notekey9.setDisable(true);
    }

    // This method allows the user to edit the grid or board after the game is reset

    private void enableAllTheButtons() {
        notekey1.setDisable(false);
        notekey2.setDisable(false);
        notekey3.setDisable(false);
        notekey4.setDisable(false);
        notekey5.setDisable(false);
        notekey6.setDisable(false);
        notekey7.setDisable(false);
        notekey8.setDisable(false);
        notekey9.setDisable(false);
    }

    // This method allows the user to reset the board

    @FXML
    private void gameRestart() {
         game.reset();

         notekey1.setText("");
         notekey2.setText("");
         notekey3.setText("");
         notekey4.setText("");
         notekey5.setText("");
         notekey6.setText("");
         notekey7.setText("");
         notekey8.setText("");
         notekey9.setText("");

         enableAllTheButtons(); // We use this to allow editing after reset

         checkWinner.setText("TIC-TAC-TOE"); // Sets the game title after reset
    }
}


