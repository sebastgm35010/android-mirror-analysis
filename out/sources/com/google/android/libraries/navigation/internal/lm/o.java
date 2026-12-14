package com.google.android.libraries.navigation.internal.lm;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o extends com.google.android.libraries.navigation.internal.d.b implements p {
    public o() {
        super("com.google.android.gms.location.IDeviceOrientationListener");
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected final boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 != 1) {
            return false;
        }
        f fVar = (f) com.google.android.libraries.navigation.internal.d.c.a(parcel, f.CREATOR);
        enforceNoDataAvail(parcel);
        e(fVar);
        return true;
    }
}
