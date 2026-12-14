package net.easyconn.carman.bluetooth.callback;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IDmaDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;

/* JADX INFO: loaded from: classes7.dex */
public interface IDmaCallback extends IInterface {

    public static abstract class Stub extends Binder implements IDmaCallback {
        private static final String DESCRIPTOR = "net.easyconn.carman.bluetooth.callback.IDmaCallback";
        static final int TRANSACTION_onDeviceConnected = 5;
        static final int TRANSACTION_onDeviceDisconnected = 6;
        static final int TRANSACTION_onError = 7;
        static final int TRANSACTION_onRecordAudio = 10;
        static final int TRANSACTION_onScanDevice = 2;
        static final int TRANSACTION_onScanError = 4;
        static final int TRANSACTION_onStartRecord = 9;
        static final int TRANSACTION_onStartScan = 1;
        static final int TRANSACTION_onStopRecord = 11;
        static final int TRANSACTION_onStopScan = 3;
        static final int TRANSACTION_onVerifySuccess = 8;

        private static class Proxy implements IDmaCallback {
            public static IDmaCallback sDefaultImpl;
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

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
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

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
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

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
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

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
            public void onRecordAudio(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    if (this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onRecordAudio(bArr);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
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

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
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

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
            public void onStartRecord() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onStartRecord();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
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

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
            public void onStopRecord() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onStopRecord();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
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

            @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
            public void onVerifySuccess(IDmaDevice iDmaDevice) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iDmaDevice != null) {
                        parcelObtain.writeInt(1);
                        iDmaDevice.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onVerifySuccess(iDmaDevice);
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

        public static IDmaCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDmaCallback)) ? new Proxy(iBinder) : (IDmaCallback) iInterfaceQueryLocalInterface;
        }

        public static IDmaCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IDmaCallback iDmaCallback) {
            if (Proxy.sDefaultImpl != null || iDmaCallback == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDmaCallback;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
        public abstract /* synthetic */ void onDeviceConnected(IDevice iDevice) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
        public abstract /* synthetic */ void onDeviceDisconnected(IDevice iDevice, int i7) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
        public abstract /* synthetic */ void onError(IErrorEvent iErrorEvent) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
        public abstract /* synthetic */ void onRecordAudio(byte[] bArr) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
        public abstract /* synthetic */ void onScanDevice(IDevice iDevice, boolean z6) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
        public abstract /* synthetic */ void onScanError(String str) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
        public abstract /* synthetic */ void onStartRecord() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
        public abstract /* synthetic */ void onStartScan() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
        public abstract /* synthetic */ void onStopRecord() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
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
                    onVerifySuccess(parcel.readInt() != 0 ? IDmaDevice.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    onStartRecord();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    onRecordAudio(parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    onStopRecord();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }

        @Override // net.easyconn.carman.bluetooth.callback.IDmaCallback
        public abstract /* synthetic */ void onVerifySuccess(IDmaDevice iDmaDevice) throws RemoteException;
    }

    void onDeviceConnected(IDevice iDevice);

    void onDeviceDisconnected(IDevice iDevice, int i7);

    void onError(IErrorEvent iErrorEvent);

    void onRecordAudio(byte[] bArr);

    void onScanDevice(IDevice iDevice, boolean z6);

    void onScanError(String str);

    void onStartRecord();

    void onStartScan();

    void onStopRecord();

    void onStopScan();

    void onVerifySuccess(IDmaDevice iDmaDevice);
}
