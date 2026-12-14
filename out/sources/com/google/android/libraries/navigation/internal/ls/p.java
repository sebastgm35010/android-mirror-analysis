package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements Parcelable.Creator {
    public static boolean a(int i7) {
        return i7 == 0;
    }

    public static boolean b(Object obj) {
        return obj == null;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        boolean zS = false;
        int iE = 0;
        int iE2 = 0;
        String strN = null;
        String strN2 = null;
        byte[] bArrT = null;
        double dB = 0.0d;
        long jH = 0;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 2:
                    strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                    break;
                case 3:
                    jH = com.google.android.libraries.navigation.internal.la.c.h(parcel, i7);
                    break;
                case 4:
                    zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 5:
                    dB = com.google.android.libraries.navigation.internal.la.c.b(parcel, i7);
                    break;
                case 6:
                    strN2 = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                    break;
                case 7:
                    bArrT = com.google.android.libraries.navigation.internal.la.c.t(parcel, i7);
                    break;
                case 8:
                    iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 9:
                    iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new o(strN, jH, zS, dB, strN2, bArrT, iE, iE2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new o[i7];
    }
}
