package com.example.lab01;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText txtX, txtY;
    TextView txtResult;
    Button btnPlus;
    Button btnMultiply;
    Button btnMinus;
    Button btnDivide;
    Button btnDivisionWithRemainders;


    private void initControl(){
        txtX = findViewById(R.id.txtX);
        txtY = findViewById(R.id.txtY);
        txtResult = findViewById(R.id.txtResult);
        btnPlus = findViewById(R.id.btnPlus);
        btnPlus.setOnClickListener(view -> {
            int x = Integer.parseInt(txtX.getText().toString());
            int y = Integer.parseInt(txtY.getText().toString());
            int result = x + y;
            txtResult.setText(String.valueOf(result));
        });

        btnMinus = findViewById(R.id.btnMinus);
        btnMinus.setOnClickListener(view -> {
            int x = Integer.parseInt(txtX.getText().toString());
            int y = Integer.parseInt(txtY.getText().toString());
            int result = x - y;
            txtResult.setText(String.valueOf(result));
        });

        btnMultiply = findViewById(R.id.btnMultiply);
        btnMultiply.setOnClickListener(view -> {
            int x = Integer.parseInt(txtX.getText().toString());
            int y = Integer.parseInt(txtY.getText().toString());
            int result = x * y;
            txtResult.setText(String.valueOf(result));
        });

        btnDivide = findViewById(R.id.btnDivide);
        btnDivide.setOnClickListener(view -> {
            int x = Integer.parseInt(txtX.getText().toString());
            int y = Integer.parseInt(txtY.getText().toString());
            int result = x / y;
            txtResult.setText(String.valueOf(result));
        });

        btnDivisionWithRemainders = findViewById(R.id.btnDivisionWithRemainders);
        btnDivisionWithRemainders.setOnClickListener(view -> {
            int x = Integer.parseInt(txtX.getText().toString());
            int y = Integer.parseInt(txtY.getText().toString());
            int result = x % y;
            txtResult.setText(String.valueOf(result));
        });

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initControl();
    }
}
