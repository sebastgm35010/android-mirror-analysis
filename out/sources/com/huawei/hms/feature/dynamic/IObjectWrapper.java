package com.huawei.hms.feature.dynamic;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes5.dex */
public interface IObjectWrapper extends IInterface {

    public static abstract class Stub extends Binder implements IObjectWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f43144a = "com.huawei.hms.feature.dynamic.IObjectWrapper";

        static class Proxy implements IObjectWrapper {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f43145a;

            Proxy(IBinder iBinder) {
                this.f43145a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f43145a;
            }

            public String getInterfaceDescriptor() {
                return Stub.f43144a;
            }
        }

        public Stub() {
            attachInterface(this, f43144a);
        }

        public static IObjectWrapper asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f43144a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IObjectWrapper)) ? new Proxy(iBinder) : (IObjectWrapper) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 != 1598968902) {
                return super.onTransact(i7, parcel, parcel2, i8);
            }
            parcel2.writeString(f43144a);
            return true;
        }
    }
}
