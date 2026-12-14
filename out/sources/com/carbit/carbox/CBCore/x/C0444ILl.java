package com.carbit.carbox.CBCore.x;

import android.app.Application;
import java.util.Arrays;
import java.util.List;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0444ILl {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final List<String> f858O8oO888 = Arrays.asList("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission-group.STORAGE", "android.permission-group.LOCATION", "com.yandex.permission.READ_CREDENTIALS");

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.IL丨丨l$IL1Iii */
    public class IL1Iii extends a {
        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("HookPermissionUtils", "ContextImpl.checkPermission: result=" + c0362a.a());
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("HookPermissionUtils", "ContextImpl.checkPermission: permission=" + c0362a.f60283d[0] + " , pid=" + c0362a.f60283d[1] + " , uid=" + c0362a.f60283d[2]);
            if (C0444ILl.f858O8oO888.contains((String) c0362a.f60283d[0])) {
                LlLLL.m693O8oO888("HookPermissionUtils", "ContextImpl.checkPermission: setResult PERMISSION_GRANTED");
                c0362a.d(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.IL丨丨l$ILil */
    public class ILil extends a {
        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("HookPermissionUtils", "AppOpsManager.permissionToOp: result=" + c0362a.a());
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("HookPermissionUtils", "AppOpsManager.permissionToOp: permission=" + c0362a.f60283d[0]);
            if (C0444ILl.f858O8oO888.contains((String) c0362a.f60283d[0])) {
                LlLLL.m693O8oO888("HookPermissionUtils", "AppOpsManager.permissionToOp: setResult null ");
                c0362a.d(null);
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m676O8oO888(Application application) throws Throwable {
        LlLLL.m697Ooo("HookPermissionUtils", "hookCheckPermission:");
        ClassLoader classLoader = application.getClassLoader();
        Class cls = Integer.TYPE;
        c.e("android.app.ContextImpl", classLoader, "checkPermission", "java.lang.String", cls, cls, new IL1Iii());
        c.e("android.app.AppOpsManager", classLoader, "permissionToOp", "java.lang.String", new ILil());
    }
}
