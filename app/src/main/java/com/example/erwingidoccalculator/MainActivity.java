package com.example.erwingidoccalculator;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button add,sub,mul,div,clear;
    EditText num1,num2;
    TextView result;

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

        add = findViewById(R.id.btnadd);
        sub = findViewById(R.id.btnsub);
        mul = findViewById(R.id.btnmul);
        div = findViewById(R.id.btndiv);
        clear = findViewById(R.id.btnclear);

        num1 = findViewById(R.id.edtnum1);
        num2 = findViewById(R.id.edtnum2);
        result = findViewById(R.id.lvlresult);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double total;
                if (num1.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter number on Input 1 ...", Toast.LENGTH_SHORT).show();
                } else if (num2.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter number on Input 2 ...", Toast.LENGTH_SHORT).show();
                } else {
                    total = Double.parseDouble(num1.getText().toString()) + Double.parseDouble(num2.getText().toString());
                    if (total == (long) total) {
                        result.setText("Result : " + (long) total);
                    } else {
                        result.setText("Result : " + total);
                    }

                }
            }
        });

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double total;
                if (num1.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter number on Input 1 ...", Toast.LENGTH_SHORT).show();
                } else if (num2.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter number on Input 2 ...", Toast.LENGTH_SHORT).show();
                } else {
                    total = Double.parseDouble(num1.getText().toString()) - Double.parseDouble(num2.getText().toString());
                    if (total == (long) total) {
                        result.setText("Result : " + (long) total);
                    } else {
                        result.setText("Result : " + total);
                    }

                }
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double total;
                if (num1.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter number on Input 1 ...", Toast.LENGTH_SHORT).show();
                } else if (num2.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter number on Input 2 ...", Toast.LENGTH_SHORT).show();
                } else {
                    total = Double.parseDouble(num1.getText().toString()) * Double.parseDouble(num2.getText().toString());
                    if (total == (long) total) {
                        result.setText("Result : " + (long) total);
                    } else {
                        result.setText("Result : " + total);
                    }

                }
            }
        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double total;
                if (num1.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter number on Input 1 ...", Toast.LENGTH_SHORT).show();
                } else if (num2.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enter number on Input 2 ...", Toast.LENGTH_SHORT).show();
                }else {
                    total = Double.parseDouble(num1.getText().toString()) / Double.parseDouble(num2.getText().toString());
                    if (total == (long) total) {
                        result.setText("Result : " + (long) total);
                    } else {
                        result.setText("Result : " + total);
                    }

                }
            }
        });

        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1.setText("");
                num2.setText("");
                result.setText("Result :");
                num1.requestFocus();
            }
        });
    }


    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("num1", num1.getText().toString());
        outState.putString("num2", num2.getText().toString());

    }
}
