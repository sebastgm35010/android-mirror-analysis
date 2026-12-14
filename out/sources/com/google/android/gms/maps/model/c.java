package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        LatLng latLng = null;
        ArrayList arrayListP = null;
        int iE = 0;
        int iE2 = 0;
        boolean zS = false;
        boolean zS2 = false;
        float fC = 0.0f;
        float fC2 = 0.0f;
        double dB = 0.0d;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 2:
                    latLng = (LatLng) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, LatLng.CREATOR);
                    break;
                case 3:
                    dB = com.google.android.libraries.navigation.internal.la.c.b(parcel, i7);
                    break;
                case 4:
                    fC = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 5:
                    iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 6:
                    iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 7:
                    fC2 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 8:
                    zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 9:
                    zS2 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 10:
                    arrayListP = com.google.android.libraries.navigation.internal.la.c.p(parcel, i7, PatternItem.CREATOR);
                    break;
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new CircleOptions(latLng, dB, fC, iE, iE2, fC2, zS, zS2, arrayListP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new CircleOptions[i7];
    }
}
