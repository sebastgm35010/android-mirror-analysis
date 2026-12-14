package com.carbit.carbox.CBCore.x;

import android.app.Activity;
import android.app.Application;
import android.widget.Toast;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.utils.SPConstant;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class llL1ii {

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.ll丨L1ii$IL1Iii */
    public class IL1Iii extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Application f875O8oO888;

        public IL1Iii(Application application) {
            this.f875O8oO888 = application;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            boolean zM571Ooo = com.carbit.carboxcore.IL1Iii.m805o0O0O().m571Ooo(SPConstant.QQ_PACKAGENAME, 0);
            LlLLL.m693O8oO888("Hook_QQ_OpenSdk_Util", "hookQQLogin:isInstalledQQ=" + zM571Ooo);
            if (zM571Ooo) {
                return;
            }
            Toast toastMakeText = Toast.makeText(this.f875O8oO888, "请安装QQ", 0);
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.show();
            c0362a.d(null);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m729O8oO888(Application application) throws Throwable {
        LlLLL.m697Ooo("Hook_QQ_OpenSdk_Util", "hookQQLogin:");
        c.e("com.tencent.tauth.Tencent", application.getClassLoader(), HttpConstants.LOGIN, Activity.class, String.class, "com.tencent.tauth.IUiListener", new IL1Iii(application));
    }
}
