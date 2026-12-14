package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        Integer numM = null;
        Integer numM2 = null;
        Float fL = null;
        Float fL2 = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                numM = com.google.android.libraries.navigation.internal.la.c.m(parcel, i7);
            } else if (iD == 2) {
                numM2 = com.google.android.libraries.navigation.internal.la.c.m(parcel, i7);
            } else if (iD == 3) {
                fL = com.google.android.libraries.navigation.internal.la.c.l(parcel, i7);
            } else if (iD != 4) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                fL2 = com.google.android.libraries.navigation.internal.la.c.l(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new FeatureStyle(numM, numM2, fL, fL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new FeatureStyle[i7];
    }
}
