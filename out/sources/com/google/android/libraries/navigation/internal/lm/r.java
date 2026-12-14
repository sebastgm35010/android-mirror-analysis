package com.google.android.libraries.navigation.internal.lm;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class r extends com.google.android.libraries.navigation.internal.d.b implements s {
    public r() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected final boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 == 1) {
            ab abVar = (ab) com.google.android.libraries.navigation.internal.d.c.a(parcel, ab.CREATOR);
            enforceNoDataAvail(parcel);
            f(abVar);
        } else if (i7 == 2) {
            v vVar = (v) com.google.android.libraries.navigation.internal.d.c.a(parcel, v.CREATOR);
            enforceNoDataAvail(parcel);
            e(vVar);
        } else {
            if (i7 != 3) {
                return false;
            }
            g();
        }
        return true;
    }
}
