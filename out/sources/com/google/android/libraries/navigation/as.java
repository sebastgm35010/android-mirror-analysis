package com.google.android.libraries.navigation;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
final class as implements Parcelable.Creator {
    public static final SpeedAlertOptions a(Parcel parcel) {
        try {
            return new SpeedAlertOptions(parcel.readFloat(), parcel.readFloat(), parcel.readDouble());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public static final SpeedAlertOptions[] b(int i7) {
        try {
            return new SpeedAlertOptions[i7];
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i7) {
        return b(i7);
    }
}
