package com.carbit.carbox.CBCore.x;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.Display;
import com.carbit.carbox.CBCore.b0.LlLLL;
import com.carbit.carboxcore.core.system.pm.FSurfaceInfo;
import java.lang.reflect.Field;
import java.util.List;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0447il {

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$I1I */
    public class I1I extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Configuration f876O8oO888;

        public I1I(Configuration configuration) {
            this.f876O8oO888 = configuration;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            C0447il.m738Ooo(c0362a.f60283d[0], this.f876O8oO888);
            C0447il.m734O8oO888(c0362a.f60283d[1], this.f876O8oO888);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$IL1Iii */
    public class IL1Iii extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Configuration f877O8oO888;

        public IL1Iii(Configuration configuration) {
            this.f877O8oO888 = configuration;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            C0447il.m738Ooo(c0362a.f60283d[0], this.f877O8oO888);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$ILL */
    public class ILL extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ DisplayMetrics f878O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ Configuration f879Ooo;

        public ILL(DisplayMetrics displayMetrics, Configuration configuration) {
            this.f878O8oO888 = displayMetrics;
            this.f879Ooo = configuration;
        }

        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            C0447il.m736O8oO888(c0362a.a(), this.f878O8oO888, this.f879Ooo);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$ILil */
    public class ILil extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Configuration f880O8oO888;

        public ILil(Configuration configuration) {
            this.f880O8oO888 = configuration;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            C0447il.m738Ooo(c0362a.f60283d[0], this.f880O8oO888);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C0448ILl extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(null);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$I丨L, reason: invalid class name */
    public class IL extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Configuration f881O8oO888;

        public IL(Configuration configuration) {
            this.f881O8oO888 = configuration;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(Integer.valueOf(this.f881O8oO888.orientation == 2 ? 0 : 1));
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$I丨iL, reason: invalid class name */
    public class IiL extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$Lil */
    public class Lil extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(null);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$LlLI1 */
    public class LlLI1 extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Configuration f882O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ DisplayMetrics f883Ooo;

        public LlLI1(Configuration configuration, DisplayMetrics displayMetrics) {
            this.f882O8oO888 = configuration;
            this.f883Ooo = displayMetrics;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            Object obj = c0362a.f60283d[0];
            if (obj instanceof Configuration) {
                C0447il.m738Ooo(obj, this.f882O8oO888);
                C0447il.m735O8oO888(c0362a.f60283d[1], this.f883Ooo);
                C0447il.m734O8oO888(c0362a.f60283d[2], this.f882O8oO888);
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$Ll丨1, reason: invalid class name */
    public class Ll1 extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Configuration f884O8oO888;

        public Ll1(Configuration configuration) {
            this.f884O8oO888 = configuration;
        }

        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            com.carbit.carbox.CBCore.d0.I1I iL1Iii = com.carbit.carbox.CBCore.d0.I1I.m163O8oO888().getInstance(c0362a.f60283d[0]);
            if (iL1Iii != null) {
                List<Object> listM118Ooo = (com.carbit.carbox.CBCore.y.IL.m755o0o8() ? iL1Iii.f221Ooo : iL1Iii.f219O8oO888).m118Ooo();
                if (listM118Ooo != null) {
                    for (Object obj : listM118Ooo) {
                        for (Field field : obj.getClass().getDeclaredFields()) {
                            if (field.getType() == Configuration.class) {
                                field.setAccessible(true);
                                C0447il.m738Ooo(field.get(obj), this.f884O8oO888);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$iIi1 */
    public class iIi1 extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Configuration f885O8oO888;

        public iIi1(Configuration configuration) {
            this.f885O8oO888 = configuration;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            C0447il.m738Ooo(c0362a.f60283d[0], this.f885O8oO888);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(null);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$lIi丨I, reason: invalid class name */
    public class lIiI extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ FSurfaceInfo f886O8oO888;

        public lIiI(FSurfaceInfo fSurfaceInfo) {
            this.f886O8oO888 = fSurfaceInfo;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(Integer.valueOf(this.f886O8oO888.m1004O8oO888()));
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$lI丨lii, reason: invalid class name */
    public class lIlii extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Configuration f887O8oO888;

        public lIlii(Configuration configuration) {
            this.f887O8oO888 = configuration;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(Integer.valueOf(this.f887O8oO888.orientation == 2 ? 1 : 0));
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$ll丨L1ii, reason: invalid class name */
    public class llL1ii extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Configuration f888O8oO888;

        public llL1ii(Configuration configuration) {
            this.f888O8oO888 = configuration;
        }

        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            C0447il.m738Ooo(c0362a.a(), this.f888O8oO888);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ DisplayMetrics f889O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ Configuration f890Ooo;

        public lLi1LL(DisplayMetrics displayMetrics, Configuration configuration) {
            this.f889O8oO888 = displayMetrics;
            this.f890Ooo = configuration;
        }

        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            C0447il.m736O8oO888(c0362a.a(), this.f889O8oO888, this.f890Ooo);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.丨il$丨il, reason: invalid class name and collision with other inner class name */
    public class C0043il extends a {
        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(c0362a.f60283d[1]);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Configuration m732O8oO888(FSurfaceInfo fSurfaceInfo) {
        int i7 = ((double) fSurfaceInfo.m1013oO()) >= ((double) fSurfaceInfo.m1009Ooo()) * 1.4d ? 2 : 1;
        int iM1013oO = (fSurfaceInfo.m1013oO() * 160) / fSurfaceInfo.m1004O8oO888();
        int iM1009Ooo = (fSurfaceInfo.m1009Ooo() * 160) / fSurfaceInfo.m1004O8oO888();
        Configuration configuration = new Configuration();
        configuration.updateFrom(com.carbit.carboxcore.IL1Iii.m79800oOOo().getResources().getConfiguration());
        LlLLL.m693O8oO888("HookDisplayUtil2", "getOverrideConfiguration: fontScale:1.0, fontWeightAdjustment:10");
        configuration.fontScale = 1.0f;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 31) {
            configuration.fontWeightAdjustment = 10;
        }
        if (i7 == 2) {
            configuration.screenLayout = 35;
        } else {
            configuration.screenLayout = 2;
        }
        configuration.screenWidthDp = iM1013oO;
        configuration.screenHeightDp = iM1009Ooo;
        configuration.smallestScreenWidthDp = Math.min(iM1013oO, iM1009Ooo);
        configuration.densityDpi = fSurfaceInfo.m1004O8oO888();
        configuration.orientation = i7;
        if (i8 >= 28) {
            Rect rect = new Rect(0, 0, fSurfaceInfo.m1013oO(), fSurfaceInfo.m1009Ooo());
            Rect rect2 = new Rect(0, 0, fSurfaceInfo.m1013oO(), fSurfaceInfo.m1009Ooo());
            Rect rect3 = new Rect(0, 0, fSurfaceInfo.m1013oO(), fSurfaceInfo.m1009Ooo());
            int i9 = i7 != 2 ? 0 : 1;
            Object objM115O8oO888 = LlLLL.f93Ooo.m115O8oO888(new Object[0]);
            LlLLL.f92O8.m130Ooo(objM115O8oO888, rect);
            LlLLL.f94o0o0.m130Ooo(objM115O8oO888, rect2);
            LlLLL.f91O.m130Ooo(objM115O8oO888, 1);
            if (i8 >= 29 && i8 <= 34) {
                LlLLL.f96o0O0O.m130Ooo(objM115O8oO888, 1);
            }
            if (i8 >= 29) {
                LlLLL.f89OO8.m130Ooo(objM115O8oO888, Integer.valueOf(i9));
            }
            if (i8 >= 31) {
                LlLLL.f95oO.m130Ooo(objM115O8oO888, rect3);
            }
            if (i8 >= 33) {
                LlLLL.Oo0.m130Ooo(objM115O8oO888, Integer.valueOf(i9));
            }
            com.carbit.carbox.CBCore.g0.I1I.f370Oo.m130Ooo(configuration, objM115O8oO888);
        }
        LlLLL.m693O8oO888("HookDisplayUtil2", "getOverrideConfiguration: end: configuration:" + configuration);
        return configuration;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m738Ooo(Object obj, Configuration configuration) {
        if (obj instanceof Configuration) {
            Configuration configuration2 = (Configuration) obj;
            configuration2.fontScale = configuration.fontScale;
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 31) {
                configuration2.fontWeightAdjustment = configuration.fontWeightAdjustment;
            }
            configuration2.screenLayout = configuration.screenLayout;
            configuration2.screenWidthDp = configuration.screenWidthDp;
            configuration2.screenHeightDp = configuration.screenHeightDp;
            configuration2.smallestScreenWidthDp = configuration.smallestScreenWidthDp;
            configuration2.densityDpi = configuration.densityDpi;
            configuration2.orientation = configuration.orientation;
            configuration2.setLocale(configuration.locale);
            if (i7 >= 28) {
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Object> lli1ll = com.carbit.carbox.CBCore.g0.I1I.f370Oo;
                m737O8oO888(lli1ll.m125O8oO888(configuration2), lli1ll.m125O8oO888(configuration));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x01f0 A[Catch: all -> 0x008c, TRY_ENTER, TryCatch #0 {all -> 0x008c, blocks: (B:13:0x0041, B:15:0x0083, B:19:0x0097, B:21:0x0101, B:22:0x011f, B:25:0x0143, B:38:0x01d1, B:41:0x01f0, B:42:0x020f, B:44:0x023d, B:46:0x02b5, B:47:0x02cd, B:49:0x02d3, B:29:0x016a, B:32:0x018a, B:36:0x01a5, B:37:0x01bd, B:18:0x008f), top: B:54:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x023d A[Catch: all -> 0x008c, TryCatch #0 {all -> 0x008c, blocks: (B:13:0x0041, B:15:0x0083, B:19:0x0097, B:21:0x0101, B:22:0x011f, B:25:0x0143, B:38:0x01d1, B:41:0x01f0, B:42:0x020f, B:44:0x023d, B:46:0x02b5, B:47:0x02cd, B:49:0x02d3, B:29:0x016a, B:32:0x018a, B:36:0x01a5, B:37:0x01bd, B:18:0x008f), top: B:54:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x02b5 A[Catch: all -> 0x008c, TryCatch #0 {all -> 0x008c, blocks: (B:13:0x0041, B:15:0x0083, B:19:0x0097, B:21:0x0101, B:22:0x011f, B:25:0x0143, B:38:0x01d1, B:41:0x01f0, B:42:0x020f, B:44:0x023d, B:46:0x02b5, B:47:0x02cd, B:49:0x02d3, B:29:0x016a, B:32:0x018a, B:36:0x01a5, B:37:0x01bd, B:18:0x008f), top: B:54:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x02d3 A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #0 {all -> 0x008c, blocks: (B:13:0x0041, B:15:0x0083, B:19:0x0097, B:21:0x0101, B:22:0x011f, B:25:0x0143, B:38:0x01d1, B:41:0x01f0, B:42:0x020f, B:44:0x023d, B:46:0x02b5, B:47:0x02cd, B:49:0x02d3, B:29:0x016a, B:32:0x018a, B:36:0x01a5, B:37:0x01bd, B:18:0x008f), top: B:54:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Context m731O8oO888(Context context, Context context2) {
        Context contextCreateConfigurationContext;
        int i7;
        int i8;
        Object objM121O8oO888;
        LlLLL.Oo0("HookDisplayUtil2", "handleContext:");
        try {
            FSurfaceInfo fSurfaceInfoM497O0O8Oo = com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m497O0O8Oo();
            if (fSurfaceInfoM497O0O8Oo == null) {
                return context2;
            }
            Configuration configurationM732O8oO888 = m732O8oO888(fSurfaceInfoM497O0O8Oo);
            if (context2.getResources() != null && (objM121O8oO888 = com.carbit.carbox.CBCore.g0.IL.f393Ooo.m121O8oO888(context2.getResources(), new Object[0])) != null) {
                m734O8oO888(com.carbit.carbox.CBCore.u0.ILil.f756o0o0.m121O8oO888(objM121O8oO888, new Object[0]), configurationM732O8oO888);
            }
            contextCreateConfigurationContext = context2;
            try {
                contextCreateConfigurationContext = contextCreateConfigurationContext.createConfigurationContext(configurationM732O8oO888);
                float fM1004O8oO888 = fSurfaceInfoM497O0O8Oo.m1004O8oO888();
                float fM1013oO = fSurfaceInfoM497O0O8Oo.m1013oO() / fSurfaceInfoM497O0O8Oo.m1009Ooo();
                double d7 = fM1013oO * fM1013oO;
                double d8 = d7 + 1.0d;
                float fSqrt = ((float) Math.sqrt(1.0d / d8)) * fM1004O8oO888;
                float fSqrt2 = fM1004O8oO888 * ((float) Math.sqrt(d7 / d8));
                Resources resources = contextCreateConfigurationContext.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                displayMetrics.density = configurationM732O8oO888.densityDpi / 160.0f;
                displayMetrics.xdpi = fSqrt;
                displayMetrics.ydpi = fSqrt2;
                int i9 = Build.VERSION.SDK_INT;
                Display displayM121O8oO888 = i9 >= 30 ? com.carbit.carbox.CBCore.b0.lIiI.f15600oOOo.m121O8oO888(contextCreateConfigurationContext, new Object[0]) : com.carbit.carbox.CBCore.b0.lIiI.f163.m121O8oO888(contextCreateConfigurationContext, new Object[0]);
                m736O8oO888(com.carbit.carbox.CBCore.u0.IL1Iii.f745O8.m125O8oO888(displayM121O8oO888), displayMetrics, configurationM732O8oO888);
                com.carbit.carbox.CBCore.u0.IL1Iii.f746Ooo.m130Ooo(displayM121O8oO888, resources);
                LlLLL.Oo0("HookDisplayUtil2", "ConfigurationContext.getResources().getConfiguration() " + contextCreateConfigurationContext.getResources().getConfiguration() + " ,\n display=" + displayM121O8oO888.hashCode() + " : " + displayM121O8oO888 + " ,\n displayMetrics=" + resources.getDisplayMetrics());
                ClassLoader classLoader = context.getClassLoader();
                Class cls = Integer.TYPE;
                c.e("android.hardware.display.IDisplayManager$Stub$Proxy", classLoader, "getDisplayInfo", cls, new ILL(displayMetrics, configurationM732O8oO888));
                if (i9 >= 28) {
                    c.e("android.app.ActivityThread$ApplicationThread", context.getClassLoader(), "scheduleTransaction", com.carbit.carbox.CBCore.d0.IL1Iii.f223O8oO888.m104O8oO888(), new Ll1(configurationM732O8oO888));
                }
                c.e("android.util.DisplayMetrics", context.getClassLoader(), "getDeviceDensity", new lIiI(fSurfaceInfoM497O0O8Oo));
                C0448ILl c0448ILl = new C0448ILl();
                if (i9 < 35) {
                    if (i9 == 34) {
                        c.e("android.app.ActivityThread", context.getClassLoader(), "handleActivityConfigurationChanged", "android.app.ActivityThread$ActivityClientRecord", "android.content.res.Configuration", cls, Boolean.TYPE, c0448ILl);
                    } else {
                        if (i9 >= 31) {
                            c.e("android.app.ActivityThread", context.getClassLoader(), "handleActivityConfigurationChanged", "android.app.ActivityThread$ActivityClientRecord", "android.content.res.Configuration", cls, c0448ILl);
                        } else if (i9 >= 28) {
                            c.e("android.app.ActivityThread", context.getClassLoader(), "handleActivityConfigurationChanged", IBinder.class, "android.content.res.Configuration", cls, c0448ILl);
                        } else {
                            i7 = 2;
                            c.e("android.app.ActivityThread", context.getClassLoader(), "handleActivityConfigurationChanged", "android.app.ActivityThread$ActivityConfigChangeData", cls, c0448ILl);
                        }
                        i7 = 2;
                    }
                    ClassLoader classLoader2 = context.getClassLoader();
                    Object[] objArr = new Object[i7];
                    objArr[0] = cls;
                    objArr[1] = new Lil();
                    c.e("android.app.Activity", classLoader2, "setRequestedOrientation", objArr);
                    if (com.carbit.carbox.CBCore.y.IL.m753O80Oo0O()) {
                        c.e("android.content.res.ResourcesImpl", context.getClassLoader(), "updateConfiguration", "android.content.res.Configuration", "android.util.DisplayMetrics", "android.content.res.CompatibilityInfo", new LlLI1(configurationM732O8oO888, displayMetrics));
                    }
                    c.e("android.view.DisplayAdjustments", context.getClassLoader(), "getConfiguration", new llL1ii(configurationM732O8oO888));
                    c.e("android.view.Display", context.getClassLoader(), "getRotation", new lIlii(configurationM732O8oO888));
                    i8 = 30;
                    if (i9 > 30) {
                        c.e("android.app.ConfigurationController", context.getClassLoader(), "updatePendingConfiguration", "android.content.res.Configuration", new iIi1(configurationM732O8oO888));
                        c.e("android.app.ConfigurationController", context.getClassLoader(), "setCompatConfiguration", "android.content.res.Configuration", new IL1Iii(configurationM732O8oO888));
                        c.e("android.app.ConfigurationController", context.getClassLoader(), "setConfiguration", "android.content.res.Configuration", new ILil(configurationM732O8oO888));
                        c.e("android.app.ConfigurationController", context.getClassLoader(), "handleConfigurationChanged", "android.content.res.Configuration", "android.content.res.CompatibilityInfo", new I1I(configurationM732O8oO888));
                        c.e("android.app.ActivityClient", context.getClassLoader(), "getRequestedOrientation", "android.os.IBinder", new IL(configurationM732O8oO888));
                        i8 = 30;
                    }
                    if (i9 >= i8) {
                        c.e("android.hardware.display.DisplayManagerGlobal", context.getClassLoader(), "getDisplayInfoLocked", cls, new lLi1LL(displayMetrics, configurationM732O8oO888));
                    }
                    if (com.carbit.carbox.CBCore.y.IL.Oo0()) {
                        return contextCreateConfigurationContext;
                    }
                    m733O8oO888(context);
                    return contextCreateConfigurationContext;
                }
                c.e("android.app.ActivityThread", context.getClassLoader(), "handleActivityConfigurationChanged", "android.app.ActivityThread$ActivityClientRecord", "android.content.res.Configuration", cls, "android.window.ActivityWindowInfo", Boolean.TYPE, c0448ILl);
                i7 = 2;
                ClassLoader classLoader3 = context.getClassLoader();
                Object[] objArr2 = new Object[i7];
                objArr2[0] = cls;
                objArr2[1] = new Lil();
                c.e("android.app.Activity", classLoader3, "setRequestedOrientation", objArr2);
                if (com.carbit.carbox.CBCore.y.IL.m753O80Oo0O()) {
                    c.e("android.content.res.ResourcesImpl", context.getClassLoader(), "updateConfiguration", "android.content.res.Configuration", "android.util.DisplayMetrics", "android.content.res.CompatibilityInfo", new LlLI1(configurationM732O8oO888, displayMetrics));
                }
                c.e("android.view.DisplayAdjustments", context.getClassLoader(), "getConfiguration", new llL1ii(configurationM732O8oO888));
                c.e("android.view.Display", context.getClassLoader(), "getRotation", new lIlii(configurationM732O8oO888));
                i8 = 30;
                if (i9 > 30) {
                    c.e("android.app.ConfigurationController", context.getClassLoader(), "updatePendingConfiguration", "android.content.res.Configuration", new iIi1(configurationM732O8oO888));
                    c.e("android.app.ConfigurationController", context.getClassLoader(), "setCompatConfiguration", "android.content.res.Configuration", new IL1Iii(configurationM732O8oO888));
                    c.e("android.app.ConfigurationController", context.getClassLoader(), "setConfiguration", "android.content.res.Configuration", new ILil(configurationM732O8oO888));
                    c.e("android.app.ConfigurationController", context.getClassLoader(), "handleConfigurationChanged", "android.content.res.Configuration", "android.content.res.CompatibilityInfo", new I1I(configurationM732O8oO888));
                    c.e("android.app.ActivityClient", context.getClassLoader(), "getRequestedOrientation", "android.os.IBinder", new IL(configurationM732O8oO888));
                    i8 = 30;
                }
                if (i9 >= i8) {
                    c.e("android.hardware.display.DisplayManagerGlobal", context.getClassLoader(), "getDisplayInfoLocked", cls, new lLi1LL(displayMetrics, configurationM732O8oO888));
                }
                if (com.carbit.carbox.CBCore.y.IL.Oo0()) {
                    return contextCreateConfigurationContext;
                }
                m733O8oO888(context);
                return contextCreateConfigurationContext;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            contextCreateConfigurationContext = context2;
        }
        LlLLL.m698Ooo("HookDisplayUtil2", "hook overrideConfiguration failed", th);
        return contextCreateConfigurationContext;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m733O8oO888(Context context) {
        String str;
        LlLLL.m693O8oO888("HookDisplayUtil2", "hookMIUIStub: ");
        ClassLoader classLoader = context.getClassLoader();
        iILLL1 iilll1 = new iILLL1();
        try {
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "getDisplayMetrics", "android.util.DisplayMetrics", "android.content.res.Configuration", iilll1);
        } catch (Throwable th) {
            LlLLL.Oo0("HookDisplayUtil2", "MiuiFreeformImpl.getDisplayMetrics: " + th);
        }
        int i7 = 4;
        try {
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "updateFreeformConfiguration", "android.content.res.Configuration", "java.lang.String", "android.app.Application", iilll1);
        } catch (Throwable th2) {
            LlLLL.Oo0("HookDisplayUtil2", "MiuiFreeformImpl.updateFreeformConfiguration: " + th2);
            i7 = 4;
        }
        try {
            Object[] objArr = new Object[i7];
            objArr[0] = "android.content.Context";
            objArr[1] = "android.app.Application";
            objArr[2] = "android.content.res.Configuration";
            objArr[3] = iilll1;
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "updateApplicationContext", objArr);
        } catch (Throwable th3) {
            LlLLL.Oo0("HookDisplayUtil2", "MiuiFreeformImpl.updateApplicationContext: " + th3);
        }
        try {
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "updateApplicationContext", "android.content.Context", "android.app.Application", "android.content.res.Configuration", iilll1);
        } catch (Throwable th4) {
            LlLLL.Oo0("HookDisplayUtil2", "MiuiFreeformImpl.updateApplicationContext: " + th4);
        }
        try {
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "getMetrics", "android.content.res.Resources", "android.util.DisplayMetrics", iilll1);
        } catch (Throwable th5) {
            LlLLL.Oo0("HookDisplayUtil2", "MiuiFreeformImpl.getMetrics: " + th5);
        }
        try {
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "supportFreeform", new IiL());
        } catch (Throwable th6) {
            LlLLL.Oo0("HookDisplayUtil2", "MiuiFreeformImpl.supportFreeform: " + th6);
        }
        try {
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "packageSupportFreeform", "android.content.Context", "java.lang.String", new L11I());
        } catch (Throwable th7) {
            LlLLL.Oo0("HookDisplayUtil2", "MiuiFreeformImpl.packageSupportFreeform: " + th7);
        }
        try {
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "getSize", "android.content.res.Resources", "android.graphics.Point", iilll1);
        } catch (Throwable th8) {
            LlLLL.Oo0("HookDisplayUtil2", "MiuiFreeformImpl.getSize: " + th8);
        }
        try {
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "getWindowVisibleDisplayFrame", "android.view.Window", "android.content.Context", "android.graphics.Rect", "android.content.ComponentName", iilll1);
        } catch (Throwable th9) {
            LlLLL.Oo0("HookDisplayUtil2", "MiuiFreeformImpl.getWindowVisibleDisplayFrame: " + th9);
        }
        try {
            c.e("android.view.WindowManagerGlobalStub", classLoader, "getCutoutAdaptedMetrics", "android.content.res.Resources", "android.util.DisplayMetrics", iilll1);
        } catch (Throwable th10) {
            LlLLL.Oo0("HookDisplayUtil2", "WindowManagerGlobalStub.getCutoutAdaptedMetrics: " + th10);
        }
        C0043il c0043il = new C0043il();
        try {
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "getWidth", "android.content.res.Resources", Integer.TYPE, c0043il);
            str = "MiuiFreeformImpl.getWidth: ";
        } catch (Throwable th11) {
            StringBuilder sb = new StringBuilder();
            str = "MiuiFreeformImpl.getWidth: ";
            sb.append(str);
            sb.append(th11);
            LlLLL.Oo0("HookDisplayUtil2", sb.toString());
        }
        try {
            c.e("com.xiaomi.freeform.MiuiFreeformImpl", classLoader, "getHeight", "android.content.res.Resources", Integer.TYPE, c0043il);
        } catch (Throwable th12) {
            LlLLL.Oo0("HookDisplayUtil2", str + th12);
        }
        try {
            c.e("android.view.WindowManagerGlobalStub", classLoader, "getCutoutAdaptedAppBounds", "android.app.WindowConfiguration", "android.graphics.Rect", c0043il);
        } catch (Throwable th13) {
            LlLLL.Oo0("HookDisplayUtil2", "WindowManagerGlobalStub.getCutoutAdaptedAppBounds: " + th13);
        }
        try {
            c.e("android.view.WindowManagerGlobalStub", classLoader, "getCutoutAdaptedWidth", "android.content.res.Resources", Integer.TYPE, c0043il);
        } catch (Throwable th14) {
            LlLLL.Oo0("HookDisplayUtil2", "WindowManagerGlobalStub.getCutoutAdaptedWidth: " + th14);
        }
        try {
            c.e("android.view.WindowManagerGlobalStub", classLoader, "getCutoutAdaptedPaddingLeft", "android.view.ViewRootImpl", Integer.TYPE, c0043il);
        } catch (Throwable th15) {
            LlLLL.Oo0("HookDisplayUtil2", "WindowManagerGlobalStub.getCutoutAdaptedPaddingLeft: " + th15);
        }
        try {
            c.e("android.view.WindowManagerGlobalStub", classLoader, "getCutoutAdaptedPaddingRight", "android.view.ViewRootImpl", Integer.TYPE, c0043il);
        } catch (Throwable th16) {
            LlLLL.Oo0("HookDisplayUtil2", "WindowManagerGlobalStub.getCutoutAdaptedPaddingRight: " + th16);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m734O8oO888(Object obj, Configuration configuration) {
        if (obj != null) {
            com.carbit.carbox.CBCore.g0.ILil.f389oO.m130Ooo(obj, Integer.valueOf(configuration.densityDpi));
            com.carbit.carbox.CBCore.g0.ILil.f390o0O0O.m130Ooo(obj, Float.valueOf(1.0f));
            com.carbit.carbox.CBCore.g0.ILil.f391.m130Ooo(obj, Float.valueOf(1.0f));
            if (com.carbit.carbox.CBCore.y.IL.m755o0o8()) {
                com.carbit.carbox.CBCore.g0.ILil.Oo0.m130Ooo(obj, Float.valueOf(1.0f));
                com.carbit.carbox.CBCore.g0.ILil.f385O.m130Ooo(obj, Float.valueOf(1.0f));
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m736O8oO888(Object obj, DisplayMetrics displayMetrics, Configuration configuration) {
        Display.Mode[] modeArrM125O8oO888;
        if (obj == null) {
            return;
        }
        com.carbit.carbox.CBCore.u0.I1I.f738O8.m130Ooo(obj, Float.valueOf(displayMetrics.xdpi));
        com.carbit.carbox.CBCore.u0.I1I.f740o0o0.m130Ooo(obj, Float.valueOf(displayMetrics.ydpi));
        com.carbit.carbox.CBCore.u0.I1I.f741oO.m130Ooo(obj, Integer.valueOf(displayMetrics.densityDpi));
        com.carbit.carbox.CBCore.u0.I1I.Oo0.m130Ooo(obj, Integer.valueOf(configuration.orientation));
        com.carbit.carbox.CBCore.u0.I1I.f737O.m130Ooo(obj, Integer.valueOf(displayMetrics.heightPixels));
        com.carbit.carbox.CBCore.u0.I1I.f742o0O0O.m130Ooo(obj, Integer.valueOf(displayMetrics.widthPixels));
        com.carbit.carbox.CBCore.u0.I1I.f743.m130Ooo(obj, Integer.valueOf(displayMetrics.widthPixels));
        com.carbit.carbox.CBCore.u0.I1I.f73600oOOo.m130Ooo(obj, Integer.valueOf(displayMetrics.heightPixels));
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        com.carbit.carbox.CBCore.u0.I1I.f731OO8.m130Ooo(obj, Integer.valueOf(iMax));
        com.carbit.carbox.CBCore.u0.I1I.f735oo0OOO8.m130Ooo(obj, Integer.valueOf(iMax));
        com.carbit.carbox.CBCore.u0.I1I.f732O80Oo0O.m130Ooo(obj, Integer.valueOf(iMin));
        com.carbit.carbox.CBCore.u0.I1I.Oo.m130Ooo(obj, Integer.valueOf(iMin));
        Display.Mode[] modeArrM125O8oO889 = com.carbit.carbox.CBCore.u0.I1I.f734o0o8.m125O8oO888(obj);
        if (modeArrM125O8oO889 != null) {
            for (Display.Mode mode : modeArrM125O8oO889) {
                com.carbit.carbox.CBCore.u0.IL1Iii.C0040IL1Iii.f751Ooo.m130Ooo(mode, Integer.valueOf(displayMetrics.widthPixels));
                com.carbit.carbox.CBCore.u0.IL1Iii.C0040IL1Iii.f750O8.m130Ooo(mode, Integer.valueOf(displayMetrics.heightPixels));
            }
        }
        if (Build.VERSION.SDK_INT < 35 || (modeArrM125O8oO888 = com.carbit.carbox.CBCore.u0.I1I.f733Oo8ooOo.m125O8oO888(obj)) == null) {
            return;
        }
        for (Display.Mode mode2 : modeArrM125O8oO888) {
            com.carbit.carbox.CBCore.u0.IL1Iii.C0040IL1Iii.f751Ooo.m130Ooo(mode2, Integer.valueOf(displayMetrics.widthPixels));
            com.carbit.carbox.CBCore.u0.IL1Iii.C0040IL1Iii.f750O8.m130Ooo(mode2, Integer.valueOf(displayMetrics.heightPixels));
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m735O8oO888(Object obj, DisplayMetrics displayMetrics) {
        if (obj instanceof DisplayMetrics) {
            ((DisplayMetrics) obj).setTo(displayMetrics);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m737O8oO888(Object obj, Object obj2) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 28) {
            com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Rect> lli1ll = LlLLL.f92O8;
            lli1ll.m130Ooo(obj, new Rect(lli1ll.m125O8oO888(obj2)));
            com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Rect> lli1ll2 = LlLLL.f94o0o0;
            lli1ll2.m130Ooo(obj, new Rect(lli1ll2.m125O8oO888(obj2)));
            com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Integer> lli1ll3 = LlLLL.f91O;
            lli1ll3.m130Ooo(obj, lli1ll3.m125O8oO888(obj2));
            if (i7 >= 29 && i7 <= 34) {
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Integer> lli1ll4 = LlLLL.f96o0O0O;
                lli1ll4.m130Ooo(obj, lli1ll4.m125O8oO888(obj2));
            }
            if (i7 >= 29) {
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Integer> lli1ll5 = LlLLL.f89OO8;
                lli1ll5.m130Ooo(obj, lli1ll5.m125O8oO888(obj2));
            }
            if (i7 >= 31) {
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Rect> lli1ll6 = LlLLL.f95oO;
                lli1ll6.m130Ooo(obj, new Rect(lli1ll6.m125O8oO888(obj2)));
            }
            if (i7 >= 33) {
                com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Integer> lli1ll7 = LlLLL.Oo0;
                lli1ll7.m130Ooo(obj, lli1ll7.m125O8oO888(obj2));
            }
        }
    }
}
