package com.carbit.carboxcore.entity.am;

import android.app.ActivityManager;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RunningServiceInfo implements Parcelable {
    public static final Parcelable.Creator<RunningServiceInfo> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final List<ActivityManager.RunningServiceInfo> f1190O8oO888;

    public class IL1Iii implements Parcelable.Creator<RunningServiceInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public RunningServiceInfo createFromParcel(Parcel parcel) {
            return new RunningServiceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public RunningServiceInfo[] newArray(int i7) {
            return new RunningServiceInfo[i7];
        }
    }

    public RunningServiceInfo() {
        this.f1190O8oO888 = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeTypedList(this.f1190O8oO888);
    }

    public RunningServiceInfo(Parcel parcel) {
        this.f1190O8oO888 = parcel.createTypedArrayList(ActivityManager.RunningServiceInfo.CREATOR);
    }
}
