package com.google.android.libraries.navigation.internal.kq;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class ap implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        com.google.android.libraries.navigation.internal.ks.y yVar = null;
        byte[] bArrT = null;
        int[] iArrU = null;
        String[] strArrW = null;
        int[] iArrU2 = null;
        byte[][] bArrX = null;
        com.google.android.libraries.navigation.internal.ls.l[] lVarArr = null;
        com.google.android.libraries.navigation.internal.ks.w wVar = null;
        String[] strArrW2 = null;
        com.google.android.libraries.navigation.internal.ks.j jVar = null;
        int iE = 0;
        boolean zS = true;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 2:
                    yVar = (com.google.android.libraries.navigation.internal.ks.y) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, com.google.android.libraries.navigation.internal.ks.y.CREATOR);
                    break;
                case 3:
                    bArrT = com.google.android.libraries.navigation.internal.la.c.t(parcel, i7);
                    break;
                case 4:
                    iArrU = com.google.android.libraries.navigation.internal.la.c.u(parcel, i7);
                    break;
                case 5:
                    strArrW = com.google.android.libraries.navigation.internal.la.c.w(parcel, i7);
                    break;
                case 6:
                    iArrU2 = com.google.android.libraries.navigation.internal.la.c.u(parcel, i7);
                    break;
                case 7:
                    bArrX = com.google.android.libraries.navigation.internal.la.c.x(parcel, i7);
                    break;
                case 8:
                    zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 9:
                    lVarArr = (com.google.android.libraries.navigation.internal.ls.l[]) com.google.android.libraries.navigation.internal.la.c.v(parcel, i7, com.google.android.libraries.navigation.internal.ls.l.CREATOR);
                    break;
                case 10:
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
                case 11:
                    wVar = (com.google.android.libraries.navigation.internal.ks.w) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, com.google.android.libraries.navigation.internal.ks.w.CREATOR);
                    break;
                case 12:
                    strArrW2 = com.google.android.libraries.navigation.internal.la.c.w(parcel, i7);
                    break;
                case 13:
                    iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 14:
                    jVar = (com.google.android.libraries.navigation.internal.ks.j) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, com.google.android.libraries.navigation.internal.ks.j.CREATOR);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new ao(yVar, bArrT, iArrU, strArrW, iArrU2, bArrX, zS, lVarArr, wVar, strArrW2, iE, jVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new ao[i7];
    }
}
