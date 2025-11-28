package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText ET_Result;
    float v1, v2;
    boolean add, sub, mul, div;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ET_Result = findViewById(R.id.ET_Result);

        // Number buttons (0–9)
        int[] numberIds = {
                R.id.btn_zero, R.id.btn_one, R.id.btn_two, R.id.btn_three,
                R.id.btn_four, R.id.btn_five, R.id.btn_six,
                R.id.btn_seven, R.id.btn_eight, R.id.btn_nine
        };

        View.OnClickListener numberClick = v -> {
            Button b = (Button) v;
            ET_Result.setText(ET_Result.getText().toString() + b.getText().toString());
        };

        for (int id : numberIds) {
            findViewById(id).setOnClickListener(numberClick);
        }



        findViewById(R.id.btn_plus).setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            add = true;
            ET_Result.setText("");
        });


        findViewById(R.id.btn_sub).setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            sub = true;
            ET_Result.setText("");
        });


        findViewById(R.id.btn_mul).setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            mul = true;
            ET_Result.setText("");
        });


        findViewById(R.id.btn_div).setOnClickListener(v -> {
            v1 = Float.parseFloat(ET_Result.getText().toString());
            div = true;
            ET_Result.setText("");
        });

        findViewById(R.id.btn_eql).setOnClickListener(v -> {
            v2 = Float.parseFloat(ET_Result.getText().toString());

            if (add) {
                ET_Result.setText(String.valueOf(v1 + v2));
                add = false;
            } else if (sub) {
                ET_Result.setText(String.valueOf(v1 - v2));
                sub = false;
            } else if (mul) {
                ET_Result.setText(String.valueOf(v1 * v2));
                mul = false;
            } else if (div) {
                if (v2 != 0)
                    ET_Result.setText(String.valueOf(v1 / v2));
                else
                    ET_Result.setText("Error");
                div = false;
            }
        });


        findViewById(R.id.btn_clear).setOnClickListener(v -> ET_Result.setText(""));
    }
}
