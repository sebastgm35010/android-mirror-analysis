package com.carbit.group.geohash;

import androidx.annotation.NonNull;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class WGS84Point implements Serializable {
    private static final long serialVersionUID = 7457963026513014856L;
    private final double latitude;
    private final double longitude;

    public WGS84Point(double d7, double d8) {
        this.latitude = d7;
        this.longitude = d8;
        if (Math.abs(d7) > 90.0d || Math.abs(d8) > 180.0d) {
            throw new IllegalArgumentException("The supplied coordinates " + this + " are out of range.");
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WGS84Point)) {
            return false;
        }
        WGS84Point wGS84Point = (WGS84Point) obj;
        return this.latitude == wGS84Point.latitude && this.longitude == wGS84Point.longitude;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.latitude);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.longitude);
        return ((1302 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
    }

    @NonNull
    public String toString() {
        return "(" + this.latitude + "," + this.longitude + ")";
    }

    public WGS84Point(@NonNull WGS84Point wGS84Point) {
        this(wGS84Point.latitude, wGS84Point.longitude);
    }
}
