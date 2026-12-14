package com.google.android.libraries.navigation.internal.lm;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        ae[] aeVarArr = null;
        long jH = 0;
        int iE = 1;
        int iE2 = 1;
        int iE3 = 1000;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 1:
                    iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 2:
                    iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 3:
                    jH = com.google.android.libraries.navigation.internal.la.c.h(parcel, i7);
                    break;
                case 4:
                    iE3 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 5:
                    aeVarArr = (ae[]) com.google.android.libraries.navigation.internal.la.c.v(parcel, i7, ae.CREATOR);
                    break;
                case 6:
                    com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new v(iE3, iE, iE2, jH, aeVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new v[i7];
    }
}
