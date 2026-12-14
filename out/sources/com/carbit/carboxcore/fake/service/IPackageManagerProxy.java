package com.carbit.carboxcore.fake.service;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.IInterface;
import com.carbit.carbox.CBCore.b0.ILL;
import com.carbit.carbox.CBCore.b0.iILLL1;
import com.carbit.carbox.CBCore.b0.lIiI;
import com.carbit.carbox.CBCore.f0.C0437il;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.s.C0441ILl;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carbox.CBCore.y.C0449il;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.core.system.pm.BPackageSettings;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class IPackageManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static final IPackageManagerProxy f127900oOOo = new IPackageManagerProxy();

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public Object f1280;

    @ProxyMethod("checkPermission")
    public static class CheckPermission extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            iIlLiL.m710o0o0(objArr);
            String str = (String) objArr[0];
            if (str.equals("android.permission.ACCOUNT_MANAGER") || str.equals("android.permission.SEND_SMS")) {
                return 0;
            }
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getActivityInfo")
    public static class GetActivityInfo extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            ActivityInfo activityInfoM553O8oO888 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m553O8oO888(componentName, Math.toIntExact(IPackageManagerProxy.m1332Ooo(objArr[1])), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            if (activityInfoM553O8oO888 != null) {
                return activityInfoM553O8oO888;
            }
            if (com.carbit.carbox.CBCore.e.IL1Iii.m167O8oO888(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getApplicationInfo")
    public static class GetApplicationInfo extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("PackageManagerProxy", obj, this, method, objArr);
            String str = (String) objArr[0];
            ApplicationInfo applicationInfoM554O8oO888 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m554O8oO888(str, IPackageManagerProxy.m1332Ooo(objArr[1]), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            if (applicationInfoM554O8oO888 != null) {
                return applicationInfoM554O8oO888;
            }
            if (com.carbit.carbox.CBCore.e.IL1Iii.m168O8oO888(str)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getApplicationInfoAsUser")
    public static class GetApplicationInfoAsUser extends GetApplicationInfo {
        @Override // com.carbit.carboxcore.fake.service.IPackageManagerProxy.GetApplicationInfo, com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m83O8oO888("PackageManagerProxy", method, objArr);
            return super.mo607Ooo(obj, method, objArr);
        }
    }

    @ProxyMethod("getComponentEnabledSetting")
    public static class GetComponentEnabledSetting extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return 0;
        }
    }

    @ProxyMethod("getInstalledApplications")
    public static class GetInstalledApplications extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return C0449il.m789O8oO888(com.carbit.carboxcore.IL1Iii.m805o0O0O().m557O8oO888(IPackageManagerProxy.m1332Ooo(objArr[0]), com.carbit.carbox.CBCore.a.IL1Iii.Oo()));
        }
    }

    @ProxyMethod("getInstalledPackages")
    public static class GetInstalledPackages extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return C0449il.m789O8oO888(com.carbit.carboxcore.IL1Iii.m805o0O0O().m569Ooo(IPackageManagerProxy.m1332Ooo(objArr[0]), com.carbit.carbox.CBCore.a.IL1Iii.Oo()));
        }
    }

    @ProxyMethod("getInstallerPackageName")
    public static class GetInstallerPackageName extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return "com.android.vending";
        }
    }

    @ProxyMethod("getPackageInfo")
    public static class GetPackageInfo extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            String packageName;
            PackageInfo packageInfoM567Ooo;
            if (objArr[0].getClass() == String.class) {
                packageName = (String) objArr[0];
            } else {
                Object obj2 = objArr[0];
                packageName = e.a(obj2) ? f.a(obj2).getPackageName() : "";
            }
            if (packageName.isEmpty()) {
                packageInfoM567Ooo = null;
            } else {
                packageInfoM567Ooo = com.carbit.carboxcore.IL1Iii.m805o0O0O().m567Ooo(packageName, IPackageManagerProxy.m1332Ooo(objArr[1]), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            }
            if (packageInfoM567Ooo != null) {
                return packageInfoM567Ooo;
            }
            if (com.carbit.carbox.CBCore.e.IL1Iii.m168O8oO888(packageName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getPackageInstaller")
    public static class GetPackageInstaller extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            C0441ILl.m618OO8().m619O8oO888((IInterface) method.invoke(obj, objArr));
            C0441ILl.m618OO8().mo351Ooo();
            return C0441ILl.m618OO8().m599O();
        }
    }

    @ProxyMethod("getPackagesForUid")
    public static class GetPackagesForUid extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            int iIntValue = ((Integer) objArr[0]).intValue();
            if (iIntValue == com.carbit.carboxcore.IL1Iii.m797o0o8()) {
                iIntValue = com.carbit.carboxcore.IL1Iii.m797o0o8();
                objArr[0] = Integer.valueOf(iIntValue);
            }
            return com.carbit.carboxcore.IL1Iii.m805o0O0O().m572Ooo(iIntValue);
        }
    }

    @ProxyMethod("getProviderInfo")
    public static class GetProviderInfo extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            ProviderInfo providerInfoM568Ooo = com.carbit.carboxcore.IL1Iii.m805o0O0O().m568Ooo(componentName, IPackageManagerProxy.m1332Ooo(objArr[1]), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            if (providerInfoM568Ooo != null) {
                return providerInfoM568Ooo;
            }
            if (com.carbit.carbox.CBCore.e.IL1Iii.m167O8oO888(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getReceiverInfo")
    public static class GetReceiverInfo extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            ActivityInfo activityInfoM563O8 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m563O8(componentName, IPackageManagerProxy.m1332Ooo(objArr[1]), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            if (activityInfoM563O8 != null) {
                return activityInfoM563O8;
            }
            if (com.carbit.carbox.CBCore.e.IL1Iii.m167O8oO888(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getServiceInfo")
    public static class GetServiceInfo extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            ServiceInfo serviceInfoM575o0o0 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m575o0o0(componentName, IPackageManagerProxy.m1332Ooo(objArr[1]), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            if (serviceInfoM575o0o0 != null) {
                return serviceInfoM575o0o0;
            }
            if (com.carbit.carbox.CBCore.e.IL1Iii.m167O8oO888(componentName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("getSharedLibraries")
    public static class GetSharedLibraries extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m83O8oO888("PackageManagerProxy", method, objArr);
            BPackageSettings bPackageSettingsM1114Ooo = com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().m1114Ooo((String) objArr[0]);
            if (bPackageSettingsM1114Ooo == null) {
                return method.invoke(obj, objArr);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList<String> arrayList2 = bPackageSettingsM1114Ooo.f1063O8oO888.f1032Oo8ooOo;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            ArrayList<String> arrayList3 = bPackageSettingsM1114Ooo.f1063O8oO888.f1033Oo;
            if (arrayList3 != null) {
                arrayList.addAll(arrayList3);
            }
            return C0449il.m789O8oO888(arrayList);
        }
    }

    public class IL1Iii extends com.carbit.carbox.CBCore.t.IL1Iii {
        public IL1Iii(String str) {
            super(str);
        }

        @Override // com.carbit.carbox.CBCore.t.IL1Iii, com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m83O8oO888("PackageManagerProxy", method, objArr);
            com.carbit.carboxcore.IL1Iii.m805o0O0O().m560O8oO888((ComponentName) objArr[0], ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            return null;
        }
    }

    public class ILil extends lLi1LL {
        public ILil() {
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            String packageName = f.a(objArr[0]).getPackageName();
            PackageInfo packageInfoM567Ooo = com.carbit.carboxcore.IL1Iii.m805o0O0O().m567Ooo(packageName, IPackageManagerProxy.m1332Ooo(objArr[1]), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            if (packageInfoM567Ooo != null) {
                return packageInfoM567Ooo;
            }
            if (com.carbit.carbox.CBCore.e.IL1Iii.m168O8oO888(packageName)) {
                return method.invoke(obj, objArr);
            }
            return null;
        }
    }

    @ProxyMethod("queryIntentServices")
    public static class QetInstallerPackageName extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            boolean zM790O8oO888 = C0449il.m790O8oO888(method);
            List<ResolveInfo> listQueryIntentServices = com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo().queryIntentServices((Intent) objArr[0], (String) objArr[1], IPackageManagerProxy.m1332Ooo(objArr[2]), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            Object objInvoke = method.invoke(obj, objArr);
            if (objInvoke != null) {
                if (zM790O8oO888) {
                    objInvoke = C0437il.Oo0.m121O8oO888(objInvoke, new Object[0]);
                }
                List list = (List) objInvoke;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ResolveInfo resolveInfo = (ResolveInfo) it.next();
                        if (resolveInfo == null || resolveInfo.serviceInfo == null) {
                            it.remove();
                        }
                    }
                    listQueryIntentServices.addAll(list);
                }
            }
            return zM790O8oO888 ? C0449il.m789O8oO888(listQueryIntentServices) : listQueryIntentServices;
        }
    }

    @ProxyMethod("queryIntentReceivers")
    public static class QueryBroadcastReceivers extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            List<ResolveInfo> listM558O8oO888 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m558O8oO888((Intent) iIlLiL.m703O8oO888(objArr, Intent.class), IPackageManagerProxy.m1332Ooo(objArr[2]), (String) iIlLiL.m703O8oO888(objArr, String.class), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            LlLLL.m693O8oO888("PackageManagerProxy", "queryIntentReceivers: " + listM558O8oO888);
            return IL.m758O() ? C0449il.m789O8oO888(listM558O8oO888) : listM558O8oO888;
        }
    }

    @ProxyMethod("queryContentProviders")
    public static class QueryContentProviders extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return C0449il.m789O8oO888(com.carbit.carboxcore.IL1Iii.m805o0O0O().m559O8oO888(com.carbit.carbox.CBCore.a.IL1Iii.m42O(), com.carbit.carboxcore.IL1Iii.m797o0o8(), IPackageManagerProxy.m1332Ooo(objArr[2]), com.carbit.carbox.CBCore.a.IL1Iii.Oo()));
        }
    }

    @ProxyMethod("queryIntentActivities")
    public static class QueryIntentActivities extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            Intent intent = (Intent) objArr[0];
            String str = (String) objArr[1];
            return C0449il.m789O8oO888(com.carbit.carboxcore.IL1Iii.m805o0O0O().m570Ooo(intent, IPackageManagerProxy.m1332Ooo(objArr[2]), str, com.carbit.carbox.CBCore.a.IL1Iii.Oo()));
        }
    }

    @ProxyMethod("resolveContentProvider")
    public static class ResolveContentProvider extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ProviderInfo providerInfoM573o0o0 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m573o0o0((String) objArr[0], IPackageManagerProxy.m1332Ooo(objArr[1]), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            return providerInfoM573o0o0 == null ? method.invoke(obj, objArr) : providerInfoM573o0o0;
        }
    }

    @ProxyMethod("resolveContentProviderAsUser")
    public static class ResolveContentProviderAsUser extends ResolveContentProvider {
    }

    @ProxyMethod("resolveIntent")
    public static class ResolveIntent extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ResolveInfo resolveInfoM555O8oO888 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m555O8oO888((Intent) objArr[0], (String) objArr[1], IPackageManagerProxy.m1332Ooo(objArr[2]), com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            return resolveInfoM555O8oO888 != null ? resolveInfoM555O8oO888 : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("resolveService")
    public static class ResolveService extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            ResolveInfo resolveInfoM574o0o0 = com.carbit.carboxcore.IL1Iii.m805o0O0O().m574o0o0((Intent) objArr[0], IPackageManagerProxy.m1332Ooo(objArr[2]), (String) objArr[1], com.carbit.carbox.CBCore.a.IL1Iii.Oo());
            return resolveInfoM574o0o0 != null ? resolveInfoM574o0o0 : method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("getPackageInfoAsUser")
    public static class getPackageInfoAsUser extends GetPackageInfo {
        @Override // com.carbit.carboxcore.fake.service.IPackageManagerProxy.GetPackageInfo, com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.a0.ILil.m83O8oO888("PackageManagerProxy", method, objArr);
            return super.mo607Ooo(obj, method, objArr);
        }
    }

    public IPackageManagerProxy() {
        super(iILLL1.f121O8.m128Ooo().asBinder());
        this.f1280 = null;
    }

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static IPackageManagerProxy m1331OO8() {
        return f127900oOOo;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static int m1332Ooo(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return Math.toIntExact(((Long) obj).longValue());
        }
        return 0;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public int m1333oo0OOO8() {
        this.f665oO = true;
        m133400oOOo();
        return 0;
    }

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public int m133400oOOo() {
        return 0;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public int m1335O8(Object obj) {
        this.f665oO = false;
        m591O8oO888((IBinder) obj);
        return 0;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        IInterface iInterfaceM128Ooo = iILLL1.f121O8.m128Ooo();
        this.f1280 = iInterfaceM128Ooo;
        return iInterfaceM128Ooo;
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        super.mo593();
        m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("getPackageUid"));
        m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("canRequestPackageInstalls"));
        m594O8oO888((lLi1LL) new com.carbit.carbox.CBCore.t.IL1Iii("getApplicationEnabledSetting"));
        m594O8oO888((lLi1LL) new IL1Iii("setComponentEnabledSetting"));
        if (IL.m763o0O0O()) {
            m597O8oO888("getPackageInfoVersioned", (lLi1LL) new ILil());
        }
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        iILLL1.f121O8.m127O8(obj2);
        m592O8oO888(WiseOpenHianalyticsData.UNION_PACKAGE);
        PackageManager packageManagerM125O8oO888 = lIiI.f160o0o0.m125O8oO888(iILLL1.Oo.m121O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0(), new Object[0]));
        if (packageManagerM125O8oO888 != null) {
            try {
                ILL.f59Ooo.m130Ooo(packageManagerM125O8oO888, obj2);
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
    }
}
