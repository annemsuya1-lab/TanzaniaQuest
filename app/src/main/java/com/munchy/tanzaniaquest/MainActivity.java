package com.munchy.tanzaniaquest;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_main);

        // Explore Destinations button
        Button exploreButton = findViewById(R.id.exploreButton);

        exploreButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    DestinationsActivity.class
            );

            startActivity(intent);
        });

        // My Passport button
        Button passportButton = findViewById(R.id.passportButton);

        passportButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    MyPassportActivity.class
            );

            startActivity(intent);
        });

        // Handle screen insets
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });
    }
}