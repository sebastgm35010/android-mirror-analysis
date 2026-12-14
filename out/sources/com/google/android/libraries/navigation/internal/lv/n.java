package com.google.android.libraries.navigation.internal.lv;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.kz.bd;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        com.google.android.libraries.navigation.internal.ku.a aVar = null;
        int iE = 0;
        bd bdVar = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD == 2) {
                aVar = (com.google.android.libraries.navigation.internal.ku.a) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, com.google.android.libraries.navigation.internal.ku.a.CREATOR);
            } else if (iD != 3) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                bdVar = (bd) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, bd.CREATOR);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new m(iE, aVar, bdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new m[i7];
    }
}
