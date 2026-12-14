package com.carbit.carbox.CBCore.p;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import com.carbit.carbox.CBCore.p.iILLL1;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.core.system.pm.IBPackageManagerService;
import com.carbit.carboxcore.entity.pm.InstallOption;
import com.carbit.carboxcore.entity.pm.InstallResult;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class iILLL1 extends ILL<IBPackageManagerService> {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final iILLL1 f650Ooo = new iILLL1();

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static iILLL1 m550O() {
        return f650Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m561O8oO888(Throwable th) {
        th.printStackTrace();
    }

    public final int Oo0() {
        int iM807O8oO888 = com.carbit.carboxcore.IL1Iii.m801O8().m807O8oO888();
        if (iM807O8oO888 == 0 && L11I.m457oo0OOO8().m534oO00O() != Process.myPid()) {
            LlLLL.m697Ooo("BPackageManager", "checkSysEnv: Process.killProcess: " + Process.myPid());
            Process.killProcess(Process.myPid());
        }
        return iM807O8oO888;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final PackageInfo m564O8(String str, int i7, int i8) {
        try {
            ParcelFileDescriptor packageInfoPFD = m396O8oO888().getPackageInfoPFD(str, i7, i8);
            if (packageInfoPFD == null) {
                return null;
            }
            Parcel parcelObtain = Parcel.obtain();
            try {
                FileInputStream fileInputStream = new FileInputStream(packageInfoPFD.getFileDescriptor());
                try {
                    byte[] bArrM717O8oO888 = com.carbit.carbox.CBCore.x.iILLL1.m717O8oO888((InputStream) fileInputStream);
                    parcelObtain.unmarshall(bArrM717O8oO888, 0, bArrM717O8oO888.length);
                    parcelObtain.setDataPosition(0);
                    PackageInfo packageInfo = (PackageInfo) PackageInfo.CREATOR.createFromParcel(parcelObtain);
                    fileInputStream.close();
                    com.carbit.carbox.CBCore.x.iILLL1.m713O8oO888(packageInfoPFD);
                    parcelObtain.recycle();
                    return packageInfo;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                com.carbit.carbox.CBCore.x.iILLL1.m713O8oO888(packageInfoPFD);
                parcelObtain.recycle();
                throw th3;
            }
        } catch (RemoteException | IOException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.os.Parcel] */
    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public List<PackageInfo> m569Ooo(int i7, int i8) {
        try {
            ParcelFileDescriptor installedPackagesPFD = m396O8oO888().getInstalledPackagesPFD(i7, i8);
            if (installedPackagesPFD != null) {
                try {
                    i8 = Parcel.obtain();
                    try {
                        FileInputStream fileInputStream = new FileInputStream(installedPackagesPFD.getFileDescriptor());
                        try {
                            byte[] bArrM717O8oO888 = com.carbit.carbox.CBCore.x.iILLL1.m717O8oO888((InputStream) fileInputStream);
                            LlLLL.m693O8oO888("BPackageManager", "getInstalledPackages: allData.length = " + bArrM717O8oO888.length);
                            i8.unmarshall(bArrM717O8oO888, 0, bArrM717O8oO888.length);
                            i8.setDataPosition(0);
                            ArrayList arrayListCreateTypedArrayList = i8.createTypedArrayList(PackageInfo.CREATOR);
                            fileInputStream.close();
                            com.carbit.carbox.CBCore.x.iILLL1.m713O8oO888(installedPackagesPFD);
                            i8.recycle();
                            return arrayListCreateTypedArrayList;
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IOException e7) {
                        throw new RuntimeException(e7);
                    }
                } catch (Throwable th3) {
                    com.carbit.carbox.CBCore.x.iILLL1.m713O8oO888(installedPackagesPFD);
                    i8.recycle();
                    throw th3;
                }
            }
        } catch (RemoteException e8) {
            e8.printStackTrace();
        }
        return Collections.emptyList();
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public ServiceInfo m575o0o0(ComponentName componentName, int i7, int i8) {
        if (Oo0() == 0) {
            return null;
        }
        try {
            return m396O8oO888().getServiceInfo(componentName, i7, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ActivityInfo m553O8oO888(ComponentName componentName, int i7, int i8) {
        if (Oo0() == 0) {
            return null;
        }
        try {
            return m396O8oO888().getActivityInfo(componentName, i7, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public ActivityInfo m563O8(ComponentName componentName, int i7, int i8) {
        if (Oo0() == 0) {
            return null;
        }
        try {
            return m396O8oO888().getReceiverInfo(componentName, i7, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public PackageInfo m567Ooo(String str, int i7, int i8) {
        return m564O8(str, i7, i8);
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public ProviderInfo m573o0o0(String str, int i7, int i8) {
        LlLLL.m695O8("BPackageManager", "FAN:VS:[testLoadData:resolveContentProvider][authority=" + str + "][000]");
        if (Oo0() == 0) {
            return null;
        }
        try {
            return m396O8oO888().resolveContentProvider(str, i7, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ApplicationInfo m554O8oO888(String str, int i7, int i8) {
        try {
            return m396O8oO888().getApplicationInfo(Process.myPid(), str, i7, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    @Override // com.carbit.carbox.CBCore.p.ILL
    /* JADX INFO: renamed from: 〇O8 */
    public String mo360O8() {
        return "package_manager";
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String[] m572Ooo(int i7) {
        try {
            return m396O8oO888().getPackagesForUid(i7, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return new String[0];
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public ResolveInfo m574o0o0(Intent intent, int i7, String str, int i8) {
        try {
            return m396O8oO888().resolveService(intent, i7, str, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<ApplicationInfo> m557O8oO888(int i7, int i8) {
        try {
            return m396O8oO888().getInstalledApplications(i7, i8);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return Collections.emptyList();
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int m562O8(int i7) {
        try {
            return m396O8oO888().getUidByPid(i7);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return -1;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public ProviderInfo m568Ooo(ComponentName componentName, int i7, int i8) {
        if (Oo0() == 0) {
            return null;
        }
        try {
            return m396O8oO888().getProviderInfo(componentName, i7, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Intent m552O8oO888(String str, int i7) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.INFO");
        intent.setPackage(str);
        LlLLL.m695O8("BPackageManager", "FAN:VS:[createVirtualDisplay:getLaunchIntentForPackage][packageName=" + str + "][001]");
        List<ResolveInfo> listM570Ooo = m570Ooo(intent, 0, intent.resolveTypeIfNeeded(com.carbit.carboxcore.IL1Iii.m79800oOOo().getContentResolver()), i7);
        if (listM570Ooo == null || listM570Ooo.size() <= 0) {
            intent.removeCategory("android.intent.category.INFO");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(str);
            listM570Ooo = m570Ooo(intent, 0, intent.resolveTypeIfNeeded(com.carbit.carboxcore.IL1Iii.m79800oOOo().getContentResolver()), i7);
        }
        ArrayList arrayList = new ArrayList(listM570Ooo.size());
        arrayList.addAll(listM570Ooo);
        if (listM570Ooo.size() <= 0) {
            LlLLL.m697Ooo("BPackageManager", "No activities found for " + str);
            return null;
        }
        listM570Ooo.removeIf(new Predicate() { // from class: h.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return iILLL1.m549O8oO888((ResolveInfo) obj);
            }
        });
        if (listM570Ooo.size() <= 0) {
            LlLLL.m697Ooo("BPackageManager", "Main process no activities found for " + str);
            listM570Ooo = arrayList;
        }
        ActivityInfo activityInfo = listM570Ooo.get(0).activityInfo;
        LlLLL.m697Ooo("BPackageManager", "getLaunchIntentForPackage: " + activityInfo + ", theme:" + activityInfo.theme);
        Intent intent2 = new Intent(intent);
        intent2.setFlags(268435456);
        intent2.setClassName(listM570Ooo.get(0).activityInfo.packageName, listM570Ooo.get(0).activityInfo.name);
        intent2.putExtra("_cAr_b_oX_|activity_info", activityInfo);
        return intent2;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public ResolveInfo m565O8(Intent intent, int i7, String str, int i8) {
        try {
            return m396O8oO888().resolveActivity(intent, i7, str, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public boolean m571Ooo(String str, int i7) {
        try {
            if (com.carbit.carboxcore.IL1Iii.Oo().equals(str)) {
                return true;
            }
            return m396O8oO888().isInstalled(str, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m551O8oO888(String str) {
        try {
            return m396O8oO888().getProcessStartIndex(str);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return 0;
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m566O8(String str, int i7) {
        try {
            m396O8oO888().uninstallPackageAsUser(str, i7);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public List<ResolveInfo> m570Ooo(Intent intent, int i7, String str, int i8) {
        if (Oo0() == 0) {
            return null;
        }
        try {
            LlLLL.m695O8("BPackageManager", "FAN:VS:[testLoadData:queryIntentActivities_0][intent=" + intent + "][000]");
            return m396O8oO888().queryIntentActivities(intent, i7, str, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public InstallResult m556O8oO888(String str, InstallOption installOption, int i7) {
        try {
            return m396O8oO888().installPackageAsUser(str, installOption, i7);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static /* synthetic */ boolean m549O8oO888(ResolveInfo resolveInfo) {
        return resolveInfo.activityInfo.processName.contains(":") || !resolveInfo.activityInfo.enabled;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<ResolveInfo> m558O8oO888(Intent intent, int i7, String str, int i8) {
        if (Oo0() == 0) {
            return null;
        }
        try {
            return m396O8oO888().queryBroadcastReceivers(intent, i7, str, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public List<ProviderInfo> m559O8oO888(String str, int i7, int i8, int i9) {
        LlLLL.m695O8("BPackageManager", "FAN:VS:[testLoadData:queryContentProviders_1][authority=" + str + "][000]");
        if (Oo0() == 0) {
            return null;
        }
        try {
            return m396O8oO888().queryContentProviders(str, i7, i8, i9);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ResolveInfo m555O8oO888(Intent intent, String str, int i7, int i8) {
        try {
            return m396O8oO888().resolveIntent(intent, str, i7, i8);
        } catch (RemoteException e7) {
            m561O8oO888(e7);
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m560O8oO888(ComponentName componentName, int i7, int i8, int i9) {
        try {
            m396O8oO888().setComponentEnabledSetting(componentName, i7, i8, i9);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }
}
