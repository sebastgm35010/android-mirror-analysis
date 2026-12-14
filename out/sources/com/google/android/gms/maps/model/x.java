package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        StreetViewPanoramaLink[] streetViewPanoramaLinkArr = null;
        LatLng latLng = null;
        String strN = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 2) {
                streetViewPanoramaLinkArr = (StreetViewPanoramaLink[]) com.google.android.libraries.navigation.internal.la.c.v(parcel, i7, StreetViewPanoramaLink.CREATOR);
            } else if (iD == 3) {
                latLng = (LatLng) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, LatLng.CREATOR);
            } else if (iD != 4) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new StreetViewPanoramaLocation(streetViewPanoramaLinkArr, latLng, strN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new StreetViewPanoramaLocation[i7];
    }
}
