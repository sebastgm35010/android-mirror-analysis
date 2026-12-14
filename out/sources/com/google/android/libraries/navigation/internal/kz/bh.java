package com.google.android.libraries.navigation.internal.kz;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class bh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        int iE = 0;
        boolean zS = false;
        boolean zS2 = false;
        int iE2 = 0;
        int iE3 = 0;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD == 2) {
                zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            } else if (iD == 3) {
                zS2 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            } else if (iD == 4) {
                iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD != 5) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                iE3 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new bg(iE, zS, zS2, iE2, iE3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new bg[i7];
    }
}
