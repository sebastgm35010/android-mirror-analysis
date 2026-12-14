package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        boolean zS = false;
        String strN = null;
        String strN2 = null;
        o oVar = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 2) {
                strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
            } else if (iD == 3) {
                strN2 = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
            } else if (iD == 4) {
                oVar = (o) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, o.CREATOR);
            } else if (iD != 5) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new q(strN, strN2, oVar, zS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new q[i7];
    }
}
