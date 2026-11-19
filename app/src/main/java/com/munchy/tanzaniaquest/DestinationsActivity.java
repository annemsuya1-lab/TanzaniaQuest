package com.munchy.tanzaniaquest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DestinationsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_destinations);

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

        Button kilimanjaro = findViewById(R.id.kilimanjaroButton);
        Button zanzibar = findViewById(R.id.zanzibarButton);
        Button serengeti = findViewById(R.id.serengetiButton);
        Button ngorongoro = findViewById(R.id.ngorongoroButton);
        Button lakeManyara = findViewById(R.id.lakeManyaraButton);

        // Mount Kilimanjaro
        kilimanjaro.setOnClickListener(v ->
                openDestination(
                        "Mount Kilimanjaro",
                        "Kilimanjaro Region, Tanzania",
                        "Mount Kilimanjaro is the highest mountain in Africa. It is famous for its snow-capped peak and beautiful landscapes.",
                        "• Highest mountain in Africa.\n• Its highest peak is Uhuru Peak.\n• It is a popular mountain climbing destination.",
                        R.drawable.kilimanjaro
                ));

        // Zanzibar
        zanzibar.setOnClickListener(v ->
                openDestination(
                        "Zanzibar",
                        "Zanzibar, Tanzania",
                        "Zanzibar is a beautiful island destination famous for its beaches, history and cultural heritage.",
                        "• Famous for Stone Town.\n• Known for spice production.\n• Surrounded by beautiful beaches.",
                        R.drawable.zanzibar
                ));

        // Serengeti
        serengeti.setOnClickListener(v ->
                openDestination(
                        "Serengeti National Park",
                        "Mara Region, Tanzania",
                        "Serengeti National Park is famous for its wildlife and the Great Migration of wildebeest and other animals.",
                        "• Home to the Big Five.\n• Famous for the Great Migration.\n• One of Africa's most celebrated wildlife destinations.",
                        R.drawable.serengeti
                ));

        // Ngorongoro
        ngorongoro.setOnClickListener(v ->
                openDestination(
                        "Ngorongoro Crater",
                        "Arusha Region, Tanzania",
                        "Ngorongoro Crater is a spectacular volcanic caldera with rich wildlife and beautiful natural scenery.",
                        "• World's largest intact volcanic caldera.\n• Home to many wildlife species.\n• Part of a UNESCO World Heritage Site.",
                        R.drawable.ngorongoro
                ));

        // Lake Manyara
        lakeManyara.setOnClickListener(v ->
                openDestination(
                        "Lake Manyara National Park",
                        "Arusha Region, Tanzania",
                        "Lake Manyara National Park is known for its beautiful lake, diverse wildlife and tree-climbing lions.",
                        "• Famous for tree-climbing lions.\n• Home to large flocks of flamingos.\n• Has diverse ecosystems.",
                        R.drawable.lake_manyara
                ));

    } // End of onCreate()

    // Method for opening destination details
    private void openDestination(
            String name,
            String location,
            String description,
            String facts,
            int imageResource) {

        Intent intent = new Intent(
                DestinationsActivity.this,
                DestinationDetailActivity.class);

        intent.putExtra("name", name);
        intent.putExtra("location", location);
        intent.putExtra("description", description);
        intent.putExtra("facts", facts);
        intent.putExtra("image", imageResource);

        startActivity(intent);
    }
}