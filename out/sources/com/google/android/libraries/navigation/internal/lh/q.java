package com.google.android.libraries.navigation.internal.lh;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends com.google.android.libraries.navigation.internal.d.a implements r {
    public q(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    @Override // com.google.android.libraries.navigation.internal.lh.r
    public final com.google.android.libraries.navigation.internal.lg.l e(com.google.android.libraries.navigation.internal.lg.l lVar, int i7, com.google.android.libraries.navigation.internal.lg.l lVar2) throws RemoteException {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar);
        parcelA.writeString("com.google.android.gms.googlecertificates");
        parcelA.writeInt(i7);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar2);
        Parcel parcelY = y(2, parcelA);
        IBinder strongBinder = parcelY.readStrongBinder();
        if (strongBinder == null) {
            jVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            jVar = iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lg.l ? (com.google.android.libraries.navigation.internal.lg.l) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lg.j(strongBinder);
        }
        parcelY.recycle();
        return jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lh.r
    public final com.google.android.libraries.navigation.internal.lg.l f(com.google.android.libraries.navigation.internal.lg.l lVar, int i7, com.google.android.libraries.navigation.internal.lg.l lVar2) throws RemoteException {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar);
        parcelA.writeString("com.google.android.gms.googlecertificates");
        parcelA.writeInt(i7);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar2);
        Parcel parcelY = y(3, parcelA);
        IBinder strongBinder = parcelY.readStrongBinder();
        if (strongBinder == null) {
            jVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            jVar = iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lg.l ? (com.google.android.libraries.navigation.internal.lg.l) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lg.j(strongBinder);
        }
        parcelY.recycle();
        return jVar;
    }
}
