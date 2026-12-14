package com.mapbox.android.gestures;

/* JADX INFO: loaded from: classes5.dex */
public final class MoveDistancesObject {
    private float currX;
    private float currY;
    private float distanceXSinceLast;
    private float distanceXSinceStart;
    private float distanceYSinceLast;
    private float distanceYSinceStart;
    private final float initialX;
    private final float initialY;
    private float prevX;
    private float prevY;

    public MoveDistancesObject(float f7, float f8) {
        this.initialX = f7;
        this.initialY = f8;
    }

    public void addNewPosition(float f7, float f8) {
        float f9 = this.currX;
        this.prevX = f9;
        float f10 = this.currY;
        this.prevY = f10;
        this.currX = f7;
        this.currY = f8;
        this.distanceXSinceLast = f9 - f7;
        this.distanceYSinceLast = f10 - f8;
        this.distanceXSinceStart = this.initialX - f7;
        this.distanceYSinceStart = this.initialY - f8;
    }

    public float getCurrentX() {
        return this.currX;
    }

    public float getCurrentY() {
        return this.currY;
    }

    public float getDistanceXSinceLast() {
        return this.distanceXSinceLast;
    }

    public float getDistanceXSinceStart() {
        return this.distanceXSinceStart;
    }

    public float getDistanceYSinceLast() {
        return this.distanceYSinceLast;
    }

    public float getDistanceYSinceStart() {
        return this.distanceYSinceStart;
    }

    public float getInitialX() {
        return this.initialX;
    }

    public float getInitialY() {
        return this.initialY;
    }

    public float getPreviousX() {
        return this.prevX;
    }

    public float getPreviousY() {
        return this.prevY;
    }
}
