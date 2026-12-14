package com.carbit.carboxcore.entity;

import android.app.job.JobInfo;
import android.app.job.JobService;
import android.content.pm.ServiceInfo;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class JobRecord implements Parcelable {
    public static final Parcelable.Creator<JobRecord> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public JobInfo f1169O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public JobService f1170O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public ServiceInfo f1171Ooo;

    public class IL1Iii implements Parcelable.Creator<JobRecord> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public JobRecord createFromParcel(Parcel parcel) {
            return new JobRecord(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public JobRecord[] newArray(int i7) {
            return new JobRecord[i7];
        }
    }

    public JobRecord() {
    }

    public JobRecord(Parcel parcel) {
        this.f1169O8oO888 = (JobInfo) parcel.readParcelable(JobInfo.class.getClassLoader());
        this.f1171Ooo = (ServiceInfo) parcel.readParcelable(ServiceInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f1169O8oO888, i7);
        parcel.writeParcelable(this.f1171Ooo, i7);
    }
}
