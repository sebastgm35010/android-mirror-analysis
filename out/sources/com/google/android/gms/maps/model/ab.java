package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class ab implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        double dB = 0.0d;
        StrokeStyle strokeStyle = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 2) {
                strokeStyle = (StrokeStyle) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, StrokeStyle.CREATOR);
            } else if (iD != 3) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                dB = com.google.android.libraries.navigation.internal.la.c.b(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new StyleSpan(strokeStyle, dB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new StyleSpan[i7];
    }
}
