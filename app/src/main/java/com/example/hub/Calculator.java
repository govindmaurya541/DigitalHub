package com.example.hub;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class Calculator extends AppCompatActivity {

    TextView t1, t2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        t1 = findViewById(R.id.textView4);
        t2 = findViewById(R.id.textView5);

        int[] numberIds = {
                R.id.button17, R.id.button15, R.id.button14, R.id.button13, R.id.button11,
                R.id.button10, R.id.button9, R.id.button7, R.id.button6, R.id.button5
        };

        for (int id : numberIds) {
            Button b = findViewById(id);
            b.setOnClickListener(v -> appendInput(b.getText().toString()));
        }

        findViewById(R.id.button18).setOnClickListener(v -> appendDot());


        findViewById(R.id.button16).setOnClickListener(v -> appendOperator("+"));
        findViewById(R.id.button12).setOnClickListener(v -> appendOperator("-"));
        findViewById(R.id.button8).setOnClickListener(v -> appendOperator("×"));
        findViewById(R.id.button4).setOnClickListener(v -> appendOperator("÷"));


        findViewById(R.id.button3).setOnClickListener(v -> percentage());
        findViewById(R.id.button2).setOnClickListener(v -> bracket());
        findViewById(R.id.button1).setOnClickListener(v -> clearAll());
        findViewById(R.id.button20).setOnClickListener(v -> calculate());


        findViewById(R.id.button19).setOnClickListener(v -> deleteLast());
    }


    private void appendInput(String val) {
        String currentText = t1.getText().toString();
        currentText += val;
        t1.setText(currentText);

        updateLivePreview(currentText);
    }


    private void appendOperator(String op) {
        String currentText = t1.getText().toString();
        if (currentText.isEmpty()) return;


        char lastChar = currentText.charAt(currentText.length() - 1);
        if (lastChar == '+' || lastChar == '-' || lastChar == '×' || lastChar == '÷') {
            currentText = currentText.substring(0, currentText.length() - 1) + op;
        } else {
            currentText += op;
        }

        t1.setText(currentText);
        updateLivePreview(currentText);
    }

    private void appendDot() {
        String currentText = t1.getText().toString();


        if (currentText.isEmpty() || currentText.endsWith("+") || currentText.endsWith("-")
                || currentText.endsWith("×") || currentText.endsWith("÷") || currentText.endsWith("(")) {
            currentText += "0.";
            t1.setText(currentText);
            updateLivePreview(currentText);
            return;
        }

        String[] parts = currentText.split("[+\\-×÷()]");
        String lastNumber = parts[parts.length - 1];

        if (!lastNumber.contains(".")) {
            currentText += ".";
            t1.setText(currentText);
            updateLivePreview(currentText);
        }
    }

    private void deleteLast() {
        String currentText = t1.getText().toString();
        if (!currentText.isEmpty()) {
            currentText = currentText.substring(0, currentText.length() - 1);
            t1.setText(currentText);
            updateLivePreview(currentText);
        }
    }


    private void bracket() {
        String currentText = t1.getText().toString();

        int openBrackets = 0;
        int closeBrackets = 0;
        for (char c : currentText.toCharArray()) {
            if (c == '(') openBrackets++;
            if (c == ')') closeBrackets++;
        }

        if (currentText.isEmpty() || currentText.endsWith("+") || currentText.endsWith("-")
                || currentText.endsWith("×") || currentText.endsWith("÷") || currentText.endsWith("(")) {
            currentText += "(";
        } else if (openBrackets > closeBrackets) {
            currentText += ")";
        } else {
            currentText += "×(";
        }

        t1.setText(currentText);
        updateLivePreview(currentText);
    }

    private void updateLivePreview(String expression) {
        if (expression.isEmpty()) {
            t2.setText("");
            return;
        }

        try {
            String cleanExpr = expression.replace("×", "*").replace("÷", "/");

            Expression expr = new ExpressionBuilder(cleanExpr).build();
            double result = expr.evaluate();

            String resultStr;
            if (result == (long) result) {
                resultStr = String.valueOf((long) result);
            } else {
                resultStr = String.valueOf(result);
            }

            t2.setText(resultStr);
        } catch (Exception e) {

            t2.setText("");
        }
    }


    private void calculate() {
        String finalResult = t2.getText().toString();

        if (!finalResult.isEmpty()) {
            t1.setText(finalResult);
            t2.setText("");
        }
    }


    private void percentage() {
        String currentText = t1.getText().toString();
        if (!currentText.isEmpty()) {
            currentText += "/100";
            updateLivePreview(currentText);
        }
    }


    private void clearAll() {
        t1.setText("");
        t2.setText("");
    }
}