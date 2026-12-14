package com.google.android.libraries.navigation.internal.kz;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends com.google.android.libraries.navigation.internal.d.a implements ao {
    public am(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ao
    public final int b() throws RemoteException {
        Parcel parcelY = y(2, a());
        int i7 = parcelY.readInt();
        parcelY.recycle();
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ao
    public final com.google.android.libraries.navigation.internal.lg.l c() throws RemoteException {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        Parcel parcelY = y(1, a());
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
