package net.easyconn.carman.bluetooth.callback;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;
import net.easyconn.carman.bluetooth.bean.ITPMSDevice;

/* JADX INFO: loaded from: classes7.dex */
public interface ITPMSCallback extends IInterface {

    public static abstract class Stub extends Binder implements ITPMSCallback {
        private static final String DESCRIPTOR = "net.easyconn.carman.bluetooth.callback.ITPMSCallback";
        static final int TRANSACTION_onDeviceActionError = 13;
        static final int TRANSACTION_onDeviceConnected = 5;
        static final int TRANSACTION_onDeviceDisconnected = 6;
        static final int TRANSACTION_onDeviceNoConnected = 12;
        static final int TRANSACTION_onError = 7;
        static final int TRANSACTION_onReadDeviceInfo = 8;
        static final int TRANSACTION_onScanDevice = 2;
        static final int TRANSACTION_onScanError = 4;
        static final int TRANSACTION_onStartScan = 1;
        static final int TRANSACTION_onStopScan = 3;
        static final int TRANSACTION_onTyreChange = 10;
        static final int TRANSACTION_onTyreDataChanged = 9;
        static final int TRANSACTION_onTyreStudySuccess = 11;

        private static class Proxy implements ITPMSCallback {
            public static ITPMSCallback sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onDeviceActionError(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i7);
                    if (this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDeviceActionError(i7);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onDeviceConnected(IDevice iDevice) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iDevice != null) {
                        parcelObtain.writeInt(1);
                        iDevice.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDeviceConnected(iDevice);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onDeviceDisconnected(IDevice iDevice, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iDevice != null) {
                        parcelObtain.writeInt(1);
                        iDevice.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i7);
                    if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDeviceDisconnected(iDevice, i7);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onDeviceNoConnected() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDeviceNoConnected();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onError(IErrorEvent iErrorEvent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iErrorEvent != null) {
                        parcelObtain.writeInt(1);
                        iErrorEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onError(iErrorEvent);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onReadDeviceInfo(ITPMSDevice iTPMSDevice) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iTPMSDevice != null) {
                        parcelObtain.writeInt(1);
                        iTPMSDevice.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onReadDeviceInfo(iTPMSDevice);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onScanDevice(IDevice iDevice, boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iDevice != null) {
                        parcelObtain.writeInt(1);
                        iDevice.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onScanDevice(iDevice, z6);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onScanError(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onScanError(str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onStartScan() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onStartScan();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onStopScan() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onStopScan();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onTyreChange(boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    if (this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onTyreChange(z6);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onTyreDataChanged(ITPMSDevice iTPMSDevice) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iTPMSDevice != null) {
                        parcelObtain.writeInt(1);
                        iTPMSDevice.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onTyreDataChanged(iTPMSDevice);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
            public void onTyreStudySuccess(ITPMSDevice iTPMSDevice) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iTPMSDevice != null) {
                        parcelObtain.writeInt(1);
                        iTPMSDevice.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onTyreStudySuccess(iTPMSDevice);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ITPMSCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITPMSCallback)) ? new Proxy(iBinder) : (ITPMSCallback) iInterfaceQueryLocalInterface;
        }

        public static ITPMSCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ITPMSCallback iTPMSCallback) {
            if (Proxy.sDefaultImpl != null || iTPMSCallback == null) {
                return false;
            }
            Proxy.sDefaultImpl = iTPMSCallback;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onDeviceActionError(int i7) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onDeviceConnected(IDevice iDevice) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onDeviceDisconnected(IDevice iDevice, int i7) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onDeviceNoConnected() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onError(IErrorEvent iErrorEvent) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onReadDeviceInfo(ITPMSDevice iTPMSDevice) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onScanDevice(IDevice iDevice, boolean z6) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onScanError(String str) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onStartScan() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onStopScan() throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            switch (i7) {
                case 1:
                    parcel.enforceInterface(DESCRIPTOR);
                    onStartScan();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    onScanDevice(parcel.readInt() != 0 ? IDevice.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    onStopScan();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    onScanError(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    onDeviceConnected(parcel.readInt() != 0 ? IDevice.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    onDeviceDisconnected(parcel.readInt() != 0 ? IDevice.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    onError(parcel.readInt() != 0 ? IErrorEvent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    onReadDeviceInfo(parcel.readInt() != 0 ? ITPMSDevice.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    onTyreDataChanged(parcel.readInt() != 0 ? ITPMSDevice.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    onTyreChange(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    onTyreStudySuccess(parcel.readInt() != 0 ? ITPMSDevice.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface(DESCRIPTOR);
                    onDeviceNoConnected();
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface(DESCRIPTOR);
                    onDeviceActionError(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onTyreChange(boolean z6) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onTyreDataChanged(ITPMSDevice iTPMSDevice) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.ITPMSCallback
        public abstract /* synthetic */ void onTyreStudySuccess(ITPMSDevice iTPMSDevice) throws RemoteException;
    }

    void onDeviceActionError(int i7);

    void onDeviceConnected(IDevice iDevice);

    void onDeviceDisconnected(IDevice iDevice, int i7);

    void onDeviceNoConnected();

    void onError(IErrorEvent iErrorEvent);

    void onReadDeviceInfo(ITPMSDevice iTPMSDevice);

    void onScanDevice(IDevice iDevice, boolean z6);

    void onScanError(String str);

    void onStartScan();

    void onStopScan();

    void onTyreChange(boolean z6);

    void onTyreDataChanged(ITPMSDevice iTPMSDevice);

    void onTyreStudySuccess(ITPMSDevice iTPMSDevice);
}
