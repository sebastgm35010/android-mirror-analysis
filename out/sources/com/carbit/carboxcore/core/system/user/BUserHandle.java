package com.carbit.carboxcore.core.system.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class BUserHandle implements Parcelable {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int f1154O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final BUserHandle f1151Ooo = new BUserHandle(-1);

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static final BUserHandle f1150O8 = new BUserHandle(-2);

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    @Deprecated
    public static final BUserHandle f1152o0o0 = new BUserHandle(0);

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static final BUserHandle f1153oO = new BUserHandle(0);
    public static final Parcelable.Creator<BUserHandle> CREATOR = new IL1Iii();

    public class IL1Iii implements Parcelable.Creator<BUserHandle> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BUserHandle createFromParcel(Parcel parcel) {
            return new BUserHandle(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BUserHandle[] newArray(int i7) {
            return new BUserHandle[i7];
        }
    }

    public BUserHandle(int i7) {
        this.f1154O8oO888 = i7;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int m1186O8oO888(int i7) {
        return i7 % 100000;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static int m1188Ooo(int i7) {
        return i7 / 100000;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        try {
            return (obj instanceof BUserHandle) && this.f1154O8oO888 == ((BUserHandle) obj).f1154O8oO888;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public int hashCode() {
        return this.f1154O8oO888;
    }

    @NonNull
    public String toString() {
        return "UserHandle{" + this.f1154O8oO888 + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1154O8oO888);
    }

    public BUserHandle(Parcel parcel) {
        this.f1154O8oO888 = parcel.readInt();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int m1187O8oO888(int i7, int i8) {
        return (i7 * 100000) + (i8 % 100000);
    }
}
