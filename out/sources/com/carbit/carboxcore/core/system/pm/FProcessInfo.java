package com.carbit.carboxcore.core.system.pm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class FProcessInfo implements Parcelable {
    public static final Parcelable.Creator<FProcessInfo> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1074O8oO888;
    public String Oo0;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public String f1075O;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int f1076O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int f1077Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public int f1078o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public int f1079oO;

    public class IL1Iii implements Parcelable.Creator<FProcessInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FProcessInfo createFromParcel(Parcel parcel) {
            return new FProcessInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FProcessInfo[] newArray(int i7) {
            return new FProcessInfo[i7];
        }
    }

    public FProcessInfo() {
        this.f1074O8oO888 = -1;
        this.f1077Ooo = -1;
        this.f1076O8 = -1;
        this.f1078o0o0 = -1;
        this.f1079oO = -1;
        this.Oo0 = null;
        this.f1075O = null;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static FProcessInfo m991oO() {
        return new FProcessInfo();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public String m992O8oO888() {
        return this.Oo0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i7) {
        parcel.writeInt(this.f1074O8oO888);
        parcel.writeInt(this.f1077Ooo);
        parcel.writeInt(this.f1076O8);
        parcel.writeInt(this.f1078o0o0);
        parcel.writeInt(this.f1079oO);
        parcel.writeString(this.Oo0);
        parcel.writeString(this.f1075O);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public String m995O8() {
        return this.f1075O;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m997Ooo() {
        return this.f1077Ooo;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public int m1000o0o0() {
        return this.f1074O8oO888;
    }

    public FProcessInfo(Parcel parcel) {
        this.f1074O8oO888 = -1;
        this.f1077Ooo = -1;
        this.f1076O8 = -1;
        this.f1078o0o0 = -1;
        this.f1079oO = -1;
        this.Oo0 = null;
        this.f1075O = null;
        this.f1074O8oO888 = parcel.readInt();
        this.f1077Ooo = parcel.readInt();
        this.f1076O8 = parcel.readInt();
        this.f1078o0o0 = parcel.readInt();
        this.f1079oO = parcel.readInt();
        this.Oo0 = parcel.readString();
        this.f1075O = parcel.readString();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m993O8oO888(int i7) {
        this.f1078o0o0 = i7;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m996O8(int i7) {
        this.f1074O8oO888 = i7;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m998Ooo(int i7) {
        this.f1077Ooo = i7;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m1001o0o0(int i7) {
        this.f1076O8 = i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m994O8oO888(String str) {
        this.Oo0 = str;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m999Ooo(String str) {
        this.f1075O = str;
    }
}
