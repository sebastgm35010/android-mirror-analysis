package com.google.android.libraries.navigation.internal.kw;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ak extends com.google.android.libraries.navigation.internal.d.b implements al {
    public ak() {
        super("com.google.android.gms.common.api.internal.IStatusCallback");
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected final boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 != 1) {
            return false;
        }
        com.google.android.libraries.navigation.internal.kv.ac acVar = (com.google.android.libraries.navigation.internal.kv.ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, com.google.android.libraries.navigation.internal.kv.ac.CREATOR);
        enforceNoDataAvail(parcel);
        a(acVar);
        return true;
    }
}
