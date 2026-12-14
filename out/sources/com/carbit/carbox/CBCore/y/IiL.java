package com.carbit.carbox.CBCore.y;

import android.content.ContentProvider;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Binder;
import android.os.Process;
import com.carbit.carbox.CBCore.b0.C0434ILl;
import com.carbit.carbox.CBCore.b0.lIiI;
import com.carbit.carbox.CBCore.x.LlLLL;
import java.io.File;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class IiL {

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.I丨iL$I1I */
    public static class I1I extends a {
        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) {
            int callingPid = Binder.getCallingPid();
            int iMyPid = Process.myPid();
            Object objA = c0362a.a();
            if (callingPid == iMyPid) {
                IiL.m769O8oO888(objA, com.carbit.carboxcore.IL1Iii.m797o0o8());
                LlLLL.m693O8oO888("ContextCompat", "changeGetCallingAttributionSource ");
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.I丨iL$IL1Iii */
    public class IL1Iii extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ Context f907O8oO888;

        public IL1Iii(Context context) {
            this.f907O8oO888 = context;
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) {
            LlLLL.m693O8oO888("ContextCompat", "createDeviceProtectedStorageContext");
            c0362a.d(this.f907O8oO888);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.I丨iL$ILil */
    public class ILil extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ File f908O8oO888;

        public ILil(File file) {
            this.f908O8oO888 = file;
        }

        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            if (c0362a.a() == null) {
                LlLLL.m693O8oO888("ContextCompat", "mPackageInfo :" + c0362a.f60282c + " result:null");
                c0362a.d(this.f908O8oO888);
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.I丨iL$I丨L, reason: invalid class name */
    public static class IL extends a {
        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) {
            if (Binder.getCallingPid() == Process.myPid()) {
                String str = com.carbit.carbox.CBCore.a.IL1Iii.m43O8().f3O8oO888.f22Ooo.packageName;
                LlLLL.m693O8oO888("ContextCompat", "beforeHookedMethod() changeGetCallingPackage " + str);
                c0362a.d(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.y.I丨iL$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends a {
        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) {
            if (Binder.getCallingPid() == Process.myPid()) {
                c0362a.d(com.carbit.carboxcore.IL1Iii.Oo());
                LlLLL.m693O8oO888("ContextCompat", "changeGetCallingPackageUnchecked ");
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m766O8oO888(Context context) {
        LlLLL.m693O8oO888("ContextCompat", "fix context=" + context);
        int i7 = 0;
        while (context instanceof ContextWrapper) {
            try {
                context = ((ContextWrapper) context).getBaseContext();
                i7++;
                if (i7 >= 10) {
                    return;
                }
            } catch (Exception e7) {
                e7.printStackTrace();
                return;
            }
        }
        lIiI.f160o0o0.m130Ooo(context, null);
        try {
            context.getPackageManager();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        lIiI.f159Ooo.m130Ooo(context, com.carbit.carboxcore.IL1Iii.Oo());
        C0434ILl.f67Ooo.m130Ooo(context, com.carbit.carboxcore.IL1Iii.Oo());
        com.carbit.carbox.CBCore.e0.IiL.f287Ooo.m130Ooo(context.getContentResolver(), com.carbit.carboxcore.IL1Iii.Oo());
        if (com.carbit.carbox.CBCore.y.IL.m756oo0OOO8()) {
            m769O8oO888(lIiI.Oo0.m121O8oO888(context, new Object[0]), com.carbit.carboxcore.IL1Iii.m797o0o8());
        }
        m765O8oO888();
        m770Ooo(context);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m770Ooo(Context context) {
        try {
            c.d(lIiI.f152O8oO888.m104O8oO888(), "createDeviceProtectedStorageContext", new IL1Iii(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m769O8oO888(Object obj, int i7) {
        com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Object> lli1ll;
        if (obj == null || (lli1ll = com.carbit.carbox.CBCore.e0.IL1Iii.f277Ooo) == null) {
            return;
        }
        Object objM125O8oO888 = lli1ll.m125O8oO888(obj);
        com.carbit.carbox.CBCore.e0.ILil.f280Ooo.m130Ooo(objM125O8oO888, com.carbit.carboxcore.IL1Iii.Oo());
        com.carbit.carbox.CBCore.e0.ILil.f279O8.m130Ooo(objM125O8oO888, Integer.valueOf(com.carbit.carboxcore.IL1Iii.m797o0o8()));
        com.carbit.carbox.CBCore.e0.ILil.f281o0o0.m130Ooo(objM125O8oO888, -1);
        Object objM125O8oO889 = com.carbit.carbox.CBCore.e0.ILil.f282oO.m125O8oO888(objM125O8oO888);
        if (objM125O8oO889 instanceof Object[]) {
            Object[] objArr = (Object[]) objM125O8oO889;
            if (objArr.length > 0) {
                m768O8oO888(objArr[0]);
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m768O8oO888(Object obj) {
        if (obj != null) {
            com.carbit.carbox.CBCore.e0.ILil.f280Ooo.m130Ooo(obj, com.carbit.carboxcore.IL1Iii.Oo());
            com.carbit.carbox.CBCore.e0.ILil.f279O8.m130Ooo(obj, Integer.valueOf(com.carbit.carboxcore.IL1Iii.m797o0o8()));
            com.carbit.carbox.CBCore.e0.ILil.f281o0o0.m130Ooo(obj, -1);
            Object objM125O8oO888 = com.carbit.carbox.CBCore.e0.ILil.f282oO.m125O8oO888(obj);
            if (objM125O8oO888 instanceof Object[]) {
                Object[] objArr = (Object[]) objM125O8oO888;
                if (objArr.length > 0) {
                    m768O8oO888(objArr[0]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m765O8oO888() {
        LlLLL.m693O8oO888("ContextCompat", "pine_hook_contentProvide");
        if (com.carbit.carbox.CBCore.y.IL.m756oo0OOO8()) {
            try {
                c.d(ContentProvider.class, "getCallingAttributionSource", new I1I());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            c.d(ContentProvider.class, "getCallingPackage", new IL());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (com.carbit.carbox.CBCore.y.IL.m75700oOOo()) {
            try {
                c.d(ContentProvider.class, "getCallingPackageUnchecked", new lLi1LL());
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m767O8oO888(Context context, File file) {
        try {
            c.d(lIiI.f152O8oO888.m104O8oO888(), "getDataDir", new ILil(file));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
