package com.carbit.carboxcore.core;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IEmpty extends IInterface {

    public static abstract class Stub extends Binder implements IEmpty {

        public static class Proxy implements IEmpty {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.IEmpty";
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.IEmpty");
        }

        public static IEmpty asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.IEmpty");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IEmpty)) ? new Proxy(iBinder) : (IEmpty) iInterfaceQueryLocalInterface;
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
            parcel2.writeString("com.carbit.carboxcore.core.IEmpty");
            return true;
        }
    }
}
