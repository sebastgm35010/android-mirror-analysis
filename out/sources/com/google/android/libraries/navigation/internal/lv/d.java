package com.google.android.libraries.navigation.internal.lv;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends com.google.android.libraries.navigation.internal.d.b implements e {
    public d() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected final boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        switch (i7) {
            case 3:
                enforceNoDataAvail(parcel);
                break;
            case 4:
                enforceNoDataAvail(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                enforceNoDataAvail(parcel);
                break;
            case 7:
                enforceNoDataAvail(parcel);
                break;
            case 8:
                m mVar = (m) com.google.android.libraries.navigation.internal.d.c.a(parcel, m.CREATOR);
                enforceNoDataAvail(parcel);
                c(mVar);
                break;
            case 9:
                enforceNoDataAvail(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
