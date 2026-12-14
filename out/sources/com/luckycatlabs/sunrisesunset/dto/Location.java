package com.luckycatlabs.sunrisesunset.dto;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes5.dex */
public class Location {
    private BigDecimal latitude;
    private BigDecimal longitude;

    public Location(String str, String str2) {
        this.latitude = new BigDecimal(str);
        this.longitude = new BigDecimal(str2);
    }

    public BigDecimal getLatitude() {
        return this.latitude;
    }

    public BigDecimal getLongitude() {
        return this.longitude;
    }

    public void setLocation(String str, String str2) {
        this.latitude = new BigDecimal(str);
        this.longitude = new BigDecimal(str2);
    }

    public void setLocation(double d7, double d8) {
        this.latitude = new BigDecimal(d7);
        this.longitude = new BigDecimal(d8);
    }

    public Location(double d7, double d8) {
        this.latitude = new BigDecimal(d7);
        this.longitude = new BigDecimal(d8);
    }
}
