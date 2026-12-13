package com.example.locationapp;

import android.location.Location;
import android.os.SystemClock;

public class JourneyTracker {

    private static final float MAX_ACCURACY = 20.0f;
    private static final float MIN_SPEED = 0.5f;
    private static final float MIN_DISTANCE = 3.0f;

    private Location previousLocation;

    private double totalDistance = 0.0;

    private boolean moving = false;
    private boolean movementKnown = false;

    // Kiểm tra chất lượng vị trí
    public boolean isValidLocation(Location location) {

        if (location == null) {
            return false;
        }

        long age = SystemClock.elapsedRealtimeNanos()
                - location.getElapsedRealtimeNanos();

        return location.hasAccuracy()
                && location.getAccuracy() > 0
                && location.getAccuracy() <= MAX_ACCURACY
                && age >= 0
                && age <= 5_000_000_000L;
    }

    // Xác định trạng thái di chuyển
    public void updateMovement(Location location) {

        movementKnown = isValidLocation(location)
                && location.hasSpeed();

        moving = movementKnown
                && location.getSpeed() >= MIN_SPEED;
    }

    // Tính tổng quãng đường
    public void updateLocation(Location currentLocation) {

        updateMovement(currentLocation);

        if (!movementKnown) {
            previousLocation = null;
            return;
        }

        if (!moving) {
            previousLocation = new Location(currentLocation);
            return;
        }

        if (previousLocation == null) {
            previousLocation = new Location(currentLocation);
            return;
        }

        float distance =
                previousLocation.distanceTo(currentLocation);

        float requiredDistance = Math.max(
                MIN_DISTANCE,
                Math.max(
                        previousLocation.getAccuracy(),
                        currentLocation.getAccuracy()
                )
        );

        if (distance >= requiredDistance) {

            totalDistance += distance;

            previousLocation = new Location(currentLocation);
        }
    }

    public boolean isMoving() {
        return moving;
    }

    public boolean isMovementKnown() {
        return movementKnown;
    }

    public double getTotalDistance() {
        return totalDistance;
    }

    public void reset() {

        totalDistance = 0.0;
        previousLocation = null;
        moving = false;
        movementKnown = false;
    }

    public void invalidateLocation() {
        previousLocation = null;
        moving = false;
        movementKnown = false;
    }
}