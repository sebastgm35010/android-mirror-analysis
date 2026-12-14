package com.google.android.libraries.navigation.internal.ln;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends com.google.android.libraries.navigation.internal.d.a implements l {
    public k(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.libraries.navigation.internal.ln.l
    public final void e(ai aiVar, com.google.android.libraries.navigation.internal.lm.z zVar, com.google.android.libraries.navigation.internal.kw.al alVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, aiVar);
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, zVar);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, alVar);
        z(88, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.ln.l
    public final void f(PendingIntent pendingIntent) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, pendingIntent);
        z(6, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.ln.l
    public final void g(ai aiVar, com.google.android.libraries.navigation.internal.kw.al alVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, aiVar);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, alVar);
        z(89, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.ln.l
    public final void h(d dVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, dVar);
        z(75, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.ln.l
    public final void i(am amVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, amVar);
        z(59, parcelA);
    }
}
