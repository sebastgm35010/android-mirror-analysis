package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        String strN = null;
        byte[] bArrT = null;
        byte[][] bArrX = null;
        byte[][] bArrX2 = null;
        byte[][] bArrX3 = null;
        byte[][] bArrX4 = null;
        int[] iArrU = null;
        byte[][] bArrX5 = null;
        int[] iArrU2 = null;
        byte[][] bArrX6 = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 2:
                    strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                    break;
                case 3:
                    bArrT = com.google.android.libraries.navigation.internal.la.c.t(parcel, i7);
                    break;
                case 4:
                    bArrX = com.google.android.libraries.navigation.internal.la.c.x(parcel, i7);
                    break;
                case 5:
                    bArrX2 = com.google.android.libraries.navigation.internal.la.c.x(parcel, i7);
                    break;
                case 6:
                    bArrX3 = com.google.android.libraries.navigation.internal.la.c.x(parcel, i7);
                    break;
                case 7:
                    bArrX4 = com.google.android.libraries.navigation.internal.la.c.x(parcel, i7);
                    break;
                case 8:
                    iArrU = com.google.android.libraries.navigation.internal.la.c.u(parcel, i7);
                    break;
                case 9:
                    bArrX5 = com.google.android.libraries.navigation.internal.la.c.x(parcel, i7);
                    break;
                case 10:
                    iArrU2 = com.google.android.libraries.navigation.internal.la.c.u(parcel, i7);
                    break;
                case 11:
                    bArrX6 = com.google.android.libraries.navigation.internal.la.c.x(parcel, i7);
                    break;
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new l(strN, bArrT, bArrX, bArrX2, bArrX3, bArrX4, iArrU, bArrX5, iArrU2, bArrX6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new l[i7];
    }
}
