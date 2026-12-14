package com.carbit.carbox.CBCore.x;

import android.view.SurfaceView;
import android.view.Window;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨l丨$IL1Iii */
    public class IL1Iii extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            int iIntValue = ((Integer) c0362a.f60283d[0]).intValue();
            int iIntValue2 = ((Integer) c0362a.f60283d[1]).intValue();
            if ((iIntValue & 8192) != 0) {
                c0362a.f60283d[0] = Integer.valueOf(iIntValue & (-8193));
            }
            if ((iIntValue2 & 8192) != 0) {
                c0362a.f60283d[1] = Integer.valueOf(iIntValue2 & (-8193));
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨l丨$ILil */
    public class ILil extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) {
            c0362a.f60283d[0] = Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m742O8oO888() {
        try {
            Class cls = Integer.TYPE;
            c.d(Window.class, "setFlags", cls, cls, new IL1Iii());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            c.d(SurfaceView.class, "setSecure", Boolean.TYPE, new ILil());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
