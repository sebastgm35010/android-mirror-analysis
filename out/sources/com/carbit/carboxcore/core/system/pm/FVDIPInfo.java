package com.carbit.carboxcore.core.system.pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public class FVDIPInfo implements Parcelable {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1086O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public WindowManager.LayoutParams f1087O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int f1088Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static final IBinder f1085o0o0 = new Binder();
    public static final Parcelable.Creator<FVDIPInfo> CREATOR = new IL1Iii();

    public class IL1Iii implements Parcelable.Creator<FVDIPInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FVDIPInfo createFromParcel(Parcel parcel) {
            return new FVDIPInfo(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FVDIPInfo[] newArray(int i7) {
            return new FVDIPInfo[i7];
        }
    }

    public FVDIPInfo() {
    }

    private FVDIPInfo(Parcel parcel) {
        this.f1086O8oO888 = parcel.readInt();
        this.f1088Ooo = parcel.readInt();
        this.f1087O8 = (WindowManager.LayoutParams) parcel.readParcelable(WindowManager.LayoutParams.class.getClassLoader());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m1016O8oO888() {
        return this.f1086O8oO888;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1086O8oO888);
        parcel.writeInt(this.f1088Ooo);
        parcel.writeParcelable(this.f1087O8, 0);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public WindowManager.LayoutParams m1019O8() {
        return this.f1087O8;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m1020Ooo() {
        return this.f1088Ooo;
    }

    public /* synthetic */ FVDIPInfo(Parcel parcel, IL1Iii iL1Iii) {
        this(parcel);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1017O8oO888(int i7) {
        this.f1086O8oO888 = i7;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m1021Ooo(int i7) {
        this.f1088Ooo = i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1018O8oO888(WindowManager.LayoutParams layoutParams) {
        if (layoutParams != null) {
            this.f1087O8 = layoutParams;
            layoutParams.token = f1085o0o0;
        }
    }
}
