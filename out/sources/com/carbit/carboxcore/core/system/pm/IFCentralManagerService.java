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
public interface IFCentralManagerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T> T m1088Ooo(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m1089Ooo(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IFCentralManagerService {
        static final int TRANSACTION_checkCurrentVDIPProcess = 21;
        static final int TRANSACTION_clearVDIPSystem = 29;
        static final int TRANSACTION_destoryCurrentVDIPProcess = 20;
        static final int TRANSACTION_getBootData = 13;
        static final int TRANSACTION_getCurrentVDIPProcessInfo = 17;
        static final int TRANSACTION_getCurrentVDIPProcessInitStatus = 35;
        static final int TRANSACTION_getIsProcessDestory = 27;
        static final int TRANSACTION_getPId = 3;
        static final int TRANSACTION_getStationWinStatus = 31;
        static final int TRANSACTION_getSurfaceInfo = 15;
        static final int TRANSACTION_getVDIPId = 2;
        static final int TRANSACTION_getVDIPMainPid = 33;
        static final int TRANSACTION_getVDIPRegState = 22;
        static final int TRANSACTION_getVDIPState = 19;
        static final int TRANSACTION_getVDipWinToken = 4;
        static final int TRANSACTION_getVDipWinType = 5;
        static final int TRANSACTION_onIMEEvent = 11;
        static final int TRANSACTION_onIMEEventACK = 10;
        static final int TRANSACTION_onKeyEvent = 9;
        static final int TRANSACTION_onTouchEvent = 8;
        static final int TRANSACTION_pauseStation = 25;
        static final int TRANSACTION_regStation = 6;
        static final int TRANSACTION_resetVDIPSystem = 28;
        static final int TRANSACTION_resumeStation = 26;
        static final int TRANSACTION_retsetVDIPProcess = 34;
        static final int TRANSACTION_setBootData = 12;
        static final int TRANSACTION_setCurrentVDIPProcessInfo = 16;
        static final int TRANSACTION_setCurrentVDIPProcessPkgName = 32;
        static final int TRANSACTION_setStationWinStatus = 30;
        static final int TRANSACTION_setSurfaceInfo = 14;
        static final int TRANSACTION_setVDIPInfo = 1;
        static final int TRANSACTION_setVDIPRegState = 23;
        static final int TRANSACTION_setVDIPState = 18;
        static final int TRANSACTION_showOrCancelToast = 36;
        static final int TRANSACTION_test = 7;
        static final int TRANSACTION_unregStation = 24;

        public static class Proxy implements IFCentralManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int checkCurrentVDIPProcess(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public int clearVDIPSystem() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    this.mRemote.transact(29, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int destoryCurrentVDIPProcess(int i7, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public FBootData getBootData() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (FBootData) IL1Iii.m1088Ooo(parcelObtain2, FBootData.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public FProcessInfo getCurrentVDIPProcessInfo(int i7, int i8, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (FProcessInfo) IL1Iii.m1088Ooo(parcelObtain2, FProcessInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int getCurrentVDIPProcessInitStatus(String str, String str2, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(35, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.pm.IFCentralManagerService";
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public boolean getIsProcessDestory(int i7, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public int getPId() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int getStationWinStatus(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(31, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public FSurfaceInfo getSurfaceInfo() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (FSurfaceInfo) IL1Iii.m1088Ooo(parcelObtain2, FSurfaceInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int getVDIPId() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int getVDIPMainPid(String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(33, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int getVDIPRegState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public int getVDIPState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public IBinder getVDipWinToken() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int getVDipWinType() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void onIMEEvent(String str, int i7, int i8, int i9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeInt(i9);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void onIMEEventACK(String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void onKeyEvent(KeyEvent keyEvent, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    IL1Iii.m1089Ooo(parcelObtain, keyEvent, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void onTouchEvent(MotionEvent motionEvent, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    IL1Iii.m1089Ooo(parcelObtain, motionEvent, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public int pauseStation(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int regStation(int i7, IFStationManagerService iFStationManagerService) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeStrongInterface(iFStationManagerService);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public int resetVDIPSystem() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    this.mRemote.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int resumeStation(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int retsetVDIPProcess(int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(34, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void setBootData(FBootData fBootData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    IL1Iii.m1089Ooo(parcelObtain, fBootData, 0);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void setCurrentVDIPProcessInfo(FProcessInfo fProcessInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    IL1Iii.m1089Ooo(parcelObtain, fProcessInfo, 0);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int setCurrentVDIPProcessPkgName(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeString(str);
                    this.mRemote.transact(32, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void setStationWinStatus(int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(30, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void setSurfaceInfo(FSurfaceInfo fSurfaceInfo, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    IL1Iii.m1089Ooo(parcelObtain, fSurfaceInfo, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void setVDIPInfo(FVDIPInfo fVDIPInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    IL1Iii.m1089Ooo(parcelObtain, fVDIPInfo, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setVDIPRegState(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setVDIPState(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void showOrCancelToast(int i7, boolean z6, String str, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(36, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public void test(float f7, float f8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeFloat(f7);
                    parcelObtain.writeFloat(f8);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
            public int unregStation(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
        }

        public static IFCentralManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IFCentralManagerService)) ? new Proxy(iBinder) : (IFCentralManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int checkCurrentVDIPProcess(String str, int i7) throws RemoteException;

        public abstract /* synthetic */ int clearVDIPSystem() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int destoryCurrentVDIPProcess(int i7, String str) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ FBootData getBootData() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ FProcessInfo getCurrentVDIPProcessInfo(int i7, int i8, String str, String str2) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int getCurrentVDIPProcessInitStatus(String str, String str2, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ boolean getIsProcessDestory(int i7, String str, String str2) throws RemoteException;

        public abstract /* synthetic */ int getPId() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int getStationWinStatus(int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ FSurfaceInfo getSurfaceInfo() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int getVDIPId() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int getVDIPMainPid(String str, String str2, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int getVDIPRegState() throws RemoteException;

        public abstract /* synthetic */ int getVDIPState() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ IBinder getVDipWinToken() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int getVDipWinType() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void onIMEEvent(String str, int i7, int i8, int i9) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void onIMEEventACK(String str, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void onKeyEvent(KeyEvent keyEvent, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void onTouchEvent(MotionEvent motionEvent, int i7, int i8) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            Parcelable bootData;
            int vDIPId;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.pm.IFCentralManagerService");
                return true;
            }
            switch (i7) {
                case 1:
                    setVDIPInfo((FVDIPInfo) IL1Iii.m1088Ooo(parcel, FVDIPInfo.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    vDIPId = getVDIPId();
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 3:
                    vDIPId = getPId();
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 4:
                    IBinder vDipWinToken = getVDipWinToken();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(vDipWinToken);
                    return true;
                case 5:
                    vDIPId = getVDipWinType();
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 6:
                    vDIPId = regStation(parcel.readInt(), IFStationManagerService.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 7:
                    test(parcel.readFloat(), parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    onTouchEvent((MotionEvent) IL1Iii.m1088Ooo(parcel, MotionEvent.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 9:
                    onKeyEvent((KeyEvent) IL1Iii.m1088Ooo(parcel, KeyEvent.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    onIMEEventACK(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    onIMEEvent(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    setBootData((FBootData) IL1Iii.m1088Ooo(parcel, FBootData.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 13:
                    bootData = getBootData();
                    parcel2.writeNoException();
                    IL1Iii.m1089Ooo(parcel2, bootData, 1);
                    return true;
                case 14:
                    setSurfaceInfo((FSurfaceInfo) IL1Iii.m1088Ooo(parcel, FSurfaceInfo.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    bootData = getSurfaceInfo();
                    parcel2.writeNoException();
                    IL1Iii.m1089Ooo(parcel2, bootData, 1);
                    return true;
                case 16:
                    setCurrentVDIPProcessInfo((FProcessInfo) IL1Iii.m1088Ooo(parcel, FProcessInfo.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 17:
                    bootData = getCurrentVDIPProcessInfo(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    IL1Iii.m1089Ooo(parcel2, bootData, 1);
                    return true;
                case 18:
                    setVDIPState(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 19:
                    vDIPId = getVDIPState();
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 20:
                    vDIPId = destoryCurrentVDIPProcess(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 21:
                    vDIPId = checkCurrentVDIPProcess(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 22:
                    vDIPId = getVDIPRegState();
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 23:
                    setVDIPRegState(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 24:
                    vDIPId = unregStation(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 25:
                    vDIPId = pauseStation(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 26:
                    vDIPId = resumeStation(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 27:
                    vDIPId = getIsProcessDestory(parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 28:
                    vDIPId = resetVDIPSystem();
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 29:
                    vDIPId = clearVDIPSystem();
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 30:
                    setStationWinStatus(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 31:
                    vDIPId = getStationWinStatus(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 32:
                    vDIPId = setCurrentVDIPProcessPkgName(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 33:
                    vDIPId = getVDIPMainPid(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 34:
                    vDIPId = retsetVDIPProcess(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 35:
                    vDIPId = getCurrentVDIPProcessInitStatus(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(vDIPId);
                    return true;
                case 36:
                    showOrCancelToast(parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }

        public abstract /* synthetic */ int pauseStation(int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int regStation(int i7, IFStationManagerService iFStationManagerService) throws RemoteException;

        public abstract /* synthetic */ int resetVDIPSystem() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int resumeStation(int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int retsetVDIPProcess(int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void setBootData(FBootData fBootData) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void setCurrentVDIPProcessInfo(FProcessInfo fProcessInfo) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int setCurrentVDIPProcessPkgName(String str) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void setStationWinStatus(int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void setSurfaceInfo(FSurfaceInfo fSurfaceInfo, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void setVDIPInfo(FVDIPInfo fVDIPInfo) throws RemoteException;

        public abstract /* synthetic */ void setVDIPRegState(int i7) throws RemoteException;

        public abstract /* synthetic */ void setVDIPState(int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void showOrCancelToast(int i7, boolean z6, String str, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ void test(float f7, float f8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IFCentralManagerService
        public abstract /* synthetic */ int unregStation(int i7) throws RemoteException;
    }

    int checkCurrentVDIPProcess(String str, int i7) throws RemoteException;

    int destoryCurrentVDIPProcess(int i7, String str) throws RemoteException;

    FBootData getBootData() throws RemoteException;

    FProcessInfo getCurrentVDIPProcessInfo(int i7, int i8, String str, String str2) throws RemoteException;

    int getCurrentVDIPProcessInitStatus(String str, String str2, int i7, int i8) throws RemoteException;

    boolean getIsProcessDestory(int i7, String str, String str2) throws RemoteException;

    int getStationWinStatus(int i7) throws RemoteException;

    FSurfaceInfo getSurfaceInfo() throws RemoteException;

    int getVDIPId() throws RemoteException;

    int getVDIPMainPid(String str, String str2, int i7) throws RemoteException;

    int getVDIPRegState() throws RemoteException;

    IBinder getVDipWinToken() throws RemoteException;

    int getVDipWinType() throws RemoteException;

    void onIMEEvent(String str, int i7, int i8, int i9) throws RemoteException;

    void onIMEEventACK(String str, int i7, int i8) throws RemoteException;

    void onKeyEvent(KeyEvent keyEvent, int i7, int i8) throws RemoteException;

    void onTouchEvent(MotionEvent motionEvent, int i7, int i8) throws RemoteException;

    int regStation(int i7, IFStationManagerService iFStationManagerService) throws RemoteException;

    int resumeStation(int i7) throws RemoteException;

    int retsetVDIPProcess(int i7, int i8) throws RemoteException;

    void setBootData(FBootData fBootData) throws RemoteException;

    void setCurrentVDIPProcessInfo(FProcessInfo fProcessInfo) throws RemoteException;

    int setCurrentVDIPProcessPkgName(String str) throws RemoteException;

    void setStationWinStatus(int i7, int i8) throws RemoteException;

    void setSurfaceInfo(FSurfaceInfo fSurfaceInfo, int i7) throws RemoteException;

    void setVDIPInfo(FVDIPInfo fVDIPInfo) throws RemoteException;

    void showOrCancelToast(int i7, boolean z6, String str, int i8) throws RemoteException;

    void test(float f7, float f8) throws RemoteException;

    int unregStation(int i7) throws RemoteException;
}
