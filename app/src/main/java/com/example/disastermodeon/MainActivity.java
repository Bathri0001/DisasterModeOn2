package com.example.disastermodeon;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.telephony.SmsManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.card.MaterialCardView;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.google.mlkit.nl.translate.Translation;
import com.google.mlkit.nl.translate.Translator;
import com.google.mlkit.nl.translate.TranslatorOptions;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private static final int PERMISSION_REQUEST_CODE = 100;
    
    private TextView tvCurrentLocation, tvAlertTitle, tvAlertDesc;
    private TextView tvWeatherTemp, tvWeatherStatus, tvWeatherForecast;
    private CardView alertCard, weatherCard;
    private MaterialCardView btnGuidance, btnHelplines, btnSos, btnSafe;
    private Button btnManageLocations, btnSimulateAlert, btnSatellite;

    private String currentArea = "Detecting...";
    private double currentLat = 0, currentLng = 0;
    private TextToSpeech tts;
    private boolean isTtsReady = false;
    private Translator hindiTranslator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tts = new TextToSpeech(this, this);
        setupTranslation();
        setupBackgroundAlerts();

        // Bind Views
        tvCurrentLocation = findViewById(R.id.tvCurrentLocation);
        tvAlertTitle = findViewById(R.id.tvAlertTitle);
        tvAlertDesc = findViewById(R.id.tvAlertDesc);
        tvWeatherTemp = findViewById(R.id.tvWeatherTemp);
        tvWeatherStatus = findViewById(R.id.tvWeatherStatus);
        tvWeatherForecast = findViewById(R.id.tvWeatherForecast);
        alertCard = findViewById(R.id.alertCard);
        weatherCard = findViewById(R.id.weatherCard);
        btnGuidance = findViewById(R.id.btnGuidance);
        btnHelplines = findViewById(R.id.btnHelplines);
        btnSos = findViewById(R.id.btnSos);
        btnSafe = findViewById(R.id.btnSafe);
        btnManageLocations = findViewById(R.id.btnManageLocations);
        btnSimulateAlert = findViewById(R.id.btnSimulateAlert);
        btnSatellite = findViewById(R.id.btnSatellite);

        // Feature Listeners
        btnGuidance.setOnClickListener(v -> startActivity(new Intent(this, GuidanceActivity.class)));
        btnHelplines.setOnClickListener(v -> startActivity(new Intent(this, HelplineActivity.class)));
        weatherCard.setOnClickListener(v -> startActivity(new Intent(this, WeatherActivity.class)));
        
        btnManageLocations.setOnClickListener(v -> showSubscriptionDialog());
        btnSatellite.setOnClickListener(v -> showSatelliteInfo());
        btnSos.setOnClickListener(v -> triggerSOS());
        btnSafe.setOnClickListener(v -> Toast.makeText(this, "Marked as SAFE. Notifying authorities.", Toast.LENGTH_SHORT).show());
        btnSimulateAlert.setOnClickListener(v -> showMockAlert());

        // Click on Alert Card opens Map
        alertCard.setOnClickListener(v -> {
            if (currentLat != 0) {
                Intent intent = new Intent(this, MapActivity.class);
                intent.putExtra("lat", currentLat);
                intent.putExtra("lng", currentLng);
                intent.putExtra("title", tvAlertTitle.getText().toString());
                startActivity(intent);
            }
        });

        checkAndRequestPermissions();
        updateLocation();
    }

    private void setupTranslation() {
        TranslatorOptions options = new TranslatorOptions.Builder()
                .setSourceLanguage(TranslateLanguage.ENGLISH)
                .setTargetLanguage(TranslateLanguage.HINDI)
                .build();
        hindiTranslator = Translation.getClient(options);

        DownloadConditions conditions = new DownloadConditions.Builder()
                .requireWifi()
                .build();
        hindiTranslator.downloadModelIfNeeded(conditions)
                .addOnSuccessListener(unused -> {/* Ready */})
                .addOnFailureListener(e -> {/* Handle error */});
    }

    private void setupBackgroundAlerts() {
        PeriodicWorkRequest alertRequest = new PeriodicWorkRequest.Builder(DisasterWorker.class, 15, TimeUnit.MINUTES)
                .build();
        WorkManager.getInstance(this).enqueue(alertRequest);
    }

    private void translateAndRead(String text) {
        if (hindiTranslator != null) {
            hindiTranslator.translate(text)
                    .addOnSuccessListener(translatedText -> {
                        if (isTtsReady) {
                            tts.speak(translatedText, TextToSpeech.QUEUE_FLUSH, null, "translated_alert");
                            Toast.makeText(this, "Alert (Hindi): " + translatedText, Toast.LENGTH_LONG).show();
                        }
                    });
        }
    }

    private void showMockAlert() {
        String title = "🚨 HIGH SEVERITY ALERT: CYCLONE WARNING";
        String desc = "Heavy rainfall and strong winds expected in " + currentArea + ". Please move to safe shelters.";
        
        alertCard.setCardBackgroundColor(ContextCompat.getColor(this, android.R.color.holo_red_dark));
        tvAlertTitle.setText(title);
        tvAlertTitle.setTextColor(0xFFFFFFFF);
        tvAlertDesc.setText(desc);
        tvAlertDesc.setTextColor(0xFFFFFFFF);
        
        translateAndRead(title + ". " + desc);
        Toast.makeText(this, "Alert Received. Tap card for Map.", Toast.LENGTH_LONG).show();
    }

    private void showSatelliteInfo() {
        new AlertDialog.Builder(this)
                .setTitle("Satellite Connectivity")
                .setMessage("SACHET Resource: Satellite Alert Receiver status is ACTIVE. NavIC/GAGAN link established.")
                .setPositiveButton("Close", null)
                .show();
    }

    private void showSubscriptionDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Alert Subscriptions")
                .setMessage("Current Location: " + currentArea + "\nRemote Monitoring: Active for 5 districts.")
                .setPositiveButton("Settings", null)
                .show();
    }

    private void triggerSOS() {
        if (checkAndRequestPermissions()) {
            String mapsLink = "https://maps.google.com/?q=" + currentLat + "," + currentLng;
            String message = "🚨 SOS DISASTER ALERT!\nI am in " + currentArea + " and need help!\n📍 " + mapsLink;
            sendSmsToContacts(message);
        }
    }

    private void sendSmsToContacts(String message) {
        SharedPreferences prefs = getSharedPreferences("contacts", MODE_PRIVATE);
        Set<String> contacts = prefs.getStringSet("numbers", new HashSet<>());
        if (contacts.isEmpty()) {
            startActivity(new Intent(this, ContactsActivity.class));
            return;
        }
        try {
            SmsManager smsManager = SmsManager.getDefault();
            for (String number : contacts) {
                smsManager.sendTextMessage(number, null, message, null, null);
            }
            Toast.makeText(this, "🚨 SOS sent to " + contacts.size() + " contacts!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "SMS Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void updateLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            LocationUtils.getCurrentLocation(this, Executors.newSingleThreadExecutor(), new LocationUtils.LocationResultCallback() {
                @Override public void onLocationResult(Location location) { processLoc(location.getLatitude(), location.getLongitude()); }
                @Override public void onLocationError(String error) { runOnUiThread(() -> tvCurrentLocation.setText("Location unavailable")); }
                @Override public void onLocationResult(double lat, double lng) { processLoc(lat, lng); }
            });
        }
    }

    private void processLoc(double lat, double lng) {
        currentLat = lat; currentLng = lng;
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocation(lat, lng, 1);
            if (addresses != null && !addresses.isEmpty()) {
                currentArea = addresses.get(0).getLocality();
                runOnUiThread(() -> {
                    tvCurrentLocation.setText(currentArea + ", " + addresses.get(0).getAdminArea());
                    tvWeatherStatus.setText("Partly Cloudy in " + currentArea);
                    tvWeatherTemp.setText("27°C");
                    tvWeatherForecast.setText("Forecast: Mostly Sunny");
                });
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    @Override public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            tts.setLanguage(new Locale("hi", "IN"));
            isTtsReady = true;
        }
    }

    private boolean checkAndRequestPermissions() {
        String[] permissions = {Manifest.permission.SEND_SMS, Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.READ_CONTACTS};
        boolean allGranted = true;
        for (String perm : permissions) {
            if (ContextCompat.checkSelfPermission(this, perm) != PackageManager.PERMISSION_GRANTED) {
                allGranted = false;
                break;
            }
        }
        if (!allGranted) {
            ActivityCompat.requestPermissions(this, permissions, PERMISSION_REQUEST_CODE);
            return false;
        }
        return true;
    }

    @Override
    protected void onDestroy() {
        if (tts != null) { tts.stop(); tts.shutdown(); }
        if (hindiTranslator != null) { hindiTranslator.close(); }
        super.onDestroy();
    }
}
