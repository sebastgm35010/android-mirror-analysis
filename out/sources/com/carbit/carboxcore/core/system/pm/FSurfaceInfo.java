package com.carbit.carboxcore.core.system.pm;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.Surface;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class FSurfaceInfo implements Parcelable {
    public static final Parcelable.Creator<FSurfaceInfo> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1080O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int f1081O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int f1082Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public int f1083o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public Surface f1084oO;

    public class IL1Iii implements Parcelable.Creator<FSurfaceInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FSurfaceInfo createFromParcel(Parcel parcel) {
            return new FSurfaceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FSurfaceInfo[] newArray(int i7) {
            return new FSurfaceInfo[i7];
        }
    }

    public FSurfaceInfo() {
        this.f1080O8oO888 = 0;
        this.f1082Ooo = 0;
        this.f1081O8 = 0;
        this.f1083o0o0 = -1;
        this.f1084oO = null;
    }

    public static FSurfaceInfo Oo0() {
        return new FSurfaceInfo();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m1004O8oO888() {
        return this.f1081O8;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "FSurfaceInfo{mWidth=" + this.f1080O8oO888 + ", mHeight=" + this.f1082Ooo + ", mDpi=" + this.f1081O8 + ", mPLTaskId=" + this.f1083o0o0 + ", mSurface=" + this.f1084oO + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i7) {
        parcel.writeInt(this.f1080O8oO888);
        parcel.writeInt(this.f1082Ooo);
        parcel.writeInt(this.f1081O8);
        parcel.writeInt(this.f1083o0o0);
        parcel.writeParcelable(this.f1084oO, 0);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int m1007O8() {
        return this.f1083o0o0;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m1009Ooo() {
        return this.f1082Ooo;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public Surface m1011o0o0() {
        return this.f1084oO;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public int m1013oO() {
        return this.f1080O8oO888;
    }

    public FSurfaceInfo(Parcel parcel) {
        this.f1080O8oO888 = 0;
        this.f1082Ooo = 0;
        this.f1081O8 = 0;
        this.f1083o0o0 = -1;
        this.f1084oO = null;
        this.f1080O8oO888 = parcel.readInt();
        this.f1082Ooo = parcel.readInt();
        this.f1081O8 = parcel.readInt();
        this.f1083o0o0 = parcel.readInt();
        this.f1084oO = (Surface) parcel.readParcelable(Surface.class.getClassLoader());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1005O8oO888(int i7) {
        this.f1081O8 = i7;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m1008O8(int i7) {
        this.f1083o0o0 = i7;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m1010Ooo(int i7) {
        this.f1082Ooo = i7;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m1012o0o0(int i7) {
        this.f1080O8oO888 = i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1006O8oO888(Surface surface) {
        this.f1084oO = surface;
    }
}
