package com.carbit.carboxcore.entity.pm;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class InstalledPackage implements Parcelable {
    public static final Parcelable.Creator<InstalledPackage> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1219O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String f1220Ooo;

    public class IL1Iii implements Parcelable.Creator<InstalledPackage> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InstalledPackage createFromParcel(Parcel parcel) {
            return new InstalledPackage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InstalledPackage[] newArray(int i7) {
            return new InstalledPackage[i7];
        }
    }

    public InstalledPackage() {
    }

    public InstalledPackage(Parcel parcel) {
        this.f1219O8oO888 = parcel.readInt();
        this.f1220Ooo = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f1220Ooo, ((InstalledPackage) obj).f1220Ooo);
    }

    public int hashCode() {
        return Objects.hash(this.f1220Ooo);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1219O8oO888);
        parcel.writeString(this.f1220Ooo);
    }

    public InstalledPackage(String str) {
        this.f1220Ooo = str;
    }
}
