package com.nibm.assessment1;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Lesson1Activity extends AppCompatActivity {

    Button btnToast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson1);

        btnToast = findViewById(R.id.btnToast);

        btnToast.setOnClickListener(v ->
                Toast.makeText(this,
                        "Welcome to Lesson 1",
                        Toast.LENGTH_SHORT).show());
    }
}