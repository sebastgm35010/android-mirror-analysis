package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        IBinder iBinderJ = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            if (com.google.android.libraries.navigation.internal.la.c.d(i7) != 2) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                iBinderJ = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new StampStyle(iBinderJ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new StampStyle[i7];
    }
}
