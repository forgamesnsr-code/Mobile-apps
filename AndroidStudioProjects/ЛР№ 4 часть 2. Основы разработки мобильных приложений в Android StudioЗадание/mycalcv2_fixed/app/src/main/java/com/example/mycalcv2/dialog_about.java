package com.example.mycalcv2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class dialog_about extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_about);

        findViewById(R.id.btnCloseAbout).setOnClickListener(v -> finish());
    }
}