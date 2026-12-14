package com.carbit.carboxcore.entity.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class BLocation implements Parcelable {
    public static final Parcelable.Creator<BLocation> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public double f1200O8oO888;
    public float Oo0;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public double f1201O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public double f1202Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public float f1203o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public float f1204oO;

    public class IL1Iii implements Parcelable.Creator<BLocation> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BLocation createFromParcel(Parcel parcel) {
            return new BLocation(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BLocation[] newArray(int i7) {
            return new BLocation[i7];
        }
    }

    public BLocation() {
        this.f1200O8oO888 = 0.0d;
        this.f1202Ooo = 0.0d;
        this.f1201O8 = 0.0d;
        this.f1203o0o0 = 0.0f;
        this.f1204oO = 0.0f;
        this.Oo0 = 0.0f;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Location m1227O8oO888() {
        Location location = new Location("gps");
        location.setLatitude(this.f1200O8oO888);
        location.setLongitude(this.f1202Ooo);
        location.setSpeed(this.f1203o0o0);
        location.setBearing(this.f1204oO);
        location.setAccuracy(40.0f);
        location.setTime(System.currentTimeMillis());
        Bundle bundle = new Bundle();
        bundle.putInt("satellites", 10);
        bundle.putInt("satellitesvalue", 10);
        location.setExtras(bundle);
        return location;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        return "BLocation{latitude: " + this.f1200O8oO888 + ", longitude: " + this.f1202Ooo + ", altitude: " + this.f1201O8 + ", speed: " + this.f1203o0o0 + ", bearing: " + this.f1204oO + ", accuracy: " + this.Oo0 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeDouble(this.f1200O8oO888);
        parcel.writeDouble(this.f1202Ooo);
        parcel.writeDouble(this.f1201O8);
        parcel.writeFloat(this.f1203o0o0);
        parcel.writeFloat(this.f1204oO);
        parcel.writeFloat(this.Oo0);
    }

    public BLocation(double d7, double d8) {
        this.f1201O8 = 0.0d;
        this.f1203o0o0 = 0.0f;
        this.f1204oO = 0.0f;
        this.Oo0 = 0.0f;
        this.f1200O8oO888 = d7;
        this.f1202Ooo = d8;
    }

    public BLocation(Parcel parcel) {
        this.f1200O8oO888 = 0.0d;
        this.f1202Ooo = 0.0d;
        this.f1201O8 = 0.0d;
        this.f1203o0o0 = 0.0f;
        this.f1204oO = 0.0f;
        this.Oo0 = 0.0f;
        this.f1200O8oO888 = parcel.readDouble();
        this.f1202Ooo = parcel.readDouble();
        this.f1201O8 = parcel.readDouble();
        this.Oo0 = parcel.readFloat();
        this.f1203o0o0 = parcel.readFloat();
        this.f1204oO = parcel.readFloat();
    }
}
