module calculadorafx.calculadorafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens calculadorafx.calculadorafx to javafx.fxml;
    exports calculadorafx.calculadorafx;
}