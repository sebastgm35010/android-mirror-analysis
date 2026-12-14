package com.google.android.libraries.navigation.internal.d;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public class b extends Binder implements IInterface {
    private static d globalInterceptor;

    protected b(String str) {
        attachInterface(this, str);
    }

    static synchronized void installTransactionInterceptorPackagePrivate(d dVar) {
        try {
            if (dVar == null) {
                throw new IllegalArgumentException("null interceptor");
            }
            if (globalInterceptor != null) {
                throw new IllegalStateException("Duplicate TransactionInterceptor installation.");
            }
            globalInterceptor = dVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean routeToSuperOrEnforceInterface(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 > 16777215) {
            return super.onTransact(i7, parcel, parcel2, i8);
        }
        parcel.enforceInterface(getInterfaceDescriptor());
        return false;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    protected boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        return false;
    }

    protected void enforceNoDataAvail(Parcel parcel) {
        d dVar = globalInterceptor;
        if (dVar != null) {
            dVar.a();
            return;
        }
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(com.google.android.libraries.navigation.internal.b.b.b(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    @Override // android.os.Binder
    public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (routeToSuperOrEnforceInterface(i7, parcel, parcel2, i8)) {
            return true;
        }
        d dVar = globalInterceptor;
        return dVar == null ? dispatchTransaction(i7, parcel, parcel2, i8) : dVar.b();
    }
}
