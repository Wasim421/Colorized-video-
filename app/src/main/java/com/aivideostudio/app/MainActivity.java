package com.aivideostudio.app;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout upscaleCard = findViewById(R.id.upscaleCard);
        LinearLayout colorizeCard = findViewById(R.id.colorizeCard);

        upscaleCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: pick a video file, then call your AI upscale API here.
                // See README.md for backend/API setup (e.g. Replicate Real-ESRGAN).
                Toast.makeText(MainActivity.this, "Upscale - coming soon", Toast.LENGTH_SHORT).show();
            }
        });

        colorizeCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: pick a video file, then call your AI colorize API here.
                // See README.md for backend/API setup (e.g. DeOldify).
                Toast.makeText(MainActivity.this, "Colorize - coming soon", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
