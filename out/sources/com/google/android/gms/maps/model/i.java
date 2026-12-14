package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        int iE = 0;
        String strN = null;
        IBinder iBinderJ = null;
        int iE2 = 0;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 2) {
                strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
            } else if (iD == 3) {
                iBinderJ = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
            } else if (iD == 4) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD != 5) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new PinConfig.Glyph(strN, iBinderJ, iE, iE2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new PinConfig.Glyph[i7];
    }
}
