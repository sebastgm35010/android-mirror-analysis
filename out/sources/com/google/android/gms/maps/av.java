package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* JADX INFO: loaded from: classes3.dex */
public final class av implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        StreetViewPanoramaCamera streetViewPanoramaCamera = null;
        String strN = null;
        LatLng latLng = null;
        Integer numM = null;
        StreetViewSource streetViewSource = null;
        byte bA = 0;
        byte bA2 = 0;
        byte bA3 = 0;
        byte bA4 = 0;
        byte bA5 = 0;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 2:
                    streetViewPanoramaCamera = (StreetViewPanoramaCamera) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, StreetViewPanoramaCamera.CREATOR);
                    break;
                case 3:
                    strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                    break;
                case 4:
                    latLng = (LatLng) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, LatLng.CREATOR);
                    break;
                case 5:
                    numM = com.google.android.libraries.navigation.internal.la.c.m(parcel, i7);
                    break;
                case 6:
                    bA = com.google.android.libraries.navigation.internal.la.c.a(parcel, i7);
                    break;
                case 7:
                    bA2 = com.google.android.libraries.navigation.internal.la.c.a(parcel, i7);
                    break;
                case 8:
                    bA3 = com.google.android.libraries.navigation.internal.la.c.a(parcel, i7);
                    break;
                case 9:
                    bA4 = com.google.android.libraries.navigation.internal.la.c.a(parcel, i7);
                    break;
                case 10:
                    bA5 = com.google.android.libraries.navigation.internal.la.c.a(parcel, i7);
                    break;
                case 11:
                    streetViewSource = (StreetViewSource) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, StreetViewSource.CREATOR);
                    break;
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new StreetViewPanoramaOptions(streetViewPanoramaCamera, strN, latLng, numM, bA, bA2, bA3, bA4, bA5, streetViewSource);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new StreetViewPanoramaOptions[i7];
    }
}
