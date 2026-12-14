package com.mapbox.navigator;

import com.google.common.net.HttpHeaders;

/* JADX INFO: loaded from: classes5.dex */
public enum VehicleType {
    CAR("Car"),
    TRUCK("Truck"),
    BUS("Bus"),
    TRAILER(HttpHeaders.TRAILER),
    MOTORCYCLE("Motorcycle");

    private String str;

    VehicleType(String str) {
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
