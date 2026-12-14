package com.carbit.carboxcore.entity.pm;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class InstalledModule implements Parcelable {
    public static final Parcelable.Creator<InstalledModule> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public String f1214O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public String f1215O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String f1216Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public String f1217o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public boolean f1218oO;

    public class IL1Iii implements Parcelable.Creator<InstalledModule> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InstalledModule createFromParcel(Parcel parcel) {
            return new InstalledModule(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InstalledModule[] newArray(int i7) {
            return new InstalledModule[i7];
        }
    }

    public InstalledModule() {
    }

    public InstalledModule(Parcel parcel) {
        this.f1214O8oO888 = parcel.readString();
        this.f1216Ooo = parcel.readString();
        this.f1215O8 = parcel.readString();
        this.f1217o0o0 = parcel.readString();
        this.f1218oO = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f1214O8oO888);
        parcel.writeString(this.f1216Ooo);
        parcel.writeString(this.f1215O8);
        parcel.writeString(this.f1217o0o0);
        parcel.writeByte(this.f1218oO ? (byte) 1 : (byte) 0);
    }
}
