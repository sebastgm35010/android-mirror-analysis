package com.carbit.carbox.CBCore.x;

import android.app.Application;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lIlii {

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.lI丨lii$IL1Iii */
    public class IL1Iii extends a {
        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("Hook_baidu_naviauto_Util", "PermissionManager.checkPackageNamePermission: " + c0362a.a() + " , " + c0362a.f60283d[0] + " , " + c0362a.f60283d[1] + " , " + c0362a.f60283d[2] + " , " + c0362a.f60283d[3]);
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("Hook_baidu_naviauto_Util", "PermissionManager.checkPackageNamePermission: " + c0362a.f60283d[0] + " , " + c0362a.f60283d[1] + " , " + c0362a.f60283d[2] + " , " + c0362a.f60283d[3]);
            iIlLiL.m709Ooo(c0362a.f60283d);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m724O8oO888(Application application) throws Throwable {
        LlLLL.m697Ooo("Hook_baidu_naviauto_Util", "hookLog:");
        ClassLoader classLoader = application.getClassLoader();
        Class cls = Integer.TYPE;
        c.e("android.permission.PermissionManager", classLoader, "checkPackageNamePermission", "java.lang.String", "java.lang.String", cls, cls, new IL1Iii());
    }
}
