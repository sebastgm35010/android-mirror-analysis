package com.google.android.libraries.navigation.internal.ln;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        com.google.android.libraries.navigation.internal.kv.ac acVar = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            if (com.google.android.libraries.navigation.internal.la.c.d(i7) != 1) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                acVar = (com.google.android.libraries.navigation.internal.kv.ac) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, com.google.android.libraries.navigation.internal.kv.ac.CREATOR);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new f(acVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new f[i7];
    }
}
