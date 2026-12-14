package com.carbit.carbox.CBCore.x;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.WindowInsets;
import java.util.HashSet;
import java.util.Set;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class L11I {

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.L丨1丨1丨I$I1I */
    public class I1I extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Set f861O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ float f862Ooo;

        public I1I(Set set, float f7) {
            this.f861O8oO888 = set;
            this.f862Ooo = f7;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            super.beforeHookedMethod(c0362a);
            Integer num = (Integer) c0362a.f60283d[0];
            num.intValue();
            if (this.f861O8oO888.contains(num)) {
                c0362a.d(Integer.valueOf((int) this.f862Ooo));
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.L丨1丨1丨I$IL1Iii */
    public class IL1Iii extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Set f863O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ float f864Ooo;

        public IL1Iii(Set set, float f7) {
            this.f863O8oO888 = set;
            this.f864Ooo = f7;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            super.beforeHookedMethod(c0362a);
            Integer num = (Integer) c0362a.f60283d[0];
            num.intValue();
            if (this.f863O8oO888.contains(num)) {
                c0362a.d(Float.valueOf(this.f864Ooo));
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.L丨1丨1丨I$ILil */
    public class ILil extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Set f865O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ float f866Ooo;

        public ILil(Set set, float f7) {
            this.f865O8oO888 = set;
            this.f866Ooo = f7;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            super.beforeHookedMethod(c0362a);
            Integer num = (Integer) c0362a.f60283d[0];
            num.intValue();
            if (this.f865O8oO888.contains(num)) {
                c0362a.d(Integer.valueOf((int) this.f866Ooo));
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.L丨1丨1丨I$I丨L, reason: invalid class name */
    public class IL extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            super.beforeHookedMethod(c0362a);
            c0362a.d(WindowInsets.CONSUMED);
        }
    }

    @SuppressLint({"DiscouragedApi"})
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int m688O8oO888(Context context, String str, String str2, String str3) {
        try {
            return context.getResources().getIdentifier(str, str2, str3);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Set<Integer> m689O8oO888(Context context) {
        HashSet hashSet = new HashSet();
        int iM688O8oO888 = m688O8oO888(context, "status_bar_height", "dimen", "android");
        if (iM688O8oO888 > 0) {
            hashSet.add(Integer.valueOf(iM688O8oO888));
        }
        int iM688O8oO889 = m688O8oO888(context, "status_bar_height_default", "dimen", "android");
        if (iM688O8oO889 > 0) {
            hashSet.add(Integer.valueOf(iM688O8oO889));
        }
        int iM688O8oO8810 = m688O8oO888(context, "status_bar_height_landscape", "dimen", "android");
        if (iM688O8oO8810 > 0) {
            hashSet.add(Integer.valueOf(iM688O8oO8810));
        }
        int iM688O8oO8811 = m688O8oO888(context, "status_bar_height_portrait", "dimen", "android");
        if (iM688O8oO8811 > 0) {
            hashSet.add(Integer.valueOf(iM688O8oO8811));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m690O8oO888(Context context, float f7) {
        LlLLL.m693O8oO888("HookDimenUtil", "setStatusBarHeight() height:" + f7);
        if (f7 > 0.0f) {
            Set<Integer> setM689O8oO888 = m689O8oO888(context);
            if (setM689O8oO888.size() > 0) {
                try {
                    Class cls = Integer.TYPE;
                    c.d(Resources.class, "getDimension", cls, new IL1Iii(setM689O8oO888, f7));
                    c.d(Resources.class, "getDimensionPixelOffset", cls, new ILil(setM689O8oO888, f7));
                    c.d(Resources.class, "getDimensionPixelSize", cls, new I1I(setM689O8oO888, f7));
                } catch (NoSuchMethodError e7) {
                    e7.printStackTrace();
                }
            }
            LlLLL.m697Ooo("HookDimenUtil", "setStatusBarHeight() height:" + f7);
            if (com.carbit.carbox.CBCore.y.IL.m752OO8()) {
                try {
                    c.d(Class.forName("android.view.WindowMetrics"), "getWindowInsets", new IL());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }
}
