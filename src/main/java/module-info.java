module com.example.tictactoeofficial {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens com.example.tictactoeofficial to javafx.fxml;
    exports com.example.tictactoeofficial;
}