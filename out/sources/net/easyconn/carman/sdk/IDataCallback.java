package net.easyconn.carman.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.SharedMemory;
import android.view.MotionEvent;
import android.view.Surface;

/* JADX INFO: loaded from: classes8.dex */
public interface IDataCallback extends IInterface {

    public static abstract class Stub extends Binder implements IDataCallback {

        private static class Proxy implements IDataCallback {
            public static IDataCallback sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "net.easyconn.carman.sdk.IDataCallback";
            }

            @Override // net.easyconn.carman.sdk.IDataCallback
            public boolean isForeground() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IDataCallback");
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isForeground();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IDataCallback
            public boolean isPresentationShow() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IDataCallback");
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isPresentationShow();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IDataCallback
            public boolean isReceiveAudioData() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IDataCallback");
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isReceiveAudioData();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IDataCallback
            public void onConnectStatusChange(boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IDataCallback");
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    if (this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onConnectStatusChange(z6);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IDataCallback
            public void sendCaptureConfig(int i7, int i8, Surface surface) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IDataCallback");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    if (surface != null) {
                        parcelObtain.writeInt(1);
                        surface.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().sendCaptureConfig(i7, i8, surface);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IDataCallback
            public void sendMemoryFile(ParcelFileDescriptor parcelFileDescriptor, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IDataCallback");
                    if (parcelFileDescriptor != null) {
                        parcelObtain.writeInt(1);
                        parcelFileDescriptor.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i7);
                    if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().sendMemoryFile(parcelFileDescriptor, i7);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IDataCallback
            public void sendSharedMemory(SharedMemory sharedMemory) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IDataCallback");
                    if (sharedMemory != null) {
                        parcelObtain.writeInt(1);
                        sharedMemory.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().sendSharedMemory(sharedMemory);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.sdk.IDataCallback
            public void sendTouchEvent(MotionEvent motionEvent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.sdk.IDataCallback");
                    if (motionEvent != null) {
                        parcelObtain.writeInt(1);
                        motionEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().sendTouchEvent(motionEvent);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "net.easyconn.carman.sdk.IDataCallback");
        }

        public static IDataCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("net.easyconn.carman.sdk.IDataCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDataCallback)) ? new Proxy(iBinder) : (IDataCallback) iInterfaceQueryLocalInterface;
        }

        public static IDataCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IDataCallback iDataCallback) {
            if (Proxy.sDefaultImpl != null || iDataCallback == null) {
                return false;
            }
            Proxy.sDefaultImpl = iDataCallback;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // net.easyconn.carman.sdk.IDataCallback
        public abstract /* synthetic */ boolean isForeground() throws RemoteException;

        @Override // net.easyconn.carman.sdk.IDataCallback
        public abstract /* synthetic */ boolean isPresentationShow() throws RemoteException;

        @Override // net.easyconn.carman.sdk.IDataCallback
        public abstract /* synthetic */ boolean isReceiveAudioData() throws RemoteException;

        @Override // net.easyconn.carman.sdk.IDataCallback
        public abstract /* synthetic */ void onConnectStatusChange(boolean z6) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 == 1598968902) {
                parcel2.writeString("net.easyconn.carman.sdk.IDataCallback");
                return true;
            }
            switch (i7) {
                case 1:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IDataCallback");
                    sendCaptureConfig(parcel.readInt(), parcel.readInt(), parcel.readInt() != 0 ? (Surface) Surface.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IDataCallback");
                    sendTouchEvent(parcel.readInt() != 0 ? (MotionEvent) MotionEvent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IDataCallback");
                    boolean zIsForeground = isForeground();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsForeground ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IDataCallback");
                    boolean zIsPresentationShow = isPresentationShow();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsPresentationShow ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IDataCallback");
                    sendSharedMemory(parcel.readInt() != 0 ? h.a(SharedMemory.CREATOR.createFromParcel(parcel)) : null);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IDataCallback");
                    sendMemoryFile(parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IDataCallback");
                    boolean zIsReceiveAudioData = isReceiveAudioData();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsReceiveAudioData ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface("net.easyconn.carman.sdk.IDataCallback");
                    onConnectStatusChange(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }

        @Override // net.easyconn.carman.sdk.IDataCallback
        public abstract /* synthetic */ void sendCaptureConfig(int i7, int i8, Surface surface) throws RemoteException;

        @Override // net.easyconn.carman.sdk.IDataCallback
        public abstract /* synthetic */ void sendMemoryFile(ParcelFileDescriptor parcelFileDescriptor, int i7) throws RemoteException;

        @Override // net.easyconn.carman.sdk.IDataCallback
        public abstract /* synthetic */ void sendSharedMemory(SharedMemory sharedMemory) throws RemoteException;

        @Override // net.easyconn.carman.sdk.IDataCallback
        public abstract /* synthetic */ void sendTouchEvent(MotionEvent motionEvent) throws RemoteException;
    }

    boolean isForeground();

    boolean isPresentationShow();

    boolean isReceiveAudioData();

    void onConnectStatusChange(boolean z6);

    void sendCaptureConfig(int i7, int i8, Surface surface);

    void sendMemoryFile(ParcelFileDescriptor parcelFileDescriptor, int i7);

    void sendSharedMemory(SharedMemory sharedMemory);

    void sendTouchEvent(MotionEvent motionEvent);
}
