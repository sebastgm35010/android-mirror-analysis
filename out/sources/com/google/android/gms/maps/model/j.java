package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        boolean zS = false;
        boolean zS2 = false;
        float fC = 0.0f;
        float fC2 = 0.0f;
        float fC3 = 0.0f;
        float fC4 = 0.0f;
        float fC5 = 0.0f;
        float fC6 = 0.0f;
        float fC7 = 0.0f;
        IBinder iBinderJ = null;
        LatLng latLng = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 2:
                    iBinderJ = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
                    break;
                case 3:
                    latLng = (LatLng) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, LatLng.CREATOR);
                    break;
                case 4:
                    fC = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 5:
                    fC2 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 6:
                    latLngBounds = (LatLngBounds) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, LatLngBounds.CREATOR);
                    break;
                case 7:
                    fC3 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 8:
                    fC4 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 9:
                    zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 10:
                    fC5 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 11:
                    fC6 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 12:
                    fC7 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 13:
                    zS2 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new GroundOverlayOptions(iBinderJ, latLng, fC, fC2, latLngBounds, fC3, fC4, zS, fC5, fC6, fC7, zS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new GroundOverlayOptions[i7];
    }
}
