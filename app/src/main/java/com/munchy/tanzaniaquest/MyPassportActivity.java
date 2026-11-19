package com.munchy.tanzaniaquest;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MyPassportActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_my_passport);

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

        // Access saved passport stamps
        SharedPreferences preferences = getSharedPreferences(
                "TanzaniaQuestStamps",
                MODE_PRIVATE
        );

        // Connect Java with XML views
        TextView passportCount = findViewById(R.id.passportCount);
        ProgressBar passportProgress = findViewById(R.id.passportProgress);

        TextView kilimanjaroStamp = findViewById(R.id.kilimanjaroStamp);
        TextView zanzibarStamp = findViewById(R.id.zanzibarStamp);
        TextView serengetiStamp = findViewById(R.id.serengetiStamp);
        TextView ngorongoroStamp = findViewById(R.id.ngorongoroStamp);
        TextView lakeManyaraStamp = findViewById(R.id.lakeManyaraStamp);

        // Check collected stamps
        boolean kilimanjaro = preferences.getBoolean(
                "Mount Kilimanjaro", false);

        boolean zanzibar = preferences.getBoolean(
                "Zanzibar", false);

        boolean serengeti = preferences.getBoolean(
                "Serengeti National Park", false);

        boolean ngorongoro = preferences.getBoolean(
                "Ngorongoro Crater", false);

        boolean lakeManyara = preferences.getBoolean(
                "Lake Manyara National Park", false);

        // Read collection dates
        String kilimanjaroDate = preferences.getString(
                "Mount Kilimanjaro_date", null);

        String zanzibarDate = preferences.getString(
                "Zanzibar_date", null);

        String serengetiDate = preferences.getString(
                "Serengeti National Park_date", null);

        String ngorongoroDate = preferences.getString(
                "Ngorongoro Crater_date", null);

        String lakeManyaraDate = preferences.getString(
                "Lake Manyara National Park_date", null);

        // Update individual stamps
        updateStamp(
                kilimanjaroStamp, "MOUNT KILIMANJARO",
                kilimanjaro, kilimanjaroDate,
                preferences, "Mount Kilimanjaro");

        updateStamp(
                zanzibarStamp, "ZANZIBAR",
                zanzibar, zanzibarDate,
                preferences, "Zanzibar");

        updateStamp(
                serengetiStamp, "SERENGETI",
                serengeti, serengetiDate,
                preferences, "Serengeti National Park");

        updateStamp(
                ngorongoroStamp, "NGORONGORO CRATER",
                ngorongoro, ngorongoroDate,
                preferences, "Ngorongoro Crater");

        updateStamp(
                lakeManyaraStamp, "LAKE MANYARA",
                lakeManyara, lakeManyaraDate,
                preferences, "Lake Manyara National Park");

        // Calculate total collected stamps
        int collectedCount = 0;

        if (kilimanjaro) collectedCount++;
        if (zanzibar) collectedCount++;
        if (serengeti) collectedCount++;
        if (ngorongoro) collectedCount++;
        if (lakeManyara) collectedCount++;

        // Update passport progress
        passportCount.setText(
                collectedCount + " / 5 DESTINATIONS EXPLORED");

        passportProgress.setMax(5);
        passportProgress.setProgress(collectedCount);

        // Update achievements
        TextView firstExplorer = findViewById(R.id.firstExplorer);
        TextView adventureSeeker = findViewById(R.id.adventureSeeker);
        TextView tanzaniaExplorer = findViewById(R.id.tanzaniaExplorer);

        if (collectedCount >= 1) {
            firstExplorer.setText("🌱 FIRST EXPLORER\nUNLOCKED!");
            firstExplorer.setTextColor(0xFF1B4332);
        }

        if (collectedCount >= 3) {
            adventureSeeker.setText("🧭 ADVENTURE SEEKER\nUNLOCKED!");
            adventureSeeker.setTextColor(0xFF1B4332);
        }

        if (collectedCount >= 5) {
            tanzaniaExplorer.setText("🏆 TANZANIA EXPLORER\nUNLOCKED!");
            tanzaniaExplorer.setTextColor(0xFF1B4332);
        }
    }

    // Update stamp appearance and manage stamp removal
    @SuppressLint("SetTextI18n")
    private void updateStamp(
            TextView stamp,
            String destination,
            boolean collected,
            String date,
            SharedPreferences preferences,
            String destinationKey) {

        stamp.setBackgroundResource(R.drawable.circular_stamp);

        if (collected) {

            String displayedDate = date != null
                    ? date
                    : "Date not recorded";

            stamp.setText(
                    "✓\n" + destination
                            + "\nCOLLECTED"
                            + "\n" + displayedDate
                            + "\n\nTap to remove"
            );

            stamp.setTextColor(0xFF1B4332);

            // Allow user to remove collected stamp
            stamp.setOnClickListener(v -> {

                new AlertDialog.Builder(this)
                        .setTitle("Remove Stamp")
                        .setMessage(
                                "Are you sure you want to remove your "
                                        + destination + " stamp?"
                        )
                        .setPositiveButton("Remove", (dialog, which) -> {

                            // Remove stamp and its collection date
                            preferences.edit()
                                    .remove(destinationKey)
                                    .remove(destinationKey + "_date")
                                    .apply();

                            Toast.makeText(
                                    this,
                                    "Stamp removed successfully!",
                                    Toast.LENGTH_SHORT
                            ).show();

                            // Refresh passport information
                            recreate();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            });

        } else {

            stamp.setText(
                    destination + "\nNOT COLLECTED"
            );

            stamp.setTextColor(0xFF777777);

            stamp.setOnClickListener(null);
        }
    }
}