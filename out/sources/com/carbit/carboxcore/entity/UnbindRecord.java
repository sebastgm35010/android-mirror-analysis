package com.carbit.carboxcore.entity;

import android.content.ComponentName;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class UnbindRecord implements Parcelable {
    public static final Parcelable.Creator<UnbindRecord> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1172O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public ComponentName f1173O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int f1174Ooo;

    public class IL1Iii implements Parcelable.Creator<UnbindRecord> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public UnbindRecord createFromParcel(Parcel parcel) {
            return new UnbindRecord(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public UnbindRecord[] newArray(int i7) {
            return new UnbindRecord[i7];
        }
    }

    public UnbindRecord() {
    }

    public UnbindRecord(Parcel parcel) {
        this.f1172O8oO888 = parcel.readInt();
        this.f1174Ooo = parcel.readInt();
        this.f1173O8 = (ComponentName) parcel.readParcelable(ComponentName.class.getClassLoader());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m1208O8oO888() {
        return this.f1174Ooo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1172O8oO888);
        parcel.writeInt(this.f1174Ooo);
        parcel.writeParcelable(this.f1173O8, i7);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m1211Ooo(int i7) {
        this.f1174Ooo = i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1209O8oO888(int i7) {
        this.f1172O8oO888 = i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1210O8oO888(ComponentName componentName) {
        this.f1173O8 = componentName;
    }
}
