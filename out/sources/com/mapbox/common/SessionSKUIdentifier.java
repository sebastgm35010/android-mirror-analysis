package com.mapbox.common;

/* JADX INFO: loaded from: classes5.dex */
public enum SessionSKUIdentifier {
    NAV2_SES_TRIP("Nav2SesTrip"),
    NAV2_SES_FDTRIP("Nav2SesFDTrip");

    private String str;

    SessionSKUIdentifier(String str) {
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
