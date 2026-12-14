package net.easyconn.carman.bluetooth.action;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.ITyre;
import net.easyconn.carman.bluetooth.callback.ITPMSCallback;

/* JADX INFO: loaded from: classes7.dex */
public interface ITPMSAction extends IInterface {

    public static abstract class Stub extends Binder implements ITPMSAction {
        private static final String DESCRIPTOR = "net.easyconn.carman.bluetooth.action.ITPMSAction";
        static final int TRANSACTION_autoStudyTyre = 19;
        static final int TRANSACTION_cancelAutoStudyTyre = 20;
        static final int TRANSACTION_changePressureMax = 15;
        static final int TRANSACTION_changePressureMin = 16;
        static final int TRANSACTION_changePressureUnit = 14;
        static final int TRANSACTION_changeTemperatureMax = 17;
        static final int TRANSACTION_changeTyre = 18;
        static final int TRANSACTION_connectDevice = 5;
        static final int TRANSACTION_disconnectYetDevice = 8;
        static final int TRANSACTION_getConnectedDevice = 7;
        static final int TRANSACTION_getConnectingDevice = 6;
        static final int TRANSACTION_querySettings = 10;
        static final int TRANSACTION_queryTyreId = 9;
        static final int TRANSACTION_registerTpms = 1;
        static final int TRANSACTION_resetDefault = 21;
        static final int TRANSACTION_setAlarmSound = 11;
        static final int TRANSACTION_setAlarmVibration = 12;
        static final int TRANSACTION_setObdAlarmSound = 13;
        static final int TRANSACTION_startBackgroundScan = 3;
        static final int TRANSACTION_startUiScan = 2;
        static final int TRANSACTION_stopScan = 4;

        private static class Proxy implements ITPMSAction {
            public static ITPMSAction sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void autoStudyTyre(ITyre iTyre) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iTyre != null) {
                        parcelObtain.writeInt(1);
                        iTyre.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(19, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().autoStudyTyre(iTyre);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void cancelAutoStudyTyre(ITyre iTyre) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iTyre != null) {
                        parcelObtain.writeInt(1);
                        iTyre.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(20, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().cancelAutoStudyTyre(iTyre);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void changePressureMax(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i7);
                    if (this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().changePressureMax(i7);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void changePressureMin(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i7);
                    if (this.mRemote.transact(16, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().changePressureMin(i7);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void changePressureUnit(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i7);
                    if (this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().changePressureUnit(i7);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void changeTemperatureMax(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i7);
                    if (this.mRemote.transact(17, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().changeTemperatureMax(i7);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void changeTyre(ITyre iTyre, ITyre iTyre2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iTyre != null) {
                        parcelObtain.writeInt(1);
                        iTyre.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (iTyre2 != null) {
                        parcelObtain.writeInt(1);
                        iTyre2.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(18, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().changeTyre(iTyre, iTyre2);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void connectDevice(IDevice iDevice) throws RemoteException {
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
                        Stub.getDefaultImpl().connectDevice(iDevice);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void disconnectYetDevice(boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    if (this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().disconnectYetDevice(z6);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public IDevice getConnectedDevice() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getConnectedDevice();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? IDevice.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public IDevice getConnectingDevice() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getConnectingDevice();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? IDevice.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void querySettings() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().querySettings();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void queryTyreId() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().queryTyreId();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void registerTpms(ITPMSCallback iTPMSCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iTPMSCallback != null ? iTPMSCallback.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerTpms(iTPMSCallback);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void resetDefault() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(21, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().resetDefault();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void setAlarmSound(boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    if (this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setAlarmSound(z6);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void setAlarmVibration(boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    if (this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setAlarmVibration(z6);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void setObdAlarmSound(boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    if (this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setObdAlarmSound(z6);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void startBackgroundScan() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startBackgroundScan();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void startUiScan() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().startUiScan();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
            public void stopScan() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().stopScan();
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

        public static ITPMSAction asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITPMSAction)) ? new Proxy(iBinder) : (ITPMSAction) iInterfaceQueryLocalInterface;
        }

        public static ITPMSAction getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ITPMSAction iTPMSAction) {
            if (Proxy.sDefaultImpl != null || iTPMSAction == null) {
                return false;
            }
            Proxy.sDefaultImpl = iTPMSAction;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void autoStudyTyre(ITyre iTyre) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void cancelAutoStudyTyre(ITyre iTyre) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void changePressureMax(int i7) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void changePressureMin(int i7) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void changePressureUnit(int i7) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void changeTemperatureMax(int i7) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void changeTyre(ITyre iTyre, ITyre iTyre2) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void connectDevice(IDevice iDevice) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void disconnectYetDevice(boolean z6) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ IDevice getConnectedDevice() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ IDevice getConnectingDevice() throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            switch (i7) {
                case 1:
                    parcel.enforceInterface(DESCRIPTOR);
                    registerTpms(ITPMSCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    startUiScan();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    startBackgroundScan();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    stopScan();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    connectDevice(parcel.readInt() != 0 ? IDevice.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    IDevice connectingDevice = getConnectingDevice();
                    parcel2.writeNoException();
                    if (connectingDevice != null) {
                        parcel2.writeInt(1);
                        connectingDevice.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    IDevice connectedDevice = getConnectedDevice();
                    parcel2.writeNoException();
                    if (connectedDevice != null) {
                        parcel2.writeInt(1);
                        connectedDevice.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    disconnectYetDevice(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    queryTyreId();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    querySettings();
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    setAlarmSound(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface(DESCRIPTOR);
                    setAlarmVibration(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface(DESCRIPTOR);
                    setObdAlarmSound(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface(DESCRIPTOR);
                    changePressureUnit(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface(DESCRIPTOR);
                    changePressureMax(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface(DESCRIPTOR);
                    changePressureMin(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface(DESCRIPTOR);
                    changeTemperatureMax(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface(DESCRIPTOR);
                    changeTyre(parcel.readInt() != 0 ? ITyre.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? ITyre.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface(DESCRIPTOR);
                    autoStudyTyre(parcel.readInt() != 0 ? ITyre.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface(DESCRIPTOR);
                    cancelAutoStudyTyre(parcel.readInt() != 0 ? ITyre.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface(DESCRIPTOR);
                    resetDefault();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void querySettings() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void queryTyreId() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void registerTpms(ITPMSCallback iTPMSCallback) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void resetDefault() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void setAlarmSound(boolean z6) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void setAlarmVibration(boolean z6) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void setObdAlarmSound(boolean z6) throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void startBackgroundScan() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void startUiScan() throws RemoteException;

        @Override // net.easyconn.carman.bluetooth.action.ITPMSAction
        public abstract /* synthetic */ void stopScan() throws RemoteException;
    }

    void autoStudyTyre(ITyre iTyre);

    void cancelAutoStudyTyre(ITyre iTyre);

    void changePressureMax(int i7);

    void changePressureMin(int i7);

    void changePressureUnit(int i7);

    void changeTemperatureMax(int i7);

    void changeTyre(ITyre iTyre, ITyre iTyre2);

    void connectDevice(IDevice iDevice);

    void disconnectYetDevice(boolean z6);

    IDevice getConnectedDevice();

    IDevice getConnectingDevice();

    void querySettings();

    void queryTyreId();

    void registerTpms(ITPMSCallback iTPMSCallback);

    void resetDefault();

    void setAlarmSound(boolean z6);

    void setAlarmVibration(boolean z6);

    void setObdAlarmSound(boolean z6);

    void startBackgroundScan();

    void startUiScan();

    void stopScan();
}
