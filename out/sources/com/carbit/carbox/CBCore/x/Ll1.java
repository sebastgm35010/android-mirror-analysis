package com.carbit.carbox.CBCore.x;

import android.app.Application;
import android.text.TextUtils;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class Ll1 {

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.Ll丨1$IL1Iii */
    public class IL1Iii extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            String str;
            String str2 = (String) c0362a.f60283d[0];
            Object objA = c0362a.a();
            if (TextUtils.equals(str2, "hw_sc.build.platform.version")) {
                LlLLL.Oo0("HookHmsUtil", "hookHmsVersion: hw_sc.build.platform.version:" + objA);
                str = "1.0.0";
            } else {
                if (!TextUtils.equals("ro.build.characteristics", str2)) {
                    return;
                }
                LlLLL.m693O8oO888("HookHmsUtil", "hookHmsVersion: ro.build.characteristics:" + objA);
                str = "tablet";
            }
            c0362a.d(str);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m687O8oO888(Application application) throws Throwable {
        LlLLL.m697Ooo("HookHmsUtil", "hookHmsVersion:");
        ClassLoader classLoader = application.getClassLoader();
        IL1Iii iL1Iii = new IL1Iii();
        c.e("android.os.SystemProperties", classLoader, "get", String.class, iL1Iii);
        c.e("android.os.SystemProperties", classLoader, "get", String.class, String.class, iL1Iii);
    }
}
