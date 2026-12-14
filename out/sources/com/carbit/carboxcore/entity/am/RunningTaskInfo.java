package com.carbit.carboxcore.entity.am;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class RunningTaskInfo implements Parcelable {
    public static final Parcelable.Creator<RunningTaskInfo> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1191O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public ComponentName f1192O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Intent f1193Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public ComponentName f1194o0o0;

    public class IL1Iii implements Parcelable.Creator<RunningTaskInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public RunningTaskInfo createFromParcel(Parcel parcel) {
            return new RunningTaskInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public RunningTaskInfo[] newArray(int i7) {
            return new RunningTaskInfo[i7];
        }
    }

    public RunningTaskInfo() {
    }

    public RunningTaskInfo(int i7, Intent intent, ComponentName componentName, ComponentName componentName2) {
        this.f1191O8oO888 = i7;
        this.f1193Ooo = intent;
        this.f1192O8 = componentName;
        this.f1194o0o0 = componentName2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1191O8oO888);
        parcel.writeParcelable(this.f1193Ooo, i7);
        parcel.writeParcelable(this.f1192O8, i7);
        parcel.writeParcelable(this.f1194o0o0, i7);
    }

    public RunningTaskInfo(Parcel parcel) {
        this.f1191O8oO888 = parcel.readInt();
        this.f1193Ooo = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f1192O8 = (ComponentName) parcel.readParcelable(ComponentName.class.getClassLoader());
        this.f1194o0o0 = (ComponentName) parcel.readParcelable(ComponentName.class.getClassLoader());
    }
}
