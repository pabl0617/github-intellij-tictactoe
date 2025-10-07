package com.example.tictactoeofficial;

import javafx.application.Application; // Needed for the application or main program
import javafx.fxml.FXMLLoader; // To load the fxml file
import javafx.scene.Scene; // For the scene
import javafx.stage.Stage; // To display the stage
import javafx.scene.Parent; // For the parent root
import javafx.scene.image.Image; // Allows us to import images into the GUI

public class HelloApplication extends Application {

    @Override

    public void start(Stage stage) throws Exception {

        // Access the fxml information to display the GUI

        Parent root = FXMLLoader.load(getClass().getResource("TicTacToeGame.fxml"));

        Scene scene = new Scene(root);
        stage.setTitle("TIC-TAC-TOE"); // Prints title

        stage.getIcons().add(new Image(getClass().getResourceAsStream("tictactoe.png"))); // Prints image
        stage.setScene(scene); // Sets the scene
        stage.show(); // Display the graph of GUI
    }

    public static void main(String[] args) {
        launch(args);
    }
}

