package com.example.app1_supmti_2026;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class result_activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);


        TextView nb_caractere =findViewById(R.id.nb_caractere);
        TextView nb_mot = findViewById(R.id.nb_mot);
        TextView nb_voyelle = findViewById(R.id.nb_voyelle);
        Button btnBack=findViewById(R.id.btnBack);

        int nbCaracaters = getIntent().getIntExtra("nbCaracteres",0);
        int nbMots= getIntent().getIntExtra("nbMots", 0 );
        int nbVoyelles = getIntent().getIntExtra("nbVoyelles",0);

        nb_caractere.setText(String.valueOf(nbCaracaters));
        nb_mot.setText(String.valueOf(nbMots));
        nb_voyelle.setText(String.valueOf(nbVoyelles));

        btnBack.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                finish();
            }

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}