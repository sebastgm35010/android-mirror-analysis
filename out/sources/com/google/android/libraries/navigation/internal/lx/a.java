package com.google.android.libraries.navigation.internal.lx;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        String strN = null;
        byte[] bArrT = null;
        ArrayList arrayList = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
            } else if (iD == 2) {
                bArrT = com.google.android.libraries.navigation.internal.la.c.t(parcel, i7);
            } else if (iD != 3) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                int iF = com.google.android.libraries.navigation.internal.la.c.f(parcel, i7);
                int iDataPosition = parcel.dataPosition();
                if (iF == 0) {
                    arrayList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    int i8 = parcel.readInt();
                    for (int i9 = 0; i9 < i8; i9++) {
                        arrayList2.add(Integer.valueOf(parcel.readInt()));
                    }
                    parcel.setDataPosition(iDataPosition + iF);
                    arrayList = arrayList2;
                }
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new b(strN, bArrT, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new b[i7];
    }
}
