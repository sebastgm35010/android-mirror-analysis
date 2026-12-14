package net.easyconn.carman.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes8.dex */
public interface IRemoteService extends IInterface {

    public static abstract class Stub extends Binder implements IRemoteService {

        private static class Proxy implements IRemoteService {
            public static IRemoteService sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "net.easyconn.carman.sdk.IRemoteService";
            }

            @Override // net.easyconn.carman.sdk.IRemoteService
            public void processAudio(byte[] bArr, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IRemoteService");
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(i7);
                    if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().processAudio(bArr, i7);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IRemoteService
            public void setAppStatus(String str, boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IRemoteService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setAppStatus(str, z6);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IRemoteService
            public void setCallback(String str, boolean z6, IDataCallback iDataCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IRemoteService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeStrongBinder(iDataCallback != null ? iDataCallback.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setCallback(str, z6, iDataCallback);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IRemoteService
            public void setPresentationStatus(String str, boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IRemoteService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setPresentationStatus(str, z6);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IRemoteService
            public void startAudio(int i7, int i8, int i9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IRemoteService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeInt(i9);
                    if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startAudio(i7, i8, i9);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IRemoteService
            public void startCarMICRecord(boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IRemoteService");
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    if (this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startCarMICRecord(z6);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IRemoteService
            public void stopAudio() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IRemoteService");
                    if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopAudio();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "net.easyconn.carman.sdk.IRemoteService");
        }

        public static IRemoteService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("net.easyconn.carman.sdk.IRemoteService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IRemoteService)) ? new Proxy(iBinder) : (IRemoteService) iInterfaceQueryLocalInterface;
        }

        public static IRemoteService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IRemoteService iRemoteService) {
            if (Proxy.sDefaultImpl != null || iRemoteService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iRemoteService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 == 1598968902) {
                parcel2.writeString("net.easyconn.carman.sdk.IRemoteService");
                return true;
            }
            switch (i7) {
                case 1:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IRemoteService");
                    setCallback(parcel.readString(), parcel.readInt() != 0, IDataCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IRemoteService");
                    setAppStatus(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IRemoteService");
                    setPresentationStatus(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IRemoteService");
                    startAudio(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IRemoteService");
                    processAudio(parcel.createByteArray(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IRemoteService");
                    stopAudio();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IRemoteService");
                    startCarMICRecord(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }

        public abstract /* synthetic */ void processAudio(byte[] bArr, int i7) throws RemoteException;

        public abstract /* synthetic */ void setAppStatus(String str, boolean z6) throws RemoteException;

        public abstract /* synthetic */ void setCallback(String str, boolean z6, IDataCallback iDataCallback) throws RemoteException;

        public abstract /* synthetic */ void setPresentationStatus(String str, boolean z6) throws RemoteException;

        public abstract /* synthetic */ void startAudio(int i7, int i8, int i9) throws RemoteException;

        public abstract /* synthetic */ void startCarMICRecord(boolean z6) throws RemoteException;

        public abstract /* synthetic */ void stopAudio() throws RemoteException;
    }

    void processAudio(byte[] bArr, int i7);

    void setAppStatus(String str, boolean z6);

    void setCallback(String str, boolean z6, IDataCallback iDataCallback);

    void setPresentationStatus(String str, boolean z6);

    void startAudio(int i7, int i8, int i9);

    void startCarMICRecord(boolean z6);

    void stopAudio();
}
