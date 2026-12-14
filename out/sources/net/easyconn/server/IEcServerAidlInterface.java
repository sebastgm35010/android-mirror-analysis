package net.easyconn.server;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes8.dex */
public interface IEcServerAidlInterface extends IInterface {

    public static abstract class Stub extends Binder implements IEcServerAidlInterface {
        static final int TRANSACTION_basicTypes = 1;
        static final int TRANSACTION_msgControl = 2;
        static final int TRANSACTION_registerCallback = 3;
        static final int TRANSACTION_unregisterCallback = 4;

        private static class Proxy implements IEcServerAidlInterface {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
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
                    parcelObtain.writeInterfaceToken("net.easyconn.server.IEcServerAidlInterface");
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
                return "net.easyconn.server.IEcServerAidlInterface";
            }

            @Override // net.easyconn.server.IEcServerAidlInterface
            public void msgControl(int i7, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.server.IEcServerAidlInterface");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.server.IEcServerAidlInterface
            public void registerCallback(ITaskCallback iTaskCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.server.IEcServerAidlInterface");
                    parcelObtain.writeStrongInterface(iTaskCallback);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void unregisterCallback(ITaskCallback iTaskCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.server.IEcServerAidlInterface");
                    parcelObtain.writeStrongInterface(iTaskCallback);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "net.easyconn.server.IEcServerAidlInterface");
        }

        public static IEcServerAidlInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("net.easyconn.server.IEcServerAidlInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IEcServerAidlInterface)) ? new Proxy(iBinder) : (IEcServerAidlInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public abstract /* synthetic */ void basicTypes(int i7, long j7, boolean z6, float f7, double d7, String str) throws RemoteException;

        @Override // net.easyconn.server.IEcServerAidlInterface
        public abstract /* synthetic */ void msgControl(int i7, String str) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("net.easyconn.server.IEcServerAidlInterface");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("net.easyconn.server.IEcServerAidlInterface");
                return true;
            }
            if (i7 == 1) {
                basicTypes(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
            } else if (i7 == 2) {
                msgControl(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
            } else if (i7 == 3) {
                registerCallback(ITaskCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else {
                if (i7 != 4) {
                    return super.onTransact(i7, parcel, parcel2, i8);
                }
                unregisterCallback(ITaskCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // net.easyconn.server.IEcServerAidlInterface
        public abstract /* synthetic */ void registerCallback(ITaskCallback iTaskCallback) throws RemoteException;

        public abstract /* synthetic */ void unregisterCallback(ITaskCallback iTaskCallback) throws RemoteException;
    }

    void msgControl(int i7, String str);

    void registerCallback(ITaskCallback iTaskCallback);
}
