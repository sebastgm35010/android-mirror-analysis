package com.google.android.libraries.navigation.internal.xy;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends com.google.android.libraries.navigation.internal.d.b implements c {
    private static final String DESCRIPTOR = "com.google.ar.imp.view.ipc.aidl.ILoaderService";
    static final int TRANSACTION_close = 2;
    static final int TRANSACTION_create = 1;

    public b() {
        super(DESCRIPTOR);
    }

    public static c asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        return iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new a(iBinder);
    }

    @Override // com.google.android.libraries.navigation.internal.d.b
    protected boolean dispatchTransaction(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
        if (i7 == 1) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) com.google.android.libraries.navigation.internal.d.c.a(parcel, ParcelFileDescriptor.CREATOR);
            String string = parcel.readString();
            enforceNoDataAvail(parcel);
            create(parcelFileDescriptor, string);
        } else {
            if (i7 != 2) {
                return false;
            }
            close();
        }
        parcel2.writeNoException();
        return true;
    }
}
