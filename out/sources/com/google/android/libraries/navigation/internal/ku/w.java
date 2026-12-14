package com.google.android.libraries.navigation.internal.ku;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        boolean zS = false;
        int iE = 0;
        String strN = null;
        int iE2 = 0;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            } else if (iD == 2) {
                strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
            } else if (iD == 3) {
                iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD != 4) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new v(zS, strN, iE2, iE);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new v[i7];
    }
}
