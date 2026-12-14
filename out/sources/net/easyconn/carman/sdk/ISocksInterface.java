package net.easyconn.carman.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes8.dex */
public interface ISocksInterface extends IInterface {

    public static abstract class Stub extends Binder implements ISocksInterface {

        private static class Proxy implements ISocksInterface {
            public static ISocksInterface sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "net.easyconn.carman.sdk.ISocksInterface";
            }

            @Override // net.easyconn.carman.sdk.ISocksInterface
            public void start(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.ISocksInterface");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().start(str, str2);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.ISocksInterface
            public void stop() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.ISocksInterface");
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stop();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "net.easyconn.carman.sdk.ISocksInterface");
        }

        public static ISocksInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("net.easyconn.carman.sdk.ISocksInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISocksInterface)) ? new Proxy(iBinder) : (ISocksInterface) iInterfaceQueryLocalInterface;
        }

        public static ISocksInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ISocksInterface iSocksInterface) {
            if (Proxy.sDefaultImpl != null || iSocksInterface == null) {
                return false;
            }
            Proxy.sDefaultImpl = iSocksInterface;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 == 1) {
                parcel.enforceInterface("net.easyconn.carman.sdk.ISocksInterface");
                start(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i7 != 2) {
                if (i7 != 1598968902) {
                    return super.onTransact(i7, parcel, parcel2, i8);
                }
                parcel2.writeString("net.easyconn.carman.sdk.ISocksInterface");
                return true;
            }
            parcel.enforceInterface("net.easyconn.carman.sdk.ISocksInterface");
            stop();
            parcel2.writeNoException();
            return true;
        }

        public abstract /* synthetic */ void start(String str, String str2) throws RemoteException;

        public abstract /* synthetic */ void stop() throws RemoteException;
    }

    void start(String str, String str2);

    void stop();
}
