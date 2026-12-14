package com.carbit.carboxcore.core.system.pm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageParser;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.MemoryFile;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.carbit.carbox.CBCore.o0.IL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iILLL1;
import com.carbit.carbox.CBCore.y.L11I;
import com.carbit.carboxcore.core.system.user.BUserInfo;
import com.carbit.carboxcore.entity.pm.InstallOption;
import com.carbit.carboxcore.entity.pm.InstallResult;
import com.carbit.carboxcore.entity.pm.InstalledPackage;
import com.carbit.carboxcore.entity.pm.ReceiverInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class ILil extends IBPackageManagerService.Stub implements com.carbit.carbox.CBCore.f.ILil {

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public static final ILil f1101o0O0O = new ILil();

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static final com.carbit.carboxcore.core.system.user.IL1Iii f1102 = com.carbit.carboxcore.core.system.user.IL1Iii.m1199Ooo();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final com.carbit.carbox.CBCore.k.I1I f1103O8oO888;
    public int Oo0;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public HashMap<String, Integer> f1104O;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final List<com.carbit.carbox.CBCore.k.ILil> f1105O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final I1I f1106Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final Map<String, BPackageSettings> f1107o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final Object f1108oO;

    public class IL1Iii extends BroadcastReceiver {
        public IL1Iii() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            if ("android.intent.action.PACKAGE_ADDED".equals(action) || "android.intent.action.PACKAGE_REMOVED".equals(action)) {
                ILil.this.f1103O8oO888.m313O8();
            }
        }
    }

    public ILil() {
        com.carbit.carbox.CBCore.k.I1I i1i = new com.carbit.carbox.CBCore.k.I1I();
        this.f1103O8oO888 = i1i;
        this.f1105O8 = new ArrayList();
        this.f1107o0o0 = i1i.f449O8oO888;
        this.f1108oO = new Object();
        this.Oo0 = 2;
        this.f1104O = new HashMap<>();
        this.f1106Ooo = new I1I();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme(WiseOpenHianalyticsData.UNION_PACKAGE);
        IL1Iii iL1Iii = new IL1Iii();
        if (Build.VERSION.SDK_INT >= 26) {
            com.carbit.carboxcore.IL1Iii.m79800oOOo().registerReceiver(iL1Iii, intentFilter, 2);
        } else {
            com.carbit.carboxcore.IL1Iii.m79800oOOo().registerReceiver(iL1Iii, intentFilter);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m1101O8oO888(int i7) {
        return i7 | 786432;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub
    public void clearPackage(String str, int i7) {
        if (isInstalled(str, i7)) {
            com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m229Ooo(str, i7);
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub
    public void deleteUser(int i7) throws RemoteException {
        synchronized (this.f1107o0o0) {
            try {
                Iterator<BPackageSettings> it = this.f1107o0o0.values().iterator();
                while (it.hasNext()) {
                    uninstallPackageAsUser(it.next().f1063O8oO888.f1030O80Oo0O, i7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ActivityInfo getActivityInfo(ComponentName componentName, int i7, int i8) {
        if (!f1102.exists(i8)) {
            return null;
        }
        synchronized (this.f1107o0o0) {
            try {
                BPackage.ILil iLilM1027O8oO888 = this.f1106Ooo.m1027O8oO888(componentName);
                if (iLilM1027O8oO888 == null) {
                    return null;
                }
                BPackageSettings bPackageSettings = this.f1107o0o0.get(componentName.getPackageName());
                if (bPackageSettings != null) {
                    return iILLL1.m1162O8oO888(iLilM1027O8oO888, i7, bPackageSettings.m972O8(i8), i8);
                }
                LlLLL.Oo0("BPackageManagerService", "getActivityInfo: ps==null, " + componentName.getPackageName());
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ApplicationInfo getApplicationInfo(int i7, String str, int i8, int i9) {
        if (!f1102.exists(i9)) {
            return null;
        }
        if (Objects.equals(str, com.carbit.carboxcore.IL1Iii.Oo())) {
            try {
                return com.carbit.carboxcore.IL1Iii.m802O8O00oo().getApplicationInfo(str, i8);
            } catch (PackageManager.NameNotFoundException e7) {
                e7.printStackTrace();
                return null;
            }
        }
        int iM1101O8oO888 = m1101O8oO888(i8);
        synchronized (this.f1107o0o0) {
            try {
                BPackageSettings bPackageSettings = this.f1107o0o0.get(str);
                if (bPackageSettings == null) {
                    return null;
                }
                return iILLL1.m1163O8oO888(bPackageSettings.f1063O8oO888, iM1101O8oO888, bPackageSettings.m972O8(i9), i9);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public List<ApplicationInfo> getInstalledApplications(int i7, int i8) {
        return m1106O8oO888(i7, i8);
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub
    public List<InstalledPackage> getInstalledPackagesAsUser(int i7) {
        ArrayList arrayList;
        if (!f1102.exists(i7)) {
            return Collections.emptyList();
        }
        synchronized (this.f1107o0o0) {
            try {
                arrayList = new ArrayList();
                for (BPackageSettings bPackageSettings : this.f1107o0o0.values()) {
                    if (bPackageSettings.m971O8oO888(i7) && !com.carbit.carbox.CBCore.d.IL1Iii.m159O8oO888(bPackageSettings.f1063O8oO888.f1030O80Oo0O)) {
                        InstalledPackage installedPackage = new InstalledPackage();
                        installedPackage.f1219O8oO888 = i7;
                        installedPackage.f1220Ooo = bPackageSettings.f1063O8oO888.f1030O80Oo0O;
                        arrayList.add(installedPackage);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ParcelFileDescriptor getInstalledPackagesPFD(int i7, int i8) {
        try {
            return m1096O8oO888(m1115Ooo(i7, i8));
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ParcelFileDescriptor getPackageInfoPFD(String str, int i7, int i8) {
        try {
            return m1095O8oO888(m1104O8oO888(str, i7, i8));
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public String[] getPackagesForUid(int i7, int i8) {
        String[] strArr;
        com.carbit.carbox.CBCore.f.I1I i1iM216O8oO888;
        if (!f1102.exists(i8)) {
            return new String[0];
        }
        synchronized (this.f1107o0o0) {
            try {
                ArrayList arrayList = new ArrayList();
                for (BPackageSettings bPackageSettings : this.f1107o0o0.values()) {
                    String str = bPackageSettings.f1063O8oO888.f1030O80Oo0O;
                    if (bPackageSettings.m971O8oO888(i8) && m1102O8oO888(str) == i7) {
                        arrayList.add(str);
                    }
                }
                if (arrayList.isEmpty() && (i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid())) != null) {
                    arrayList.add(i1iM216O8oO888.m209Ooo());
                }
                strArr = (String[]) arrayList.toArray(new String[0]);
            } catch (Throwable th) {
                throw th;
            }
        }
        return strArr;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public synchronized int getProcessStartIndex(String str) throws RemoteException {
        int iIntValue;
        try {
            LlLLL.m693O8oO888("BPackageManagerService", "getProcessStartIndex: processName=" + str + " ,mProcessIndex=" + this.Oo0);
            if (this.f1104O.containsKey(str)) {
                iIntValue = this.f1104O.get(str).intValue();
            } else {
                int i7 = this.Oo0;
                this.f1104O.put(str, Integer.valueOf(i7));
                this.Oo0++;
                iIntValue = i7;
            }
            LlLLL.m693O8oO888("BPackageManagerService", "getProcessStartIndex: index=" + iIntValue);
        } catch (Throwable th) {
            throw th;
        }
        return iIntValue;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ProviderInfo getProviderInfo(ComponentName componentName, int i7, int i8) {
        if (!f1102.exists(i8)) {
            return null;
        }
        synchronized (this.f1107o0o0) {
            try {
                BPackage.IiL iiLM1036Ooo = this.f1106Ooo.m1036Ooo(componentName);
                if (iiLM1036Ooo == null) {
                    return null;
                }
                BPackageSettings bPackageSettings = this.f1107o0o0.get(componentName.getPackageName());
                if (bPackageSettings == null) {
                    return null;
                }
                return iILLL1.m1167O8oO888(iiLM1036Ooo, i7, bPackageSettings.m972O8(i8), i8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ActivityInfo getReceiverInfo(ComponentName componentName, int i7, int i8) {
        if (!f1102.exists(i8)) {
            return null;
        }
        synchronized (this.f1107o0o0) {
            try {
                BPackage.ILil iLilM1032O8 = this.f1106Ooo.m1032O8(componentName);
                if (iLilM1032O8 == null) {
                    return null;
                }
                BPackageSettings bPackageSettings = this.f1107o0o0.get(componentName.getPackageName());
                if (bPackageSettings == null) {
                    return null;
                }
                return iILLL1.m1162O8oO888(iLilM1032O8, i7, bPackageSettings.m972O8(i8), i8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub
    public List<ReceiverInfo> getReceiverInfos(String str, String str2, int i7) throws RemoteException {
        ArrayList arrayList = new ArrayList();
        if (!f1102.exists(i7)) {
            return arrayList;
        }
        synchronized (this.f1107o0o0) {
            try {
                BPackageSettings bPackageSettings = this.f1107o0o0.get(str);
                if (bPackageSettings == null) {
                    return null;
                }
                for (BPackage.ILil iLil : bPackageSettings.f1063O8oO888.f1042Ooo) {
                    if ((iLil.Oo0.processName == null && str2.equals(str)) || str.equals(iLil.Oo0.processName)) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = iLil.f1051Ooo.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((BPackage.ActivityIntentInfo) it.next()).f1054O8oO888);
                        }
                        arrayList.add(new ReceiverInfo(iLil.Oo0, arrayList2));
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ServiceInfo getServiceInfo(ComponentName componentName, int i7, int i8) {
        if (!f1102.exists(i8)) {
            return null;
        }
        synchronized (this.f1107o0o0) {
            try {
                BPackage.L11I l11iM1041o0o0 = this.f1106Ooo.m1041o0o0(componentName);
                if (l11iM1041o0o0 == null) {
                    return null;
                }
                BPackageSettings bPackageSettings = this.f1107o0o0.get(componentName.getPackageName());
                if (bPackageSettings == null) {
                    return null;
                }
                return iILLL1.m1168O8oO888(l11iM1041o0o0, i7, bPackageSettings.m972O8(i8), i8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public int getUidByPid(int i7) {
        com.carbit.carbox.CBCore.f.I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(i7);
        if (i1iM216O8oO888 != null) {
            return i1iM216O8oO888.f303O;
        }
        return -1;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public InstallResult installPackageAsUser(String str, InstallOption installOption, int i7) {
        InstallResult installResultM1105O8oO888;
        synchronized (this.f1108oO) {
            installResultM1105O8oO888 = m1105O8oO888(str, installOption, i7);
        }
        return installResultM1105O8oO888;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public boolean isInstalled(String str, int i7) {
        if (!f1102.exists(i7)) {
            LlLLL.m697Ooo("BPackageManagerService", "isInstalled: user not exists " + i7);
            return false;
        }
        if (com.carbit.carboxcore.IL1Iii.Oo().equals(str)) {
            return true;
        }
        synchronized (this.f1107o0o0) {
            try {
                BPackageSettings bPackageSettings = this.f1107o0o0.get(str);
                if (bPackageSettings != null) {
                    return bPackageSettings.m971O8oO888(i7);
                }
                LlLLL.m697Ooo("BPackageManagerService", "BPackageSettings is NULL! " + str);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public List<ResolveInfo> queryBroadcastReceivers(Intent intent, int i7, String str, int i8) {
        if (!f1102.exists(i8)) {
            return Collections.emptyList();
        }
        ComponentName component = intent.getComponent();
        if (component == null && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        Intent intent2 = intent;
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ActivityInfo receiverInfo = getReceiverInfo(component, i7, i8);
            if (receiverInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.activityInfo = receiverInfo;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.f1107o0o0) {
            try {
                BPackageSettings bPackageSettings = this.f1107o0o0.get(intent2.getPackage());
                if (bPackageSettings == null) {
                    return this.f1106Ooo.m1037Ooo(intent2, str, i7, i8);
                }
                return this.f1106Ooo.m1038Ooo(intent2, str, i7, bPackageSettings.f1063O8oO888.f1042Ooo, i8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public List<ProviderInfo> queryContentProviders(String str, int i7, int i8, int i9) throws RemoteException {
        if (!f1102.exists(i9)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        arrayList.addAll(this.f1106Ooo.m1039Ooo(str, i8, i9));
        return arrayList;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public List<ResolveInfo> queryIntentActivities(Intent intent, int i7, String str, int i8) {
        List<ResolveInfo> arrayList;
        LlLLL.m695O8("BPackageManagerService", "FAN:VS:[testLoadData:queryIntentActivities_2][intent=" + intent + "][000]");
        if (!f1102.exists(i8)) {
            LlLLL.Oo0("BPackageManagerService", "queryIntentActivities: !sUserManager.exists: userId=" + i8);
            return Collections.emptyList();
        }
        String str2 = intent.getPackage();
        ComponentName component = intent.getComponent();
        if (component == null && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        if (component != null) {
            ArrayList arrayList2 = new ArrayList(1);
            ActivityInfo activityInfo = getActivityInfo(component, i7, i8);
            LlLLL.Oo0("BPackageManagerService", "queryIntentActivities: comp != null, ai=" + activityInfo);
            if (activityInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.activityInfo = activityInfo;
                arrayList2.add(resolveInfo);
            }
            return arrayList2;
        }
        synchronized (this.f1107o0o0) {
            try {
                if (str2 == null) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<BPackageSettings> it = this.f1107o0o0.values().iterator();
                    while (it.hasNext()) {
                        List<ResolveInfo> listM1029O8oO888 = this.f1106Ooo.m1029O8oO888(intent, str, i7, it.next().f1063O8oO888.f1027O8oO888, i8);
                        if (listM1029O8oO888 != null) {
                            arrayList3.addAll(listM1029O8oO888);
                        }
                    }
                    LlLLL.Oo0("BPackageManagerService", "queryIntentActivities: foreach mPackages, rtn.size=" + arrayList3.size());
                    return arrayList3;
                }
                BPackageSettings bPackageSettings = this.f1107o0o0.get(str2);
                if (bPackageSettings != null) {
                    arrayList = this.f1106Ooo.m1029O8oO888(intent, str, i7, bPackageSettings.f1063O8oO888.f1027O8oO888, i8);
                } else {
                    LlLLL.m693O8oO888("BPackageManagerService", "find in mPackages not found for " + str2);
                    arrayList = null;
                }
                LlLLL.Oo0("BPackageManagerService", "queryIntentActivities: pkgName != null, result=" + arrayList);
                if ((arrayList == null || arrayList.size() == 0) && arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub
    public List<ResolveInfo> queryIntentServices(Intent intent, String str, int i7, int i8) {
        return m1116Ooo(intent, str, i7, i8);
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ResolveInfo resolveActivity(Intent intent, int i7, String str, int i8) {
        if (f1102.exists(i8)) {
            return m1113Ooo(m1107O8oO888(intent, str, i7, i8));
        }
        return null;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ProviderInfo resolveContentProvider(String str, int i7, int i8) {
        if (f1102.exists(i8)) {
            return this.f1106Ooo.m1026O8oO888(str, i7, i8);
        }
        return null;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ResolveInfo resolveIntent(Intent intent, String str, int i7, int i8) {
        if (f1102.exists(i8)) {
            return m1113Ooo(m1107O8oO888(intent, str, i7, i8));
        }
        return null;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public ResolveInfo resolveService(Intent intent, int i7, String str, int i8) {
        List<ResolveInfo> listM1116Ooo;
        if (f1102.exists(i8) && (listM1116Ooo = m1116Ooo(intent, str, i7, i8)) != null && listM1116Ooo.size() >= 1) {
            return listM1116Ooo.get(0);
        }
        return null;
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public void setComponentEnabledSetting(ComponentName componentName, int i7, int i8, int i9) throws RemoteException {
        if (f1102.exists(i9)) {
            com.carbit.carboxcore.IL1Iii.m802O8O00oo();
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub
    public void stopPackage(String str, int i7) {
        com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m229Ooo(str, i7);
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub
    public void uninstallPackage(String str) {
        synchronized (this.f1108oO) {
            synchronized (this.f1107o0o0) {
                BPackageSettings bPackageSettings = this.f1107o0o0.get(str);
                if (bPackageSettings == null) {
                    return;
                }
                com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m222O8oO888(str);
                if (bPackageSettings.f1064O8.m1235O8oO888(4)) {
                    for (BUserInfo bUserInfo : com.carbit.carboxcore.core.system.user.IL1Iii.m1199Ooo().m1201O8()) {
                        if (com.carbit.carboxcore.core.system.pm.IL1Iii.m1094Ooo().uninstallPackageAsUser(bPackageSettings, true, bUserInfo.f1155O8oO888) >= 0) {
                            m1110O8oO888(str, true, bUserInfo.f1155O8oO888);
                        }
                    }
                } else {
                    for (Integer num : bPackageSettings.m969O8oO888()) {
                        if (com.carbit.carboxcore.core.system.pm.IL1Iii.m1094Ooo().uninstallPackageAsUser(bPackageSettings, true, num.intValue()) >= 0) {
                            m1110O8oO888(str, true, num.intValue());
                        }
                    }
                }
                this.f1103O8oO888.m317Ooo(str);
                this.f1106Ooo.m1043oO(bPackageSettings.f1063O8oO888);
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.pm.IBPackageManagerService.Stub, com.carbit.carboxcore.core.system.pm.IBPackageManagerService
    public void uninstallPackageAsUser(String str, int i7) throws RemoteException {
        synchronized (this.f1108oO) {
            synchronized (this.f1107o0o0) {
                BPackageSettings bPackageSettings = this.f1107o0o0.get(str);
                if (bPackageSettings == null) {
                    return;
                }
                if (!bPackageSettings.f1064O8.m1235O8oO888(4) || i7 == -4) {
                    if (isInstalled(str, i7)) {
                        boolean z6 = bPackageSettings.m975Ooo().size() <= 1;
                        com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m229Ooo(str, i7);
                        if (z6) {
                            com.carbit.carboxcore.core.system.pm.IL1Iii.m1094Ooo().uninstallPackageAsUser(bPackageSettings, true, i7);
                            this.f1103O8oO888.m317Ooo(str);
                            this.f1106Ooo.m1043oO(bPackageSettings.f1063O8oO888);
                        } else {
                            com.carbit.carboxcore.core.system.pm.IL1Iii.m1094Ooo().uninstallPackageAsUser(bPackageSettings, false, i7);
                            bPackageSettings.m976o0o0(i7);
                            bPackageSettings.m973O8();
                        }
                        m1110O8oO888(str, z6, i7);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public List<BPackageSettings> m1112O8() {
        return new ArrayList(this.f1107o0o0.values());
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final ResolveInfo m1113Ooo(List<ResolveInfo> list) {
        if (list == null) {
            return null;
        }
        int size = list.size();
        if (size != 1) {
            if (size <= 1) {
                return null;
            }
            ResolveInfo resolveInfo = list.get(0);
            ResolveInfo resolveInfo2 = list.get(1);
            if (resolveInfo.priority == resolveInfo2.priority && resolveInfo.preferredOrder == resolveInfo2.preferredOrder && resolveInfo.isDefault == resolveInfo2.isDefault) {
                return null;
            }
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m1098O8oO888(String str, String str2) {
        return str2 == null ? str : str2;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static ILil m1100Ooo() {
        return f1101o0O0O;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final PackageParser.Package m1111O8(String str) {
        try {
            PackageParser packageParserM775O8oO888 = L11I.m775O8oO888();
            PackageParser.Package packageM774O8oO888 = L11I.m774O8oO888(packageParserM775O8oO888, new File(str), 0);
            L11I.m776O8oO888(packageParserM775O8oO888, packageM774O8oO888, 0);
            return packageM774O8oO888;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ParcelFileDescriptor m1095O8oO888(Parcelable parcelable) throws IOException {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelable.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        MemoryFile memoryFile = new MemoryFile(null, bArrMarshall.length);
        memoryFile.writeBytes(bArrMarshall, 0, 0, bArrMarshall.length);
        return ParcelFileDescriptor.dup(IL.f517Ooo.m121O8oO888(memoryFile, new Object[0]));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public BPackageSettings m1114Ooo(String str) {
        return this.f1107o0o0.get(str);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T extends Parcelable> ParcelFileDescriptor m1096O8oO888(List<T> list) throws IOException {
        Parcel parcelObtain = Parcel.obtain();
        if (list == null) {
            parcelObtain.writeInt(-1);
        } else {
            int size = list.size();
            parcelObtain.writeInt(size);
            for (int i7 = 0; i7 < size; i7++) {
                m1099O8oO888(parcelObtain, list.get(i7), 0);
            }
        }
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        MemoryFile memoryFile = new MemoryFile(null, bArrMarshall.length);
        memoryFile.writeBytes(bArrMarshall, 0, 0, bArrMarshall.length);
        return ParcelFileDescriptor.dup(IL.f517Ooo.m121O8oO888(memoryFile, new Object[0]));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public List<PackageInfo> m1115Ooo(int i7, int i8) {
        ArrayList arrayList;
        if (!f1102.exists(i8)) {
            return Collections.emptyList();
        }
        synchronized (this.f1107o0o0) {
            try {
                ArrayList arrayList2 = new ArrayList(this.f1107o0o0.size());
                Iterator<BPackageSettings> it = this.f1107o0o0.values().iterator();
                while (it.hasNext()) {
                    PackageInfo packageInfoM1104O8oO888 = m1104O8oO888(it.next().f1063O8oO888.f1030O80Oo0O, i7, i8);
                    if (packageInfoM1104O8oO888 != null) {
                        arrayList2.add(packageInfoM1104O8oO888);
                    }
                }
                arrayList = new ArrayList(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final List<ResolveInfo> m1116Ooo(Intent intent, String str, int i7, int i8) {
        ComponentName component = intent.getComponent();
        if (component == null && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        Intent intent2 = intent;
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ServiceInfo serviceInfo = getServiceInfo(component, i7, i8);
            if (serviceInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.serviceInfo = serviceInfo;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.f1107o0o0) {
            try {
                String str2 = intent2.getPackage();
                if (str2 == null) {
                    return this.f1106Ooo.m1033O8(intent2, str, i7, i8);
                }
                BPackageSettings bPackageSettings = this.f1107o0o0.get(str2);
                if (bPackageSettings == null) {
                    return new ArrayList();
                }
                return this.f1106Ooo.m1034O8(intent2, str, i7, bPackageSettings.f1063O8oO888.f1043o0o0, i8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1108O8oO888(com.carbit.carbox.CBCore.k.ILil iLil) {
        this.f1105O8.add(iLil);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final ActivityInfo m1103O8oO888(ComponentName componentName, int i7, int i8) {
        int iM1101O8oO888 = m1101O8oO888(i7);
        synchronized (this.f1107o0o0) {
            try {
                BPackage.ILil iLilM1027O8oO888 = this.f1106Ooo.m1027O8oO888(componentName);
                if (iLilM1027O8oO888 == null) {
                    return null;
                }
                BPackageSettings bPackageSettings = this.f1103O8oO888.f449O8oO888.get(componentName.getPackageName());
                if (bPackageSettings == null) {
                    return null;
                }
                return iILLL1.m1162O8oO888(iLilM1027O8oO888, iM1101O8oO888, bPackageSettings.m972O8(i8), i8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m1102O8oO888(String str) {
        BPackageSettings bPackageSettings = this.f1107o0o0.get(str);
        if (bPackageSettings != null) {
            return bPackageSettings.f1065Ooo;
        }
        return -1;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final List<ApplicationInfo> m1106O8oO888(int i7, int i8) {
        ArrayList arrayList;
        ApplicationInfo applicationInfoM1163O8oO888;
        if (!f1102.exists(i8)) {
            return Collections.emptyList();
        }
        synchronized (this.f1107o0o0) {
            try {
                arrayList = new ArrayList(this.f1107o0o0.size());
                for (BPackageSettings bPackageSettings : this.f1107o0o0.values()) {
                    if (!com.carbit.carbox.CBCore.d.IL1Iii.m159O8oO888(bPackageSettings.f1063O8oO888.f1030O80Oo0O) && (applicationInfoM1163O8oO888 = iILLL1.m1163O8oO888(bPackageSettings.f1063O8oO888, i7, bPackageSettings.m972O8(i8), i8)) != null) {
                        arrayList.add(applicationInfoM1163O8oO888);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public PackageInfo m1104O8oO888(String str, int i7, int i8) {
        BPackageSettings bPackageSettings;
        if (!f1102.exists(i8)) {
            return null;
        }
        if (Objects.equals(str, com.carbit.carboxcore.IL1Iii.Oo())) {
            try {
                return com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageInfo(str, i7);
            } catch (PackageManager.NameNotFoundException e7) {
                e7.printStackTrace();
                return null;
            }
        }
        int iM1101O8oO888 = m1101O8oO888(i7);
        synchronized (this.f1107o0o0) {
            bPackageSettings = this.f1107o0o0.get(str);
        }
        if (bPackageSettings != null) {
            return iILLL1.m1165O8oO888(bPackageSettings, iM1101O8oO888, bPackageSettings.m972O8(i8), i8);
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final InstallResult m1105O8oO888(String str, InstallOption installOption, int i7) {
        long j7;
        File file;
        StringBuilder sb;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InstallResult installResult = new InstallResult();
        try {
            com.carbit.carboxcore.core.system.user.IL1Iii iL1Iii = f1102;
            if (!iL1Iii.exists(i7)) {
                iL1Iii.createUser(i7);
            }
            LlLLL.m693O8oO888("BPackageManagerService", "file " + str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + installOption);
            if (installOption.m1235O8oO888(8)) {
                file = new File(com.carbit.carbox.CBCore.e.ILil.m179Ooo(), UUID.randomUUID().toString() + ".apk");
                try {
                    iILLL1.m715O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo().getContentResolver().openInputStream(Uri.parse(str)), file);
                } catch (Throwable th) {
                    th = th;
                    j7 = jCurrentTimeMillis;
                    try {
                        th.printStackTrace();
                        if (file != null) {
                            iILLL1.m711O8oO888(file);
                        }
                        sb = new StringBuilder();
                        installResult = null;
                        sb.append("Install finish: ");
                        sb.append(System.currentTimeMillis() - j7);
                        sb.append("ms");
                        String string = sb.toString();
                        return installResult;
                    } finally {
                        if (file != null && installOption.m1235O8oO888(8)) {
                            iILLL1.m711O8oO888(file);
                        }
                        LlLLL.m693O8oO888("BPackageManagerService", "Install finish: " + (System.currentTimeMillis() - j7) + "ms");
                    }
                }
            } else {
                file = new File(str);
            }
            PackageInfo packageArchiveInfo = com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageArchiveInfo(file.getAbsolutePath(), 0);
            if (packageArchiveInfo == null) {
                installResult = installResult.m1238O8oO888("getPackageArchiveInfo error. Please check whether APK is normal.");
                if (installOption.m1235O8oO888(8)) {
                    iILLL1.m711O8oO888(file);
                }
                sb = new StringBuilder();
            } else {
                if (com.carbit.carbox.CBCore.x.IL1Iii.m663O8oO888(file)) {
                    PackageParser.Package packageM1111O8 = m1111O8(file.getAbsolutePath());
                    if (packageM1111O8 == null) {
                        installResult = installResult.m1238O8oO888("Parser apk error.");
                        if (installOption.m1235O8oO888(8)) {
                            iILLL1.m711O8oO888(file);
                        }
                        sb = new StringBuilder();
                    } else {
                        installResult.f1213Ooo = packageM1111O8.packageName;
                        if (installOption.m1235O8oO888(1)) {
                            packageM1111O8.applicationInfo = com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageInfo(packageM1111O8.packageName, 0).applicationInfo;
                            j7 = jCurrentTimeMillis;
                        } else {
                            ApplicationInfo applicationInfo = packageM1111O8.applicationInfo;
                            ApplicationInfo applicationInfo2 = com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageInfo(com.carbit.carboxcore.IL1Iii.Oo(), 0).applicationInfo;
                            com.carbit.carbox.CBCore.a0.ILil iLil = new com.carbit.carbox.CBCore.a0.ILil(ApplicationInfo.class);
                            File fileM171O8oO888 = com.carbit.carbox.CBCore.e.ILil.m171O8oO888(packageM1111O8.packageName);
                            String str2 = com.carbit.carbox.CBCore.x.IL1Iii.m664O8() ? "arm64" : "arm";
                            iLil.m110Ooo("primaryCpuAbi").m130Ooo(applicationInfo, iLil.m110Ooo("primaryCpuAbi").m125O8oO888(applicationInfo2));
                            com.carbit.carbox.CBCore.a0.ILil.lLi1LL lli1llM110Ooo = iLil.m110Ooo("nativeLibraryDir");
                            StringBuilder sb2 = new StringBuilder();
                            j7 = jCurrentTimeMillis;
                            try {
                                sb2.append(fileM171O8oO888.getAbsolutePath());
                                sb2.append("/lib/");
                                sb2.append(str2);
                                lli1llM110Ooo.m130Ooo(applicationInfo, sb2.toString());
                                iLil.m110Ooo("nativeLibraryRootDir").m130Ooo(applicationInfo, fileM171O8oO888.getAbsolutePath() + "/lib");
                                iLil.m110Ooo("nativeLibraryRootRequiresIsa").m130Ooo(applicationInfo, iLil.m110Ooo("nativeLibraryRootRequiresIsa").m125O8oO888(applicationInfo2));
                                iLil.m110Ooo("sharedLibraryFiles").m130Ooo(applicationInfo, iLil.m110Ooo("sharedLibraryFiles").m125O8oO888(applicationInfo2));
                                iLil.m110Ooo("sharedLibraryInfos").m130Ooo(applicationInfo, iLil.m110Ooo("sharedLibraryInfos").m125O8oO888(applicationInfo2));
                            } catch (Throwable th2) {
                                th = th2;
                                th.printStackTrace();
                                if (file != null && installOption.m1235O8oO888(8)) {
                                    iILLL1.m711O8oO888(file);
                                }
                                sb = new StringBuilder();
                                installResult = null;
                            }
                        }
                        BPackageSettings bPackageSettingsM310O8oO888 = this.f1103O8oO888.m310O8oO888(packageM1111O8.packageName, packageM1111O8, installOption);
                        com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m229Ooo(packageM1111O8.packageName, i7);
                        if (com.carbit.carboxcore.core.system.pm.IL1Iii.m1094Ooo().installPackageAsUser(bPackageSettingsM310O8oO888, i7) < 0) {
                            installResult = installResult.m1238O8oO888("Install apk error.");
                            if (installOption.m1235O8oO888(8)) {
                                iILLL1.m711O8oO888(file);
                            }
                            sb = new StringBuilder();
                        } else {
                            if (!installOption.m1235O8oO888(1) && installOption.m1235O8oO888(8)) {
                                String str3 = com.carbit.carbox.CBCore.x.IL1Iii.m664O8() ? "arm64" : "arm";
                                File fileM171O8oO889 = com.carbit.carbox.CBCore.e.ILil.m171O8oO888(packageM1111O8.packageName);
                                File file2 = new File(fileM171O8oO889.getAbsolutePath() + "/oat/" + str3 + "/base.odex");
                                File file3 = new File(fileM171O8oO889.getAbsolutePath() + "/oat/" + str3 + "/base.vdex");
                                try {
                                    if (!file2.getParentFile().exists()) {
                                        file2.getParentFile().mkdirs();
                                    }
                                    iILLL1.m715O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo().getContentResolver().openInputStream(Uri.parse(str.replace(".apk", ".odex"))), file2);
                                    LlLLL.m693O8oO888("BPackageManagerService", "odex file: " + file2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + file2.length());
                                    iILLL1.m715O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo().getContentResolver().openInputStream(Uri.parse(str.replace(".apk", ".vdex"))), file3);
                                    LlLLL.m693O8oO888("BPackageManagerService", "vdex file: " + file3 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + file3.length());
                                } catch (Throwable th3) {
                                    th3.printStackTrace();
                                }
                            }
                            synchronized (this.f1107o0o0) {
                                bPackageSettingsM310O8oO888.m970O8oO888(true, i7);
                                bPackageSettingsM310O8oO888.m973O8();
                            }
                            this.f1106Ooo.m1043oO(bPackageSettingsM310O8oO888.f1063O8oO888);
                            this.f1106Ooo.m1030O8oO888(bPackageSettingsM310O8oO888.f1063O8oO888);
                            this.f1103O8oO888.m314O8(packageM1111O8.packageName);
                            m1109O8oO888(bPackageSettingsM310O8oO888.f1063O8oO888.f1030O80Oo0O, i7);
                            if (installOption.m1235O8oO888(8)) {
                                iILLL1.m711O8oO888(file);
                            }
                            sb = new StringBuilder();
                        }
                    }
                    sb.append("Install finish: ");
                    sb.append(System.currentTimeMillis() - j7);
                    sb.append("ms");
                    String string2 = sb.toString();
                    return installResult;
                }
                String str4 = ((Object) packageArchiveInfo.applicationInfo.loadLabel(com.carbit.carboxcore.IL1Iii.m802O8O00oo())) + "[" + packageArchiveInfo.packageName + "]";
                String str5 = packageArchiveInfo.packageName;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str4);
                sb3.append("\n");
                sb3.append(com.carbit.carbox.CBCore.x.IL1Iii.m664O8() ? "The box does not support 32-bit Application" : "The box does not support 64-bit Application");
                installResult = installResult.m1239O8oO888(str5, sb3.toString());
                if (installOption.m1235O8oO888(8)) {
                    iILLL1.m711O8oO888(file);
                }
                sb = new StringBuilder();
            }
            j7 = jCurrentTimeMillis;
        } catch (Throwable th4) {
            th = th4;
            j7 = jCurrentTimeMillis;
            file = null;
        }
        sb.append("Install finish: ");
        sb.append(System.currentTimeMillis() - j7);
        sb.append("ms");
        String string3 = sb.toString();
        return installResult;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1109O8oO888(String str, int i7) {
        Iterator<com.carbit.carbox.CBCore.k.ILil> it = this.f1105O8.iterator();
        while (it.hasNext()) {
            it.next().mo298O8oO888(str, i7);
        }
        LlLLL.m693O8oO888("BPackageManagerService", "onPackageInstalled: " + str + ", userId: " + i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m1110O8oO888(String str, boolean z6, int i7) {
        Iterator<com.carbit.carbox.CBCore.k.ILil> it = this.f1105O8.iterator();
        while (it.hasNext()) {
            it.next().mo300O8oO888(str, z6, i7);
        }
        LlLLL.m693O8oO888("BPackageManagerService", "onPackageUninstalled: " + str + ", userId: " + i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final List<ResolveInfo> m1107O8oO888(Intent intent, String str, int i7, int i8) {
        List<ResolveInfo> listM1028O8oO888;
        LlLLL.m695O8("BPackageManagerService", "FAN:VS:[testLoadData:queryIntentActivities_1][intent=" + intent + "][000]");
        ComponentName component = intent.getComponent();
        if (component == null && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ActivityInfo activityInfoM1103O8oO888 = m1103O8oO888(component, i7, i8);
            if (activityInfoM1103O8oO888 != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.activityInfo = activityInfoM1103O8oO888;
                arrayList.add(resolveInfo);
                return arrayList;
            }
        } else {
            LlLLL.m693O8oO888("BPackageManagerService", "queryIntentActivities: comp is null");
        }
        synchronized (this.f1107o0o0) {
            listM1028O8oO888 = this.f1106Ooo.m1028O8oO888(intent, str, i7, i8);
        }
        return listM1028O8oO888;
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo220O8oO888() {
        this.f1103O8oO888.m313O8();
        for (BPackageSettings bPackageSettings : this.f1107o0o0.values()) {
            this.f1106Ooo.m1043oO(bPackageSettings.f1063O8oO888);
            this.f1106Ooo.m1030O8oO888(bPackageSettings.f1063O8oO888);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static <T extends Parcelable> void m1099O8oO888(Parcel parcel, T t6, int i7) {
        if (t6 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            t6.writeToParcel(parcel, i7);
        }
    }
}
