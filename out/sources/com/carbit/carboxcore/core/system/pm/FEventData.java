package com.carbit.carboxcore.core.system.pm;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class FEventData implements Parcelable {
    public static final Parcelable.Creator<FEventData> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f1073O8oO888 = 1;

    public class IL1Iii implements Parcelable.Creator<FEventData> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FEventData createFromParcel(Parcel parcel) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public FEventData[] newArray(int i7) {
            return new FEventData[i7];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
