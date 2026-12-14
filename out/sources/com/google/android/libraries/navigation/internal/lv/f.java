package com.google.android.libraries.navigation.internal.lv;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.d.a implements g {
    public f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.libraries.navigation.internal.lv.g
    public final void e(k kVar, e eVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, kVar);
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, eVar);
        z(12, parcelA);
    }
}
