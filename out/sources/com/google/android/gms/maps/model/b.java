package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        BitmapDescriptor bitmapDescriptor = null;
        int iE = 0;
        IBinder iBinderJ = null;
        Float fL = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 2) {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
            } else if (iD == 3) {
                iBinderJ = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
            } else if (iD != 4) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
            } else {
                fL = com.google.android.libraries.navigation.internal.la.c.l(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        if (iBinderJ != null) {
            IInterface iInterfaceQueryLocalInterface = iBinderJ.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            bitmapDescriptor = new BitmapDescriptor(iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lg.l ? (com.google.android.libraries.navigation.internal.lg.l) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lg.j(iBinderJ));
        }
        return new Cap(iE, bitmapDescriptor, fL);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new Cap[i7];
    }
}
