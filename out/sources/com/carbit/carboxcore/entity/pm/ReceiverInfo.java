package com.carbit.carboxcore.entity.pm;

import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ReceiverInfo implements Parcelable {
    public static final Parcelable.Creator<ReceiverInfo> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ActivityInfo f1221O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public List<IntentFilter> f1222Ooo;

    public class IL1Iii implements Parcelable.Creator<ReceiverInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ReceiverInfo createFromParcel(Parcel parcel) {
            return new ReceiverInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ReceiverInfo[] newArray(int i7) {
            return new ReceiverInfo[i7];
        }
    }

    public ReceiverInfo(ActivityInfo activityInfo, List<IntentFilter> list) {
        this.f1221O8oO888 = activityInfo;
        this.f1222Ooo = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeParcelable(this.f1221O8oO888, i7);
        parcel.writeTypedList(this.f1222Ooo);
    }

    public ReceiverInfo(Parcel parcel) {
        this.f1221O8oO888 = (ActivityInfo) parcel.readParcelable(ActivityInfo.class.getClassLoader());
        this.f1222Ooo = parcel.createTypedArrayList(IntentFilter.CREATOR);
    }
}
