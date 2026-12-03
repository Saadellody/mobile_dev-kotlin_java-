package com.example.app1_supmti_2026;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class activity_result extends AppCompatActivity {

    String[] villes = {"Casablanca", "Rabat", "Marrakech", "Fès", "Tanger"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // ----- Name received from MainActivity -----
        TextView t2 = findViewById(R.id.t2);
        String nom = getIntent().getStringExtra("nom");
        t2.setText(nom);

        // ----- ListView -----
        ListView liste = findViewById(R.id.liste);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                villes);
        liste.setAdapter(adapter);

        liste.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, "Vous avez choisi : " + villes[position], Toast.LENGTH_SHORT).show());

        // ----- Video -----
        VideoView videoView = findViewById(R.id.videoView);
        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.video_test);
        videoView.setVideoURI(uri);

        MediaController controller = new MediaController(this);
        controller.setAnchorView(videoView);
        videoView.setMediaController(controller);
        videoView.start();
    }

}