package com.google.android.libraries.navigation.internal.kz;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class ar implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f28129a;

    public ar(IBinder iBinder) {
        this.f28129a = iBinder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.kz.as
    public final void a(aq aqVar, @Nullable x xVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(aqVar);
            parcelObtain.writeInt(1);
            y.a(xVar, parcelObtain, 0);
            this.f28129a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f28129a;
    }
}
