package net.easyconn.carman.bluetooth.action;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import net.easyconn.carman.bluetooth.callback.ILogCallback;

/* JADX INFO: loaded from: classes7.dex */
public interface IBleAction extends IInterface {

    public static abstract class Stub extends Binder implements IBleAction {
        private static final String DESCRIPTOR = "net.easyconn.carman.bluetooth.action.IBleAction";
        static final int TRANSACTION_getHudAction = 4;
        static final int TRANSACTION_getWrcAction = 3;
        static final int TRANSACTION_setLogCallback = 1;
        static final int TRANSACTION_unRegister = 2;

        private static class Proxy implements IBleAction {
            public static IBleAction sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // net.easyconn.carman.bluetooth.action.IBleAction
            public IHudAction getHudAction() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getHudAction();
                    }
                    parcelObtain2.readException();
                    return IHudAction.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // net.easyconn.carman.bluetooth.action.IBleAction
            public IWrcAction getWrcAction() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getWrcAction();
                    }
                    parcelObtain2.readException();
                    return IWrcAction.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.IBleAction
            public void setLogCallback(ILogCallback iLogCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iLogCallback != null ? iLogCallback.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setLogCallback(iLogCallback);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.bluetooth.action.IBleAction
            public void unRegister(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unRegister(str);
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

        public static IBleAction asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBleAction)) ? new Proxy(iBinder) : (IBleAction) iInterfaceQueryLocalInterface;
        }

        public static IBleAction getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IBleAction iBleAction) {
            if (Proxy.sDefaultImpl != null || iBleAction == null) {
                return false;
            }
            Proxy.sDefaultImpl = iBleAction;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public abstract /* synthetic */ IHudAction getHudAction() throws RemoteException;

        public abstract /* synthetic */ IWrcAction getWrcAction() throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                setLogCallback(ILogCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i7 == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                unRegister(parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i7 == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                IWrcAction wrcAction = getWrcAction();
                parcel2.writeNoException();
                parcel2.writeStrongBinder(wrcAction != null ? wrcAction.asBinder() : null);
                return true;
            }
            if (i7 != 4) {
                if (i7 != 1598968902) {
                    return super.onTransact(i7, parcel, parcel2, i8);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            IHudAction hudAction = getHudAction();
            parcel2.writeNoException();
            parcel2.writeStrongBinder(hudAction != null ? hudAction.asBinder() : null);
            return true;
        }

        public abstract /* synthetic */ void setLogCallback(ILogCallback iLogCallback) throws RemoteException;

        public abstract /* synthetic */ void unRegister(String str) throws RemoteException;
    }

    IHudAction getHudAction();

    IWrcAction getWrcAction();

    void setLogCallback(ILogCallback iLogCallback);

    void unRegister(String str);
}
