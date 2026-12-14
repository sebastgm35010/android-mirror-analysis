package com.google.android.libraries.navigation.internal.lh;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends com.google.android.libraries.navigation.internal.d.a implements p {
    public o(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    @Override // com.google.android.libraries.navigation.internal.lh.p
    public final int e() throws RemoteException {
        Parcel parcelY = y(6, a());
        int i7 = parcelY.readInt();
        parcelY.recycle();
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.lh.p
    public final com.google.android.libraries.navigation.internal.lg.l f(com.google.android.libraries.navigation.internal.lg.l lVar, int i7) throws RemoteException {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar);
        parcelA.writeString("com.google.android.gms.googlecertificates");
        parcelA.writeInt(i7);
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

    @Override // com.google.android.libraries.navigation.internal.lh.p
    public final com.google.android.libraries.navigation.internal.lg.l g(com.google.android.libraries.navigation.internal.lg.l lVar, int i7, com.google.android.libraries.navigation.internal.lg.l lVar2) throws RemoteException {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar);
        parcelA.writeString("com.google.android.gms.googlecertificates");
        parcelA.writeInt(i7);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar2);
        Parcel parcelY = y(8, parcelA);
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

    @Override // com.google.android.libraries.navigation.internal.lh.p
    public final com.google.android.libraries.navigation.internal.lg.l h(com.google.android.libraries.navigation.internal.lg.l lVar, int i7) throws RemoteException {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar);
        parcelA.writeString("com.google.android.gms.googlecertificates");
        parcelA.writeInt(i7);
        Parcel parcelY = y(4, parcelA);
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

    @Override // com.google.android.libraries.navigation.internal.lh.p
    public final int i(com.google.android.libraries.navigation.internal.lg.l lVar, boolean z6) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar);
        parcelA.writeString("com.google.android.gms.googlecertificates");
        parcelA.writeInt(z6 ? 1 : 0);
        Parcel parcelY = y(3, parcelA);
        int i7 = parcelY.readInt();
        parcelY.recycle();
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.lh.p
    public final int j(com.google.android.libraries.navigation.internal.lg.l lVar, boolean z6) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar);
        parcelA.writeString("com.google.android.gms.googlecertificates");
        parcelA.writeInt(z6 ? 1 : 0);
        Parcel parcelY = y(5, parcelA);
        int i7 = parcelY.readInt();
        parcelY.recycle();
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.lh.p
    public final com.google.android.libraries.navigation.internal.lg.l k(com.google.android.libraries.navigation.internal.lg.l lVar, boolean z6, long j7) throws RemoteException {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, lVar);
        parcelA.writeString("com.google.android.gms.googlecertificates");
        parcelA.writeInt(z6 ? 1 : 0);
        parcelA.writeLong(j7);
        Parcel parcelY = y(7, parcelA);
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
