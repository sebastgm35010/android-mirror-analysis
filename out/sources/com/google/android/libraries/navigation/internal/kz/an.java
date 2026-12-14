package com.google.android.libraries.navigation.internal.kz;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class an extends com.google.android.libraries.navigation.internal.d.b implements ao {
    public an() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected final boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 == 1) {
            com.google.android.libraries.navigation.internal.lg.l lVarC = c();
            parcel2.writeNoException();
            com.google.android.libraries.navigation.internal.d.c.c(parcel2, lVarC);
        } else {
            if (i7 != 2) {
                return false;
            }
            int iB = b();
            parcel2.writeNoException();
            parcel2.writeInt(iB);
        }
        return true;
    }
}
