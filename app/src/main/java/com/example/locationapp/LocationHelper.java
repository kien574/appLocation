package com.example.locationapp;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Looper;

import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;

public class LocationHelper {
    private final Context context;
    private final FusedLocationProviderClient fusedLocationClient;
    private final LocationCallback locationCallback;
    private final LocationListener locationListener;

    // Interface truyền dữ liệu
    public interface LocationListener {
        void onLocationChanged(Location location);
        void onLocationError(Exception exception);
    }


    public LocationHelper(Context context,
                          LocationListener locationListener) {
        this.context = context;
        this.locationListener = locationListener;
        fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(context);
        locationCallback = new LocationCallback() {

            @Override
            public void onLocationResult(LocationResult locationResult) {
                if (locationResult == null) {
                    return;
                }
                for (Location location : locationResult.getLocations()) {

                    LocationHelper.this.locationListener
                            .onLocationChanged(location);
                }
            }
        };
    }

    // Bắt đầu cập nhật vị trí
    public void startLocationUpdates(LocationRequest locationRequest) {

        boolean fineLocationGranted =
                ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED;

        boolean coarseLocationGranted =
                ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED;

        if (!fineLocationGranted && !coarseLocationGranted) {

            locationListener.onLocationError(
                    new SecurityException("Chưa cấp quyền vị trí")
            );

            return;
        }

        try {

            fusedLocationClient.requestLocationUpdates(
                    locationRequest,
                    locationCallback,
                    Looper.getMainLooper()
            ).addOnFailureListener(exception -> {

                locationListener.onLocationError(exception);

            });

        } catch (SecurityException exception) {

            locationListener.onLocationError(exception);
        }
    }
    // Dừng cập nhật vị trí
    public void stopLocationUpdates() {

        fusedLocationClient.removeLocationUpdates(locationCallback);
    }
}