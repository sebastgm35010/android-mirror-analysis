package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        float fC = 0.0f;
        float fC2 = 0.0f;
        float fC3 = 0.0f;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 2) {
                fC = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
            } else if (iD == 3) {
                fC2 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
            } else if (iD != 4) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                fC3 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new StreetViewPanoramaCamera(fC, fC2, fC3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new StreetViewPanoramaCamera[i7];
    }
}
