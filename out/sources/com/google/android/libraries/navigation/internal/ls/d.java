package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        long jH = 0;
        String strN = null;
        String strN2 = null;
        a[] aVarArr = null;
        byte[] bArrT = null;
        boolean zS = false;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 2:
                    strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                    break;
                case 3:
                    strN2 = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                    break;
                case 4:
                    aVarArr = (a[]) com.google.android.libraries.navigation.internal.la.c.v(parcel, i7, a.CREATOR);
                    break;
                case 5:
                    zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 6:
                    bArrT = com.google.android.libraries.navigation.internal.la.c.t(parcel, i7);
                    break;
                case 7:
                    jH = com.google.android.libraries.navigation.internal.la.c.h(parcel, i7);
                    break;
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new c(strN, strN2, aVarArr, zS, bArrT, jH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new c[i7];
    }
}
