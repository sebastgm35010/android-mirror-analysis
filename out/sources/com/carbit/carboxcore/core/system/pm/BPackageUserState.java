package com.carbit.carboxcore.core.system.pm;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class BPackageUserState implements Parcelable {
    public static final Parcelable.Creator<BPackageUserState> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean f1067O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final boolean f1068O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final boolean f1069Ooo;

    public class IL1Iii implements Parcelable.Creator<BPackageUserState> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BPackageUserState createFromParcel(Parcel parcel) {
            return new BPackageUserState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BPackageUserState[] newArray(int i7) {
            return new BPackageUserState[i7];
        }
    }

    private BPackageUserState() {
        this.f1067O8oO888 = false;
        this.f1069Ooo = true;
        this.f1068O8 = false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static BPackageUserState m979O8oO888() {
        BPackageUserState bPackageUserState = new BPackageUserState();
        bPackageUserState.f1067O8oO888 = true;
        return bPackageUserState;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "BPackageUserState{installed=" + this.f1067O8oO888 + ", stopped=" + this.f1069Ooo + ", hidden=" + this.f1068O8 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeByte(this.f1067O8oO888 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1069Ooo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f1068O8 ? (byte) 1 : (byte) 0);
    }

    public BPackageUserState(Parcel parcel) {
        this.f1067O8oO888 = parcel.readByte() != 0;
        this.f1069Ooo = parcel.readByte() != 0;
        this.f1068O8 = parcel.readByte() != 0;
    }

    public BPackageUserState(BPackageUserState bPackageUserState) {
        this.f1067O8oO888 = bPackageUserState.f1067O8oO888;
        this.f1069Ooo = bPackageUserState.f1069Ooo;
        this.f1068O8 = bPackageUserState.f1068O8;
    }
}
