package com.munchy.tanzaniaquest;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DestinationDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_destination_detail);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });

        // Connect Java with XML views
        TextView name = findViewById(R.id.destinationName);
        TextView location = findViewById(R.id.destinationLocation);
        TextView description = findViewById(R.id.destinationDescription);
        TextView facts = findViewById(R.id.destinationFacts);

        ImageView image = findViewById(R.id.destinationImage);

        Button collectStampButton =
                findViewById(R.id.collectStampButton);

        // Receive destination information
        Intent intent = getIntent();

        String destinationName = intent.getStringExtra("name");

        int imageResource = intent.getIntExtra("image", 0);

        name.setText(destinationName);
        location.setText(intent.getStringExtra("location"));
        description.setText(intent.getStringExtra("description"));
        facts.setText(intent.getStringExtra("facts"));

        image.setImageResource(imageResource);

        // Access saved passport stamps
        SharedPreferences preferences = getSharedPreferences(
                "TanzaniaQuestStamps",
                MODE_PRIVATE
        );

        // Collect stamp
        collectStampButton.setOnClickListener(v -> {

            if (preferences.getBoolean(destinationName, false)) {

                Toast.makeText(
                        this,
                        "You have already collected this stamp!",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                // Get current date
                String currentDate = new SimpleDateFormat(
                        "dd MMM yyyy",
                        Locale.getDefault()
                ).format(new Date());

                // Save stamp and collection date
                preferences.edit()
                        .putBoolean(destinationName, true)
                        .putString(destinationName + "_date", currentDate)
                        .apply();

                Toast.makeText(
                        this,
                        "Congratulations! Stamp collected!",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}