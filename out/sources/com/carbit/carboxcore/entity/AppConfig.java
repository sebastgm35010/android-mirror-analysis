package com.carbit.carboxcore.entity;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public class AppConfig implements Parcelable {
    public static final Parcelable.Creator<AppConfig> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public String f1162O8oO888;
    public int Oo0;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public int f1163O;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int f1164O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String f1165Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public int f1166o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public int f1167oO;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public IBinder f1168o0O0O;

    public class IL1Iii implements Parcelable.Creator<AppConfig> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AppConfig createFromParcel(Parcel parcel) {
            return new AppConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AppConfig[] newArray(int i7) {
            return new AppConfig[i7];
        }
    }

    public AppConfig() {
    }

    public AppConfig(Parcel parcel) {
        this.f1162O8oO888 = parcel.readString();
        this.f1165Ooo = parcel.readString();
        this.f1164O8 = parcel.readInt();
        this.f1166o0o0 = parcel.readInt();
        this.f1167oO = parcel.readInt();
        this.Oo0 = parcel.readInt();
        this.f1163O = parcel.readInt();
        this.f1168o0O0O = parcel.readStrongBinder();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "AppConfig{packageName='" + this.f1162O8oO888 + "', processName='" + this.f1165Ooo + "', userId=" + this.Oo0 + ", uid=" + this.f1167oO + ", pid=" + Process.myPid() + ", bUID=" + this.f1166o0o0 + ", bPID=" + this.f1164O8 + ", callingBUid=" + this.f1163O + ", token=" + this.f1168o0O0O + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f1162O8oO888);
        parcel.writeString(this.f1165Ooo);
        parcel.writeInt(this.f1164O8);
        parcel.writeInt(this.f1166o0o0);
        parcel.writeInt(this.f1167oO);
        parcel.writeInt(this.Oo0);
        parcel.writeInt(this.f1163O);
        parcel.writeStrongBinder(this.f1168o0O0O);
    }
}
