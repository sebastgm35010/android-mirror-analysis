package com.carbit.carboxcore.core.system.pm;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import com.carbit.carboxcore.entity.pm.InstallOption;
import com.carbit.carboxcore.entity.pm.InstallResult;
import com.carbit.carboxcore.entity.pm.InstalledPackage;
import com.carbit.carboxcore.entity.pm.ReceiverInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IBPackageManagerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T> T m1080Ooo(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m1082Ooo(Parcel parcel, List<T> list, int i7) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i8 = 0; i8 < size; i8++) {
                m1081Ooo(parcel, list.get(i8), i7);
            }
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m1081Ooo(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IBPackageManagerService {
        static final int TRANSACTION_clearPackage = 23;
        static final int TRANSACTION_deleteUser = 25;
        static final int TRANSACTION_getActivityInfo = 12;
        static final int TRANSACTION_getApplicationInfo = 7;
        static final int TRANSACTION_getInstalledApplications = 14;
        static final int TRANSACTION_getInstalledPackagesAsUser = 27;
        static final int TRANSACTION_getInstalledPackagesPFD = 15;
        static final int TRANSACTION_getPackageInfoPFD = 8;
        static final int TRANSACTION_getPackagesForUid = 28;
        static final int TRANSACTION_getProcessStartIndex = 29;
        static final int TRANSACTION_getProviderInfo = 13;
        static final int TRANSACTION_getReceiverInfo = 10;
        static final int TRANSACTION_getReceiverInfos = 11;
        static final int TRANSACTION_getServiceInfo = 9;
        static final int TRANSACTION_getUidByPid = 1;
        static final int TRANSACTION_installPackageAsUser = 20;
        static final int TRANSACTION_isInstalled = 26;
        static final int TRANSACTION_queryBroadcastReceivers = 17;
        static final int TRANSACTION_queryContentProviders = 19;
        static final int TRANSACTION_queryIntentActivities = 16;
        static final int TRANSACTION_queryIntentServices = 18;
        static final int TRANSACTION_resolveActivity = 3;
        static final int TRANSACTION_resolveContentProvider = 4;
        static final int TRANSACTION_resolveIntent = 5;
        static final int TRANSACTION_resolveService = 2;
        static final int TRANSACTION_setComponentEnabledSetting = 6;
        static final int TRANSACTION_stopPackage = 24;
        static final int TRANSACTION_uninstallPackage = 22;
        static final int TRANSACTION_uninstallPackageAsUser = 21;

        public static class Proxy implements IBPackageManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public void clearPackage(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void deleteUser(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ActivityInfo getActivityInfo(ComponentName componentName, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, componentName, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ActivityInfo) IL1Iii.m1080Ooo(parcelObtain2, ActivityInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ApplicationInfo getApplicationInfo(int i7, String str, int i8, int i9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeInt(i9);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ApplicationInfo) IL1Iii.m1080Ooo(parcelObtain2, ApplicationInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public List<ApplicationInfo> getInstalledApplications(int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ApplicationInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public List<InstalledPackage> getInstalledPackagesAsUser(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(InstalledPackage.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ParcelFileDescriptor getInstalledPackagesPFD(int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ParcelFileDescriptor) IL1Iii.m1080Ooo(parcelObtain2, ParcelFileDescriptor.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.pm.IBPackageManagerService";
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ParcelFileDescriptor getPackageInfoPFD(String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ParcelFileDescriptor) IL1Iii.m1080Ooo(parcelObtain2, ParcelFileDescriptor.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public String[] getPackagesForUid(int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public int getProcessStartIndex(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    this.mRemote.transact(29, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ProviderInfo getProviderInfo(ComponentName componentName, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, componentName, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ProviderInfo) IL1Iii.m1080Ooo(parcelObtain2, ProviderInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ActivityInfo getReceiverInfo(ComponentName componentName, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, componentName, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ActivityInfo) IL1Iii.m1080Ooo(parcelObtain2, ActivityInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public List<ReceiverInfo> getReceiverInfos(String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ReceiverInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ServiceInfo getServiceInfo(ComponentName componentName, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, componentName, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ServiceInfo) IL1Iii.m1080Ooo(parcelObtain2, ServiceInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public int getUidByPid(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public InstallResult installPackageAsUser(String str, InstallOption installOption, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    IL1Iii.m1081Ooo(parcelObtain, installOption, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (InstallResult) IL1Iii.m1080Ooo(parcelObtain2, InstallResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public boolean isInstalled(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i7, String str, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public List<ProviderInfo> queryContentProviders(String str, int i7, int i8, int i9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeInt(i9);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ProviderInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public List<ResolveInfo> queryIntentActivities(Intent intent, int i7, String str, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public List<ResolveInfo> queryIntentServices(Intent intent, String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ResolveInfo resolveActivity(Intent intent, int i7, String str, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ResolveInfo) IL1Iii.m1080Ooo(parcelObtain2, ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ProviderInfo resolveContentProvider(String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ProviderInfo) IL1Iii.m1080Ooo(parcelObtain2, ProviderInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ResolveInfo resolveIntent(Intent intent, String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ResolveInfo) IL1Iii.m1080Ooo(parcelObtain2, ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public ResolveInfo resolveService(Intent intent, int i7, String str, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, intent, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ResolveInfo) IL1Iii.m1080Ooo(parcelObtain2, ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public void setComponentEnabledSetting(ComponentName componentName, int i7, int i8, int i9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    IL1Iii.m1081Ooo(parcelObtain, componentName, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeInt(i9);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void stopPackage(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void uninstallPackage(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
            public void uninstallPackageAsUser(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
        }

        public static IBPackageManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBPackageManagerService)) ? new Proxy(iBinder) : (IBPackageManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public abstract /* synthetic */ void clearPackage(String str, int i7) throws RemoteException;

        public abstract /* synthetic */ void deleteUser(int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ActivityInfo getActivityInfo(ComponentName componentName, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ApplicationInfo getApplicationInfo(int i7, String str, int i8, int i9) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ List getInstalledApplications(int i7, int i8) throws RemoteException;

        public abstract /* synthetic */ List getInstalledPackagesAsUser(int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ParcelFileDescriptor getInstalledPackagesPFD(int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ParcelFileDescriptor getPackageInfoPFD(String str, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ String[] getPackagesForUid(int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ int getProcessStartIndex(String str) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ProviderInfo getProviderInfo(ComponentName componentName, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ActivityInfo getReceiverInfo(ComponentName componentName, int i7, int i8) throws RemoteException;

        public abstract /* synthetic */ List getReceiverInfos(String str, String str2, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ServiceInfo getServiceInfo(ComponentName componentName, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ int getUidByPid(int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ InstallResult installPackageAsUser(String str, InstallOption installOption, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ boolean isInstalled(String str, int i7) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            Parcelable parcelableResolveService;
            List receiverInfos;
            int uidByPid;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.pm.IBPackageManagerService");
                return true;
            }
            switch (i7) {
                case 1:
                    uidByPid = getUidByPid(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(uidByPid);
                    return true;
                case 2:
                    parcelableResolveService = resolveService((Intent) IL1Iii.m1080Ooo(parcel, Intent.CREATOR), parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 3:
                    parcelableResolveService = resolveActivity((Intent) IL1Iii.m1080Ooo(parcel, Intent.CREATOR), parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 4:
                    parcelableResolveService = resolveContentProvider(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 5:
                    parcelableResolveService = resolveIntent((Intent) IL1Iii.m1080Ooo(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 6:
                    setComponentEnabledSetting((ComponentName) IL1Iii.m1080Ooo(parcel, ComponentName.CREATOR), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcelableResolveService = getApplicationInfo(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 8:
                    parcelableResolveService = getPackageInfoPFD(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 9:
                    parcelableResolveService = getServiceInfo((ComponentName) IL1Iii.m1080Ooo(parcel, ComponentName.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 10:
                    parcelableResolveService = getReceiverInfo((ComponentName) IL1Iii.m1080Ooo(parcel, ComponentName.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 11:
                    receiverInfos = getReceiverInfos(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1082Ooo(parcel2, receiverInfos, 1);
                    return true;
                case 12:
                    parcelableResolveService = getActivityInfo((ComponentName) IL1Iii.m1080Ooo(parcel, ComponentName.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 13:
                    parcelableResolveService = getProviderInfo((ComponentName) IL1Iii.m1080Ooo(parcel, ComponentName.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 14:
                    receiverInfos = getInstalledApplications(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1082Ooo(parcel2, receiverInfos, 1);
                    return true;
                case 15:
                    parcelableResolveService = getInstalledPackagesPFD(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 16:
                    receiverInfos = queryIntentActivities((Intent) IL1Iii.m1080Ooo(parcel, Intent.CREATOR), parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1082Ooo(parcel2, receiverInfos, 1);
                    return true;
                case 17:
                    receiverInfos = queryBroadcastReceivers((Intent) IL1Iii.m1080Ooo(parcel, Intent.CREATOR), parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1082Ooo(parcel2, receiverInfos, 1);
                    return true;
                case 18:
                    receiverInfos = queryIntentServices((Intent) IL1Iii.m1080Ooo(parcel, Intent.CREATOR), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1082Ooo(parcel2, receiverInfos, 1);
                    return true;
                case 19:
                    receiverInfos = queryContentProviders(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1082Ooo(parcel2, receiverInfos, 1);
                    return true;
                case 20:
                    parcelableResolveService = installPackageAsUser(parcel.readString(), (InstallOption) IL1Iii.m1080Ooo(parcel, InstallOption.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1081Ooo(parcel2, parcelableResolveService, 1);
                    return true;
                case 21:
                    uninstallPackageAsUser(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 22:
                    uninstallPackage(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 23:
                    clearPackage(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 24:
                    stopPackage(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 25:
                    deleteUser(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 26:
                    uidByPid = isInstalled(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(uidByPid);
                    return true;
                case 27:
                    receiverInfos = getInstalledPackagesAsUser(parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m1082Ooo(parcel2, receiverInfos, 1);
                    return true;
                case 28:
                    String[] packagesForUid = getPackagesForUid(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStringArray(packagesForUid);
                    return true;
                case 29:
                    uidByPid = getProcessStartIndex(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(uidByPid);
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ List queryBroadcastReceivers(Intent intent, int i7, String str, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ List queryContentProviders(String str, int i7, int i8, int i9) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ List queryIntentActivities(Intent intent, int i7, String str, int i8) throws RemoteException;

        public abstract /* synthetic */ List queryIntentServices(Intent intent, String str, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ResolveInfo resolveActivity(Intent intent, int i7, String str, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ProviderInfo resolveContentProvider(String str, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ResolveInfo resolveIntent(Intent intent, String str, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ ResolveInfo resolveService(Intent intent, int i7, String str, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ void setComponentEnabledSetting(ComponentName componentName, int i7, int i8, int i9) throws RemoteException;

        public abstract /* synthetic */ void stopPackage(String str, int i7) throws RemoteException;

        public abstract /* synthetic */ void uninstallPackage(String str) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService
        public abstract /* synthetic */ void uninstallPackageAsUser(String str, int i7) throws RemoteException;
    }

    ActivityInfo getActivityInfo(ComponentName componentName, int i7, int i8) throws RemoteException;

    ApplicationInfo getApplicationInfo(int i7, String str, int i8, int i9) throws RemoteException;

    List<ApplicationInfo> getInstalledApplications(int i7, int i8) throws RemoteException;

    ParcelFileDescriptor getInstalledPackagesPFD(int i7, int i8) throws RemoteException;

    ParcelFileDescriptor getPackageInfoPFD(String str, int i7, int i8) throws RemoteException;

    String[] getPackagesForUid(int i7, int i8) throws RemoteException;

    int getProcessStartIndex(String str) throws RemoteException;

    ProviderInfo getProviderInfo(ComponentName componentName, int i7, int i8) throws RemoteException;

    ActivityInfo getReceiverInfo(ComponentName componentName, int i7, int i8) throws RemoteException;

    ServiceInfo getServiceInfo(ComponentName componentName, int i7, int i8) throws RemoteException;

    int getUidByPid(int i7) throws RemoteException;

    InstallResult installPackageAsUser(String str, InstallOption installOption, int i7) throws RemoteException;

    boolean isInstalled(String str, int i7) throws RemoteException;

    List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i7, String str, int i8) throws RemoteException;

    List<ProviderInfo> queryContentProviders(String str, int i7, int i8, int i9) throws RemoteException;

    List<ResolveInfo> queryIntentActivities(Intent intent, int i7, String str, int i8) throws RemoteException;

    ResolveInfo resolveActivity(Intent intent, int i7, String str, int i8) throws RemoteException;

    ProviderInfo resolveContentProvider(String str, int i7, int i8) throws RemoteException;

    ResolveInfo resolveIntent(Intent intent, String str, int i7, int i8) throws RemoteException;

    ResolveInfo resolveService(Intent intent, int i7, String str, int i8) throws RemoteException;

    void setComponentEnabledSetting(ComponentName componentName, int i7, int i8, int i9) throws RemoteException;

    void uninstallPackageAsUser(String str, int i7) throws RemoteException;
}
