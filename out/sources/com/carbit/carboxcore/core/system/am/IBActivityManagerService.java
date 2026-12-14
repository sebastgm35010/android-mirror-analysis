package com.carbit.carboxcore.core.system.am;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.carbit.carboxcore.entity.AppConfig;
import com.carbit.carboxcore.entity.UnbindRecord;
import com.carbit.carboxcore.entity.am.PendingResultData;
import com.carbit.carboxcore.entity.am.RunningAppProcessInfo;
import com.carbit.carboxcore.entity.am.RunningServiceInfo;
import com.carbit.carboxcore.entity.am.RunningTaskInfo;

/* JADX INFO: loaded from: classes.dex */
public interface IBActivityManagerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T> T m909Ooo(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m910Ooo(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IBActivityManagerService {
        static final int TRANSACTION_acquireContentProviderClient = 16;
        static final int TRANSACTION_bindService = 11;
        static final int TRANSACTION_finishBroadcast = 27;
        static final int TRANSACTION_getCallingActivity = 29;
        static final int TRANSACTION_getCallingPackage = 28;
        static final int TRANSACTION_getIntentSender = 31;
        static final int TRANSACTION_getPackageForIntentSender = 32;
        static final int TRANSACTION_getProcessWithPid = 4;
        static final int TRANSACTION_getRunningAppProcesses = 24;
        static final int TRANSACTION_getRunningServices = 25;
        static final int TRANSACTION_getSpaceLockerReferencedCount = 34;
        static final int TRANSACTION_getStartingAppPkg = 5;
        static final int TRANSACTION_getTaskInfo = 30;
        static final int TRANSACTION_getUidForIntentSender = 33;
        static final int TRANSACTION_initProcess = 1;
        static final int TRANSACTION_killProcessByPackageName = 3;
        static final int TRANSACTION_onActivityCreated = 19;
        static final int TRANSACTION_onActivityDestroyed = 22;
        static final int TRANSACTION_onActivityNewIntent = 21;
        static final int TRANSACTION_onActivityResumed = 20;
        static final int TRANSACTION_onFinishActivity = 23;
        static final int TRANSACTION_onServiceDestroy = 15;
        static final int TRANSACTION_onServiceUnbind = 14;
        static final int TRANSACTION_peekService = 18;
        static final int TRANSACTION_restartProcess = 2;
        static final int TRANSACTION_scheduleBroadcastReceiver = 26;
        static final int TRANSACTION_sendBroadcast = 17;
        static final int TRANSACTION_setSpaceLockerReferencedCount = 35;
        static final int TRANSACTION_startActivities = 8;
        static final int TRANSACTION_startActivity = 6;
        static final int TRANSACTION_startActivityAms = 7;
        static final int TRANSACTION_startService = 9;
        static final int TRANSACTION_stopService = 10;
        static final int TRANSACTION_stopServiceToken = 13;
        static final int TRANSACTION_unbindService = 12;

        public static class Proxy implements IBActivityManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public IBinder acquireContentProviderClient(ProviderInfo providerInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, providerInfo, 0);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public Intent bindService(Intent intent, IBinder iBinder, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Intent) IL1Iii.m909Ooo(parcelObtain2, Intent.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void finishBroadcast(PendingResultData pendingResultData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, pendingResultData, 0);
                    this.mRemote.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public ComponentName getCallingActivity(IBinder iBinder, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(29, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ComponentName) IL1Iii.m909Ooo(parcelObtain2, ComponentName.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public String getCallingPackage(IBinder iBinder, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void getIntentSender(IBinder iBinder, String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(31, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.am.IBActivityManagerService";
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public String getPackageForIntentSender(IBinder iBinder, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(32, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public AppConfig getProcessWithPid(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (AppConfig) IL1Iii.m909Ooo(parcelObtain2, AppConfig.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public RunningAppProcessInfo getRunningAppProcesses(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (RunningAppProcessInfo) IL1Iii.m909Ooo(parcelObtain2, RunningAppProcessInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public RunningServiceInfo getRunningServices(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (RunningServiceInfo) IL1Iii.m909Ooo(parcelObtain2, RunningServiceInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public int getSpaceLockerReferencedCount(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(34, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public String getStartingAppPkg() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public RunningTaskInfo getTaskInfo(int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(30, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (RunningTaskInfo) IL1Iii.m909Ooo(parcelObtain2, RunningTaskInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public int getUidForIntentSender(IBinder iBinder, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(33, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public AppConfig initProcess(String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (AppConfig) IL1Iii.m909Ooo(parcelObtain2, AppConfig.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void killProcessByPackageName(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void onActivityCreated(int i7, IBinder iBinder, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void onActivityDestroyed(IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void onActivityNewIntent(IBinder iBinder, Intent intent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void onActivityResumed(IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void onFinishActivity(IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void onServiceDestroy(Intent intent, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public UnbindRecord onServiceUnbind(Intent intent, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (UnbindRecord) IL1Iii.m909Ooo(parcelObtain2, UnbindRecord.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public IBinder peekService(Intent intent, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void restartProcess(String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    IL1Iii.m910Ooo(parcelObtain, pendingResultData, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public Intent sendBroadcast(Intent intent, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Intent) IL1Iii.m909Ooo(parcelObtain2, Intent.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public int setSpaceLockerReferencedCount(int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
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

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public int startActivities(int i7, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeTypedArray(intentArr, 0);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeStrongBinder(iBinder);
                    IL1Iii.m910Ooo(parcelObtain, bundle, 0);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void startActivity(Intent intent, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public int startActivityAms(int i7, Intent intent, String str, IBinder iBinder, String str2, int i8, int i9, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeInt(i7);
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeInt(i9);
                    IL1Iii.m910Ooo(parcelObtain, bundle, 0);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public ComponentName startService(Intent intent, String str, boolean z6, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ComponentName) IL1Iii.m909Ooo(parcelObtain2, ComponentName.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public int stopService(Intent intent, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void stopServiceToken(ComponentName componentName, IBinder iBinder, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    IL1Iii.m910Ooo(parcelObtain, componentName, 0);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
            public void unbindService(IBinder iBinder, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.am.IBActivityManagerService");
        }

        public static IBActivityManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBActivityManagerService)) ? new Proxy(iBinder) : (IBActivityManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ IBinder acquireContentProviderClient(ProviderInfo providerInfo) throws RemoteException;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ Intent bindService(Intent intent, IBinder iBinder, String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void finishBroadcast(PendingResultData pendingResultData) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ ComponentName getCallingActivity(IBinder iBinder, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ String getCallingPackage(IBinder iBinder, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void getIntentSender(IBinder iBinder, String str, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ String getPackageForIntentSender(IBinder iBinder, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ AppConfig getProcessWithPid(int i7) throws RemoteException;

        public abstract /* synthetic */ RunningAppProcessInfo getRunningAppProcesses(String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ RunningServiceInfo getRunningServices(String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ int getSpaceLockerReferencedCount(int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ String getStartingAppPkg() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ RunningTaskInfo getTaskInfo(int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ int getUidForIntentSender(IBinder iBinder, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ AppConfig initProcess(String str, String str2, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void killProcessByPackageName(String str) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void onActivityCreated(int i7, IBinder iBinder, String str) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void onActivityDestroyed(IBinder iBinder) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void onActivityNewIntent(IBinder iBinder, Intent intent) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void onActivityResumed(IBinder iBinder) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void onFinishActivity(IBinder iBinder) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void onServiceDestroy(Intent intent, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ UnbindRecord onServiceUnbind(Intent intent, int i7) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            Parcelable parcelableInitProcess;
            String startingAppPkg;
            int iStartActivityAms;
            IBinder iBinderAcquireContentProviderClient;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.am.IBActivityManagerService");
                return true;
            }
            switch (i7) {
                case 1:
                    parcelableInitProcess = initProcess(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m910Ooo(parcel2, parcelableInitProcess, 1);
                    return true;
                case 2:
                    restartProcess(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    killProcessByPackageName(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcelableInitProcess = getProcessWithPid(parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m910Ooo(parcel2, parcelableInitProcess, 1);
                    return true;
                case 5:
                    startingAppPkg = getStartingAppPkg();
                    parcel2.writeNoException();
                    parcel2.writeString(startingAppPkg);
                    return true;
                case 6:
                    startActivity((Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    iStartActivityAms = startActivityAms(parcel.readInt(), (Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR), parcel.readString(), parcel.readStrongBinder(), parcel.readString(), parcel.readInt(), parcel.readInt(), (Bundle) IL1Iii.m909Ooo(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                case 8:
                    iStartActivityAms = startActivities(parcel.readInt(), (Intent[]) parcel.createTypedArray(Intent.CREATOR), parcel.createStringArray(), parcel.readStrongBinder(), (Bundle) IL1Iii.m909Ooo(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                case 9:
                    parcelableInitProcess = startService((Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt() != 0, parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m910Ooo(parcel2, parcelableInitProcess, 1);
                    return true;
                case 10:
                    iStartActivityAms = stopService((Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                case 11:
                    parcelableInitProcess = bindService((Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR), parcel.readStrongBinder(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m910Ooo(parcel2, parcelableInitProcess, 1);
                    return true;
                case 12:
                    unbindService(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    stopServiceToken((ComponentName) IL1Iii.m909Ooo(parcel, ComponentName.CREATOR), parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcelableInitProcess = onServiceUnbind((Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m910Ooo(parcel2, parcelableInitProcess, 1);
                    return true;
                case 15:
                    onServiceDestroy((Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 16:
                    iBinderAcquireContentProviderClient = acquireContentProviderClient((ProviderInfo) IL1Iii.m909Ooo(parcel, ProviderInfo.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iBinderAcquireContentProviderClient);
                    return true;
                case 17:
                    parcelableInitProcess = sendBroadcast((Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m910Ooo(parcel2, parcelableInitProcess, 1);
                    return true;
                case 18:
                    iBinderAcquireContentProviderClient = peekService((Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iBinderAcquireContentProviderClient);
                    return true;
                case 19:
                    onActivityCreated(parcel.readInt(), parcel.readStrongBinder(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 20:
                    onActivityResumed(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case 21:
                    onActivityNewIntent(parcel.readStrongBinder(), (Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    onActivityDestroyed(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case 23:
                    onFinishActivity(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case 24:
                    parcelableInitProcess = getRunningAppProcesses(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m910Ooo(parcel2, parcelableInitProcess, 1);
                    return true;
                case 25:
                    parcelableInitProcess = getRunningServices(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m910Ooo(parcel2, parcelableInitProcess, 1);
                    return true;
                case 26:
                    scheduleBroadcastReceiver((Intent) IL1Iii.m909Ooo(parcel, Intent.CREATOR), (PendingResultData) IL1Iii.m909Ooo(parcel, PendingResultData.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 27:
                    finishBroadcast((PendingResultData) IL1Iii.m909Ooo(parcel, PendingResultData.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 28:
                    startingAppPkg = getCallingPackage(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(startingAppPkg);
                    return true;
                case 29:
                    parcelableInitProcess = getCallingActivity(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m910Ooo(parcel2, parcelableInitProcess, 1);
                    return true;
                case 30:
                    parcelableInitProcess = getTaskInfo(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m910Ooo(parcel2, parcelableInitProcess, 1);
                    return true;
                case 31:
                    getIntentSender(parcel.readStrongBinder(), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 32:
                    startingAppPkg = getPackageForIntentSender(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(startingAppPkg);
                    return true;
                case 33:
                    iStartActivityAms = getUidForIntentSender(parcel.readStrongBinder(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                case 34:
                    iStartActivityAms = getSpaceLockerReferencedCount(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                case 35:
                    iStartActivityAms = setSpaceLockerReferencedCount(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartActivityAms);
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ IBinder peekService(Intent intent, String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void restartProcess(String str, String str2, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ Intent sendBroadcast(Intent intent, String str, int i7) throws RemoteException;

        public abstract /* synthetic */ int setSpaceLockerReferencedCount(int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ int startActivities(int i7, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void startActivity(Intent intent, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ int startActivityAms(int i7, Intent intent, String str, IBinder iBinder, String str2, int i8, int i9, Bundle bundle) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ ComponentName startService(Intent intent, String str, boolean z6, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ int stopService(Intent intent, String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void stopServiceToken(ComponentName componentName, IBinder iBinder, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.am.IBActivityManagerService
        public abstract /* synthetic */ void unbindService(IBinder iBinder, int i7) throws RemoteException;
    }

    IBinder acquireContentProviderClient(ProviderInfo providerInfo) throws RemoteException;

    Intent bindService(Intent intent, IBinder iBinder, String str, int i7) throws RemoteException;

    void finishBroadcast(PendingResultData pendingResultData) throws RemoteException;

    ComponentName getCallingActivity(IBinder iBinder, int i7) throws RemoteException;

    String getCallingPackage(IBinder iBinder, int i7) throws RemoteException;

    void getIntentSender(IBinder iBinder, String str, int i7, int i8) throws RemoteException;

    String getPackageForIntentSender(IBinder iBinder, int i7) throws RemoteException;

    AppConfig getProcessWithPid(int i7) throws RemoteException;

    RunningServiceInfo getRunningServices(String str, int i7) throws RemoteException;

    int getSpaceLockerReferencedCount(int i7) throws RemoteException;

    String getStartingAppPkg() throws RemoteException;

    RunningTaskInfo getTaskInfo(int i7, int i8) throws RemoteException;

    int getUidForIntentSender(IBinder iBinder, int i7) throws RemoteException;

    AppConfig initProcess(String str, String str2, int i7) throws RemoteException;

    void killProcessByPackageName(String str) throws RemoteException;

    void onActivityCreated(int i7, IBinder iBinder, String str) throws RemoteException;

    void onActivityDestroyed(IBinder iBinder) throws RemoteException;

    void onActivityNewIntent(IBinder iBinder, Intent intent) throws RemoteException;

    void onActivityResumed(IBinder iBinder) throws RemoteException;

    void onFinishActivity(IBinder iBinder) throws RemoteException;

    void onServiceDestroy(Intent intent, int i7) throws RemoteException;

    UnbindRecord onServiceUnbind(Intent intent, int i7) throws RemoteException;

    IBinder peekService(Intent intent, String str, int i7) throws RemoteException;

    void restartProcess(String str, String str2, int i7) throws RemoteException;

    void scheduleBroadcastReceiver(Intent intent, PendingResultData pendingResultData, int i7) throws RemoteException;

    Intent sendBroadcast(Intent intent, String str, int i7) throws RemoteException;

    int startActivities(int i7, Intent[] intentArr, String[] strArr, IBinder iBinder, Bundle bundle) throws RemoteException;

    void startActivity(Intent intent, int i7, int i8) throws RemoteException;

    int startActivityAms(int i7, Intent intent, String str, IBinder iBinder, String str2, int i8, int i9, Bundle bundle) throws RemoteException;

    ComponentName startService(Intent intent, String str, boolean z6, int i7) throws RemoteException;

    int stopService(Intent intent, String str, int i7) throws RemoteException;

    void stopServiceToken(ComponentName componentName, IBinder iBinder, int i7) throws RemoteException;

    void unbindService(IBinder iBinder, int i7) throws RemoteException;
}
