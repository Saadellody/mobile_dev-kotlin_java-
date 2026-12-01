package com.example.app1_supmti_2026;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class activity_result extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView t2 = findViewById(R.id.t2);

        String nom = getIntent().getStringExtra("nom"); //for put the varibal ein the edit text.
        t2.setText(nom);
    }
}
