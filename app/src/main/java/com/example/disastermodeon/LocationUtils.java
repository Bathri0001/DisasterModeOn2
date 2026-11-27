package com.example.disastermodeon;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

import java.util.concurrent.Executor;

public class LocationUtils {

    public interface LocationResultCallback {
        void onLocationResult(Location location);
        void onLocationError(String error);

        void onLocationResult(double lat, double lng);
    }

    @SuppressLint("MissingPermission")
    public static void getCurrentLocation(@NonNull Context context,
                                          @NonNull Executor executor,
                                          @NonNull LocationResultCallback callback) {

        LocationManager locationManager = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);

        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            callback.onLocationError("Location permission not granted");
            return;
        }

        // ✅ Modern way (API 30+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            locationManager.getCurrentLocation(
                    LocationManager.GPS_PROVIDER,
                    null,
                    executor,
                    location -> {
                        if (location != null) {
                            callback.onLocationResult(location);
                        } else {
                            callback.onLocationError("Unable to fetch location");
                        }
                    }
            );
        }
    }
}
