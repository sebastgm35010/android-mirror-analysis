package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        PinConfig.Glyph glyph = null;
        int iE = 0;
        int iE2 = 0;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 2) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD == 3) {
                iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD != 4) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                glyph = (PinConfig.Glyph) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, PinConfig.Glyph.CREATOR);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new PinConfig(iE, iE2, glyph);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new PinConfig[i7];
    }
}
