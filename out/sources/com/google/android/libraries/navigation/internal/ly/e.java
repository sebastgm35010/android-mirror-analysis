package com.google.android.libraries.navigation.internal.ly;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.google.android.libraries.navigation.internal.d.a implements f {
    public e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.usagereporting.internal.IUsageReportingService");
    }

    @Override // com.google.android.libraries.navigation.internal.ly.f
    public final void e(b bVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, bVar);
        z(2, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.ly.f
    public final void f(d dVar, b bVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, dVar);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, bVar);
        z(4, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.ly.f
    public final void g(d dVar, b bVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, dVar);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, bVar);
        z(5, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.ly.f
    public final void h(d dVar, b bVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, dVar);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, bVar);
        z(10, parcelA);
    }
}
