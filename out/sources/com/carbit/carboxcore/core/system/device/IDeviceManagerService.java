package com.carbit.carboxcore.core.system.device;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IDeviceManagerService extends IInterface {

    public static abstract class Stub extends Binder implements IDeviceManagerService {
        static final int TRANSACTION_basicTypes = 1;

        public static class Proxy implements IDeviceManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public void basicTypes(int i7, long j7, boolean z6, float f7, double d7, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.device.IDeviceManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeLong(j7);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeFloat(f7);
                    parcelObtain.writeDouble(d7);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.device.IDeviceManagerService";
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.device.IDeviceManagerService");
        }

        public static IDeviceManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.device.IDeviceManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDeviceManagerService)) ? new Proxy(iBinder) : (IDeviceManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public abstract /* synthetic */ void basicTypes(int i7, long j7, boolean z6, float f7, double d7, String str) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.device.IDeviceManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.device.IDeviceManagerService");
                return true;
            }
            if (i7 != 1) {
                return super.onTransact(i7, parcel, parcel2, i8);
            }
            basicTypes(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
            parcel2.writeNoException();
            return true;
        }
    }
}
