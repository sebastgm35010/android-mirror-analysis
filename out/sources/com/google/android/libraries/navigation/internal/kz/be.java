package com.google.android.libraries.navigation.internal.kz;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class be implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        int iE = 0;
        boolean zS = false;
        boolean zS2 = false;
        IBinder iBinderJ = null;
        com.google.android.libraries.navigation.internal.ku.a aVar = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD == 2) {
                iBinderJ = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
            } else if (iD == 3) {
                aVar = (com.google.android.libraries.navigation.internal.ku.a) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, com.google.android.libraries.navigation.internal.ku.a.CREATOR);
            } else if (iD == 4) {
                zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            } else if (iD != 5) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                zS2 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new bd(iE, iBinderJ, aVar, zS, zS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new bd[i7];
    }
}
