package com.carbit.carboxcore.entity.pm;

import android.os.Parcel;
import android.os.Parcelable;
import com.carbit.carbox.CBCore.x.LlLLL;

/* JADX INFO: loaded from: classes.dex */
public class InstallResult implements Parcelable {
    public static final Parcelable.Creator<InstallResult> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean f1211O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public String f1212O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String f1213Ooo;

    public class IL1Iii implements Parcelable.Creator<InstallResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InstallResult createFromParcel(Parcel parcel) {
            return new InstallResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InstallResult[] newArray(int i7) {
            return new InstallResult[i7];
        }
    }

    public InstallResult() {
        this.f1211O8oO888 = true;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public InstallResult m1238O8oO888(String str) {
        this.f1212O8 = str;
        this.f1211O8oO888 = false;
        LlLLL.m693O8oO888("InstallResult", str);
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeByte(this.f1211O8oO888 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f1213Ooo);
        parcel.writeString(this.f1212O8);
    }

    public InstallResult(Parcel parcel) {
        this.f1211O8oO888 = true;
        this.f1211O8oO888 = parcel.readByte() != 0;
        this.f1213Ooo = parcel.readString();
        this.f1212O8 = parcel.readString();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public InstallResult m1239O8oO888(String str, String str2) {
        this.f1212O8 = str2;
        this.f1211O8oO888 = false;
        this.f1213Ooo = str;
        LlLLL.m693O8oO888("InstallResult", str2);
        return this;
    }
}
