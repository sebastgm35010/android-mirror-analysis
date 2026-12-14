package com.google.android.libraries.navigation.internal.ks;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.kq.ao;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.android.libraries.navigation.internal.d.a implements q {
    public p(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.clearcut.internal.IClearcutLoggerService");
    }

    @Override // com.google.android.libraries.navigation.internal.ks.q
    public final void e(o oVar, a aVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, oVar);
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, aVar);
        d(8, parcelA);
    }

    @Override // com.google.android.libraries.navigation.internal.ks.q
    public final void f(o oVar, ao aoVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.c(parcelA, oVar);
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, aoVar);
        d(1, parcelA);
    }
}
