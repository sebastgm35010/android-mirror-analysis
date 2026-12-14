package com.google.android.libraries.navigation.internal.kz;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        Bundle bundleI = null;
        t tVar = null;
        int iE = 0;
        com.google.android.libraries.navigation.internal.ku.d[] dVarArr = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                bundleI = com.google.android.libraries.navigation.internal.la.c.i(parcel, i7);
            } else if (iD == 2) {
                dVarArr = (com.google.android.libraries.navigation.internal.ku.d[]) com.google.android.libraries.navigation.internal.la.c.v(parcel, i7, com.google.android.libraries.navigation.internal.ku.d.CREATOR);
            } else if (iD == 3) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD != 4) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                tVar = (t) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, t.CREATOR);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new r(bundleI, dVarArr, iE, tVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new r[i7];
    }
}
