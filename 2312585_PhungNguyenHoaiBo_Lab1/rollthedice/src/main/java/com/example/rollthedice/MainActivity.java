package com.example.rollthedice;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView txtDiceValue;
    private Button btnRoll;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initControl();
    }

    private void initControl() {
        txtDiceValue = findViewById(R.id.txtDiceValue);
        btnRoll = findViewById(R.id.btnRoll);

        btnRoll.setOnClickListener(v -> {
            // Generate a random number between 1 and 6
            int roll = random.nextInt(6) + 1;
            
            // Format to 2 digits as shown in the image (01, 02, etc.)
            String displayValue = String.format("%02d", roll);
            txtDiceValue.setText(displayValue);
        });
    }
}
