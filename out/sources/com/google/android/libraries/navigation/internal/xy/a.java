package com.google.android.libraries.navigation.internal.xy;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.d.a implements c {
    public a(IBinder iBinder) {
        super(iBinder, "com.google.ar.imp.view.ipc.aidl.ILoaderService");
    }

    @Override // com.google.android.libraries.navigation.internal.xy.c
    public final void close() throws RemoteException {
        z(2, a());
    }

    @Override // com.google.android.libraries.navigation.internal.xy.c
    public final void create(ParcelFileDescriptor parcelFileDescriptor, String str) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.libraries.navigation.internal.d.c.b(parcelA, parcelFileDescriptor);
        parcelA.writeString(str);
        z(1, parcelA);
    }
}
