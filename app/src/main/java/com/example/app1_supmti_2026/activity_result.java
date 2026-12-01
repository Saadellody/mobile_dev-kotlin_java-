package com.example.app1_supmti_2026;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class activity_result extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView t2 = findViewById(R.id.t2);
        Button b2 = findViewById(R.id.b2);

        String nom = getIntent().getStringExtra("nom"); //for put the varibal ein the edit text.
        t2.setText(nom);

        b2.setOnClickListener(v -> {
            new AlertDialog.Builder(activity_result.this)
                    .setTitle("retour")
                    .setMessage("Vouler vous retourner ?")
                    .setPositiveButton("oui",(dialog,which)->finish())
                    .setNegativeButton("non",(dialog,which)->
                            Toast.makeText(activity_result.this,"Vous rester sur cette page ",Toast.LENGTH_LONG).show())
                    .setNeutralButton("Quitter", (dialog, which) -> finishAffinity())

                    .setCancelable(false)
                    .show();
        });

    }
}
