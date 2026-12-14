package com.google.android.libraries.navigation.internal.lt;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends com.google.android.libraries.navigation.internal.d.a implements h {
    public g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.phenotype.internal.IPhenotypeService");
    }

    @Override // com.google.android.libraries.navigation.internal.lt.h
    public final void e(f fVar, String str) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, fVar);
        parcelA.writeString(str);
        z(5, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.lt.h
    public final void f(d dVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, dVar);
        z(27, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.lt.h
    public final void g(String str, b bVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, bVar);
        z(28, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.lt.h
    public final void h(f fVar, String str, String str2) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, fVar);
        parcelA.writeString(str);
        parcelA.writeString("");
        parcelA.writeString(null);
        z(11, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.lt.h
    public final void i(f fVar, String str, int i7, String[] strArr) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, fVar);
        parcelA.writeString(str);
        parcelA.writeInt(i7);
        parcelA.writeStringArray(strArr);
        parcelA.writeByteArray(null);
        z(1, parcelA);
    }
}
