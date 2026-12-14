package com.google.android.libraries.navigation.internal.lv;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        ArrayList arrayListO = null;
        String strN = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                arrayListO = com.google.android.libraries.navigation.internal.la.c.o(parcel, i7);
            } else if (iD != 2) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new h(arrayListO, strN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new h[i7];
    }
}
