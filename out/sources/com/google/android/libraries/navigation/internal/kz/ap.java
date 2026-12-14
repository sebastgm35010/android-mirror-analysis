package com.google.android.libraries.navigation.internal.kz;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ap extends com.google.android.libraries.navigation.internal.d.b implements aq {
    public ap() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected final boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 == 1) {
            int i9 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) com.google.android.libraries.navigation.internal.d.c.a(parcel, Bundle.CREATOR);
            enforceNoDataAvail(parcel);
            a(i9, strongBinder, bundle);
        } else if (i7 == 2) {
            parcel.readInt();
            enforceNoDataAvail(parcel);
            c();
        } else {
            if (i7 != 3) {
                return false;
            }
            int i10 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            r rVar = (r) com.google.android.libraries.navigation.internal.d.c.a(parcel, r.CREATOR);
            enforceNoDataAvail(parcel);
            b(i10, strongBinder2, rVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
