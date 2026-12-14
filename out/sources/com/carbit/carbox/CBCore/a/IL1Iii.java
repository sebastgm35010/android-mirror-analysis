package com.carbit.carbox.CBCore.a;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.Instrumentation;
import android.app.Service;
import android.app.job.JobService;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Paint;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.LocaleList;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.webkit.WebView;
import com.carbit.carbox.CBCore.a.IL1Iii;
import com.carbit.carbox.CBCore.b0.iIi1;
import com.carbit.carbox.CBCore.s.C0441ILl;
import com.carbit.carbox.CBCore.x.C0444ILl;
import com.carbit.carbox.CBCore.x.C0447il;
import com.carbit.carbox.CBCore.x.Lil;
import com.carbit.carbox.CBCore.x.LlLI1;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.l;
import com.carbit.carbox.CBCore.x.lIlii;
import com.carbit.carbox.CBCore.x.llL1ii;
import com.carbit.carbox.CBCore.x.llliI;
import com.carbit.carboxcore.core.CarBoxNativeCore;
import com.carbit.carboxcore.core.IBActivityThread;
import com.carbit.carboxcore.core.system.pm.FProcessInfo;
import com.carbit.carboxcore.core.system.pm.FSurfaceInfo;
import com.carbit.carboxcore.entity.AppConfig;
import com.carbit.carboxcore.entity.am.ReceiverData;
import com.carbit.carboxcore.fake.service.IActivityManagerProxy;
import com.carbit.carboxcore.fake.service.IInputMethodManagerProxy;
import com.carbit.carboxcore.fake.service.IPackageManagerProxy;
import com.carbit.carboxcore.fake.service.IWindowSessionProxy;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Security;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.easyconn.carman.utils.SPConstant;
import top.canyie.pine.xposed.a;
import top.canyie.pine.xposed.c;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends IBActivityThread.Stub {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Ll1 f3O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public ClassLoader f5O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Application f6Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public AppConfig f7o0o0;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static final Object f200oOOo = new Object();

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static final IL1Iii f0OO8 = new IL1Iii();

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public static String f1oo0OOO8 = "tmp";

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final List<ProviderInfo> f8oO = new ArrayList();
    public final Handler Oo0 = com.carbit.carboxcore.IL1Iii.m801O8().m817oo0OOO8();

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public boolean f4O = false;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public final ConditionVariable f9o0O0O = new ConditionVariable();

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public boolean f10 = false;

    public class I1I extends com.carbit.carbox.CBCore.b.IL1Iii {
        public I1I() {
        }

        @Override // com.carbit.carbox.CBCore.b.IL1Iii, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            super.onActivityCreated(activity, bundle);
            LlLLL.m697Ooo("BActivityThread", "onActivityCreated: " + activity);
        }

        @Override // com.carbit.carbox.CBCore.b.IL1Iii, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            super.onActivityDestroyed(activity);
            LlLLL.m697Ooo("BActivityThread", "onActivityDestroyed: " + activity);
            try {
                if (IInputMethodManagerProxy.m130980()) {
                    LlLLL.m697Ooo("BActivityThread", "onActivityDestroyed: IInputMethodManagerProxy.hideSoftInput() ");
                    IInputMethodManagerProxy.m1303Oo8ooOo();
                }
            } catch (Exception e7) {
                LlLLL.m697Ooo("BActivityThread", "onActivityDestroyed: IInputMethodManagerProxy.hideSoftInput() " + e7.getMessage());
            }
        }

        @Override // com.carbit.carbox.CBCore.b.IL1Iii, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            super.onActivityPaused(activity);
            LlLLL.m697Ooo("BActivityThread", "onActivityPaused: " + activity);
        }

        @Override // com.carbit.carbox.CBCore.b.IL1Iii, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            LlLLL.m697Ooo("BActivityThread", "onActivityResumed: " + activity);
            LlLLL.m693O8oO888("BActivityThread", "onActivityResumed: \n ,display=" + activity.getBaseContext().getDisplay() + "\n ,displayMetrics=" + activity.getResources().getDisplayMetrics());
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0028IL1Iii extends a {
        public C0028IL1Iii() {
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            Intent intent = (Intent) c0362a.f60283d[0];
            LlLLL.m693O8oO888("BActivityThread", "startActivityForResult() intent:" + intent);
            String type = intent.getType();
            intent.getDataString();
            if (type == null || !type.equals("application/vnd.android.package-archive")) {
                return;
            }
            try {
                Intent intent2 = new Intent(com.carbit.carboxcore.IL1Iii.m801O8().m816Oo() + ".ACTION_SEND_DATA");
                String strM816Oo = com.carbit.carboxcore.IL1Iii.m801O8().m816Oo();
                File file = new File(com.carbit.carboxcore.IL1Iii.m79800oOOo().getFilesDir() + "/tmp.apk");
                com.carbit.carbox.CBCore.x.iILLL1.m715O8oO888(com.carbit.carboxcore.IL1Iii.m79800oOOo().getContentResolver().openInputStream(intent.getData()), file);
                Uri uriForFile = com.carbit.carboxcore.core.system.os.IL1Iii.m961Ooo().getUriForFile(file.getAbsolutePath());
                intent2.putExtra("apkpath", uriForFile.toString());
                intent2.setPackage(strM816Oo);
                com.carbit.carboxcore.IL1Iii.m79800oOOo().grantUriPermission(strM816Oo, uriForFile, 1);
                LlLLL.m697Ooo("BActivityThread", "send InstallApkReceive 1 " + intent2);
                com.carbit.carboxcore.IL1Iii.m79800oOOo().sendBroadcast(intent2);
                c0362a.d(null);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public class ILL extends a {
        public ILL() {
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            Object obj = c0362a.f60283d[0];
            LlLLL.m693O8oO888("BActivityThread", "android.content.pm.IPackageManager$Stub$Proxy.getPackageInfo() obj: " + obj);
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.equals(com.carbit.carboxcore.IL1Iii.m801O8().m830oO00O())) {
                    c0362a.d(com.carbit.carboxcore.IL1Iii.m805o0O0O().m567Ooo(str, ((Long) c0362a.f60283d[1]).intValue(), ((Integer) c0362a.f60283d[2]).intValue()));
                }
            }
        }
    }

    public class ILil implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ IBinder f14O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ AppConfig f16Ooo;

        public ILil(IBinder iBinder, AppConfig appConfig) {
            this.f14O8oO888 = iBinder;
            this.f16Ooo = appConfig;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            synchronized (IL1Iii.f200oOOo) {
                try {
                    this.f14O8oO888.linkToDeath(this, 0);
                } catch (RemoteException unused) {
                }
                IL1Iii.this.f7o0o0 = null;
                LlLLL.m697Ooo("BActivityThread", "initProcess binderDied：" + this.f16Ooo);
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a.IL1Iii$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public static class C0431ILl extends ThreadGroup {
        public C0431ILl(ThreadGroup threadGroup) {
            super(threadGroup, "CB_Root");
        }

        @Override // java.lang.ThreadGroup, java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            LlLLL.m697Ooo("BActivityThread", "uncaughtException() pid:" + Process.myPid() + ", t:" + thread + ", e:" + th);
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a.IL1Iii$I丨L, reason: invalid class name */
    public class IL extends a {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ String f17O8oO888;

        public IL(String str) {
            this.f17O8oO888 = str;
        }

        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            if (c0362a.a() instanceof List) {
                ArrayList arrayList = new ArrayList();
                for (ActivityManager.AppTask appTask : (List) c0362a.a()) {
                    ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
                    LlLLL.m693O8oO888("BActivityThread", "ActivityManager.getAppTasks: baseIntent=" + taskInfo.baseIntent);
                    Intent intent = (Intent) taskInfo.baseIntent.getParcelableExtra("_cAr_b_oX_|_target_");
                    LlLLL.m693O8oO888("BActivityThread", "ActivityManager.getAppTasks: realIntent=" + intent);
                    if (intent != null && TextUtils.equals(this.f17O8oO888, intent.getComponent().getPackageName())) {
                        LlLLL.m693O8oO888("BActivityThread", "ActivityManager.getAppTasks: add task");
                        arrayList.add(appTask);
                    }
                }
                c0362a.d(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a.IL1Iii$I丨iL, reason: invalid class name */
    public class IiL extends a {
        public IiL() {
        }

        @Override // top.canyie.pine.xposed.a
        public void afterHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a.IL1Iii$Ll丨1, reason: invalid class name */
    public static class Ll1 {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public String f20O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public List<ProviderInfo> f21O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public ApplicationInfo f22Ooo;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public Object f23o0o0;
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a.IL1Iii$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends a {
        public L11I() {
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            LlLLL.m693O8oO888("BActivityThread", "LocaleManager.getApplicationLocales: " + c0362a.f60283d[0]);
            c0362a.d(new LocaleList(Locale.getDefault()));
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a.IL1Iii$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends a {
        public iILLL1() {
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            if (((Integer) c0362a.f60283d[0]).intValue() == 1) {
                c0362a.d(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a.IL1Iii$lIi丨I, reason: invalid class name */
    public static class lIiI extends ClassLoader {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final ClassLoader f26O8oO888;

        public lIiI(ClassLoader classLoader, ClassLoader classLoader2) {
            super(classLoader);
            this.f26O8oO888 = classLoader2;
        }

        @Override // java.lang.ClassLoader
        public Class<?> loadClass(String str, boolean z6) throws ClassNotFoundException {
            Class<?> clsLoadClass;
            try {
                LlLLL.m693O8oO888("BActivityThread", "loadClass " + str);
                clsLoadClass = this.f26O8oO888.loadClass(str);
            } catch (Exception unused) {
                clsLoadClass = null;
            }
            if (clsLoadClass == null) {
                clsLoadClass = super.loadClass(str, z6);
            }
            if (clsLoadClass != null) {
                return clsLoadClass;
            }
            throw new ClassNotFoundException();
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a.IL1Iii$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends a {
        public lLi1LL() {
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            int iIntValue = ((Integer) c0362a.f60283d[0]).intValue();
            float[] fArr = (float[]) c0362a.f60283d[1];
            if (iIntValue == 1 || iIntValue == 9 || iIntValue == 16777227 || iIntValue == 11) {
                fArr[0] = -9.81f;
                fArr[1] = 0.0f;
                fArr[2] = 0.0f;
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carbox.CBCore.a.IL1Iii$丨il, reason: invalid class name and case insensitive filesystem */
    public class C0432il extends a {
        public C0432il() {
        }

        @Override // top.canyie.pine.xposed.a
        public void beforeHookedMethod(a.C0362a c0362a) throws Throwable {
            c0362a.d(null);
        }
    }

    public static int Oo() {
        return 0;
    }

    public static int Oo0() {
        if (m36O8oO888(false) == null) {
            return -1;
        }
        return m36O8oO888(false).f1164O8;
    }

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public static List<ProviderInfo> m40O80Oo0O() {
        return m43O8().f8oO;
    }

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public static int m4100oOOo() {
        return m45o0o0() == null ? com.carbit.carboxcore.IL1Iii.m797o0o8() : m45o0o0().f1163O;
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public static String m42O() {
        if (m45o0o0() != null) {
            return m45o0o0().f1165Ooo;
        }
        if (m43O8().f3O8oO888 != null) {
            return m43O8().f3O8oO888.f20O8oO888;
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static IL1Iii m43O8() {
        return f0OO8;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static AppConfig m45o0o0() {
        return m36O8oO888(true);
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static String m46oO() {
        if (m36O8oO888(false) != null) {
            return m36O8oO888(false).f1162O8oO888;
        }
        if (m43O8().f6Ooo != null) {
            return m43O8().f6Ooo.getPackageName();
        }
        return null;
    }

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public static Application m47o0O0O() {
        while (m43O8().f6Ooo == null) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            }
        }
        return m43O8().f6Ooo;
    }

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static ClassLoader m48() {
        return m43O8().f5O8;
    }

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public final boolean m59OO8() {
        return this.f4O;
    }

    /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
    public boolean m60Oo8ooOo() {
        return this.f3O8oO888 != null;
    }

    /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
    public boolean m61Oo() {
        return m59OO8();
    }

    @Override // com.carbit.carboxcore.core.IBActivityThread.Stub, com.carbit.carboxcore.core.IBActivityThread
    public IBinder acquireContentProviderClient(ProviderInfo providerInfo) {
        if (!m60Oo8ooOo()) {
            m55O8oO888(m45o0o0().f1162O8oO888, m45o0o0().f1165Ooo);
        }
        for (String str : providerInfo.authority.split(";")) {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = com.carbit.carboxcore.IL1Iii.m79800oOOo().getContentResolver().acquireContentProviderClient(str);
            if (contentProviderClientAcquireContentProviderClient == null) {
                LlLLL.m697Ooo("BActivityThread", "acquireContentProviderClient " + str + " is null");
            } else {
                IInterface iInterfaceM125O8oO888 = com.carbit.carbox.CBCore.e0.IL.f284Ooo.m125O8oO888(contentProviderClientAcquireContentProviderClient);
                if (iInterfaceM125O8oO888 != null) {
                    return iInterfaceM125O8oO888.asBinder();
                }
            }
        }
        return null;
    }

    @Override // com.carbit.carboxcore.core.IBActivityThread.Stub, com.carbit.carboxcore.core.IBActivityThread
    public void bindApplication() {
        if (m60Oo8ooOo()) {
            return;
        }
        m55O8oO888(m46oO(), m42O());
    }

    @Override // com.carbit.carboxcore.core.IBActivityThread.Stub, com.carbit.carboxcore.core.IBActivityThread
    public void finishActivity(final IBinder iBinder) {
        LlLLL.m693O8oO888("BActivityThread", "finishActivity: token=" + iBinder);
        this.Oo0.post(new Runnable() { // from class: d.d
            @Override // java.lang.Runnable
            public final void run() {
                IL1Iii.m44Ooo(iBinder);
            }
        });
    }

    @Override // com.carbit.carboxcore.core.IBActivityThread.Stub, com.carbit.carboxcore.core.IBActivityThread
    public IBinder getActivityThread() {
        return com.carbit.carbox.CBCore.b0.iILLL1.f113O80Oo0O.m121O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0(), new Object[0]);
    }

    @Override // com.carbit.carboxcore.core.IBActivityThread.Stub, com.carbit.carboxcore.core.IBActivityThread
    public void handleNewIntent(final IBinder iBinder, final Intent intent) {
        this.Oo0.post(new Runnable() { // from class: d.e
            @Override // java.lang.Runnable
            public final void run() {
                IL1Iii.m38O8oO888(intent, iBinder);
            }
        });
    }

    /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
    public final void m62o0o8() {
        try {
            Class<?> cls = Class.forName("android.content.pm.IPackageManager$Stub$Proxy", false, com.carbit.carboxcore.IL1Iii.m79800oOOo().getClassLoader());
            Object[] objArr = new Object[4];
            objArr[0] = String.class;
            objArr[1] = Build.VERSION.SDK_INT >= 33 ? Long.TYPE : Integer.TYPE;
            objArr[2] = Integer.TYPE;
            objArr[3] = new ILL();
            c.d(cls, "getPackageInfo", objArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public Object m63oo0OOO8() {
        return this.f3O8oO888.f23o0o0;
    }

    @Override // com.carbit.carboxcore.core.IBActivityThread.Stub, com.carbit.carboxcore.core.IBActivityThread
    public IBinder peekService(Intent intent) {
        return com.carbit.carbox.CBCore.c.ILil.m144O8oO888().m156o0o0(intent);
    }

    @Override // com.carbit.carboxcore.core.IBActivityThread.Stub, com.carbit.carboxcore.core.IBActivityThread
    public int releaseSystemHook() throws RemoteException {
        LlLLL.m693O8oO888("BActivityThread", "releaseSystemHook: ");
        return m66Ooo();
    }

    @Override // com.carbit.carboxcore.core.IBActivityThread.Stub
    public void restartJobService(String str) {
    }

    @Override // com.carbit.carboxcore.core.IBActivityThread.Stub, com.carbit.carboxcore.core.IBActivityThread
    public void scheduleReceiver(final ReceiverData receiverData) {
        if (!m60Oo8ooOo()) {
            bindApplication();
        }
        this.Oo0.post(new Runnable() { // from class: d.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f47230b.m54O8oO888(receiverData);
            }
        });
    }

    @Override // com.carbit.carboxcore.core.IBActivityThread.Stub, com.carbit.carboxcore.core.IBActivityThread
    public void stopService(Intent intent) {
        com.carbit.carbox.CBCore.c.ILil.m144O8oO888().m157oO(intent);
    }

    /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
    public boolean m6480() {
        return this.f10;
    }

    /* JADX INFO: renamed from: 〇O8O00oo〇, reason: contains not printable characters */
    public final void m65O8O00oo() {
        ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
        while (threadGroup.getParent() != null) {
            threadGroup = threadGroup.getParent();
        }
        C0431ILl c0431ILl = new C0431ILl(threadGroup);
        ThreadGroup[] threadGroupArrM125O8oO888 = com.carbit.carbox.CBCore.b1.ILil.f188Ooo.m125O8oO888(threadGroup);
        synchronized (threadGroupArrM125O8oO888) {
            try {
                ThreadGroup[] threadGroupArr = (ThreadGroup[]) threadGroupArrM125O8oO888.clone();
                com.carbit.carbox.CBCore.b1.ILil.f188Ooo.m130Ooo(c0431ILl, threadGroupArr);
                com.carbit.carbox.CBCore.b1.ILil.f188Ooo.m130Ooo(threadGroup, new ThreadGroup[]{c0431ILl});
                for (ThreadGroup threadGroup2 : threadGroupArr) {
                    if (threadGroup2 != null && threadGroup2 != c0431ILl) {
                        com.carbit.carbox.CBCore.b1.ILil.f187O8.m130Ooo(threadGroup2, c0431ILl);
                    }
                }
                com.carbit.carbox.CBCore.b1.ILil.f189o0o0.m130Ooo(threadGroup, 1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public int m66Ooo() {
        LlLLL.m699o0o0("BActivityThread", "clearSysHook()");
        IActivityManagerProxy.m1274oo0OOO8().Oo();
        IPackageManagerProxy.m1331OO8().m1333oo0OOO8();
        com.carbit.carbox.CBCore.s.IL.Oo0().m62300oOOo();
        IWindowSessionProxy.m1337OO8().m1339oo0OOO8();
        C0441ILl.m618OO8().m620oo0OOO8();
        this.f10 = true;
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0546 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:56:0x023b, B:60:0x028d, B:62:0x0293, B:65:0x02f4, B:67:0x0319, B:68:0x032c, B:70:0x036b, B:75:0x03dd, B:76:0x03e4, B:78:0x0469, B:79:0x046c, B:86:0x0497, B:93:0x04bf, B:96:0x04d2, B:98:0x04dc, B:104:0x0522, B:106:0x0546, B:107:0x055a, B:114:0x0582, B:121:0x05aa, B:123:0x05b0, B:124:0x05c9, B:130:0x05f7, B:120:0x0590, B:113:0x0568, B:103:0x0508, B:92:0x04a5, B:85:0x047d, B:88:0x049f, B:126:0x05d1, B:109:0x0562, B:99:0x0502, B:81:0x0477, B:71:0x037e, B:116:0x058a), top: B:138:0x023b, outer: #5, inners: #1, #2, #3, #4, #6, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0582 A[Catch: all -> 0x02f0, TRY_LEAVE, TryCatch #0 {all -> 0x02f0, blocks: (B:56:0x023b, B:60:0x028d, B:62:0x0293, B:65:0x02f4, B:67:0x0319, B:68:0x032c, B:70:0x036b, B:75:0x03dd, B:76:0x03e4, B:78:0x0469, B:79:0x046c, B:86:0x0497, B:93:0x04bf, B:96:0x04d2, B:98:0x04dc, B:104:0x0522, B:106:0x0546, B:107:0x055a, B:114:0x0582, B:121:0x05aa, B:123:0x05b0, B:124:0x05c9, B:130:0x05f7, B:120:0x0590, B:113:0x0568, B:103:0x0508, B:92:0x04a5, B:85:0x047d, B:88:0x049f, B:126:0x05d1, B:109:0x0562, B:99:0x0502, B:81:0x0477, B:71:0x037e, B:116:0x058a), top: B:138:0x023b, outer: #5, inners: #1, #2, #3, #4, #6, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x05aa A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:56:0x023b, B:60:0x028d, B:62:0x0293, B:65:0x02f4, B:67:0x0319, B:68:0x032c, B:70:0x036b, B:75:0x03dd, B:76:0x03e4, B:78:0x0469, B:79:0x046c, B:86:0x0497, B:93:0x04bf, B:96:0x04d2, B:98:0x04dc, B:104:0x0522, B:106:0x0546, B:107:0x055a, B:114:0x0582, B:121:0x05aa, B:123:0x05b0, B:124:0x05c9, B:130:0x05f7, B:120:0x0590, B:113:0x0568, B:103:0x0508, B:92:0x04a5, B:85:0x047d, B:88:0x049f, B:126:0x05d1, B:109:0x0562, B:99:0x0502, B:81:0x0477, B:71:0x037e, B:116:0x058a), top: B:138:0x023b, outer: #5, inners: #1, #2, #3, #4, #6, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x05b0 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:56:0x023b, B:60:0x028d, B:62:0x0293, B:65:0x02f4, B:67:0x0319, B:68:0x032c, B:70:0x036b, B:75:0x03dd, B:76:0x03e4, B:78:0x0469, B:79:0x046c, B:86:0x0497, B:93:0x04bf, B:96:0x04d2, B:98:0x04dc, B:104:0x0522, B:106:0x0546, B:107:0x055a, B:114:0x0582, B:121:0x05aa, B:123:0x05b0, B:124:0x05c9, B:130:0x05f7, B:120:0x0590, B:113:0x0568, B:103:0x0508, B:92:0x04a5, B:85:0x047d, B:88:0x049f, B:126:0x05d1, B:109:0x0562, B:99:0x0502, B:81:0x0477, B:71:0x037e, B:116:0x058a), top: B:138:0x023b, outer: #5, inners: #1, #2, #3, #4, #6, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x049f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x05d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0562 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0477 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x058a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0469 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:56:0x023b, B:60:0x028d, B:62:0x0293, B:65:0x02f4, B:67:0x0319, B:68:0x032c, B:70:0x036b, B:75:0x03dd, B:76:0x03e4, B:78:0x0469, B:79:0x046c, B:86:0x0497, B:93:0x04bf, B:96:0x04d2, B:98:0x04dc, B:104:0x0522, B:106:0x0546, B:107:0x055a, B:114:0x0582, B:121:0x05aa, B:123:0x05b0, B:124:0x05c9, B:130:0x05f7, B:120:0x0590, B:113:0x0568, B:103:0x0508, B:92:0x04a5, B:85:0x047d, B:88:0x049f, B:126:0x05d1, B:109:0x0562, B:99:0x0502, B:81:0x0477, B:71:0x037e, B:116:0x058a), top: B:138:0x023b, outer: #5, inners: #1, #2, #3, #4, #6, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0497 A[Catch: all -> 0x02f0, TRY_LEAVE, TryCatch #0 {all -> 0x02f0, blocks: (B:56:0x023b, B:60:0x028d, B:62:0x0293, B:65:0x02f4, B:67:0x0319, B:68:0x032c, B:70:0x036b, B:75:0x03dd, B:76:0x03e4, B:78:0x0469, B:79:0x046c, B:86:0x0497, B:93:0x04bf, B:96:0x04d2, B:98:0x04dc, B:104:0x0522, B:106:0x0546, B:107:0x055a, B:114:0x0582, B:121:0x05aa, B:123:0x05b0, B:124:0x05c9, B:130:0x05f7, B:120:0x0590, B:113:0x0568, B:103:0x0508, B:92:0x04a5, B:85:0x047d, B:88:0x049f, B:126:0x05d1, B:109:0x0562, B:99:0x0502, B:81:0x0477, B:71:0x037e, B:116:0x058a), top: B:138:0x023b, outer: #5, inners: #1, #2, #3, #4, #6, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x04bf A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:56:0x023b, B:60:0x028d, B:62:0x0293, B:65:0x02f4, B:67:0x0319, B:68:0x032c, B:70:0x036b, B:75:0x03dd, B:76:0x03e4, B:78:0x0469, B:79:0x046c, B:86:0x0497, B:93:0x04bf, B:96:0x04d2, B:98:0x04dc, B:104:0x0522, B:106:0x0546, B:107:0x055a, B:114:0x0582, B:121:0x05aa, B:123:0x05b0, B:124:0x05c9, B:130:0x05f7, B:120:0x0590, B:113:0x0568, B:103:0x0508, B:92:0x04a5, B:85:0x047d, B:88:0x049f, B:126:0x05d1, B:109:0x0562, B:99:0x0502, B:81:0x0477, B:71:0x037e, B:116:0x058a), top: B:138:0x023b, outer: #5, inners: #1, #2, #3, #4, #6, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x04d0 A[ADDED_TO_REGION] */
    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final synchronized void m68Ooo(String str, String str2) {
        if (m60Oo8ooOo()) {
            return;
        }
        LlLLL.m697Ooo("BActivityThread", "handleBindApplication() packageName:" + str + ", processName:" + str2);
        PackageInfo packageInfoM567Ooo = com.carbit.carboxcore.IL1Iii.m805o0O0O().m567Ooo(str, 8, Oo());
        if (packageInfoM567Ooo == null) {
            LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][packageName=" + str + "][002-001]");
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" info is null!");
            LlLLL.m697Ooo("BActivityThread", sb.toString());
            new Exception("package info is null").printStackTrace();
            return;
        }
        try {
            m65O8O00oo();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        m62o0o8();
        ApplicationInfo applicationInfo = packageInfoM567Ooo.applicationInfo;
        applicationInfo.packageName = str;
        applicationInfo.processName = str2;
        if (packageInfoM567Ooo.providers == null) {
            packageInfoM567Ooo.providers = new ProviderInfo[0];
        }
        for (ProviderInfo providerInfo : packageInfoM567Ooo.providers) {
            if (providerInfo.enabled && (providerInfo.processName.equals(str2) || providerInfo.multiprocess)) {
                this.f8oO.add(providerInfo);
            }
        }
        int i7 = applicationInfo.targetSdkVersion;
        if (i7 < 9) {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
        }
        if (com.carbit.carbox.CBCore.y.IL.m758O() && i7 < 24) {
            com.carbit.carbox.CBCore.y.ILL.m748O8oO888();
        }
        System.setProperty("java.io.tmpdir", com.carbit.carboxcore.IL1Iii.m79800oOOo().getCacheDir().getAbsolutePath());
        if (com.carbit.carbox.CBCore.y.IL.m764()) {
            WebView.setDataDirectorySuffix(Oo() + ":" + str + ":" + str2);
        }
        com.carbit.carbox.CBCore.e.L11I.m203O8oO888(str2, applicationInfo);
        com.carbit.carbox.CBCore.a1.IL1Iii.f36O8.m121O8oO888(com.carbit.carbox.CBCore.a1.IL1Iii.f37Ooo.m131O8oO888(new Object[0]), Integer.valueOf(applicationInfo.targetSdkVersion));
        if (com.carbit.carbox.CBCore.y.IL.m756oo0OOO8()) {
            com.carbit.carbox.CBCore.i0.IL1Iii.f443Ooo.m131O8oO888(Integer.valueOf(applicationInfo.targetSdkVersion));
        }
        CarBoxNativeCore.m834O8oO888(Build.VERSION.SDK_INT);
        Security.removeProvider("AndroidNSSP");
        Context contextM79800oOOo = com.carbit.carboxcore.IL1Iii.m79800oOOo();
        Context contextM731O8oO888 = C0447il.m731O8oO888(contextM79800oOOo, m34O8oO888(contextM79800oOOo, applicationInfo.packageName));
        com.carbit.carbox.CBCore.r0.IL1Iii.f679Ooo.m131O8oO888(contextM731O8oO888);
        Object objM125O8oO888 = com.carbit.carbox.CBCore.b0.lIiI.f158O8.m125O8oO888(contextM731O8oO888);
        LlLLL.m697Ooo("BActivityThread", "loadApk:" + objM125O8oO888);
        Resources resourcesM125O8oO888 = iIi1.f102o0o0.m125O8oO888(objM125O8oO888);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("111  loadedApk.getResources().getConfiguration() ");
        sb2.append(resourcesM125O8oO888 == null ? null : resourcesM125O8oO888.getConfiguration());
        LlLLL.m697Ooo("BActivityThread", sb2.toString());
        iIi1.f102o0o0.m130Ooo(objM125O8oO888, contextM731O8oO888.getResources());
        Resources resourcesM125O8oO889 = iIi1.f102o0o0.m125O8oO888(objM125O8oO888);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("222 loadedApk.getResources().getConfiguration() ");
        sb3.append(resourcesM125O8oO889 == null ? null : resourcesM125O8oO889.getConfiguration());
        LlLLL.m697Ooo("BActivityThread", sb3.toString());
        com.carbit.carbox.CBCore.a0.ILil.lLi1LL<Boolean> lli1ll = iIi1.f103oO;
        Boolean bool = Boolean.FALSE;
        lli1ll.m130Ooo(objM125O8oO888, bool);
        iIi1.f100O8.m130Ooo(objM125O8oO888, applicationInfo);
        com.carbit.carbox.CBCore.d.ILil.m160O8oO888().m161O8oO888(contextM731O8oO888, str);
        Object objM125O8oO889 = com.carbit.carbox.CBCore.b0.iILLL1.Oo0.m125O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0());
        Ll1 ll1 = new Ll1();
        ll1.f22Ooo = applicationInfo;
        ll1.f20O8oO888 = str2;
        ll1.f23o0o0 = objM125O8oO888;
        ll1.f21O8 = this.f8oO;
        com.carbit.carbox.CBCore.b0.iILLL1.ILil.f141o0o0.m130Ooo(objM125O8oO889, new ComponentName(ll1.f22Ooo.packageName, Instrumentation.class.getName()));
        com.carbit.carbox.CBCore.b0.iILLL1.ILil.f140Ooo.m130Ooo(objM125O8oO889, ll1.f22Ooo);
        com.carbit.carbox.CBCore.b0.iILLL1.ILil.f139O8.m130Ooo(objM125O8oO889, ll1.f23o0o0);
        com.carbit.carbox.CBCore.b0.iILLL1.ILil.f142oO.m130Ooo(objM125O8oO889, ll1.f20O8oO888);
        com.carbit.carbox.CBCore.b0.iILLL1.ILil.Oo0.m130Ooo(objM125O8oO889, ll1.f21O8);
        this.f3O8oO888 = ll1;
        try {
            m57O8oO888(str, str2, contextM731O8oO888);
            com.carbit.carbox.CBCore.x.IiL.m683O8oO888();
            long jCurrentTimeMillis = System.currentTimeMillis();
            LlLLL.m693O8oO888("BActivityThread", "makeApplication:" + objM125O8oO888);
            Application applicationM121O8oO888 = iIi1.f104o0O0O.m121O8oO888(objM125O8oO888, bool, null);
            LlLLL.m697Ooo("BActivityThread", String.format("Application.attachBaseContext() packageName:%s, processName:%s, app:%s, cost:%sms", str, str2, applicationM121O8oO888, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            if (applicationM121O8oO888 == null) {
                return;
            }
            Resources resources = applicationM121O8oO888.getResources();
            if (resources != null) {
                Configuration configuration = resources.getConfiguration();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                Display[] displays = ((DisplayManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService("display")).getDisplays();
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                displays[0].getMetrics(displayMetrics2);
                LlLLL.m693O8oO888("BActivityThread", "application.getResources() = " + configuration + "\nvirtual displayMetrics=" + displayMetrics + " ,densityDpi=" + displayMetrics.densityDpi + "\nphone displayMetrics=" + displayMetrics2 + " ,densityDpi=" + displayMetrics2.densityDpi);
            }
            this.f5O8 = new lIiI(IL1Iii.class.getClassLoader(), iIi1.Oo0.m121O8oO888(objM125O8oO888, new Object[0]));
            applicationM121O8oO888.registerActivityLifecycleCallbacks(new I1I());
            if (com.carbit.carbox.CBCore.y.IL.m752OO8()) {
                com.carbit.carbox.CBCore.s.ILil.m613O8oO888(applicationM121O8oO888.getApplicationInfo().targetSdkVersion, com.carbit.carboxcore.IL1Iii.m79800oOOo().getApplicationInfo().targetSdkVersion, str2);
            }
            this.f6Ooo = applicationM121O8oO888;
            com.carbit.carbox.CBCore.b0.iILLL1.f125o0O0O.m130Ooo(com.carbit.carboxcore.IL1Iii.m803o8OOoO0(), this.f6Ooo);
            com.carbit.carbox.CBCore.y.IiL.m766O8oO888((Context) com.carbit.carbox.CBCore.b0.iILLL1.Oo.m121O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0(), new Object[0]));
            com.carbit.carbox.CBCore.y.IiL.m766O8oO888((Context) this.f6Ooo);
            com.carbit.carbox.CBCore.y.IiL.m767O8oO888(applicationM121O8oO888, applicationM121O8oO888.getDataDir());
            m52O8oO888(this.f6Ooo, ll1.f20O8oO888, ll1.f21O8);
            if (!TextUtils.equals(applicationM121O8oO888.getPackageName(), "com.ximalaya.ting.android")) {
                m69Ooo(str, str2, applicationM121O8oO888);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                com.carbit.carbox.CBCore.o.IL1Iii.m346o0o0().callApplicationOnCreate(applicationM121O8oO888);
                LlLLL.m697Ooo("BActivityThread", String.format("Application.onCreate() packageName:%s, processName:%s, app:%s, cost:%sms", str, str2, applicationM121O8oO888, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2)));
                m56O8oO888(str, str2, applicationM121O8oO888);
                com.carbit.carbox.CBCore.q.I1I.m586O8oO888().m588O8oO888(com.carbit.carbox.CBCore.s.IL.class);
                LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004]");
                l.m742O8oO888();
                com.carbit.carbox.CBCore.x.L11I.m690O8oO888(applicationM121O8oO888, (float) com.carbit.carboxcore.IL1Iii.m801O8().o8o0());
                c.e("android.app.ActivityManager", null, "getAppTasks", new IL(str));
                com.carbit.carbox.CBCore.x.lIiI.m723O8oO888(applicationM121O8oO888);
                if (com.carbit.carboxcore.IL1Iii.m801O8().m813O0O8Oo()) {
                    m51O8oO888(applicationM121O8oO888);
                }
                C0444ILl.m676O8oO888(applicationM121O8oO888);
                if (str.startsWith("com.tencent.qqmusic")) {
                    if (str2.startsWith(SPConstant.WECAHT_PACKAGENAME)) {
                        FSurfaceInfo fSurfaceInfoM497O0O8Oo = com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m497O0O8Oo();
                        if (TextUtils.equals(str, "tv.danmaku.bili")) {
                            ClassLoader classLoader = contextM731O8oO888.getClassLoader();
                            Class cls = Integer.TYPE;
                            c.e("android.hardware.SystemSensorManager$SensorEventQueue", classLoader, "dispatchSensorEvent", cls, "float[]", cls, Long.TYPE, new lLi1LL());
                        }
                        com.carbit.carbox.CBCore.x.Ll1.m687O8oO888(applicationM121O8oO888);
                        c.e("android.view.View", applicationM121O8oO888.getClassLoader(), "setLayerType", Integer.TYPE, Paint.class, new iILLL1());
                        if (Build.VERSION.SDK_INT < 31) {
                            c.e("android.app.Presentation", applicationM121O8oO888.getClassLoader(), "isConfigurationStillValid", new IiL());
                        }
                        if (str.startsWith("com.ximalaya.ting.android")) {
                            if (TextUtils.equals("com.baidu.naviauto", str)) {
                                if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                                    c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                                }
                                if (TextUtils.equals(str, "io.dushu.pad")) {
                                    c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                                }
                                LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                                return;
                            }
                            lIlii.m724O8oO888(applicationM121O8oO888);
                            if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                                c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                            }
                            if (TextUtils.equals(str, "io.dushu.pad")) {
                                c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                            }
                            LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                            return;
                        }
                        llL1ii.m729O8oO888(applicationM121O8oO888);
                        if (TextUtils.equals("com.baidu.naviauto", str)) {
                            if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                                c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                            }
                            if (TextUtils.equals(str, "io.dushu.pad")) {
                                c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                            }
                            LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                            return;
                        }
                        lIlii.m724O8oO888(applicationM121O8oO888);
                        if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                            c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                        }
                        if (TextUtils.equals(str, "io.dushu.pad")) {
                            c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                        }
                        LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                        return;
                    }
                    LlLI1.m686O8oO888(applicationM121O8oO888);
                    FSurfaceInfo fSurfaceInfoM497O0O8Oo2 = com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m497O0O8Oo();
                    if (TextUtils.equals(str, "tv.danmaku.bili")) {
                        ClassLoader classLoader2 = contextM731O8oO888.getClassLoader();
                        Class cls2 = Integer.TYPE;
                        c.e("android.hardware.SystemSensorManager$SensorEventQueue", classLoader2, "dispatchSensorEvent", cls2, "float[]", cls2, Long.TYPE, new lLi1LL());
                    }
                    com.carbit.carbox.CBCore.x.Ll1.m687O8oO888(applicationM121O8oO888);
                    c.e("android.view.View", applicationM121O8oO888.getClassLoader(), "setLayerType", Integer.TYPE, Paint.class, new iILLL1());
                    if (Build.VERSION.SDK_INT < 31) {
                        c.e("android.app.Presentation", applicationM121O8oO888.getClassLoader(), "isConfigurationStillValid", new IiL());
                    }
                    if (str.startsWith("com.ximalaya.ting.android")) {
                        if (TextUtils.equals("com.baidu.naviauto", str)) {
                            if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                                c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                            }
                            if (TextUtils.equals(str, "io.dushu.pad")) {
                                c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                            }
                            LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                            return;
                        }
                        lIlii.m724O8oO888(applicationM121O8oO888);
                        if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                            c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                        }
                        if (TextUtils.equals(str, "io.dushu.pad")) {
                            c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                        }
                        LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                        return;
                    }
                    llL1ii.m729O8oO888(applicationM121O8oO888);
                    if (TextUtils.equals("com.baidu.naviauto", str)) {
                        if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                            c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                        }
                        if (TextUtils.equals(str, "io.dushu.pad")) {
                            c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                        }
                        LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                        return;
                    }
                    lIlii.m724O8oO888(applicationM121O8oO888);
                    if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                        c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                    }
                    if (TextUtils.equals(str, "io.dushu.pad")) {
                        c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                    }
                    LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                    return;
                }
                Lil.m684O8oO888(applicationM121O8oO888);
                if (str2.startsWith(SPConstant.WECAHT_PACKAGENAME)) {
                    FSurfaceInfo fSurfaceInfoM497O0O8Oo3 = com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m497O0O8Oo();
                    if (TextUtils.equals(str, "tv.danmaku.bili")) {
                        ClassLoader classLoader3 = contextM731O8oO888.getClassLoader();
                        Class cls3 = Integer.TYPE;
                        c.e("android.hardware.SystemSensorManager$SensorEventQueue", classLoader3, "dispatchSensorEvent", cls3, "float[]", cls3, Long.TYPE, new lLi1LL());
                    }
                    com.carbit.carbox.CBCore.x.Ll1.m687O8oO888(applicationM121O8oO888);
                    c.e("android.view.View", applicationM121O8oO888.getClassLoader(), "setLayerType", Integer.TYPE, Paint.class, new iILLL1());
                    if (Build.VERSION.SDK_INT < 31) {
                        c.e("android.app.Presentation", applicationM121O8oO888.getClassLoader(), "isConfigurationStillValid", new IiL());
                    }
                    if (str.startsWith("com.ximalaya.ting.android")) {
                        if (TextUtils.equals("com.baidu.naviauto", str)) {
                            if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                                c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                            }
                            if (TextUtils.equals(str, "io.dushu.pad")) {
                                c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                            }
                            LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                            return;
                        }
                        lIlii.m724O8oO888(applicationM121O8oO888);
                        if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                            c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                        }
                        if (TextUtils.equals(str, "io.dushu.pad")) {
                            c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                        }
                        LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                        return;
                    }
                    llL1ii.m729O8oO888(applicationM121O8oO888);
                    if (TextUtils.equals("com.baidu.naviauto", str)) {
                        if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                            c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                        }
                        if (TextUtils.equals(str, "io.dushu.pad")) {
                            c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                        }
                        LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                        return;
                    }
                    lIlii.m724O8oO888(applicationM121O8oO888);
                    if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                        c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                    }
                    if (TextUtils.equals(str, "io.dushu.pad")) {
                        c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                    }
                    LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                    return;
                }
                LlLI1.m686O8oO888(applicationM121O8oO888);
                FSurfaceInfo fSurfaceInfoM497O0O8Oo4 = com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m497O0O8Oo();
                if (TextUtils.equals(str, "tv.danmaku.bili")) {
                    ClassLoader classLoader4 = contextM731O8oO888.getClassLoader();
                    Class cls4 = Integer.TYPE;
                    c.e("android.hardware.SystemSensorManager$SensorEventQueue", classLoader4, "dispatchSensorEvent", cls4, "float[]", cls4, Long.TYPE, new lLi1LL());
                }
                com.carbit.carbox.CBCore.x.Ll1.m687O8oO888(applicationM121O8oO888);
                c.e("android.view.View", applicationM121O8oO888.getClassLoader(), "setLayerType", Integer.TYPE, Paint.class, new iILLL1());
                if (Build.VERSION.SDK_INT < 31) {
                    c.e("android.app.Presentation", applicationM121O8oO888.getClassLoader(), "isConfigurationStillValid", new IiL());
                }
                if (str.startsWith("com.ximalaya.ting.android")) {
                    if (TextUtils.equals("com.baidu.naviauto", str)) {
                        if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                            c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                        }
                        if (TextUtils.equals(str, "io.dushu.pad")) {
                            c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                        }
                        LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                        return;
                    }
                    lIlii.m724O8oO888(applicationM121O8oO888);
                    if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                        c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                    }
                    if (TextUtils.equals(str, "io.dushu.pad")) {
                        c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                    }
                    LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                    return;
                }
                llL1ii.m729O8oO888(applicationM121O8oO888);
                if (TextUtils.equals("com.baidu.naviauto", str)) {
                    if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                        c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                    }
                    if (TextUtils.equals(str, "io.dushu.pad")) {
                        c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                    }
                    LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                    return;
                }
                lIlii.m724O8oO888(applicationM121O8oO888);
                if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                    c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                }
                if (TextUtils.equals(str, "io.dushu.pad")) {
                    c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                }
                LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                return;
            }
            Context baseContext = applicationM121O8oO888.getBaseContext();
            Field declaredField = ContextWrapper.class.getDeclaredField("mBase");
            declaredField.setAccessible(true);
            declaredField.set(applicationM121O8oO888, null);
            try {
                Method declaredMethod = ContextWrapper.class.getDeclaredMethod("attachBaseContext", Context.class);
                declaredMethod.setAccessible(true);
                LlLLL.m693O8oO888("BActivityThread", "handleBindApplication: attachBaseContext=" + declaredMethod + " ,context=" + applicationM121O8oO888.getBaseContext() + " ,context1=" + baseContext);
                declaredMethod.invoke(applicationM121O8oO888, baseContext);
                StringBuilder sb4 = new StringBuilder();
                sb4.append("handleBindApplication: attachBaseContext, mBase=");
                sb4.append(declaredField.get(applicationM121O8oO888));
                LlLLL.m693O8oO888("BActivityThread", sb4.toString());
            } catch (Throwable th) {
                LlLLL.m698Ooo("BActivityThread", "handleBindApplication: attachBaseContext: ", th);
            }
            m69Ooo(str, str2, applicationM121O8oO888);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            com.carbit.carbox.CBCore.o.IL1Iii.m346o0o0().callApplicationOnCreate(applicationM121O8oO888);
            LlLLL.m697Ooo("BActivityThread", String.format("Application.onCreate() packageName:%s, processName:%s, app:%s, cost:%sms", str, str2, applicationM121O8oO888, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3)));
            m56O8oO888(str, str2, applicationM121O8oO888);
            com.carbit.carbox.CBCore.q.I1I.m586O8oO888().m588O8oO888(com.carbit.carbox.CBCore.s.IL.class);
            LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004]");
            l.m742O8oO888();
            com.carbit.carbox.CBCore.x.L11I.m690O8oO888(applicationM121O8oO888, (float) com.carbit.carboxcore.IL1Iii.m801O8().o8o0());
            c.e("android.app.ActivityManager", null, "getAppTasks", new IL(str));
            com.carbit.carbox.CBCore.x.lIiI.m723O8oO888(applicationM121O8oO888);
            if (com.carbit.carboxcore.IL1Iii.m801O8().m813O0O8Oo()) {
                m51O8oO888(applicationM121O8oO888);
            }
            C0444ILl.m676O8oO888(applicationM121O8oO888);
            if (str.startsWith("com.tencent.qqmusic")) {
                if (str2.startsWith(SPConstant.WECAHT_PACKAGENAME)) {
                    FSurfaceInfo fSurfaceInfoM497O0O8Oo5 = com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m497O0O8Oo();
                    if (TextUtils.equals(str, "tv.danmaku.bili")) {
                        ClassLoader classLoader5 = contextM731O8oO888.getClassLoader();
                        Class cls5 = Integer.TYPE;
                        c.e("android.hardware.SystemSensorManager$SensorEventQueue", classLoader5, "dispatchSensorEvent", cls5, "float[]", cls5, Long.TYPE, new lLi1LL());
                    }
                    com.carbit.carbox.CBCore.x.Ll1.m687O8oO888(applicationM121O8oO888);
                    c.e("android.view.View", applicationM121O8oO888.getClassLoader(), "setLayerType", Integer.TYPE, Paint.class, new iILLL1());
                    if (Build.VERSION.SDK_INT < 31) {
                        c.e("android.app.Presentation", applicationM121O8oO888.getClassLoader(), "isConfigurationStillValid", new IiL());
                    }
                    if (str.startsWith("com.ximalaya.ting.android")) {
                        if (TextUtils.equals("com.baidu.naviauto", str)) {
                            if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                                c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                            }
                            if (TextUtils.equals(str, "io.dushu.pad")) {
                                c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                            }
                            LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                            return;
                        }
                        lIlii.m724O8oO888(applicationM121O8oO888);
                        if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                            c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                        }
                        if (TextUtils.equals(str, "io.dushu.pad")) {
                            c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                        }
                        LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                        return;
                    }
                    llL1ii.m729O8oO888(applicationM121O8oO888);
                    if (TextUtils.equals("com.baidu.naviauto", str)) {
                        if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                            c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                        }
                        if (TextUtils.equals(str, "io.dushu.pad")) {
                            c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                        }
                        LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                        return;
                    }
                    lIlii.m724O8oO888(applicationM121O8oO888);
                    if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                        c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                    }
                    if (TextUtils.equals(str, "io.dushu.pad")) {
                        c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                    }
                    LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                    return;
                }
                LlLI1.m686O8oO888(applicationM121O8oO888);
                FSurfaceInfo fSurfaceInfoM497O0O8Oo6 = com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m497O0O8Oo();
                if (TextUtils.equals(str, "tv.danmaku.bili")) {
                    ClassLoader classLoader6 = contextM731O8oO888.getClassLoader();
                    Class cls6 = Integer.TYPE;
                    c.e("android.hardware.SystemSensorManager$SensorEventQueue", classLoader6, "dispatchSensorEvent", cls6, "float[]", cls6, Long.TYPE, new lLi1LL());
                }
                com.carbit.carbox.CBCore.x.Ll1.m687O8oO888(applicationM121O8oO888);
                c.e("android.view.View", applicationM121O8oO888.getClassLoader(), "setLayerType", Integer.TYPE, Paint.class, new iILLL1());
                if (Build.VERSION.SDK_INT < 31) {
                    c.e("android.app.Presentation", applicationM121O8oO888.getClassLoader(), "isConfigurationStillValid", new IiL());
                }
                if (str.startsWith("com.ximalaya.ting.android")) {
                    if (TextUtils.equals("com.baidu.naviauto", str)) {
                        if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                            c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                        }
                        if (TextUtils.equals(str, "io.dushu.pad")) {
                            c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                        }
                        LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                        return;
                    }
                    lIlii.m724O8oO888(applicationM121O8oO888);
                    if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                        c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                    }
                    if (TextUtils.equals(str, "io.dushu.pad")) {
                        c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                    }
                    LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                    return;
                }
                llL1ii.m729O8oO888(applicationM121O8oO888);
                if (TextUtils.equals("com.baidu.naviauto", str)) {
                    if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                        c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                    }
                    if (TextUtils.equals(str, "io.dushu.pad")) {
                        c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                    }
                    LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                    return;
                }
                lIlii.m724O8oO888(applicationM121O8oO888);
                if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                    c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                }
                if (TextUtils.equals(str, "io.dushu.pad")) {
                    c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                }
                LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                return;
            }
            try {
                Lil.m684O8oO888(applicationM121O8oO888);
            } catch (Throwable th2) {
                LlLLL.m697Ooo("BActivityThread", "hookQQMusicBindQQ: " + th2.getMessage());
            }
            if (str2.startsWith(SPConstant.WECAHT_PACKAGENAME)) {
                FSurfaceInfo fSurfaceInfoM497O0O8Oo7 = com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m497O0O8Oo();
                if (TextUtils.equals(str, "tv.danmaku.bili")) {
                    ClassLoader classLoader7 = contextM731O8oO888.getClassLoader();
                    Class cls7 = Integer.TYPE;
                    c.e("android.hardware.SystemSensorManager$SensorEventQueue", classLoader7, "dispatchSensorEvent", cls7, "float[]", cls7, Long.TYPE, new lLi1LL());
                }
                com.carbit.carbox.CBCore.x.Ll1.m687O8oO888(applicationM121O8oO888);
                c.e("android.view.View", applicationM121O8oO888.getClassLoader(), "setLayerType", Integer.TYPE, Paint.class, new iILLL1());
                if (Build.VERSION.SDK_INT < 31) {
                    c.e("android.app.Presentation", applicationM121O8oO888.getClassLoader(), "isConfigurationStillValid", new IiL());
                }
                if (str.startsWith("com.ximalaya.ting.android")) {
                    if (TextUtils.equals("com.baidu.naviauto", str)) {
                        if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                            c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                        }
                        if (TextUtils.equals(str, "io.dushu.pad")) {
                            c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                        }
                        LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                        return;
                    }
                    lIlii.m724O8oO888(applicationM121O8oO888);
                    if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                        c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                    }
                    if (TextUtils.equals(str, "io.dushu.pad")) {
                        c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                    }
                    LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                    return;
                }
                llL1ii.m729O8oO888(applicationM121O8oO888);
                if (TextUtils.equals("com.baidu.naviauto", str)) {
                    if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                        c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                    }
                    if (TextUtils.equals(str, "io.dushu.pad")) {
                        c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                    }
                    LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                    return;
                }
                lIlii.m724O8oO888(applicationM121O8oO888);
                if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                    c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                }
                if (TextUtils.equals(str, "io.dushu.pad")) {
                    c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                }
                LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                return;
            }
            try {
                LlLI1.m686O8oO888(applicationM121O8oO888);
            } catch (Throwable th3) {
                LlLLL.m697Ooo("BActivityThread", "HookWechatUtil.hookLog: " + th3.getMessage());
            }
            FSurfaceInfo fSurfaceInfoM497O0O8Oo8 = com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m497O0O8Oo();
            if (TextUtils.equals(str, "tv.danmaku.bili") && fSurfaceInfoM497O0O8Oo8 != null && fSurfaceInfoM497O0O8Oo8.m1013oO() > fSurfaceInfoM497O0O8Oo8.m1009Ooo()) {
                ClassLoader classLoader8 = contextM731O8oO888.getClassLoader();
                Class cls8 = Integer.TYPE;
                c.e("android.hardware.SystemSensorManager$SensorEventQueue", classLoader8, "dispatchSensorEvent", cls8, "float[]", cls8, Long.TYPE, new lLi1LL());
            }
            try {
                com.carbit.carbox.CBCore.x.Ll1.m687O8oO888(applicationM121O8oO888);
            } catch (Throwable th4) {
                LlLLL.m697Ooo("BActivityThread", "hookHmsVersion: " + th4.getMessage());
            }
            c.e("android.view.View", applicationM121O8oO888.getClassLoader(), "setLayerType", Integer.TYPE, Paint.class, new iILLL1());
            if (Build.VERSION.SDK_INT < 31) {
                c.e("android.app.Presentation", applicationM121O8oO888.getClassLoader(), "isConfigurationStillValid", new IiL());
            }
            if (str.startsWith("com.ximalaya.ting.android")) {
                if (TextUtils.equals("com.baidu.naviauto", str)) {
                    if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                        c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                    }
                    if (TextUtils.equals(str, "io.dushu.pad")) {
                        c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                    }
                    LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                    return;
                }
                lIlii.m724O8oO888(applicationM121O8oO888);
                if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                    c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                }
                if (TextUtils.equals(str, "io.dushu.pad")) {
                    c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                }
                LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                return;
            }
            try {
                llL1ii.m729O8oO888(applicationM121O8oO888);
            } catch (Throwable th5) {
                LlLLL.m697Ooo("BActivityThread", "hookQQLogin: " + th5.getMessage());
            }
            if (TextUtils.equals("com.baidu.naviauto", str)) {
                if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                    c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
                }
                if (TextUtils.equals(str, "io.dushu.pad")) {
                    c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                }
                LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
                return;
            }
            try {
                lIlii.m724O8oO888(applicationM121O8oO888);
            } catch (Throwable th6) {
                LlLLL.m697Ooo("BActivityThread", "Hook_baidu.naviauto: " + th6.getMessage());
            }
            if (com.carbit.carbox.CBCore.y.IL.Oo()) {
                c.e("android.app.LocaleManager", applicationM121O8oO888.getClassLoader(), "getApplicationLocales", "java.lang.String", new L11I());
            }
            if (TextUtils.equals(str, "io.dushu.pad")) {
                try {
                    c.e("com.inno.innosdk.utils.NativeUtils", applicationM121O8oO888.getClassLoader(), "encode", "java.lang.String", "java.lang.String", Integer.TYPE, new C0432il());
                } catch (Throwable th7) {
                    LlLLL.Oo0("BActivityThread", "NativeUtils.encode: " + th7);
                }
            }
            LlLLL.m695O8("BActivityThread", "FAN:VS:[createVirtualDisplay:handleLaunchActivity:handleBindApplication][mInitialApplication=" + this.f6Ooo + "][004e]");
            return;
            throw th;
        } catch (Throwable th8) {
            LlLLL.m698Ooo("BActivityThread", "handleBindApplication: Throwable: ", th8);
            throw new RuntimeException("Unable to makeApplication", th8);
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static /* synthetic */ void m44Ooo(IBinder iBinder) {
        Map<IBinder, Object> mapM125O8oO888 = com.carbit.carbox.CBCore.b0.iILLL1.f124oO.m125O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0());
        if (mapM125O8oO888.isEmpty()) {
            LlLLL.m693O8oO888("BActivityThread", "finishActivity: activities is empty");
            return;
        }
        if (mapM125O8oO888.get(iBinder) == null) {
            LlLLL.m693O8oO888("BActivityThread", "finishActivity: clientRecord is null");
            return;
        }
        Activity activityM33O8oO888 = m33O8oO888(iBinder);
        while (activityM33O8oO888.getParent() != null) {
            activityM33O8oO888 = activityM33O8oO888.getParent();
        }
        com.carbit.carbox.CBCore.y.ILil.m750O8oO888(iBinder, com.carbit.carbox.CBCore.b0.IL1Iii.f56oO.m125O8oO888(activityM33O8oO888).intValue(), com.carbit.carbox.CBCore.b0.IL1Iii.Oo0.m125O8oO888(activityM33O8oO888));
        com.carbit.carbox.CBCore.b0.IL1Iii.f53O8.m130Ooo(activityM33O8oO888, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m55O8oO888(final String str, final String str2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            LlLLL.m699o0o0("BActivityThread", "bindApplication: handleBindApplication");
            m68Ooo(str, str2);
            return;
        }
        LlLLL.m693O8oO888("BActivityThread", "bindApplication: not main thread: Looper.myLooper()=" + Looper.myLooper() + ", Looper.getMainLooper()=" + Looper.getMainLooper());
        final ConditionVariable conditionVariable = new ConditionVariable();
        LlLLL.m699o0o0("BActivityThread", "bindApplication: handler.post()");
        com.carbit.carboxcore.IL1Iii.m801O8().m817oo0OOO8().post(new Runnable() { // from class: d.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f47232b.m58O8oO888(str, str2, conditionVariable);
            }
        });
        LlLLL.m693O8oO888("BActivityThread", "bindApplication: wait for conditionVariable.open()");
        conditionVariable.block();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public JobService m50O8oO888(ServiceInfo serviceInfo) {
        if (!m43O8().m60Oo8ooOo()) {
            m43O8().m55O8oO888(serviceInfo.packageName, serviceInfo.processName);
        }
        try {
            JobService jobService = (JobService) iIi1.Oo0.m121O8oO888(this.f3O8oO888.f23o0o0, new Object[0]).loadClass(serviceInfo.name).newInstance();
            try {
                Context contextCreatePackageContext = com.carbit.carboxcore.IL1Iii.m79800oOOo().createPackageContext(serviceInfo.packageName, 3);
                com.carbit.carbox.CBCore.b0.lIiI.f161oO.m121O8oO888(contextCreatePackageContext, jobService);
                com.carbit.carbox.CBCore.b0.l.f179Ooo.m121O8oO888(jobService, contextCreatePackageContext, com.carbit.carboxcore.IL1Iii.m803o8OOoO0(), serviceInfo.name, m43O8().getActivityThread(), this.f6Ooo, com.carbit.carbox.CBCore.b0.I1I.f49O8.m131O8oO888(new Object[0]));
                com.carbit.carbox.CBCore.y.IiL.m766O8oO888(contextCreatePackageContext);
                jobService.onCreate();
                jobService.onBind(null);
                return jobService;
            } catch (Exception e7) {
                throw new RuntimeException("Unable to create JobService " + serviceInfo.name + ": " + e7, e7);
            }
        } catch (Exception e8) {
            e8.printStackTrace();
            LlLLL.m697Ooo("BActivityThread", "Unable to create JobService " + serviceInfo.name + ": " + e8);
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final void m69Ooo(String str, String str2, Application application) {
        String strM421O = com.carbit.carboxcore.IL1Iii.Oo0().m421O();
        LlLLL.m693O8oO888("BActivityThread", "onBeforeApplicationOnCreate: packageName=" + str + " ,processName=" + str2 + " ,startingAppPkg=" + strM421O + " ," + this);
        if (TextUtils.equals(str, str2) && TextUtils.equals(str, strM421O)) {
            int iM551O8oO888 = com.carbit.carbox.CBCore.p.iILLL1.m550O().m551O8oO888(str2);
            LlLLL.m693O8oO888("BActivityThread", "onBeforeApplicationOnCreate:mProcessIndex_112407=" + iM551O8oO888);
            llliI.m725O8oO888().m727O8oO888(application.getApplicationContext(), str2, iM551O8oO888);
        }
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().m135Ooo(str, str2, application, Oo());
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Context m34O8oO888(Context context, String str) {
        try {
            return context.createPackageContext(str, 3);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final int m67Ooo(AppConfig appConfig) {
        this.f10 = false;
        if (appConfig == null) {
            return -1;
        }
        FProcessInfo fProcessInfoM991oO = FProcessInfo.m991oO();
        fProcessInfoM991oO.m998Ooo(Process.myPid());
        fProcessInfoM991oO.m1001o0o0(Process.myTid());
        fProcessInfoM991oO.m994O8oO888(appConfig.f1162O8oO888);
        fProcessInfoM991oO.m999Ooo(appConfig.f1165Ooo);
        LlLLL.m693O8oO888("BActivityThread", "regProcessInfo: mVDIPInitLock.open()");
        m43O8().f9o0O0O.open();
        try {
            com.carbit.carbox.CBCore.p.L11I.m457oo0OOO8().m483O8oO888(fProcessInfoM991oO);
            return -1;
        } catch (RemoteException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Service m49O8oO888(ServiceInfo serviceInfo, IBinder iBinder) {
        String str;
        if (!m43O8().m60Oo8ooOo()) {
            m43O8().m55O8oO888(serviceInfo.packageName, serviceInfo.processName);
        }
        Ll1 ll1 = this.f3O8oO888;
        if (ll1 == null) {
            str = "createService: mBoundApplication == null";
        } else {
            try {
                Service service = (Service) iIi1.Oo0.m121O8oO888(ll1.f23o0o0, new Object[0]).loadClass(serviceInfo.name).newInstance();
                try {
                    Context contextCreatePackageContext = com.carbit.carboxcore.IL1Iii.m79800oOOo().createPackageContext(serviceInfo.packageName, 3);
                    com.carbit.carbox.CBCore.b0.lIiI.f161oO.m121O8oO888(contextCreatePackageContext, service);
                    com.carbit.carbox.CBCore.b0.l.f179Ooo.m121O8oO888(service, contextCreatePackageContext, com.carbit.carboxcore.IL1Iii.m803o8OOoO0(), serviceInfo.name, iBinder, this.f6Ooo, com.carbit.carbox.CBCore.b0.I1I.f49O8.m131O8oO888(new Object[0]));
                    com.carbit.carbox.CBCore.y.IiL.m766O8oO888(contextCreatePackageContext);
                    LlLLL.m693O8oO888("BActivityThread", "createService: onCreate " + service);
                    service.onCreate();
                    return service;
                } catch (Exception e7) {
                    throw new RuntimeException("Unable to create service " + serviceInfo.name + ": " + e7, e7);
                }
            } catch (Exception e8) {
                e8.printStackTrace();
                str = "Unable to instantiate service " + serviceInfo.name + ": " + e8;
            }
        }
        LlLLL.m697Ooo("BActivityThread", str);
        return null;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m70Ooo(boolean z6) {
        this.f4O = z6;
        LlLLL.m693O8oO888("BActivityThread", "setInitVDIPFlag: mIsInitVDIP=" + this.f4O);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Activity m33O8oO888(IBinder iBinder) {
        Map<IBinder, Object> mapM125O8oO888 = com.carbit.carbox.CBCore.b0.iILLL1.f124oO.m125O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0());
        if (mapM125O8oO888 != null) {
            Object obj = mapM125O8oO888.get(iBinder);
            if (obj != null) {
                return com.carbit.carbox.CBCore.b0.iILLL1.IL1Iii.f132Ooo.m125O8oO888(obj);
            }
            LlLLL.Oo0("BActivityThread", "getActivityByToken: null, token=" + iBinder + " ,iBinderObjectMap.size=" + mapM125O8oO888.size());
        }
        return null;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static AppConfig m36O8oO888(boolean z6) {
        boolean z7;
        AppConfig appConfig;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z6) {
            return m43O8().f7o0o0;
        }
        if (m43O8().f7o0o0 == null) {
            LlLLL.Oo0("BActivityThread", "getAppConfig: mVDIPInitLock.block()");
            m43O8().f9o0O0O.block();
        }
        if (m43O8().f7o0o0 == null) {
            LlLLL.m697Ooo("BActivityThread", "getAppConfig()====>");
            z7 = true;
        } else {
            z7 = false;
        }
        int i7 = 200;
        while (m43O8().f7o0o0 == null) {
            int i8 = i7 - 1;
            if (i7 <= 0) {
                break;
            }
            try {
                Thread.sleep(10L);
                i7 = i8;
            } catch (InterruptedException e7) {
                throw new RuntimeException(e7);
            }
        }
        if (z7) {
            new Throwable("cost-track").printStackTrace();
            LlLLL.m697Ooo("BActivityThread", "getAppConfig()<====cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }
        synchronized (f200oOOo) {
            appConfig = m43O8().f7o0o0;
        }
        return appConfig;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m51O8oO888(Application application) {
        c.d(Activity.class, "startActivityForResult", Intent.class, Integer.TYPE, Bundle.class, new C0028IL1Iii());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m53O8oO888(AppConfig appConfig) {
        synchronized (f200oOOo) {
            try {
                AppConfig appConfig2 = this.f7o0o0;
                if (appConfig2 != null && !appConfig2.f1162O8oO888.equals(appConfig.f1162O8oO888)) {
                    throw new RuntimeException("Reject init process: " + appConfig.f1165Ooo + ", this process is: " + this.f7o0o0.f1165Ooo);
                }
                LlLLL.m697Ooo("BActivityThread", "initProcess " + appConfig);
                this.f7o0o0 = appConfig;
                IBinder iBinderAsBinder = asBinder();
                try {
                    iBinderAsBinder.linkToDeath(new ILil(iBinderAsBinder, appConfig), 0);
                } catch (RemoteException e7) {
                    e7.printStackTrace();
                }
                m43O8().m67Ooo(this.f7o0o0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m39O8oO888(Object obj, Context context, ProviderInfo providerInfo, Object obj2) {
        com.carbit.carbox.CBCore.a0.ILil.IiL<Void> iiL = com.carbit.carbox.CBCore.b0.iILLL1.f115Oo;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        iiL.m121O8oO888(obj, context, obj2, providerInfo, bool, bool2, bool2);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m52O8oO888(Context context, String str, List<ProviderInfo> list) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Iterator<ProviderInfo> it = list.iterator();
            while (it.hasNext()) {
                try {
                    m39O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0(), context, it.next(), null);
                } catch (Throwable th) {
                    LlLLL.m698Ooo("BActivityThread", "installProviders: ", th);
                }
            }
            LlLLL.m693O8oO888("BActivityThread", "installProvider STOP");
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            com.carbit.carbox.CBCore.o.I1I.m345Ooo();
        } catch (Throwable th2) {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            com.carbit.carbox.CBCore.o.I1I.m345Ooo();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final /* synthetic */ void m58O8oO888(String str, String str2, ConditionVariable conditionVariable) {
        LlLLL.m693O8oO888("BActivityThread", "bindApplication: handler.post() callback");
        m68Ooo(str, str2);
        LlLLL.m693O8oO888("BActivityThread", "bindApplication: handler.post() callback end, conditionVariable.open()");
        conditionVariable.open();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static /* synthetic */ void m38O8oO888(Intent intent, IBinder iBinder) {
        String str;
        Intent intentM115O8oO888 = com.carbit.carbox.CBCore.y0.IL1Iii.f912Ooo.m115O8oO888(intent, com.carbit.carboxcore.IL1Iii.Oo());
        com.carbit.carboxcore.IL1Iii.Oo0().m417O8oO888(iBinder, intentM115O8oO888);
        Object objM803o8OOoO0 = com.carbit.carboxcore.IL1Iii.m803o8OOoO0();
        com.carbit.carbox.CBCore.a0.ILil.IiL<Void> iiL = com.carbit.carbox.CBCore.b0.iILLL1.f114Oo8ooOo;
        if (iiL != null && iiL.m124O8oO888()) {
            com.carbit.carbox.CBCore.b0.iILLL1.f114Oo8ooOo.m121O8oO888(objM803o8OOoO0, iBinder, Collections.singletonList(intentM115O8oO888));
            return;
        }
        com.carbit.carbox.CBCore.a0.ILil.IiL<Void> iiL2 = com.carbit.carbox.CBCore.b0.IiL.f72Ooo;
        if (iiL2 != null && iiL2.m124O8oO888()) {
            com.carbit.carbox.CBCore.b0.IiL.f72Ooo.m121O8oO888(objM803o8OOoO0, iBinder, Collections.singletonList(intentM115O8oO888), Boolean.TRUE);
            return;
        }
        com.carbit.carbox.CBCore.a0.ILil.IiL<Void> iiL3 = com.carbit.carbox.CBCore.b0.L11I.f86Ooo;
        if (iiL3 != null && iiL3.m124O8oO888()) {
            com.carbit.carbox.CBCore.b0.L11I.f86Ooo.m121O8oO888(objM803o8OOoO0, iBinder, Collections.singletonList(intentM115O8oO888));
            return;
        }
        com.carbit.carbox.CBCore.a0.ILil.IiL<Void> iiL4 = com.carbit.carbox.CBCore.b0.L11I.f85O8;
        if (iiL4 == null || !iiL4.m124O8oO888()) {
            str = "handleNewIntent: method not found";
        } else {
            Object obj = com.carbit.carbox.CBCore.b0.iILLL1.f124oO.m125O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0()).get(iBinder);
            if (obj != null) {
                com.carbit.carbox.CBCore.b0.L11I.f85O8.m121O8oO888(objM803o8OOoO0, obj, Collections.singletonList(intentM115O8oO888));
                return;
            }
            str = "handleLaunchActivity: record is null";
        }
        LlLLL.m697Ooo("BActivityThread", str);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final /* synthetic */ void m54O8oO888(ReceiverData receiverData) {
        Intent intent = receiverData.f1186O8oO888;
        ActivityInfo activityInfo = receiverData.f1188Ooo;
        BroadcastReceiver.PendingResult pendingResultM1214O8oO888 = receiverData.f1187O8.m1214O8oO888();
        BroadcastReceiver broadcastReceiver = null;
        try {
            Context baseContext = this.f6Ooo.getBaseContext();
            ClassLoader classLoader = baseContext.getClassLoader();
            intent.setExtrasClassLoader(classLoader);
            BroadcastReceiver broadcastReceiver2 = (BroadcastReceiver) classLoader.loadClass(activityInfo.name).newInstance();
            try {
                com.carbit.carbox.CBCore.e0.I1I.f252O8.m121O8oO888(broadcastReceiver2, pendingResultM1214O8oO888);
                broadcastReceiver2.onReceive(baseContext, intent);
                BroadcastReceiver.PendingResult pendingResultM121O8oO888 = com.carbit.carbox.CBCore.e0.I1I.f253Ooo.m121O8oO888(broadcastReceiver2, new Object[0]);
                if (pendingResultM121O8oO888 != null) {
                    pendingResultM121O8oO888.finish();
                }
                com.carbit.carboxcore.IL1Iii.Oo0().m419O8oO888(receiverData.f1187O8);
            } catch (Throwable th) {
                th = th;
                broadcastReceiver = broadcastReceiver2;
                th.printStackTrace();
                LlLLL.m697Ooo("BActivityThread", "Error receiving broadcast " + intent + " in " + broadcastReceiver);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m56O8oO888(String str, String str2, Application application) {
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().m133O8oO888(str, str2, application, Oo());
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m57O8oO888(String str, String str2, Context context) {
        LlLLL.m693O8oO888("BActivityThread", "onBeforeCreateApplication: packageName=" + str + ", processName=" + str2);
        Iterator<com.carbit.carbox.CBCore.b.IL1Iii> it = com.carbit.carboxcore.IL1Iii.m801O8().m828o0o0().iterator();
        while (it.hasNext()) {
            it.next().m134O8oO888(str, str2, context, Oo());
        }
    }
}
