package com.carbit.carboxcore.entity.location;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class BCell implements Parcelable {
    public static final Parcelable.Creator<BCell> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1195O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int f1196O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int f1197Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public int f1198o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public int f1199oO;

    public class IL1Iii implements Parcelable.Creator<BCell> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BCell createFromParcel(Parcel parcel) {
            return new BCell(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BCell[] newArray(int i7) {
            return new BCell[i7];
        }
    }

    public BCell() {
    }

    public BCell(int i7, int i8, int i9, int i10) {
        this.f1199oO = 1;
        this.f1195O8oO888 = i7;
        this.f1198o0o0 = i10;
        this.f1197Ooo = i8;
        this.f1196O8 = i9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1195O8oO888);
        parcel.writeInt(this.f1197Ooo);
        parcel.writeInt(this.f1196O8);
        parcel.writeInt(this.f1198o0o0);
        parcel.writeInt(this.f1199oO);
    }

    public BCell(Parcel parcel) {
        this.f1195O8oO888 = parcel.readInt();
        this.f1197Ooo = parcel.readInt();
        this.f1196O8 = parcel.readInt();
        this.f1198o0o0 = parcel.readInt();
        this.f1199oO = parcel.readInt();
    }
}
