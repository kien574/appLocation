package com.example.locationapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.content.ContextCompat;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import android.widget.Toast;

import android.view.View;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;

import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.Priority;

import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.SettingsClient;

import com.google.android.gms.common.api.ResolvableApiException;
import androidx.activity.result.IntentSenderRequest;
import android.app.Activity;

import android.location.Location;
import java.util.Locale;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import androidx.core.location.LocationManagerCompat;

public class MainActivity extends AppCompatActivity {

    private View gpsStatusCard;
    private TextView gpsStatusTitle;
    private TextView gpsStatusSubtitle;
    private MaterialButton btnStartTracking;

    private LocationRequest locationRequest;
    private LocationSettingsRequest locationSettingsRequest;

    private SettingsClient settingsClient;

    private LocationHelper locationHelper;
    private TextView latitudeValue;
    private TextView longitudeValue;
    private TextView altitudeValue;
    private TextView speedValue;
    private TextView accuracyValue;

    private boolean isTracking = false;
    private boolean isGpsConnected = false;
    private static final long GPS_TIMEOUT = 10000L;

    private long lastValidLocationTime = 0L;

    private final Handler gpsHandler =
            new Handler(Looper.getMainLooper());

    private final Runnable gpsRunnable = new Runnable() {

        @Override
        public void run() {

            if (hasLocationPermission()
                    && isGpsEnabled()
                    && lastValidLocationTime > 0L) {

                long elapsedTime =
                        SystemClock.elapsedRealtime()
                                - lastValidLocationTime;

                if (elapsedTime >= GPS_TIMEOUT) {
                    showGpsLost();
                }
            }

            gpsHandler.postDelayed(this, 1000L);
        }
    };

    private final BroadcastReceiver gpsReceiver =
            new BroadcastReceiver() {

                @Override
                public void onReceive(Context context, Intent intent) {

                    if (LocationManager.MODE_CHANGED_ACTION
                            .equals(intent.getAction())) {

                        if (!hasLocationPermission()) {
                            return;
                        }

                        if (isGpsEnabled()) {

                            createLocationRequest();
                            createLocationSettingsRequest();
                            checkLocationSettings(false);

                        } else {

                            locationHelper.stopLocationUpdates();
                            showGpsUnavailable();

                        }
                    }
                }
            };

    private final JourneyTracker journeyTracker = new JourneyTracker();
    private TextView journeyDistanceValue;
    private TextView journeyTimeValue;
    private TextView journeyMovementStatus;
    private TextView movementValue;
    private long startTime = 0L;
    private final Handler timerHandler = new Handler(Looper.getMainLooper());

    private final Runnable timerRunnable = new Runnable() {

        @Override
        public void run() {
            if (!isTracking) {
                return;
            }
            updateJourneyTime();
            timerHandler.postDelayed(this, 1000L);
        }
    };
    private final ActivityResultLauncher<String[]> locationPermissionLauncher=
            registerForActivityResult(
                    new ActivityResultContracts.RequestMultiplePermissions(), result -> {
//                        if(hasLocationPermission()){
//                            Toast.makeText(
//                                    this,
//                                    "Đã cấp quyền vị trí",
//                                    Toast.LENGTH_SHORT
//                            ).show();
//                        }else {
//                            Toast.makeText(
//                                    this,
//                                    "Bạn đã từ chối cấp quyền vị trí",
//                                    Toast.LENGTH_SHORT
//                            ).show();
//                        }
                        updatePermissionUI();
                    });

