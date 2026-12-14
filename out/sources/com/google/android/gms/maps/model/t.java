package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        ArrayList arrayListP = null;
        Cap cap = null;
        Cap cap2 = null;
        ArrayList arrayListP2 = null;
        ArrayList arrayListP3 = null;
        int iE = 0;
        boolean zS = false;
        boolean zS2 = false;
        boolean zS3 = false;
        int iE2 = 0;
        float fC = 0.0f;
        float fC2 = 0.0f;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 2:
                    arrayListP = com.google.android.libraries.navigation.internal.la.c.p(parcel, i7, LatLng.CREATOR);
                    break;
                case 3:
                    fC = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 4:
                    iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 5:
                    fC2 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                    break;
                case 6:
                    zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 7:
                    zS2 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 8:
                    zS3 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 9:
                    cap = (Cap) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, Cap.CREATOR);
                    break;
                case 10:
                    cap2 = (Cap) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, Cap.CREATOR);
                    break;
                case 11:
                    iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 12:
                    arrayListP2 = com.google.android.libraries.navigation.internal.la.c.p(parcel, i7, PatternItem.CREATOR);
                    break;
                case 13:
                    arrayListP3 = com.google.android.libraries.navigation.internal.la.c.p(parcel, i7, StyleSpan.CREATOR);
                    break;
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new PolylineOptions(arrayListP, fC, iE, fC2, zS, zS2, zS3, cap, cap2, iE2, arrayListP2, arrayListP3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new PolylineOptions[i7];
    }
}
