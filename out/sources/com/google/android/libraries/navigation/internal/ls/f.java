package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        byte[] bArrT = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            if (com.google.android.libraries.navigation.internal.la.c.d(i7) != 2) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                bArrT = com.google.android.libraries.navigation.internal.la.c.t(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new e(bArrT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new e[i7];
    }
}
