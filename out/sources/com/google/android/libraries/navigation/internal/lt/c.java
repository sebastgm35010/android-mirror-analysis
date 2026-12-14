package com.google.android.libraries.navigation.internal.lt;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.kv.ac;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends com.google.android.libraries.navigation.internal.d.b implements d {
    public c() {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected final boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 != 2) {
            return false;
        }
        ac acVar = (ac) com.google.android.libraries.navigation.internal.d.c.a(parcel, ac.CREATOR);
        byte[] bArrCreateByteArray = parcel.createByteArray();
        enforceNoDataAvail(parcel);
        a(acVar, bArrCreateByteArray);
        return true;
    }
}
