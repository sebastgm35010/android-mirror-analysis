package com.carbit.carbox.CBCore.x;

import com.carbit.carbox.CBCore.y.IL;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IiL {

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.I丨iL$IL1Iii */
    public class IL1Iii extends a {
        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(null);
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(null);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m683O8oO888() {
        if (IL.m759O8()) {
            try {
                c.d(Class.forName("ohos.abilityshell.HarmonyApplication"), "tryLoadHarmony", new IL1Iii());
                LlLLL.m697Ooo("HarmonyHook", "hook tryLoadHarmony() successfully");
            } catch (ClassNotFoundException e7) {
                e7.printStackTrace();
            }
        }
    }
}
