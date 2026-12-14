package com.carbit.carboxcore.entity.am;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ReceiverData implements Parcelable {
    public static final Parcelable.Creator<ReceiverData> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Intent f1186O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public PendingResultData f1187O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public ActivityInfo f1188Ooo;

    public class IL1Iii implements Parcelable.Creator<ReceiverData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ReceiverData createFromParcel(Parcel parcel) {
            return new ReceiverData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ReceiverData[] newArray(int i7) {
            return new ReceiverData[i7];
        }
    }

    public ReceiverData() {
    }

    public ReceiverData(Parcel parcel) {
        this.f1186O8oO888 = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f1188Ooo = (ActivityInfo) parcel.readParcelable(ActivityInfo.class.getClassLoader());
        this.f1187O8 = (PendingResultData) parcel.readParcelable(PendingResultData.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f1186O8oO888, i7);
        parcel.writeParcelable(this.f1188Ooo, i7);
        parcel.writeParcelable(this.f1187O8, i7);
    }
}
