package com.example.claculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private TextField txtOperator;
    @FXML
    private Button btnClear;
    @FXML
    private Button btnPlusMinus;
    @FXML
    private Button btnProcent;
    @FXML
    private Button btnDivide;
    @FXML
    private Button btnSeven;
    @FXML
    private Button btnEight;
    @FXML
    private Button btnNine;
    @FXML
    private Button btnMultiply;
    @FXML
    private Button btnFour;
    @FXML
    private Button btnFive;
    @FXML
    private Button btnSix;
    @FXML
    private Button btnMinus;
    @FXML
    private Button btnOne;
    @FXML
    private Button btnTwo;
    @FXML
    private Button btnThree;
    @FXML
    private Button btnPlus;
    @FXML
    private Button btnZero;
    @FXML
    private Button btnComma;
    @FXML
    private Button btnEquals;

    // State variables
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public void onClickClear(ActionEvent actionEvent) {
        txtOperator.setText("0");
        firstNumber = 0;
        operator = "";
        startNewNumber = true;
    }

    public void onClickPlusMinus(ActionEvent actionEvent) {
        double current = Double.parseDouble(txtOperator.getText());
        txtOperator.setText(String.valueOf(current * -1));
    }

    public void onClickProcent(ActionEvent actionEvent) {
        double current = Double.parseDouble(txtOperator.getText());
        txtOperator.setText(String.valueOf(current / 100));
    }

    public void onClickDivide(ActionEvent actionEvent) {
        setOperator("/");
    }

    public void onClickSeven(ActionEvent actionEvent) {
        appendNumber("7");
    }

    public void onClickEight(ActionEvent actionEvent) {
        appendNumber("8");
    }

    public void onClickNine(ActionEvent actionEvent) {
        appendNumber("9");
    }

    public void onClickMultiply(ActionEvent actionEvent) {
        setOperator("*");
    }

    public void onClickFour(ActionEvent actionEvent) {
        appendNumber("4");
    }

    public void onClickFive(ActionEvent actionEvent) {
        appendNumber("5");
    }

    public void onClickSix(ActionEvent actionEvent) {
        appendNumber("6");
    }

    public void onClickMinus(ActionEvent actionEvent) {
        setOperator("-");
    }

    public void onClickOne(ActionEvent actionEvent) {
        appendNumber("1");
    }

    public void onClickTwo(ActionEvent actionEvent) {
        appendNumber("2");
    }

    public void onClickThree(ActionEvent actionEvent) {
        appendNumber("3");
    }

    public void onClickPlus(ActionEvent actionEvent) {
        setOperator("+");
    }

    public void onClickZero(ActionEvent actionEvent) {
        appendNumber("0");
    }

    public void onClickComma(ActionEvent actionEvent) {
        String currentText = txtOperator.getText();
        if (!currentText.contains(".")) {
            txtOperator.setText(currentText + ".");
        }
    }

    public void onClickEquals(ActionEvent actionEvent) {
        if (!operator.isEmpty()) {
            double secondNumber = Double.parseDouble(txtOperator.getText());
            double result = calculateResult(firstNumber, secondNumber, operator);
            txtOperator.setText(String.valueOf(result));
            operator = "";
            startNewNumber = true;
        }
    }

    // Helper method to append numbers
    private void appendNumber(String number) {
        if (startNewNumber || txtOperator.getText().equals("0")) {
            txtOperator.setText(number);
            startNewNumber = false;
        } else {
            txtOperator.setText(txtOperator.getText() + number);
        }
    }

    // Helper method to set operator
    private void setOperator(String op) {
        firstNumber = Double.parseDouble(txtOperator.getText());
        operator = op;
        startNewNumber = true;
    }

    // Helper method to perform calculation
    private double calculateResult(double num1, double num2, String op) {
        return switch (op) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            case "/" -> num2 != 0 ? num1 / num2 : 0;
            default -> num2;
        };
    }
}
