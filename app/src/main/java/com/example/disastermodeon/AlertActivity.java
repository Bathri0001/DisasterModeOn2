package com.example.disastermodeon;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AlertActivity extends AppCompatActivity {

    TextView disasterTitle, disasterInstructions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alert);

        disasterTitle = findViewById(R.id.disasterTitle);
        disasterInstructions = findViewById(R.id.disasterInstructions);

        // Get selected disaster type from Intent
        String disasterType = getIntent().getStringExtra("disasterType");

        if (disasterType == null) disasterType = "⚠️ Other Disaster";

        disasterTitle.setText(disasterType);
        disasterInstructions.setText(getInstructions(disasterType));
    }

    private String getInstructions(String type) {
        switch (type) {
            case "🌍 Earthquake":
                return "👉 Drop, Cover, and Hold On.\n👉 Stay away from windows.\n👉 If outdoors, move to an open area.";

            case "🌊 Flood":
                return "👉 Move to higher ground.\n👉 Avoid walking or driving through flood waters.\n👉 Stay informed via news and alerts.";

            case "🌪️ Cyclone":
                return "👉 Stay indoors, away from windows.\n👉 Keep emergency supplies ready.\n👉 Evacuate if advised by authorities.";

            case "🌊 Tsunami":
                return "👉 Move to higher ground immediately.\n👉 Stay away from the coast.\n👉 Follow evacuation orders.";

            case "🔥 Fire":
                return "👉 Evacuate immediately.\n👉 Stay low to avoid smoke.\n👉 Call emergency services.";

            case "🌋 Volcanic Eruption":
                return "👉 Stay indoors with windows closed.\n👉 Wear masks to avoid ash inhalation.\n👉 Evacuate if instructed.";

            case "❄️ Snowstorm":
                return "👉 Stay indoors and keep warm.\n👉 Avoid unnecessary travel.\n👉 Keep emergency supplies handy.";

            case "🌡️ Heatwave":
                return "👉 Stay hydrated.\n👉 Avoid going out during peak sun hours.\n👉 Stay in cool/shaded areas.";

            case "⚠️ Other Disaster":
            default:
                return "👉 Stay calm.\n👉 Follow local authority instructions.\n👉 Keep emergency contacts informed.";
        }
    }
}
