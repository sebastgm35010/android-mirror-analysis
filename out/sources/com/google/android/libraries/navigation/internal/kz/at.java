package com.google.android.libraries.navigation.internal.kz;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class at extends com.google.android.libraries.navigation.internal.d.a implements au {
    public at(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.libraries.navigation.internal.kz.au
    public final com.google.android.libraries.navigation.internal.ku.v e(com.google.android.libraries.navigation.internal.ku.t tVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, tVar);
        Parcel parcelY = y(6, parcelA);
        com.google.android.libraries.navigation.internal.ku.v vVar = (com.google.android.libraries.navigation.internal.ku.v) com.google.android.libraries.navigation.internal.d.c.a(parcelY, com.google.android.libraries.navigation.internal.ku.v.CREATOR);
        parcelY.recycle();
        return vVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.au
    public final boolean f(com.google.android.libraries.navigation.internal.ku.x xVar, com.google.android.libraries.navigation.internal.lg.l lVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, xVar);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar);
        Parcel parcelY = y(5, parcelA);
        boolean zD = com.google.android.libraries.navigation.internal.d.c.d(parcelY);
        parcelY.recycle();
        return zD;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.au
    public final boolean g() throws RemoteException {
        Parcel parcelY = y(7, a());
        boolean zD = com.google.android.libraries.navigation.internal.d.c.d(parcelY);
        parcelY.recycle();
        return zD;
    }
}
