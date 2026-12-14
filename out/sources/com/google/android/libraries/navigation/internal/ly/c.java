package com.google.android.libraries.navigation.internal.ly;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends com.google.android.libraries.navigation.internal.d.b implements d {
    public c() {
        super("com.google.android.gms.usagereporting.internal.IUsageReportingOptInOptionsChangedListener");
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected final boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 != 2) {
            return false;
        }
        a();
        return true;
    }
}
