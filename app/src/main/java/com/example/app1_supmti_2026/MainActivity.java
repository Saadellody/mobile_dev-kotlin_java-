package com.example.app1_supmti_2026;

import static android.widget.Toast.LENGTH_LONG;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;
    EditText input_nom;
    Button demarer_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        input_nom=findViewById(R.id.i1);
        demarer_btn=findViewById(R.id.b1);

        demarer_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nom = input_nom.getText().toString();
                if(!nom.isEmpty()){
                    Intent intent=new Intent(MainActivity.this,activity_result.class);
                    intent.putExtra("nom",nom);
                    startActivity(intent);
                }else{
                    Toast toast=Toast.makeText(MainActivity.this,"Veuillez entrer votre nom : ", Toast.LENGTH_LONG);
                    toast.show();
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(toolbar, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, 0);
            return insets;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
}



