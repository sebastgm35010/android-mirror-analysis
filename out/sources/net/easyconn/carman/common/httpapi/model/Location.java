package net.easyconn.carman.common.httpapi.model;

/* JADX INFO: loaded from: classes7.dex */
public class Location {
    private double latitude;
    private double longitude;

    public Location(double d7, double d8) {
        this.latitude = d7;
        this.longitude = d8;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public void setLatitude(double d7) {
        this.latitude = d7;
    }

    public void setLongitude(double d7) {
        this.longitude = d7;
    }

    public Location() {
    }
}
