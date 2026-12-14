package com.carbit.carboxcore.core.system.pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.view.KeyEvent;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public interface IFStationManagerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T> T m1092Ooo(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m1093Ooo(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IFStationManagerService {
        static final int TRANSACTION_onEvent = 8;
        static final int TRANSACTION_onIMEEvent = 4;
        static final int TRANSACTION_onIMEEventACK = 5;
        static final int TRANSACTION_onKeyEvent = 3;
        static final int TRANSACTION_onRegSuccess = 6;
        static final int TRANSACTION_onStationEvent = 9;
        static final int TRANSACTION_onTouchEvent = 2;
        static final int TRANSACTION_onUnReg = 7;
        static final int TRANSACTION_showOrCancelToast = 10;
        static final int TRANSACTION_test = 1;

        public static class Proxy implements IFStationManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.pm.IFStationManagerService";
            }

            public void onEvent(int i7, int i8, FEventData fEventData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    IL1Iii.m1093Ooo(parcelObtain, fEventData, 0);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService
            public void onIMEEvent(String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService
            public void onIMEEventACK(String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService
            public void onKeyEvent(KeyEvent keyEvent, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                    IL1Iii.m1093Ooo(parcelObtain, keyEvent, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void onRegSuccess(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService
            public void onStationEvent(int i7, int i8, int i9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeInt(i9);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService
            public void onTouchEvent(MotionEvent motionEvent, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                    IL1Iii.m1093Ooo(parcelObtain, motionEvent, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void onUnReg(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService
            public void showOrCancelToast(boolean z6, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFStationManagerService
            public void test(float f7, float f8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                    parcelObtain.writeFloat(f7);
                    parcelObtain.writeFloat(f8);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.pm.IFStationManagerService");
        }

        public static IFStationManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IFStationManagerService)) ? new Proxy(iBinder) : (IFStationManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public abstract /* synthetic */ void onEvent(int i7, int i8, FEventData fEventData) throws RemoteException;

        public abstract /* synthetic */ void onIMEEvent(String str, int i7, int i8) throws RemoteException;

        public abstract /* synthetic */ void onIMEEventACK(String str, int i7, int i8) throws RemoteException;

        public abstract /* synthetic */ void onKeyEvent(KeyEvent keyEvent, int i7, int i8) throws RemoteException;

        public abstract /* synthetic */ void onRegSuccess(int i7) throws RemoteException;

        public abstract /* synthetic */ void onStationEvent(int i7, int i8, int i9) throws RemoteException;

        public abstract /* synthetic */ void onTouchEvent(MotionEvent motionEvent, int i7, int i8) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.pm.IFStationManagerService");
                return true;
            }
            switch (i7) {
                case 1:
                    test(parcel.readFloat(), parcel.readFloat());
                    break;
                case 2:
                    onTouchEvent((MotionEvent) IL1Iii.m1092Ooo(parcel, MotionEvent.CREATOR), parcel.readInt(), parcel.readInt());
                    break;
                case 3:
                    onKeyEvent((KeyEvent) IL1Iii.m1092Ooo(parcel, KeyEvent.CREATOR), parcel.readInt(), parcel.readInt());
                    break;
                case 4:
                    onIMEEvent(parcel.readString(), parcel.readInt(), parcel.readInt());
                    break;
                case 5:
                    onIMEEventACK(parcel.readString(), parcel.readInt(), parcel.readInt());
                    break;
                case 6:
                    onRegSuccess(parcel.readInt());
                    break;
                case 7:
                    onUnReg(parcel.readInt());
                    break;
                case 8:
                    onEvent(parcel.readInt(), parcel.readInt(), (FEventData) IL1Iii.m1092Ooo(parcel, FEventData.CREATOR));
                    break;
                case 9:
                    onStationEvent(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    break;
                case 10:
                    showOrCancelToast(parcel.readInt() != 0, parcel.readString(), parcel.readInt());
                    break;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
            parcel2.writeNoException();
            return true;
        }

        public abstract /* synthetic */ void onUnReg(int i7) throws RemoteException;

        public abstract /* synthetic */ void showOrCancelToast(boolean z6, String str, int i7) throws RemoteException;

        public abstract /* synthetic */ void test(float f7, float f8) throws RemoteException;
    }

    void onIMEEvent(String str, int i7, int i8) throws RemoteException;

    void onIMEEventACK(String str, int i7, int i8) throws RemoteException;

    void onKeyEvent(KeyEvent keyEvent, int i7, int i8) throws RemoteException;

    void onStationEvent(int i7, int i8, int i9) throws RemoteException;

    void onTouchEvent(MotionEvent motionEvent, int i7, int i8) throws RemoteException;

    void showOrCancelToast(boolean z6, String str, int i7) throws RemoteException;

    void test(float f7, float f8) throws RemoteException;
}
