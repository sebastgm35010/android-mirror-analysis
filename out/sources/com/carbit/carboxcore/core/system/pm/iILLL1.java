package com.carbit.carboxcore.core.system.pm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ConfigurationInfo;
import android.content.pm.FeatureInfo;
import android.content.pm.InstrumentationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.SigningInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import androidx.core.content.PackageManagerCompat;
import com.carbit.carbox.CBCore.f0.ILL;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.IL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: com.carbit.carboxcore.core.system.pm.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"SdCardPath", "NewApi"})
public class iILLL1 {
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m1171O8oO888(BPackageUserState bPackageUserState, ApplicationInfo applicationInfo) {
        return !bPackageUserState.f1067O8oO888 || bPackageUserState.f1068O8;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static PackageInfo m1172Ooo(BPackage bPackage, int i7, BPackageUserState bPackageUserState, int i8) {
        PackageInfo packageInfo;
        PackageInfo packageArchiveInfo;
        SigningInfo signingInfoA;
        String[] strArr;
        if (m1171O8oO888(bPackageUserState, bPackage.f1041O8O00oo)) {
            return null;
        }
        try {
            packageInfo = com.carbit.carboxcore.IL1Iii.m79800oOOo().getPackageManager().getPackageInfo(com.carbit.carboxcore.IL1Iii.Oo(), i7);
        } catch (PackageManager.NameNotFoundException e7) {
            e7.printStackTrace();
            packageInfo = null;
        }
        PackageInfo packageInfo2 = new PackageInfo();
        packageInfo2.packageName = bPackage.f1030O80Oo0O;
        packageInfo2.versionCode = bPackage.f103880;
        packageInfo2.versionName = bPackage.f1045oO00O;
        packageInfo2.sharedUserId = bPackage.f1034o0o8;
        packageInfo2.sharedUserLabel = bPackage.f1036o08o;
        packageInfo2.applicationInfo = m1163O8oO888(bPackage, i7, bPackageUserState, i8);
        packageInfo2.firstInstallTime = packageInfo.firstInstallTime;
        packageInfo2.lastUpdateTime = packageInfo.lastUpdateTime;
        if (!bPackage.f1046o0O0O.isEmpty()) {
            String[] strArr2 = new String[bPackage.f1046o0O0O.size()];
            bPackage.f1046o0O0O.toArray(strArr2);
            packageInfo2.requestedPermissions = strArr2;
        }
        if ((i7 & 256) != 0) {
            packageInfo2.gids = new int[0];
        }
        if ((i7 & 16384) != 0) {
            ArrayList<ConfigurationInfo> arrayList = bPackage.OoO08o;
            int size = arrayList != null ? arrayList.size() : 0;
            if (size > 0) {
                ConfigurationInfo[] configurationInfoArr = new ConfigurationInfo[size];
                packageInfo2.configPreferences = configurationInfoArr;
                bPackage.OoO08o.toArray(configurationInfoArr);
            }
            ArrayList<FeatureInfo> arrayList2 = bPackage.f1029O0O8Oo;
            int size2 = arrayList2 != null ? arrayList2.size() : 0;
            if (size2 > 0) {
                FeatureInfo[] featureInfoArr = new FeatureInfo[size2];
                packageInfo2.reqFeatures = featureInfoArr;
                bPackage.f1029O0O8Oo.toArray(featureInfoArr);
            }
        }
        if ((i7 & 1) != 0) {
            packageInfo2.activities = null;
            int size3 = bPackage.f1027O8oO888.size();
            if (size3 > 0) {
                ActivityInfo[] activityInfoArr = new ActivityInfo[size3];
                int i9 = 0;
                int i10 = 0;
                while (i9 < size3) {
                    activityInfoArr[i10] = m1162O8oO888(bPackage.f1027O8oO888.get(i9), i7, bPackageUserState, i8);
                    i9++;
                    i10++;
                }
                packageInfo2.activities = (ActivityInfo[]) com.carbit.carbox.CBCore.x.ILil.m673O8oO888(activityInfoArr, i10);
            }
        }
        if ((i7 & 2) != 0) {
            packageInfo2.receivers = null;
            int size4 = bPackage.f1042Ooo.size();
            if (size4 > 0) {
                ActivityInfo[] activityInfoArr2 = new ActivityInfo[size4];
                int i11 = 0;
                int i12 = 0;
                while (i11 < size4) {
                    activityInfoArr2[i12] = m1162O8oO888(bPackage.f1042Ooo.get(i11), i7, bPackageUserState, i8);
                    i11++;
                    i12++;
                }
                packageInfo2.receivers = (ActivityInfo[]) com.carbit.carbox.CBCore.x.ILil.m673O8oO888(activityInfoArr2, i12);
            }
        }
        if ((i7 & 4) != 0) {
            packageInfo2.services = null;
            int size5 = bPackage.f1043o0o0.size();
            if (size5 > 0) {
                ServiceInfo[] serviceInfoArr = new ServiceInfo[size5];
                int i13 = 0;
                int i14 = 0;
                while (i13 < size5) {
                    serviceInfoArr[i14] = m1168O8oO888(bPackage.f1043o0o0.get(i13), i7, bPackageUserState, i8);
                    i13++;
                    i14++;
                }
                packageInfo2.services = (ServiceInfo[]) com.carbit.carbox.CBCore.x.ILil.m673O8oO888(serviceInfoArr, i14);
            }
        }
        if ((i7 & 8) != 0) {
            packageInfo2.providers = null;
            int size6 = bPackage.f1040O8.size();
            if (size6 > 0) {
                ProviderInfo[] providerInfoArr = new ProviderInfo[size6];
                int i15 = 0;
                for (int i16 = 0; i16 < size6; i16++) {
                    ProviderInfo providerInfoM1167O8oO888 = m1167O8oO888(bPackage.f1040O8.get(i16), i7, bPackageUserState, i8);
                    if (providerInfoM1167O8oO888 != null) {
                        providerInfoArr[i15] = providerInfoM1167O8oO888;
                        i15++;
                    }
                }
                packageInfo2.providers = (ProviderInfo[]) com.carbit.carbox.CBCore.x.ILil.m673O8oO888(providerInfoArr, i15);
            }
        }
        if ((i7 & 16) != 0) {
            packageInfo2.instrumentation = null;
            int size7 = bPackage.f1044oO.size();
            if (size7 > 0) {
                packageInfo2.instrumentation = new InstrumentationInfo[size7];
                for (int i17 = 0; i17 < size7; i17++) {
                    packageInfo2.instrumentation[i17] = m1164O8oO888(bPackage.f1044oO.get(i17), i7);
                }
            }
        }
        if ((i7 & 4096) != 0) {
            packageInfo2.permissions = null;
            int size8 = bPackage.Oo0.size();
            if (size8 > 0) {
                packageInfo2.permissions = new PermissionInfo[size8];
                for (int i18 = 0; i18 < size8; i18++) {
                    packageInfo2.permissions[i18] = m1166O8oO888(bPackage.Oo0.get(i18), i7);
                }
            }
            packageInfo2.requestedPermissions = null;
            int size9 = bPackage.f1046o0O0O.size();
            if (size9 > 0) {
                packageInfo2.requestedPermissions = new String[size9];
                packageInfo2.requestedPermissionsFlags = new int[size9];
                for (int i19 = 0; i19 < size9; i19++) {
                    packageInfo2.requestedPermissions[i19] = bPackage.f1046o0O0O.get(i19);
                }
            }
        }
        try {
            packageArchiveInfo = com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageInfo(bPackage.f1030O80Oo0O, i7);
        } catch (PackageManager.NameNotFoundException unused) {
            packageArchiveInfo = com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageArchiveInfo(bPackage.o8o0, i7);
        }
        if (packageArchiveInfo != null && (strArr = packageArchiveInfo.splitNames) != null) {
            packageInfo2.splitNames = strArr;
        }
        if ((i7 & 64) != 0) {
            if (packageArchiveInfo == null) {
                packageInfo2.signatures = bPackage.f1047;
            } else {
                packageInfo2.signatures = packageArchiveInfo.signatures;
            }
        }
        if (IL.m764() && (i7 & 134217728) != 0) {
            if (packageArchiveInfo == null) {
                com.carbit.carbox.CBCore.f0.I1I.IL1Iii.f323Ooo.m130Ooo(null, bPackage.f103700oOOo.f1062O8oO888);
                signingInfoA = a.a(ILL.f329Ooo.m115O8oO888(new Object[0]));
            } else {
                signingInfoA = packageArchiveInfo.signingInfo;
            }
            packageInfo2.signingInfo = signingInfoA;
        }
        return packageInfo2;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m1170O8oO888(ApplicationInfo applicationInfo) {
        String[] strArr = {"/system/framework/org.apache.http.legacy.jar"};
        HashSet hashSet = new HashSet();
        String[] strArr2 = applicationInfo.sharedLibraryFiles;
        if (strArr2 != null) {
            hashSet.addAll(Arrays.asList(strArr2));
        }
        hashSet.addAll(Arrays.asList(strArr));
        applicationInfo.sharedLibraryFiles = (String[]) hashSet.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ActivityInfo m1162O8oO888(BPackage.ILil iLil, int i7, BPackageUserState bPackageUserState, int i8) {
        if (m1171O8oO888(bPackageUserState, iLil.Oo0.applicationInfo)) {
            return null;
        }
        ActivityInfo activityInfo = new ActivityInfo(iLil.Oo0);
        activityInfo.metaData = iLil.f1052o0o0;
        activityInfo.processName = ILil.m1098O8oO888(activityInfo.packageName, activityInfo.processName);
        activityInfo.applicationInfo = m1163O8oO888(iLil.f1049O8oO888, i7, bPackageUserState, i8);
        return activityInfo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ApplicationInfo m1163O8oO888(BPackage bPackage, int i7, BPackageUserState bPackageUserState, int i8) {
        if (m1171O8oO888(bPackageUserState, bPackage.f1041O8O00oo)) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = com.carbit.carboxcore.IL1Iii.m802O8O00oo().getApplicationInfo(com.carbit.carboxcore.IL1Iii.Oo(), i7);
            String str = bPackage.o8o0;
            if (bPackage.f1041O8O00oo == null) {
                bPackage.f1041O8O00oo = com.carbit.carboxcore.IL1Iii.m802O8O00oo().getPackageArchiveInfo(str, 0).applicationInfo;
            }
            ApplicationInfo applicationInfo2 = new ApplicationInfo(bPackage.f1041O8O00oo);
            if ((i7 & 128) != 0) {
                applicationInfo2.metaData = bPackage.f1028OO8;
            }
            applicationInfo2.dataDir = com.carbit.carbox.CBCore.e.ILil.m178O8(applicationInfo2.packageName, i8).getAbsolutePath();
            if (!bPackage.f1031O8O08OOo.m1235O8oO888(1)) {
                applicationInfo2.nativeLibraryDir = com.carbit.carbox.CBCore.e.ILil.m181Ooo(applicationInfo2.packageName).getAbsolutePath();
            }
            applicationInfo2.processName = ILil.m1098O8oO888(bPackage.f1030O80Oo0O, applicationInfo2.packageName);
            applicationInfo2.publicSourceDir = str;
            applicationInfo2.sourceDir = str;
            applicationInfo2.uid = applicationInfo.uid;
            if (IL.m761o0o0()) {
                com.carbit.carbox.CBCore.f0.IL1Iii.f326Ooo.m130Ooo(applicationInfo2, Build.CPU_ABI);
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<String> lli1ll = com.carbit.carbox.CBCore.f0.IL1Iii.f325O8;
                lli1ll.m130Ooo(applicationInfo2, lli1ll.m125O8oO888(applicationInfo));
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<String> lli1ll2 = com.carbit.carbox.CBCore.f0.IL1Iii.f327o0o0;
                lli1ll2.m130Ooo(applicationInfo2, lli1ll2.m125O8oO888(applicationInfo));
            }
            if (Build.VERSION.SDK_INT <= 24) {
                String absolutePath = com.carbit.carbox.CBCore.e.ILil.Oo0(bPackage.f1030O80Oo0O, i8).getAbsolutePath();
                applicationInfo2.deviceProtectedDataDir = absolutePath;
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<String> lli1ll3 = com.carbit.carbox.CBCore.f0.ILil.f333o0o0;
                if (lli1ll3 != null) {
                    lli1ll3.m130Ooo(applicationInfo2, absolutePath);
                }
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<String> lli1ll4 = com.carbit.carbox.CBCore.f0.ILil.f332Ooo;
                if (lli1ll4 != null) {
                    lli1ll4.m130Ooo(applicationInfo2, applicationInfo2.dataDir);
                }
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<String> lli1ll5 = com.carbit.carbox.CBCore.f0.ILil.f333o0o0;
                if (lli1ll5 != null) {
                    lli1ll5.m130Ooo(applicationInfo2, applicationInfo2.deviceProtectedDataDir);
                }
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<String> lli1ll6 = com.carbit.carbox.CBCore.f0.ILil.f331O8;
                if (lli1ll6 != null) {
                    lli1ll6.m130Ooo(applicationInfo2, applicationInfo2.dataDir);
                }
            }
            m1170O8oO888(applicationInfo2);
            return applicationInfo2;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static InstrumentationInfo m1164O8oO888(BPackage.IL il, int i7) {
        if (il == null) {
            return null;
        }
        if ((i7 & 128) == 0) {
            return il.Oo0;
        }
        InstrumentationInfo instrumentationInfo = new InstrumentationInfo(il.Oo0);
        instrumentationInfo.metaData = il.f1052o0o0;
        return instrumentationInfo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static PackageInfo m1165O8oO888(BPackageSettings bPackageSettings, int i7, BPackageUserState bPackageUserState, int i8) {
        BPackage bPackage;
        if (bPackageSettings == null || (bPackage = bPackageSettings.f1063O8oO888) == null) {
            return null;
        }
        try {
            return m1172Ooo(bPackage, i7, bPackageUserState, i8);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static PermissionInfo m1166O8oO888(BPackage.lLi1LL lli1ll, int i7) {
        if (lli1ll == null) {
            return null;
        }
        if ((i7 & 128) == 0) {
            return lli1ll.Oo0;
        }
        PermissionInfo permissionInfo = new PermissionInfo(lli1ll.Oo0);
        permissionInfo.metaData = lli1ll.f1052o0o0;
        return permissionInfo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ProviderInfo m1167O8oO888(BPackage.IiL iiL, int i7, BPackageUserState bPackageUserState, int i8) {
        if (m1171O8oO888(bPackageUserState, iiL.Oo0.applicationInfo)) {
            return null;
        }
        ProviderInfo providerInfo = new ProviderInfo(iiL.Oo0);
        if (providerInfo.authority == null) {
            return null;
        }
        providerInfo.metaData = iiL.f1052o0o0;
        providerInfo.processName = ILil.m1098O8oO888(providerInfo.packageName, providerInfo.processName);
        if ((i7 & 2048) == 0) {
            providerInfo.uriPermissionPatterns = null;
        }
        providerInfo.applicationInfo = m1163O8oO888(iiL.f1049O8oO888, i7, bPackageUserState, i8);
        return providerInfo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ServiceInfo m1168O8oO888(BPackage.L11I l11i, int i7, BPackageUserState bPackageUserState, int i8) {
        if (m1171O8oO888(bPackageUserState, l11i.Oo0.applicationInfo)) {
            return null;
        }
        ServiceInfo serviceInfo = new ServiceInfo(l11i.Oo0);
        serviceInfo.metaData = l11i.f1052o0o0;
        LlLLL.m693O8oO888(PackageManagerCompat.LOG_TAG, "generateServiceInfo: si.packageName=" + serviceInfo.packageName + " ,si.processName=" + serviceInfo.processName);
        serviceInfo.processName = ILil.m1098O8oO888(serviceInfo.packageName, serviceInfo.processName);
        serviceInfo.applicationInfo = m1163O8oO888(l11i.f1049O8oO888, i7, bPackageUserState, i8);
        return serviceInfo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Resources m1169O8oO888(Context context, ApplicationInfo applicationInfo) {
        BPackageSettings bPackageSettingsM1114Ooo = ILil.m1100Ooo().m1114Ooo(applicationInfo.packageName);
        if (bPackageSettingsM1114Ooo == null) {
            return null;
        }
        AssetManager assetManagerM115O8oO888 = com.carbit.carbox.CBCore.g0.IL1Iii.f383Ooo.m115O8oO888(new Object[0]);
        com.carbit.carbox.CBCore.g0.IL1Iii.f382O8.m121O8oO888(assetManagerM115O8oO888, bPackageSettingsM1114Ooo.f1063O8oO888.o8o0);
        Resources resources = context.getResources();
        return new Resources(assetManagerM115O8oO888, resources.getDisplayMetrics(), resources.getConfiguration());
    }
}
