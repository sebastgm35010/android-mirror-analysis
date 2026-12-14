package com.google.android.libraries.navigation.internal.lm;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        ArrayList arrayListP = null;
        Bundle bundleI = null;
        int iE = 0;
        long jH = 0;
        long jH2 = 0;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                arrayListP = com.google.android.libraries.navigation.internal.la.c.p(parcel, i7, d.CREATOR);
            } else if (iD == 2) {
                jH = com.google.android.libraries.navigation.internal.la.c.h(parcel, i7);
            } else if (iD == 3) {
                jH2 = com.google.android.libraries.navigation.internal.la.c.h(parcel, i7);
            } else if (iD == 4) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD != 5) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                bundleI = com.google.android.libraries.navigation.internal.la.c.i(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new b(arrayListP, jH, jH2, iE, bundleI);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new b[i7];
    }
}
