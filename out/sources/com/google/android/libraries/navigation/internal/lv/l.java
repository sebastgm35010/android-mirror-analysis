package com.google.android.libraries.navigation.internal.lv;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.kz.bb;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        bb bbVar = null;
        int iE = 0;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD != 2) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                bbVar = (bb) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, bb.CREATOR);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new k(iE, bbVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new k[i7];
    }
}
