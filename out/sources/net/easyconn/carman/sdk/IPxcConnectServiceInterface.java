package net.easyconn.carman.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes8.dex */
public interface IPxcConnectServiceInterface extends IInterface {

    public static abstract class Stub extends Binder implements IPxcConnectServiceInterface {

        private static class Proxy implements IPxcConnectServiceInterface {
            public static IPxcConnectServiceInterface sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "net.easyconn.carman.sdk.IPxcConnectServiceInterface";
            }

            @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
            public boolean isForeground() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isForeground();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
            public void onNotificationContent(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onNotificationContent(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
            public void onPXCConnect() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPXCConnect();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
            public void onPXCDisconnect() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onPXCDisconnect();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
            public void onProjectionConnected() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onProjectionConnected();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
            public void onProjectionDisconnected() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onProjectionDisconnected();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "net.easyconn.carman.sdk.IPxcConnectServiceInterface");
        }

        public static IPxcConnectServiceInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPxcConnectServiceInterface)) ? new Proxy(iBinder) : (IPxcConnectServiceInterface) iInterfaceQueryLocalInterface;
        }

        public static IPxcConnectServiceInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IPxcConnectServiceInterface iPxcConnectServiceInterface) {
            if (Proxy.sDefaultImpl != null || iPxcConnectServiceInterface == null) {
                return false;
            }
            Proxy.sDefaultImpl = iPxcConnectServiceInterface;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public abstract /* synthetic */ boolean isForeground() throws RemoteException;

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public abstract /* synthetic */ void onNotificationContent(String str) throws RemoteException;

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public abstract /* synthetic */ void onPXCConnect() throws RemoteException;

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public abstract /* synthetic */ void onPXCDisconnect() throws RemoteException;

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public abstract /* synthetic */ void onProjectionConnected() throws RemoteException;

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public abstract /* synthetic */ void onProjectionDisconnected() throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 == 1598968902) {
                parcel2.writeString("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                return true;
            }
            switch (i7) {
                case 1:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    boolean zIsForeground = isForeground();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsForeground ? 1 : 0);
                    return true;
                case 2:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    onPXCConnect();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    onPXCDisconnect();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    onProjectionConnected();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    onProjectionDisconnected();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IPxcConnectServiceInterface");
                    onNotificationContent(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }
    }

    boolean isForeground();

    void onNotificationContent(String str);

    void onPXCConnect();

    void onPXCDisconnect();

    void onProjectionConnected();

    void onProjectionDisconnected();
}
