package com.google.android.libraries.navigation.internal.lx;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        int iE = 0;
        boolean zS = false;
        int iE2 = 0;
        boolean zS2 = false;
        ArrayList arrayListO = null;
        String strN = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 2:
                    iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 3:
                    zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 4:
                    arrayListO = com.google.android.libraries.navigation.internal.la.c.o(parcel, i7);
                    break;
                case 5:
                    iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 6:
                    strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                    break;
                case 7:
                    zS2 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new x(iE, zS, arrayListO, iE2, strN, zS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new x[i7];
    }
}
