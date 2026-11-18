package com.example.app1_supmti_2026;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText input_text;
    Button analysebutton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

//        input_text = findViewById(R.id.input_text);
//        analysebutton = findViewById(R.id.button_analyser);
//
//        analysebutton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                // 1. Lire le texte UNE fois
//                String texte = input_text.getText().toString();
//
//                // 2. Caractères
//                int nbCaracteres = texte.length();
//
//                // 3. Mots
//                String t = texte.trim();
//                int nbMots = t.isEmpty() ? 0 : t.split("\\s+").length;
//
//                // 4. Voyelles
//                String minuscule = texte.toLowerCase();
//                int nbVoyelles = 0;
//                for (int i = 0; i < minuscule.length(); i++) {
//                    char c = minuscule.charAt(i);
//                    if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') {
//                        nbVoyelles++;
//                    }
//                }
//
//                // 5. Envoyer les résultats au 2e écran
//                Intent intent = new Intent(MainActivity.this, result_activity.class);
//                intent.putExtra("nbCaracteres", nbCaracteres);
//                intent.putExtra("nbMots", nbMots);
//                intent.putExtra("nbVoyelles", nbVoyelles);
//                startActivity(intent);
//            }
//        });

        EditText input_text= findViewById(R.id.input_text);
        Button analyseButton= findViewById(R.id.button_analyser);

        analysebutton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                String texte= input_text.getText().toString();

                int nbCaracteres= texte.length();

                String t = texte.trim();
                int nbMots= t.isEmpty()?0:t.split("\\s ").length;

                String minuscule= texte.toLowerCase();

                int nbVoyelles = 0;
                for(int i = 0 ; i<minuscule.length();i++){
                    if(minuscule.charAt(i)=='a'||minuscule.charAt(i)=='e'||minuscule.charAt(i)=='i'||minuscule.charAt(i)=='o'||minuscule.charAt(i)=='u'){
                        nbVoyelles++;
                    }
                }

                Intent intent= new Intent(MainActivity.this,result_activity.class);
                intent.putExtra("nbCaracteres",nbCaracteres);
                intent.putExtra("nbMots",nbMots);
                intent.putExtra("nbVoyelles",nbVoyelles);
                startActivity(intent);
            }


        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
}