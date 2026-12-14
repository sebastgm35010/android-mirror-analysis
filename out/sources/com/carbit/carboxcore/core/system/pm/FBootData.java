package com.carbit.carboxcore.core.system.pm;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class FBootData implements Parcelable {
    public static final Parcelable.Creator<FBootData> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public IBinder f1070O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public Intent f1071O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Intent f1072Ooo;

    public class IL1Iii implements Parcelable.Creator<FBootData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FBootData createFromParcel(Parcel parcel) {
            return new FBootData(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FBootData[] newArray(int i7) {
            return new FBootData[i7];
        }
    }

    public FBootData() {
    }

    private FBootData(Parcel parcel) {
        this.f1070O8oO888 = parcel.readStrongBinder();
        this.f1072Ooo = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f1071O8 = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static FBootData m983o0o0() {
        return new FBootData();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Intent m984O8oO888() {
        return this.f1071O8;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeStrongBinder(this.f1070O8oO888);
        parcel.writeParcelable(this.f1072Ooo, 0);
        parcel.writeParcelable(this.f1071O8, 0);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public IBinder m985O8() {
        return this.f1070O8oO888;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Intent m986Ooo() {
        return this.f1072Ooo;
    }

    public /* synthetic */ FBootData(Parcel parcel, IL1Iii iL1Iii) {
        this(parcel);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static FBootData m982O8oO888(IBinder iBinder, Intent intent, Intent intent2) {
        FBootData fBootDataM983o0o0 = m983o0o0();
        fBootDataM983o0o0.f1070O8oO888 = iBinder;
        fBootDataM983o0o0.f1072Ooo = intent;
        fBootDataM983o0o0.f1071O8 = intent2;
        return fBootDataM983o0o0;
    }
}