    private final ActivityResultLauncher<IntentSenderRequest> gpsSettingsLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartIntentSenderForResult(),
                    result -> {
                        if (result.getResultCode() == Activity.RESULT_OK) {
                            checkLocationSettings(false);
                        } else {
                            showGpsUnavailable();
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        initViews();

        initLocationHelper();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        updatePermissionUI();
        if(!hasLocationPermission()){
            requestLocationPermission();
        }
    }

    private boolean hasLocationPermission(){
        boolean fineLocationGranted =
                ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
        boolean coarseLocationGranted =
                ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED;
        return fineLocationGranted || coarseLocationGranted;
    }

    private boolean isGpsEnabled() {
        LocationManager locationManager =
                (LocationManager) getSystemService(
                        Context.LOCATION_SERVICE
                );
        return locationManager != null
                && LocationManagerCompat.isLocationEnabled(
                locationManager
        );
    }
    private void requestLocationPermission(){
        locationPermissionLauncher.launch(
                new String[]{
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                }
        );
    }

    private void initViews(){
        gpsStatusCard = findViewById(R.id.gps_status_card);
        gpsStatusTitle = findViewById(R.id.gps_status_title);
        gpsStatusSubtitle = findViewById(R.id.gps_status_subtitle);
        btnStartTracking = findViewById(R.id.btn_start_tracking);

        latitudeValue = findViewById(R.id.latitude_value);
        longitudeValue = findViewById(R.id.longitude_value);
        altitudeValue = findViewById(R.id.altitude_value);
        speedValue = findViewById(R.id.speed_value);
        accuracyValue = findViewById(R.id.accuracy_value);

        journeyDistanceValue = findViewById(R.id.journey_distance_value);
        journeyTimeValue = findViewById(R.id.journey_time_value);

        journeyMovementStatus = findViewById(R.id.journey_movement_status);
        movementValue = findViewById(R.id.movement_value);

        btnStartTracking.setOnClickListener(v -> {
            if (isTracking) {
                stopTracking();
            } else {
                startTracking();
            }
        });
    }

    private void updatePermissionUI() {
        if (hasLocationPermission()){
            gpsStatusCard.setBackgroundColor(
                    ContextCompat.getColor(this, R.color.warning_background)
            );
            gpsStatusTitle.setText(R.string.gps_status_warning_title);
            gpsStatusTitle.setTextColor(
                    ContextCompat.getColor(this, R.color.warning_text)
            );
            gpsStatusSubtitle.setText(R.string.gps_status_warning_subtitle);

            createLocationRequest();
            createLocationSettingsRequest();
            checkLocationSettings(true);

        }
        else{
            gpsStatusCard.setBackgroundColor(
                    ContextCompat.getColor(this, R.color.error_background)
            );
            gpsStatusTitle.setText(R.string.gps_status_error_title);
            gpsStatusTitle.setTextColor(
                    ContextCompat.getColor(this, R.color.error_text)
            );
            gpsStatusSubtitle.setText(R.string.gps_status_error_subtitle);
        }
        btnStartTracking.setEnabled(false);
    }


    private void createLocationRequest() {
        locationRequest = new LocationRequest.Builder(
                Priority.PRIORITY_HIGH_ACCURACY,
                1000L
        ).setMinUpdateIntervalMillis(500L).build();
    }

    private void createLocationSettingsRequest(){
        locationSettingsRequest = new LocationSettingsRequest.Builder()
                .addLocationRequest(locationRequest)
                .build();
    }

    private void checkLocationSettings(boolean allowResolution){
        settingsClient = LocationServices.getSettingsClient(this);
        settingsClient.checkLocationSettings(locationSettingsRequest)
                .addOnSuccessListener(reponse -> {
//                    Toast.makeText(
//                            this,
//                            "Cài đặt vị trí đã đáp ứng yêu cầu",
//                            Toast.LENGTH_SHORT
//                    ).show();
                    lastValidLocationTime = SystemClock.elapsedRealtime();
                    showGpsSearching();
                    locationHelper.startLocationUpdates(locationRequest);
                })
                .addOnFailureListener(exception -> {
//                    Toast.makeText(
//                            this,
//                            "Cài đặt vị trí chưa đáp ứng yêu cầu",
//                            Toast.LENGTH_SHORT
//                    ).show();
                    locationHelper.stopLocationUpdates();
                    showGpsUnavailable();
                    if (allowResolution &&
                            exception instanceof ResolvableApiException) {
                        requestEnableGps(
                                (ResolvableApiException) exception
                        );
                    }
                });
    }

    private void showGpsSearching() {
        isGpsConnected = false;
        gpsStatusCard.setBackgroundColor(
                ContextCompat.getColor(this, R.color.warning_background)
        );
        gpsStatusTitle.setText(R.string.gps_status_searching_title);
        gpsStatusTitle.setTextColor(
                ContextCompat.getColor(this, R.color.warning_text)
        );
        gpsStatusSubtitle.setText(R.string.gps_status_searching_subtitle);
        btnStartTracking.setEnabled(isTracking);
    }

    private void showGpsSuccess() {
        isGpsConnected = true;
        gpsStatusCard.setBackgroundColor(
                ContextCompat.getColor(this, R.color.success_background)
        );
        gpsStatusTitle.setText(R.string.gps_status_success_title);
        gpsStatusTitle.setTextColor(
                ContextCompat.getColor(this, R.color.success_text)
        );
        gpsStatusSubtitle.setText(R.string.gps_status_success_subtitle);
        btnStartTracking.setEnabled(true);
    }


    private void showGpsUnavailable() {

        isGpsConnected = false;
        journeyTracker.invalidateLocation();
        updateMovementUI();
        gpsStatusCard.setBackgroundColor(
                ContextCompat.getColor(this, R.color.error_background)
        );
        gpsStatusTitle.setText(R.string.gps_status_unavailable_title);
        gpsStatusTitle.setTextColor(
                ContextCompat.getColor(this, R.color.error_text)
        );
        gpsStatusSubtitle.setText(R.string.gps_status_unavailable_subtitle);

        btnStartTracking.setEnabled(isTracking);
    }

    private void showGpsLost() {

        isGpsConnected = false;
        journeyTracker.invalidateLocation();
        updateMovementUI();
        gpsStatusCard.setBackgroundColor(
                ContextCompat.getColor(
                        this, R.color.warning_background
                )
        );

        gpsStatusTitle.setText(
                R.string.gps_status_lost_title
        );

        gpsStatusTitle.setTextColor(
                ContextCompat.getColor(
                        this, R.color.warning_text
                )
        );

        gpsStatusSubtitle.setText(
                R.string.gps_status_lost_subtitle
        );

        btnStartTracking.setEnabled(isTracking);
    }

    private void requestEnableGps(ResolvableApiException exception) {
        IntentSenderRequest intentSenderRequest =
                new IntentSenderRequest.Builder(
                        exception.getResolution()
                ).build();
        gpsSettingsLauncher.launch(intentSenderRequest);
    }

    private void updateLocationUI(Location location) {
        latitudeValue.setText(
                String.format(Locale.US, "%.6f°",
                        location.getLatitude())
        );
        longitudeValue.setText(
                String.format(Locale.US, "%.6f°",
                        location.getLongitude())
        );
        altitudeValue.setText(
                location.hasAltitude()
                        ? String.format(Locale.US, "%.1f m",
                        location.getAltitude())
                        : "--"
        );
        speedValue.setText(
                location.hasSpeed()
                        ? String.format(Locale.US, "%.1f km/h",
                        location.getSpeed() * 3.6)
                        : "--"
        );
        accuracyValue.setText(
                location.hasAccuracy()
                        ? String.format(Locale.US, "%.1f m",
                        location.getAccuracy())
                        : "--"
        );
    }

    private void initLocationHelper() {
        locationHelper = new LocationHelper(
                this,
                new LocationHelper.LocationListener() {
                    @Override
                    public void onLocationChanged(Location location) {

                        if (!hasLocationPermission() || !isGpsEnabled()) {
                            showGpsUnavailable();
                            return;
                        }

                        updateLocationUI(location);

                        if (journeyTracker.isValidLocation(location)) {

                            lastValidLocationTime =
                                    SystemClock.elapsedRealtime();

                            showGpsSuccess();

                            if (isTracking) {

                                journeyTracker.updateLocation(location);

                                journeyDistanceValue.setText(
                                        String.format(
                                                Locale.US,
                                                "%.2f m",
                                                journeyTracker.getTotalDistance()
                                        )
                                );

                            } else {
                                journeyTracker.updateMovement(location);
                            }

                        } else {

                            journeyTracker.invalidateLocation();

                            long elapsedTime =
                                    SystemClock.elapsedRealtime()
                                            - lastValidLocationTime;

                            if (elapsedTime >= GPS_TIMEOUT) {
                                showGpsLost();
                            } else {
                                showGpsSearching();
                            }
                        }

                        updateMovementUI();
                    }
                    @Override
                    public void onLocationError(Exception exception) {
                        showGpsUnavailable();
                    }
                }
        );
    }

    @Override
    protected void onStart() {
        super.onStart();
        IntentFilter intentFilter = new IntentFilter(
                LocationManager.MODE_CHANGED_ACTION
        );
        ContextCompat.registerReceiver(
                this,
                gpsReceiver,
                intentFilter,
                ContextCompat.RECEIVER_EXPORTED
        );
        lastValidLocationTime = SystemClock.elapsedRealtime();
        gpsHandler.removeCallbacks(gpsRunnable);
        gpsHandler.post(gpsRunnable);
    }

    @Override
    protected void onStop() {
        super.onStop();

        unregisterReceiver(gpsReceiver);
        gpsHandler.removeCallbacks(gpsRunnable);
        if (isTracking) {
            stopTracking();
        }

        if (locationHelper != null) {
            locationHelper.stopLocationUpdates();
        }
    }



    @Override
    protected void onRestart() {
        super.onRestart();
        if (hasLocationPermission()) {
            createLocationRequest();
            createLocationSettingsRequest();
            checkLocationSettings(false);
        } else {
            updatePermissionUI();
        }
    }



    private void updateJourneyTime() {
        long elapsedTime = SystemClock.elapsedRealtime() - startTime;
        long totalSeconds = elapsedTime / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        journeyTimeValue.setText(
                String.format(
                        Locale.US,
                        "%02d:%02d:%02d",
                        hours,
                        minutes,
                        seconds
                )
        );
    }

    private void startTracking() {
        isTracking = true;
        journeyTracker.reset();
        journeyDistanceValue.setText("0.00 m");
        journeyTimeValue.setText("00:00:00");
        startTime = SystemClock.elapsedRealtime();
        btnStartTracking.setText(R.string.stop_tracking);
        btnStartTracking.setBackgroundTintList(
                ContextCompat.getColorStateList(
                        this, R.color.error_text)
        );
        timerHandler.removeCallbacks(timerRunnable);
        timerHandler.post(timerRunnable);
    }

    private void stopTracking() {

        isTracking = false;

        timerHandler.removeCallbacks(timerRunnable);

        updateJourneyTime();

        btnStartTracking.setText(R.string.start_tracking);

        btnStartTracking.setBackgroundTintList(
                ContextCompat.getColorStateList(
                        this, R.color.primary
                )
        );

        // Code thêm mới
        btnStartTracking.setEnabled(isGpsConnected);
    }

    private void updateMovementUI() {
        int status;
        if (!journeyTracker.isMovementKnown()) {
            status = R.string.journey_status_unknown;
        } else if (journeyTracker.isMoving()) {
            status = R.string.journey_status_moving;
        } else {
            status = R.string.journey_status_stationary;
        }
        journeyMovementStatus.setText(status);
        movementValue.setText(status);
    }
}
