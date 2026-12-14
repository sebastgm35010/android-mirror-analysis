package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class aa implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        StampStyle stampStyle = null;
        int iE = 0;
        int iE2 = 0;
        boolean zS = false;
        float fC = 0.0f;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 2) {
                fC = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
            } else if (iD == 3) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD == 4) {
                iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD == 5) {
                zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            } else if (iD != 6) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                stampStyle = (StampStyle) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, StampStyle.CREATOR);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new StrokeStyle(fC, iE, iE2, zS, stampStyle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new StrokeStyle[i7];
    }
}
