package com.mapbox.navigator;

/* JADX INFO: loaded from: classes5.dex */
public enum RouterErrorType {
    UNKNOWN("Unknown"),
    REQUEST_CANCELLED("RequestCancelled"),
    THROTTLING_ERROR("ThrottlingError"),
    DIRECTIONS_ERROR("DirectionsError"),
    DIRECTIONS_CRITICAL_ERROR("DirectionsCriticalError"),
    NETWORK_ERROR("NetworkError");

    private String str;

    RouterErrorType(String str) {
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
