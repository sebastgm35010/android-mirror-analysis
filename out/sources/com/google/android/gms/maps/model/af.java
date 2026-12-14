package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class af implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        float fC = 0.0f;
        boolean zS = false;
        boolean zS2 = true;
        float fC2 = 0.0f;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 2) {
                com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
            } else if (iD == 3) {
                zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            } else if (iD == 4) {
                fC = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
            } else if (iD == 5) {
                zS2 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            } else if (iD != 6) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                fC2 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new TileOverlayOptions(zS, fC, zS2, fC2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new TileOverlayOptions[i7];
    }
}
