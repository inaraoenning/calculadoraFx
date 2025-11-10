package calculadorafx.calculadorafx;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CalculadoraController {
    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private Label lblResultado;


    @FXML
    private Button btnSomar, btnSubtrair, btnMultiplicar, btnDividir;

    @FXML
    protected void initialize() {
        btnSomar.setOnAction(e -> calcular('+'));
        btnSubtrair.setOnAction(e -> calcular('-'));
        btnMultiplicar.setOnAction(e -> calcular('*'));
        btnDividir.setOnAction(e -> calcular('/'));
    }

    @FXML
    private void calcular(char operacao) {
        //Converte os inputs para Numero
        try {
            double num1 = Double.parseDouble(txtNumero1.getText());
            double num2 = Double.parseDouble(txtNumero2.getText());
            double resultado = 0;

            System.out.println(num1);
            System.out.println(num2);

            switch (operacao) {
                case '+':
                    resultado = num1 + num2;
                    break;
                case '-':
                    resultado = num1 - num2;
                    break;
                case '*':
                    resultado = num1 * num2;
                    break;
                case '/':
                    resultado = num1 / num2;
                    break;
            }
            lblResultado.setText(String.format("Resultado: %.2f", resultado));
            txtNumero1.setText(String.valueOf(' '));
            txtNumero2.setText(String.valueOf(' '));
        } catch (NumberFormatException e) {
            lblResultado.setText("Erro: Insira números válidos");
            throw new RuntimeException(e);
        }
    }
}
