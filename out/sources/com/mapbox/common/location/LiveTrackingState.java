package com.mapbox.common.location;

/* JADX INFO: loaded from: classes5.dex */
public enum LiveTrackingState {
    STOPPED("Stopped"),
    STARTING("Starting"),
    STARTED("Started"),
    STOPPING("Stopping");

    private String str;

    LiveTrackingState(String str) {
        this.str = str;
    }

    private int getValue() {
        return ordinal();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
