package com.carbit.carboxcore.entity.pm;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class InstallOption implements Parcelable {
    public static final Parcelable.Creator<InstallOption> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1210O8oO888;

    public class IL1Iii implements Parcelable.Creator<InstallOption> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InstallOption createFromParcel(Parcel parcel) {
            return new InstallOption(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InstallOption[] newArray(int i7) {
            return new InstallOption[i7];
        }
    }

    public InstallOption() {
        this.f1210O8oO888 = 0;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static InstallOption m1233O8oO888() {
        InstallOption installOption = new InstallOption();
        installOption.f1210O8oO888 |= 2;
        return installOption;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static InstallOption m1234Ooo() {
        InstallOption installOption = new InstallOption();
        installOption.f1210O8oO888 |= 1;
        return installOption;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1210O8oO888);
    }

    public InstallOption(Parcel parcel) {
        this.f1210O8oO888 = 0;
        this.f1210O8oO888 = parcel.readInt();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m1235O8oO888(int i7) {
        return (i7 & this.f1210O8oO888) != 0;
    }
}
