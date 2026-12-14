package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
final class zzau extends zzj {
    public static final Parcelable.Creator<zzau> CREATOR = new zzat();

    zzau(int i7, int i8) {
        super(i7, i8);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(zzb());
        parcel.writeInt(zza());
    }
}
