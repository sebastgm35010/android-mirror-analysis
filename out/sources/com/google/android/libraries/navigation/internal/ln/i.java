package com.google.android.libraries.navigation.internal.ln;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends com.google.android.libraries.navigation.internal.d.b implements j {
    public i() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected final boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 == 1) {
            f fVar = (f) com.google.android.libraries.navigation.internal.d.c.a(parcel, f.CREATOR);
            enforceNoDataAvail(parcel);
            e(fVar);
        } else {
            if (i7 != 2) {
                return false;
            }
            f();
        }
        return true;
    }
}
