package com.mapbox.navigator;

/* JADX INFO: loaded from: classes5.dex */
public enum SensorType {
    WEATHER,
    LANE;

    private int getValue() {
        return ordinal();
    }
}
