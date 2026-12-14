package net.easyconn.carman.mirror.vm;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.VMRecordHttp;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.mirror.PalaceGridItemTwinSpaceApp;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.SpUtil;
import v3.t0;

/* JADX INFO: loaded from: classes7.dex */
public class c0 {
    private final List A;
    private List B;
    private final VMBridge.VmMessageCallback C;
    private boolean D;
    private final VMBridge.AppInstallCallback E;
    private List F;
    VMBridge.VmAppDownloadListener G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f56096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f56097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f56098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f56099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f56100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f56101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f56102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CopyOnWriteArrayList f56103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CopyOnWriteArrayList f56104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CopyOnWriteArrayList f56105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CopyOnWriteArrayList f56106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f56107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final LinkedBlockingQueue f56108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final LinkedBlockingQueue f56109n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f56110o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f56111p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f56112q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f56113r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private o f56114s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private p f56115t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f56116u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AtomicBoolean f56117v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private HashMap f56118w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AtomicInteger f56119x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AtomicBoolean f56120y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final VMBridge.VmSwitchStatusCallback f56121z;

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f56122b;

        a(String str) {
            this.f56122b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VMBridge.InstallAppInfo installAppInfo;
            L.e("VmMirrorAppHelper", "killAppPolicyAppResume ===start check process=== onResumePackageName=" + this.f56122b);
            if (!TextUtils.isEmpty(this.f56122b) && this.f56122b.equals(PalaceGridItemTwinSpaceApp.PHONE_WHITE_PACKAGE)) {
                L.d("VmMirrorAppHelper", "This app is " + this.f56122b + " not killAppPolicyAppResume");
                return;
            }
            List<String> listN0 = c0.this.n0();
            int size = listN0.size();
            L.d("VmMirrorAppHelper", "killAppPolicyAppResume runningApps size=" + size + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Arrays.toString(listN0.toArray()));
            if (size < 2) {
                L.e("VmMirrorAppHelper", "killAppPolicyAppResume ===stop check process=== runningApps < 2, return! runningApps size=" + size);
                return;
            }
            ArrayList<VMBridge.InstallAppInfo> arrayList = new ArrayList();
            for (String str : listN0) {
                for (VMBridge.InstallAppInfo installAppInfo2 : c0.this.f56106k) {
                    if (TextUtils.equals(installAppInfo2.packageName, str)) {
                        arrayList.add(installAppInfo2);
                        break;
                    }
                }
            }
            Iterator it = c0.this.f56106k.iterator();
            do {
                if (!it.hasNext()) {
                    installAppInfo = null;
                    break;
                }
                installAppInfo = (VMBridge.InstallAppInfo) it.next();
            } while (!installAppInfo.packageName.equals(this.f56122b));
            if (installAppInfo != null) {
                if (c0.this.C0(installAppInfo)) {
                    L.d("VmMirrorAppHelper", "killAppPolicyAppResume ===start 1 check Music ===");
                    for (VMBridge.InstallAppInfo installAppInfo3 : arrayList) {
                        if (!installAppInfo3.equals(installAppInfo) && c0.this.C0(installAppInfo3)) {
                            L.d("VmMirrorAppHelper", "killAppPolicyAppResume killApp Music: " + installAppInfo3.packageName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + installAppInfo3.appName);
                            c0.this.J0(installAppInfo3.packageName);
                            size += -1;
                        }
                    }
                } else if (c0.this.D0(installAppInfo)) {
                    L.d("VmMirrorAppHelper", "killAppPolicyAppResume ===start 2 check Navi ===");
                    for (VMBridge.InstallAppInfo installAppInfo4 : arrayList) {
                        if (!installAppInfo4.equals(installAppInfo) && c0.this.D0(installAppInfo4)) {
                            L.d("VmMirrorAppHelper", "killAppPolicyAppResume killApp Navi: " + installAppInfo4.packageName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + installAppInfo4.appName);
                            c0.this.J0(installAppInfo4.packageName);
                            size += -1;
                        }
                    }
                } else if (!c0.this.I0(installAppInfo)) {
                    L.d("VmMirrorAppHelper", "killAppPolicyAppResume ===start 3 check NonWechatOtherType ===");
                    for (VMBridge.InstallAppInfo installAppInfo5 : arrayList) {
                        if (!installAppInfo5.equals(installAppInfo) && !c0.this.I0(installAppInfo5) && !c0.this.C0(installAppInfo5) && !c0.this.D0(installAppInfo5)) {
                            L.d("VmMirrorAppHelper", "killAppPolicyAppResume killApp NonWechatOtherType: " + installAppInfo5.packageName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + installAppInfo5.appName);
                            c0.this.J0(installAppInfo5.packageName);
                            size += -1;
                        }
                    }
                }
            }
            if (!TextUtils.equals(this.f56122b, VMBridge.LAUNCHER_PACKAGE_NAME)) {
                if ((listN0.contains(SPConstant.WECAHT_PACKAGENAME) ? size - 1 : size) > 2) {
                    L.d("VmMirrorAppHelper", "killAppPolicyAppResume ===start 5 check runningApps size LauncherBackground===");
                    for (VMBridge.InstallAppInfo installAppInfo6 : arrayList) {
                        if (!installAppInfo6.equals(installAppInfo) && !c0.this.D0(installAppInfo6) && !c0.this.I0(installAppInfo6)) {
                            L.d("VmMirrorAppHelper", "killAppPolicyAppResume killApp LauncherBackground: " + installAppInfo6.packageName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + installAppInfo6.appName);
                            c0.this.J0(installAppInfo6.packageName);
                            size += -1;
                            if (size == 2) {
                                break;
                            }
                        }
                    }
                }
            } else if (size > 2) {
                L.d("VmMirrorAppHelper", "killAppPolicyAppResume ===start 4 check runningApps size LauncherForeground===");
                for (VMBridge.InstallAppInfo installAppInfo7 : arrayList) {
                    if (!TextUtils.equals(c0.this.f56101f, installAppInfo7.packageName) && !c0.this.C0(installAppInfo7) && !c0.this.D0(installAppInfo7)) {
                        L.d("VmMirrorAppHelper", "killAppPolicyAppResume killApp LauncherForeground: " + installAppInfo7.packageName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + installAppInfo7.appName);
                        c0.this.J0(installAppInfo7.packageName);
                        size += -1;
                        if (size == 2) {
                            break;
                        }
                    }
                }
            }
            L.e("VmMirrorAppHelper", "killAppPolicyAppResume ===stop check process=== runningApps size=" + size);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f56124b;

        b(String str) {
            this.f56124b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            VMBridge.InstallAppInfo installAppInfo;
            L.e("VmMirrorAppHelper", "killAppPolicyClickApp ===start check process=== toLaunchPackageName=" + this.f56124b);
            if (!TextUtils.isEmpty(this.f56124b) && this.f56124b.equals(PalaceGridItemTwinSpaceApp.PHONE_WHITE_PACKAGE)) {
                L.d("VmMirrorAppHelper", "This app is " + this.f56124b + " not killAppPolicyClickApp");
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c0.this.f56118w.put(this.f56124b, Long.valueOf(jElapsedRealtime));
            L.d("VmMirrorAppHelper", "killAppPolicyClickApp: topClickDA: app=" + this.f56124b + " ,clickinTime=" + jElapsedRealtime);
            List<String> listN0 = c0.this.n0();
            L.d("VmMirrorAppHelper", "killAppPolicyClickApp real runningApps size=" + listN0.size() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Arrays.toString(listN0.toArray()));
            for (String str : c0.this.f56118w.keySet()) {
                if (!listN0.contains(str)) {
                    listN0.add(str);
                }
            }
            int size = listN0.size();
            L.d("VmMirrorAppHelper", "killAppPolicyClickApp runningApps size=" + size + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Arrays.toString(listN0.toArray()));
            if (size < 2) {
                L.e("VmMirrorAppHelper", "killAppPolicyClickApp ===stop check process=== runningApps < 2, return! runningApps size=" + size);
                return;
            }
            ArrayList<VMBridge.InstallAppInfo> arrayList = new ArrayList();
            for (String str2 : listN0) {
                for (VMBridge.InstallAppInfo installAppInfo2 : c0.this.f56106k) {
                    if (TextUtils.equals(installAppInfo2.packageName, str2)) {
                        arrayList.add(installAppInfo2);
                        break;
                    }
                }
            }
            Iterator it = c0.this.f56106k.iterator();
            do {
                if (!it.hasNext()) {
                    installAppInfo = null;
                    break;
                }
                installAppInfo = (VMBridge.InstallAppInfo) it.next();
            } while (!installAppInfo.packageName.equals(this.f56124b));
            if (installAppInfo != null) {
                if (c0.this.C0(installAppInfo)) {
                    L.d("VmMirrorAppHelper", "killAppPolicyClickApp ===start 1 check Music ===");
                    for (VMBridge.InstallAppInfo installAppInfo3 : arrayList) {
                        if (!installAppInfo3.equals(installAppInfo) && c0.this.C0(installAppInfo3)) {
                            L.d("VmMirrorAppHelper", "killAppPolicyClickApp killApp Music: " + installAppInfo3.packageName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + installAppInfo3.appName);
                            c0.this.J0(installAppInfo3.packageName);
                            size += -1;
                        }
                    }
                } else if (c0.this.D0(installAppInfo)) {
                    L.d("VmMirrorAppHelper", "killAppPolicyClickApp ===start 2 check Navi ===");
                    for (VMBridge.InstallAppInfo installAppInfo4 : arrayList) {
                        if (!installAppInfo4.equals(installAppInfo) && c0.this.D0(installAppInfo4)) {
                            L.d("VmMirrorAppHelper", "killAppPolicyClickApp killApp Navi: " + installAppInfo4.packageName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + installAppInfo4.appName);
                            c0.this.J0(installAppInfo4.packageName);
                            size += -1;
                        }
                    }
                } else {
                    L.d("VmMirrorAppHelper", "killAppPolicyClickApp ===start 3 check OtherType ===");
                    for (VMBridge.InstallAppInfo installAppInfo5 : arrayList) {
                        if (!installAppInfo5.equals(installAppInfo) && !c0.this.C0(installAppInfo5) && !c0.this.D0(installAppInfo5)) {
                            L.d("VmMirrorAppHelper", "killAppPolicyClickApp killApp OtherType: " + installAppInfo5.packageName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + installAppInfo5.appName);
                            c0.this.J0(installAppInfo5.packageName);
                            size += -1;
                        }
                    }
                }
            }
            if (!TextUtils.equals(this.f56124b, VMBridge.LAUNCHER_PACKAGE_NAME)) {
                if ((listN0.contains(SPConstant.WECAHT_PACKAGENAME) ? size - 1 : size) > 2) {
                    L.d("VmMirrorAppHelper", "killAppPolicyClickApp ===start 5 check runningApps size LauncherBackground===");
                    for (VMBridge.InstallAppInfo installAppInfo6 : arrayList) {
                        if (!installAppInfo6.equals(installAppInfo) && !c0.this.D0(installAppInfo6)) {
                            L.d("VmMirrorAppHelper", "killAppPolicyClickApp killApp LauncherBackground: " + installAppInfo6.packageName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + installAppInfo6.appName);
                            c0.this.J0(installAppInfo6.packageName);
                            size += -1;
                            if (size == 2) {
                                break;
                            }
                        }
                    }
                }
            }
            L.e("VmMirrorAppHelper", "killAppPolicyClickApp ===stop check process=== runningApps size=" + size);
        }
    }

    class c extends VMBridge.AppInstallCallback {

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ VMBridge.InstallAppInfo f56127b;

            a(VMBridge.InstallAppInfo installAppInfo) {
                this.f56127b = installAppInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(this.f56127b.localApkPath)) {
                    return;
                }
                File file = new File(this.f56127b.localApkPath);
                if (file.exists()) {
                    L.d("VmMirrorAppHelper", "onInstallAppState: " + this.f56127b.localApkPath + " install success, delete-> " + file.delete());
                }
            }
        }

        class b implements n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ VMBridge.InstallAppInfo f56129a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f56130b;

            b(VMBridge.InstallAppInfo installAppInfo, int i7) {
                this.f56129a = installAppInfo;
                this.f56130b = i7;
            }

            @Override // net.easyconn.carman.mirror.vm.c0.n
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(net.easyconn.carman.mirror.vm.m mVar) {
                mVar.a(c0.this.o0(), new VMBridge.InstallAppInfo(this.f56129a), this.f56130b);
            }
        }

        /* JADX INFO: renamed from: net.easyconn.carman.mirror.vm.c0$c$c, reason: collision with other inner class name */
        class C0291c implements n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ VMBridge.InstallAppInfo f56132a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f56133b;

            C0291c(VMBridge.InstallAppInfo installAppInfo, int i7) {
                this.f56132a = installAppInfo;
                this.f56133b = i7;
            }

            @Override // net.easyconn.carman.mirror.vm.c0.n
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(net.easyconn.carman.mirror.vm.m mVar) {
                mVar.b(c0.this.o0(), new VMBridge.InstallAppInfo(this.f56132a), this.f56133b);
            }
        }

        c() {
        }

        private void a(String str) {
            HashMap map = new HashMap();
            map.put("packageName", str);
            i1.onAction(NewMotion.TWIN_SPACE_INSTALL_APP.value, map);
        }

        @Override // net.easyconn.carman.bridge.VMBridge.AppInstallCallback
        public String TAG() {
            return "VmMirrorAppHelper";
        }

        @Override // net.easyconn.carman.bridge.VMBridge.AppInstallCallback
        public void onInstallAppState(String str, int i7) {
            super.onInstallAppState(str, i7);
            if (c0.this.A0(str)) {
                L.d("VmMirrorAppHelper", "isDisableShowApp--> packageName=" + str + ",disableShow=true");
                return;
            }
            VMBridge.InstallAppInfo installAppInfoZ0 = c0.this.z0(str);
            if (installAppInfoZ0 == null) {
                installAppInfoZ0 = c0.k0(str);
            }
            L.d("VmMirrorAppHelper", "onInstallAppState installAppInfo=" + installAppInfoZ0);
            if (installAppInfoZ0 == null || TextUtils.isEmpty(installAppInfoZ0.appName)) {
                L.e("VmMirrorAppHelper", "This install app name is null.");
                return;
            }
            c0.this.f56106k.add(installAppInfoZ0);
            if (c0.this.f56106k != null && c0.this.f56106k.size() > 0 && c0.this.f56106k.get(c0.this.f56106k.size() - 1) != null && TextUtils.equals(((VMBridge.InstallAppInfo) c0.this.f56106k.get(c0.this.f56106k.size() - 1)).packageName, str)) {
                c0.this.f56112q = false;
            }
            for (VMBridge.InstallAppInfo installAppInfo : c0.this.f56106k) {
                if (installAppInfo.packageName.equals(str)) {
                    if (i7 == 3) {
                        if (c0.this.x0(installAppInfo)) {
                            installAppInfo.vmInstallState = 0;
                        } else {
                            installAppInfo.vmInstallState = 5;
                        }
                    } else if (i7 == 1) {
                        c0.this.f56110o = str;
                        installAppInfo.vmInstallState = 1;
                    } else if (i7 == 2) {
                        installAppInfo.vmInstallState = 2;
                        installAppInfo.size = c0.this.j0(str);
                        c0.X0(installAppInfo.packageName);
                        a(installAppInfo.packageName);
                        c0.this.f56107l.add(installAppInfo);
                        net.easyconn.carman.j.i().f(new a(installAppInfo));
                    } else if (VMBridge.getImpl().isRunning() || !VmFlowManager.K().W()) {
                        installAppInfo.vmInstallState = 0;
                    }
                    L.d("VmMirrorAppHelper", "onInstallAppState() appInfo:" + installAppInfo);
                    c0.e0(c0.this.f56113r, new b(installAppInfo, i7));
                    int i8 = installAppInfo.vmInstallState;
                    if (i8 == 2 || i8 == 5 || i8 == 0) {
                        c0.this.f56108m.remove(str);
                        c0.this.f56110o = null;
                        c0.this.f56108m.remove(str);
                        c0.this.v0();
                        return;
                    }
                    return;
                }
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.AppInstallCallback
        public void onUnInstallAppState(String str, int i7) {
            VMBridge.InstallAppInfo installAppInfo;
            int i8;
            super.onUnInstallAppState(str, i7);
            Iterator it = c0.this.f56106k.iterator();
            while (true) {
                if (!it.hasNext()) {
                    installAppInfo = null;
                    break;
                }
                installAppInfo = (VMBridge.InstallAppInfo) it.next();
                if (installAppInfo.packageName.equals(str)) {
                    if (i7 == 1) {
                        c0.this.f56111p = str;
                        installAppInfo.vmInstallState = 3;
                        ChannelUtil.isYF08Channel();
                    } else if (i7 == 2) {
                        if ((installAppInfo.type & 8192) != 8192 && c0.this.f56103h.contains(installAppInfo)) {
                            installAppInfo.vmInstallState = 0;
                        } else {
                            installAppInfo.vmInstallState = 5;
                            c0.this.f56106k.remove(installAppInfo);
                        }
                        c0.W0(installAppInfo.packageName);
                        c0.this.f56107l.remove(installAppInfo);
                        ChannelUtil.isYF08Channel();
                    } else if (VMBridge.getImpl().isRunning()) {
                        installAppInfo.vmInstallState = 2;
                    }
                    L.d("VmMirrorAppHelper", "onUnInstallAppState() appInfo:" + installAppInfo);
                    c0.e0(c0.this.f56113r, new C0291c(installAppInfo, i7));
                    break;
                }
            }
            if (installAppInfo == null || (i8 = installAppInfo.vmInstallState) == 0 || i8 == 2 || i8 == 5) {
                c0.this.f56111p = null;
                L.d("VmMirrorAppHelper", "onUnInstallAppState() remove " + str + " ret:" + c0.this.f56109n.remove(str));
                c0.this.d1();
            }
        }
    }

    class d implements o0.c {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(net.easyconn.carman.mirror.vm.m mVar) {
            mVar.c(c0.this.o0());
        }

        @Override // net.easyconn.carman.mirror.vm.o0.c
        public void a(List list, boolean z6) {
            c0.this.f1(list, "onReceiveChannel");
            c0.this.Z();
            c0.this.f56106k = new CopyOnWriteArrayList(c0.this.a0("initAppList"));
            c0.this.f56096a.set(true);
            c0.e0(c0.this.f56113r, new n() { // from class: net.easyconn.carman.mirror.vm.d0
                @Override // net.easyconn.carman.mirror.vm.c0.n
                public final void a(Object obj) {
                    this.f56162a.c((m) obj);
                }
            });
        }
    }

    class e implements VMBridge.VmAppDownloadListener {
        e() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmAppDownloadListener
        public void onAppDownloadBegin(VMBridge.InstallAppInfo installAppInfo) {
            Iterator it = c0.this.F.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmAppDownloadListener) it.next()).onAppDownloadBegin(installAppInfo);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmAppDownloadListener
        public void onAppDownloadError(VMBridge.InstallAppInfo installAppInfo, Throwable th) {
            if (installAppInfo.progress > 0) {
                installAppInfo.vmInstallState = 9;
            } else {
                installAppInfo.vmInstallState = 5;
            }
            for (VMBridge.InstallAppInfo installAppInfo2 : c0.this.f56106k) {
                if (installAppInfo2.equals(installAppInfo)) {
                    installAppInfo2.vmInstallState = installAppInfo.vmInstallState;
                    break;
                }
            }
            Iterator it = c0.this.F.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmAppDownloadListener) it.next()).onAppDownloadError(installAppInfo, th);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmAppDownloadListener
        public void onAppDownloadPaused(VMBridge.InstallAppInfo installAppInfo, int i7) {
            installAppInfo.vmInstallState = 9;
            installAppInfo.progress = i7;
            for (VMBridge.InstallAppInfo installAppInfo2 : c0.this.f56106k) {
                if (installAppInfo2.equals(installAppInfo)) {
                    installAppInfo2.vmInstallState = installAppInfo.vmInstallState;
                    installAppInfo2.progress = installAppInfo.progress;
                    break;
                }
            }
            Iterator it = c0.this.F.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmAppDownloadListener) it.next()).onAppDownloadPaused(installAppInfo, i7);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmAppDownloadListener
        public void onAppDownloadProgress(VMBridge.InstallAppInfo installAppInfo, int i7) {
            installAppInfo.vmInstallState = 8;
            installAppInfo.progress = i7;
            for (VMBridge.InstallAppInfo installAppInfo2 : c0.this.f56106k) {
                if (installAppInfo2.equals(installAppInfo)) {
                    installAppInfo2.vmInstallState = installAppInfo.vmInstallState;
                    installAppInfo2.progress = installAppInfo.progress;
                    break;
                }
            }
            Iterator it = c0.this.F.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmAppDownloadListener) it.next()).onAppDownloadProgress(installAppInfo, i7);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmAppDownloadListener
        public void onAppDownloadSuccess(VMBridge.InstallAppInfo installAppInfo) {
            for (VMBridge.InstallAppInfo installAppInfo2 : c0.this.f56106k) {
                if (installAppInfo2.equals(installAppInfo)) {
                    installAppInfo2.localApkPath = installAppInfo.localApkPath;
                    L.d("VmMirrorAppHelper", "onAppDownloadSuccess: " + installAppInfo2);
                    break;
                }
            }
            Iterator it = c0.this.F.iterator();
            while (it.hasNext()) {
                ((VMBridge.VmAppDownloadListener) it.next()).onAppDownloadSuccess(installAppInfo);
            }
            c0.this.u0(installAppInfo.packageName);
        }
    }

    class f implements VMBridge.VmProcessStatusCallback {
        f() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmProcessStatusCallback
        public void onProcessStart(VMBridge.ProcessInfo processInfo) {
            if (processInfo.packageName.equals(processInfo.processName)) {
                L.w("VmMirrorAppHelper", "onProcessStart: " + processInfo.packageName);
                c0.this.c0("onProcessStart: " + processInfo.packageName);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmProcessStatusCallback
        public void onProcessStop(VMBridge.ProcessInfo processInfo) {
            if (processInfo.packageName.equals(processInfo.processName)) {
                L.e("VmMirrorAppHelper", "onProcessStop: " + processInfo.packageName);
                c0.this.f56118w.remove(processInfo.packageName);
                for (VMBridge.InstallAppInfo installAppInfo : c0.this.f56106k) {
                    if (installAppInfo.packageName.equals(processInfo.packageName)) {
                        c0.this.Y0(installAppInfo.ecpAppPage, 2, installAppInfo.type);
                        return;
                    }
                }
                c0.this.c0("onProcessStop: " + processInfo.packageName);
            }
        }
    }

    class g implements VMBridge.OnRequestPermissionPageStatusCallback {
        g() {
        }

        @Override // net.easyconn.carman.bridge.VMBridge.OnRequestPermissionPageStatusCallback
        public void onRequestPermissionPageStatus(String str, int i7) {
            VMBridge.InstallAppInfo installAppInfoI0;
            L.d("VmMirrorAppHelper", "onRequestPermissionPageStatus() packageName:" + str + ", status:" + i7);
            if (i7 <= 0 || str == null || str.length() <= 0 || (installAppInfoI0 = c0.this.i0(str)) == null) {
                return;
            }
            c0.this.Y0(installAppInfoI0.ecpAppPage, i7, installAppInfoI0.type);
        }
    }

    class h implements o0.c {

        class a implements n {
            a() {
            }

            @Override // net.easyconn.carman.mirror.vm.c0.n
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(net.easyconn.carman.mirror.vm.m mVar) {
                mVar.c(c0.this.o0());
            }
        }

        h() {
        }

        @Override // net.easyconn.carman.mirror.vm.o0.c
        public void a(List list, boolean z6) {
            c0.this.f1(list, "initAppList");
            c0.this.Z();
            c0.this.f56106k = new CopyOnWriteArrayList(c0.this.a0("initAppList"));
            c0.this.f56096a.set(true);
            c0.e0(c0.this.f56113r, new a());
        }
    }

    class i implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ VMBridge.InstallAppInfo f56141a;

        i(VMBridge.InstallAppInfo installAppInfo) {
            this.f56141a = installAppInfo;
        }

        @Override // net.easyconn.carman.mirror.vm.c0.n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(net.easyconn.carman.mirror.vm.m mVar) {
            mVar.a(c0.this.o0(), this.f56141a, 6);
        }
    }

    class j implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ VMBridge.InstallAppInfo f56143a;

        j(VMBridge.InstallAppInfo installAppInfo) {
            this.f56143a = installAppInfo;
        }

        @Override // net.easyconn.carman.mirror.vm.c0.n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(net.easyconn.carman.mirror.vm.m mVar) {
            mVar.b(c0.this.o0(), this.f56143a, 1);
        }
    }

    class k extends VMBridge.VmMessageCallback {

        class a implements n {
            a() {
            }

            @Override // net.easyconn.carman.mirror.vm.c0.n
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(net.easyconn.carman.mirror.vm.m mVar) {
                mVar.d(c0.this.o0());
            }
        }

        k() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(net.easyconn.carman.mirror.vm.m mVar) {
            mVar.e(c0.this.o0());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            c0.this.Z();
            c0.this.f56106k = new CopyOnWriteArrayList(c0.this.a0("onBootCompleted"));
            c0.e0(c0.this.f56113r, new n() { // from class: net.easyconn.carman.mirror.vm.g0
                @Override // net.easyconn.carman.mirror.vm.c0.n
                public final void a(Object obj) {
                    this.f56168a.d((m) obj);
                }
            });
            boolean zS0 = c0.this.S0();
            L.d("VmMirrorAppHelper", "onBootCompleted() needAutoImportAppFromHost=" + zS0);
            int i7 = 0;
            boolean z6 = false;
            if (zS0) {
                for (VMBridge.InstallAppInfo installAppInfo : c0.this.o0()) {
                    int i8 = installAppInfo.vmInstallState;
                    if (i8 == 0 || i8 == 4) {
                        L.d(TAG(), "onBootCompleted: auto import or update: " + installAppInfo);
                        c0.this.u0(installAppInfo.packageName);
                        z6 = true;
                    }
                }
                L.d(TAG(), "onBootCompleted: hasInstallTask: " + z6);
                if (!z6) {
                    c0.this.v0();
                }
                c0.this.d1();
                return;
            }
            L.d("VmMirrorAppHelper", "onBootCompleted() mHasImportDefaultApp:" + c0.this.f56097b);
            if (c0.this.f56097b) {
                return;
            }
            c0.this.f56097b = true;
            c0.this.f56112q = true;
            SpUtil.put(net.easyconn.carman.common.base.x.a(), SPConstant.SP_HAS_IMPORT_DEFAULT_APP, Boolean.valueOf(c0.this.f56097b));
            L.d_tolong("VmMirrorAppHelper", "mHasImportDefaultApp mWhiteAppList size:" + c0.this.f56104i.size() + "\n" + c0.this.f56104i);
            for (VMBridge.InstallAppInfo installAppInfo2 : c0.this.f56104i) {
                if (c0.this.f56103h.contains(installAppInfo2) && i7 < 5) {
                    i7++;
                    L.d(TAG(), "first start app, auto import: " + installAppInfo2);
                    c0.this.u0(installAppInfo2.packageName);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            c0.this.Z0(false);
            c0.this.f56101f = "";
            c0.this.f56100e = "";
            c0.this.f56118w.clear();
            c0.this.f56119x.set(0);
            c0.this.f56120y.set(false);
            c0.this.f56114s.removeCallbacksAndMessages(null);
            c0.e0(c0.this.f56113r, new a());
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public String TAG() {
            return "VmMirrorAppHelper";
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onAppResume(String str) {
            super.onAppResume(str);
            if (VMBridge.getImpl().isLauncherForeground()) {
                c0.this.f56115t.removeMessages(2);
                if (c0.this.f56117v.get()) {
                    c0.this.a1(false, "onAppResume");
                    c0.this.f56115t.removeMessages(1);
                    Message message = new Message();
                    message.what = 1;
                    message.obj = c0.this.f56116u;
                    c0.this.f56115t.sendMessage(message);
                }
            } else {
                c0.this.Z0(true);
            }
            List listN0 = c0.this.n0();
            if (TextUtils.equals(c0.this.f56100e, str)) {
                return;
            }
            if (listN0.contains(str) || TextUtils.equals(str, VMBridge.LAUNCHER_PACKAGE_NAME)) {
                c0 c0Var = c0.this;
                c0Var.f56101f = c0Var.f56100e;
                c0.this.f56100e = str;
                L.d(TAG(), "onAppResume: mLastFrontAppPkg=" + c0.this.f56101f + " ,mCurrentFrontAppPkg=" + c0.this.f56100e);
                c0.this.K0(str, "onAppResume");
                if (TextUtils.equals(str, VMBridge.LAUNCHER_PACKAGE_NAME)) {
                    return;
                }
                c0.this.g1(str);
            }
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onBootCompleted() {
            super.onBootCompleted();
            c0.this.Z0(false);
            c0.this.f56118w.clear();
            net.easyconn.carman.j.i().h(new Runnable() { // from class: net.easyconn.carman.mirror.vm.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56164b.e();
                }
            });
        }

        @Override // net.easyconn.carman.bridge.VMBridge.VmMessageCallback
        public void onVmShutDown() {
            super.onVmShutDown();
            net.easyconn.carman.j.i().f(new Runnable() { // from class: net.easyconn.carman.mirror.vm.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56163b.f();
                }
            });
        }
    }

    class l implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f56147a;

        l(String str) {
            this.f56147a = str;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            L.d("VmMirrorAppHelper", "uploadVmAppRecord: onFailure: " + this.f56147a + " ," + th + " ," + th);
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onSuccess(Object obj, String str) {
            L.d("VmMirrorAppHelper", "uploadVmAppRecord: onSuccess: " + this.f56147a);
        }
    }

    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VMBridge.InstallAppInfo installAppInfo;
            List listN0 = c0.this.n0();
            int size = listN0.size();
            L.d("VmMirrorAppHelper", "changeAudioSource runningApps size=" + size + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Arrays.toString(listN0.toArray()));
            if (size == 1) {
                Iterator it = c0.this.f56106k.iterator();
                do {
                    if (!it.hasNext()) {
                        installAppInfo = null;
                        break;
                    }
                    installAppInfo = (VMBridge.InstallAppInfo) it.next();
                } while (!TextUtils.equals(installAppInfo.packageName, (CharSequence) listN0.get(0)));
                if (installAppInfo != null && c0.this.D0(installAppInfo)) {
                    c0.this.D = true;
                }
            } else {
                c0.this.D = false;
            }
            L.d("VmMirrorAppHelper", "changeAudioSource: isOnlyNaviRunning=" + c0.this.D);
            if (c0.this.D) {
                return;
            }
            net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().e(new j4.x(net.easyconn.carman.common.base.x.a(), 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface n {
        void a(Object obj);
    }

    private class o extends Handler {
        public o(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            L.d("VmMirrorAppHelper", "ThreadHandler1 handleMessage: " + message.what + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + message.obj);
            int i7 = message.what;
            if (i7 == 1) {
                sendEmptyMessageDelayed(3, 1000L);
                c0.this.Q0((String) message.obj);
            } else if (i7 == 2) {
                sendEmptyMessageDelayed(3, 1000L);
                c0.this.Q0(VMBridge.LAUNCHER_PACKAGE_NAME);
            } else {
                if (i7 != 3) {
                    return;
                }
                c0.this.f56119x.addAndGet(-1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class p extends Handler {
        public p(Looper looper) {
            super(looper);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(String str) {
            net.easyconn.carman.common.base.mirror.f fVarL = net.easyconn.carman.common.base.mirror.h.f().l();
            boolean z6 = fVarL instanceof t0;
            L.d("VmMirrorAppHelper", "MSG_START_APP: isVmFront=" + z6 + " ,topLayer=" + fVarL);
            if (z6) {
                ((t0) fVarL).T(str);
                return;
            }
            t0 t0Var = new t0();
            t0Var.T(str);
            net.easyconn.carman.common.base.mirror.h.f().a(t0Var);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            L.d("VmMirrorAppHelper", "ThreadHandler2 handleMessage: msg.what=" + message.what);
            int i7 = message.what;
            if (i7 != 1) {
                if (i7 != 2) {
                    return;
                }
                c0.this.J0(VMBridge.LAUNCHER_PACKAGE_NAME);
                VMBridge.getImpl().dispatchKeyEvent(3);
                return;
            }
            c0.this.f56115t.removeMessages(2);
            c0.this.a1(false, "MSG_START_APP");
            final String str = (String) message.obj;
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.vm.h0
                @Override // java.lang.Runnable
                public final void run() {
                    c0.p.b(str);
                }
            });
            String foregroundPackageName = VMBridge.getImpl().getForegroundPackageName();
            L.d("VmMirrorAppHelper", "MSG_START_APP: vmFrontAppPkg=" + foregroundPackageName + " ,toLaunchPkg=" + str);
            if (TextUtils.equals(foregroundPackageName, str)) {
                return;
            }
            VMBridge.getImpl().launchApp(str);
        }
    }

    private static class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c0 f56152a = new c0(null);
    }

    /* synthetic */ c0(f fVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean C0(VMBridge.InstallAppInfo installAppInfo) {
        boolean z6 = (installAppInfo.type & 1) == 1;
        L.d("VmMirrorAppHelper", "isMusic: " + installAppInfo.packageName + " : " + z6);
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean D0(VMBridge.InstallAppInfo installAppInfo) {
        boolean z6 = (installAppInfo.type & 8) == 8;
        L.d("VmMirrorAppHelper", "isNavi: " + installAppInfo.packageName + " : " + z6);
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean I0(VMBridge.InstallAppInfo installAppInfo) {
        boolean zEquals = TextUtils.equals(installAppInfo.packageName, SPConstant.WECAHT_PACKAGENAME);
        L.d("VmMirrorAppHelper", "isWechat: " + installAppInfo.packageName + " : " + zEquals);
        return zEquals;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0(String str) {
        L.e("VmMirrorAppHelper", "killApp: " + str);
        this.f56118w.remove(str);
        VMBridge.getImpl().forceStopApp(str);
    }

    private void L0(String str) {
        L.e("VmMirrorAppHelper", "killAppPolicyAppResume: onResumePackageName=" + str);
        net.easyconn.carman.j.i().f(new a(str));
    }

    private void M0(String str) {
        L.e("VmMirrorAppHelper", "killAppPolicyClickApp: toLaunchPackageName=" + str);
        net.easyconn.carman.j.i().f(new b(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N0(List list, n nVar) {
        if (list.size() > 0) {
            for (Object obj : new ArrayList(list)) {
                if (obj != null) {
                    nVar.a(obj);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O0() {
        L.d("VmMirrorAppHelper", "VmSwitchStatusCallback: sendPageList:");
        T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q0(String str) {
        L.d("VmMirrorAppHelper", "launchAppInner: " + str);
        this.f56115t.removeMessages(2);
        if (!VMBridge.getImpl().isRunning()) {
            L.w("VmMirrorAppHelper", "launchAppInner: vm not running, return!");
            return;
        }
        if (TextUtils.equals(VMBridge.LAUNCHER_PACKAGE_NAME, str)) {
            R0();
            return;
        }
        this.f56116u = str;
        this.f56115t.removeMessages(1);
        Message message = new Message();
        message.what = 1;
        message.obj = this.f56116u;
        String foregroundPackageName = VMBridge.getImpl().getForegroundPackageName();
        if (VMBridge.getImpl().isLauncherForeground() || TextUtils.equals(foregroundPackageName, str)) {
            a1(false, "launchAppInner");
            this.f56115t.sendMessage(message);
        } else {
            R0();
            a1(true, "launchAppInner");
            this.f56115t.sendMessageDelayed(message, 3000L);
        }
    }

    private void R0() {
        L.d("VmMirrorAppHelper", "launchLauncher: ");
        if (VMBridge.getImpl().isLauncherForeground() || !s0()) {
            L.ps("VmMirrorAppHelper", "launchApp Launcher3.apk error");
            return;
        }
        VMBridge.getImpl().dispatchKeyEvent(3);
        this.f56115t.removeMessages(2);
        Message message = new Message();
        message.what = 2;
        this.f56115t.sendMessageDelayed(message, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean S0() {
        ChannelUtil.isYQHQ02Channel();
        L.d("VmMirrorAppHelper", "needAutoImportAppFromHost: false");
        return false;
    }

    public static boolean T0() {
        String linkChannel = ChannelUtil.getLinkChannel(net.easyconn.carman.common.base.x.a());
        L.d("VmMirrorAppHelper", "linkChannel is: " + linkChannel);
        if (y3.c.b() && (ChannelUtil.JSBD28.equals(linkChannel) || ChannelUtil.JSBD30.equals(linkChannel) || ChannelUtil.JSBD31.equals(linkChannel))) {
            L.d("VmMirrorAppHelper", "needHandleViewPlaceHolder true");
            return true;
        }
        L.d("VmMirrorAppHelper", "needHandleViewPlaceHolder false");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void W0(String str) {
        net.easyconn.carman.common.base.x.a().getSharedPreferences("sp_install_app_list", 0).edit().remove(str).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void X0(String str) {
        net.easyconn.carman.common.base.x.a().getSharedPreferences("sp_install_app_list", 0).edit().putLong(str, System.currentTimeMillis()).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y0(int i7, int i8, int i9) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(applicationA).m();
        j4.z zVar = new j4.z(applicationA);
        zVar.b(i7, i8, i9);
        b0VarM.e(zVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        if (!Config.vmAppListOnlyFromWhiteList()) {
            this.f56105j.clear();
            for (VMBridge.InstallAppInfo installAppInfo : l0().p0()) {
                if (!this.f56103h.contains(installAppInfo)) {
                    this.f56105j.add(installAppInfo);
                }
            }
            this.f56105j.addAll(this.f56103h);
            for (VMBridge.InstallAppInfo installAppInfo2 : this.f56105j) {
                Iterator it = this.f56104i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        installAppInfo2.type = 64 | 4 | 16384;
                        break;
                    }
                    VMBridge.InstallAppInfo installAppInfo3 = (VMBridge.InstallAppInfo) it.next();
                    if (installAppInfo2.equals(installAppInfo3)) {
                        installAppInfo2.sortIndex = installAppInfo3.sortIndex;
                        installAppInfo2.type = (((installAppInfo3.type & (-65)) | 128) & (-8193)) | 16384;
                        break;
                    }
                }
            }
        } else {
            List listR = o0.q().r();
            this.f56105j.clear();
            this.f56105j.addAll(this.f56104i);
            for (VMBridge.InstallAppInfo installAppInfo4 : this.f56105j) {
                if (listR.contains(installAppInfo4.packageName)) {
                    installAppInfo4.type |= 4096;
                }
                int i7 = installAppInfo4.type;
                if ((i7 & 16384) == 16384) {
                    Iterator it2 = this.f56103h.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            VMBridge.InstallAppInfo installAppInfo5 = (VMBridge.InstallAppInfo) it2.next();
                            if (installAppInfo4.equals(installAppInfo5)) {
                                installAppInfo4.versionCode = installAppInfo5.versionCode;
                                installAppInfo4.versionName = installAppInfo5.versionName;
                                installAppInfo4.vmInstallState = installAppInfo5.vmInstallState;
                                installAppInfo4.size = installAppInfo5.size;
                                break;
                            }
                        } else {
                            if (!Config.supportUnInstallAppOnPhone()) {
                                this.f56105j.remove(installAppInfo4);
                                break;
                            }
                            break;
                        }
                    }
                } else if ((i7 & 8192) == 8192 && !Config.supportUnInstallAppOnPhone()) {
                    this.f56105j.remove(installAppInfo4);
                }
            }
            L.d("VmMirrorAppHelper", "calculateImportAppList() preInstallAppList: " + listR);
        }
        L.d("VmMirrorAppHelper", "calculateImportAppList() mImportAppList: " + this.f56105j.size() + " ," + this.f56105j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z0(boolean z6) {
        this.f56102g = z6;
        L.d("VmMirrorAppHelper", "setShowedVmUserApp: " + this.f56102g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List a0(String str) {
        L.d("VmMirrorAppHelper", "calculateVmAppList: from=" + str);
        List<VMBridge.InstallAppInfo> listP0 = l0().p0();
        L.d("VmMirrorAppHelper", "calculateVmAppList() vmInstalledAppList size:" + listP0.size() + "\n" + listP0);
        L.d("VmMirrorAppHelper", "calculateVmAppList() mImportAppList size:" + this.f56105j.size() + "\n" + this.f56105j);
        ArrayList<VMBridge.InstallAppInfo> arrayList = new ArrayList(listP0);
        for (VMBridge.InstallAppInfo installAppInfo : arrayList) {
            for (VMBridge.InstallAppInfo installAppInfo2 : listP0) {
                if (installAppInfo.equals(installAppInfo2)) {
                    if (installAppInfo.versionCode > installAppInfo2.versionCode) {
                        installAppInfo.vmInstallState = 4;
                    } else {
                        installAppInfo.vmInstallState = 2;
                    }
                    installAppInfo.size = installAppInfo2.size;
                    break;
                }
            }
            if (TextUtils.equals(this.f56110o, installAppInfo.packageName)) {
                installAppInfo.vmInstallState = 1;
            } else if (TextUtils.equals(this.f56111p, installAppInfo.packageName)) {
                installAppInfo.vmInstallState = 3;
            } else if (F0(installAppInfo.packageName)) {
                installAppInfo.vmInstallState = 6;
            } else if (G0(installAppInfo.packageName)) {
                installAppInfo.vmInstallState = 7;
            }
            if (w0(installAppInfo) && r0(installAppInfo)) {
                if (H0(installAppInfo)) {
                    installAppInfo.vmInstallState = 8;
                } else {
                    installAppInfo.vmInstallState = 9;
                }
                installAppInfo.progress = g0(installAppInfo);
            }
        }
        if (Config.vmAppListOnlyFromWhiteList()) {
            for (VMBridge.InstallAppInfo installAppInfo3 : listP0) {
                if (!arrayList.contains(installAppInfo3)) {
                    c1(installAppInfo3.packageName);
                }
            }
        }
        L.d_tolong("VmMirrorAppHelper", "calculateVmAppList() vmAppList size:" + arrayList.size() + "\n" + arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1(boolean z6, String str) {
        this.f56117v.set(z6);
        L.d("VmMirrorAppHelper", "setWaitingLauncherOnResume: " + z6 + " ,from=" + str);
    }

    private void b1(String str) {
        HashMap map = new HashMap();
        map.put("packageName", str);
        i1.onAction(NewMotion.TWIN_SPACE_STAR_APP.value, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(String str) {
        L.e("VmMirrorAppHelper", "changeAudioSource: from=" + str);
        net.easyconn.carman.j.i().f(new m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d1() {
        if (this.f56109n.size() <= 0) {
            L.e("VmMirrorAppHelper", "unInstallNextApk return because size 0");
            return;
        }
        String str = (String) this.f56109n.peek();
        L.d("VmMirrorAppHelper", "unInstallNextApk: " + str);
        VMBridge.getImpl().uninstallApk(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e0(final List list, final n nVar) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.vm.b0
            @Override // java.lang.Runnable
            public final void run() {
                c0.N0(list, nVar);
            }
        });
    }

    private String f0(VMBridge.InstallAppInfo installAppInfo) {
        File file = new File(net.easyconn.carman.common.base.x.a().getApplicationInfo().dataDir, "/apks/" + installAppInfo.appName + ".apk");
        StringBuilder sb = new StringBuilder();
        sb.append("getAppDownloadSavePath: ");
        sb.append(file.getAbsolutePath());
        sb.append(">>>文件");
        sb.append(file.exists() ? "存在" : "不存在");
        L.d("VmMirrorAppHelper", sb.toString());
        return file.getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1(List list, String str) {
        if (list != null) {
            this.f56104i.clear();
            this.f56104i.addAll(list);
        }
        L.d("VmMirrorAppHelper", "updateWhiteList from " + str + " mWhiteAppList: " + this.f56104i);
        ArrayList arrayList = new ArrayList();
        for (VMBridge.InstallAppInfo installAppInfo : this.f56104i) {
            if ((installAppInfo.type & 1) == 1) {
                arrayList.add(installAppInfo.packageName);
            }
        }
        VMBridge.getImpl().setUpdateMediaMetadataPackages(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1(String str) {
        L.d("VmMirrorAppHelper", "uploadVmAppRecord: " + str);
        VMRecordHttp vMRecordHttp = new VMRecordHttp();
        vMRecordHttp.setBody(vMRecordHttp.getBody(str));
        vMRecordHttp.setOnJsonHttpResponseListener(new l(str));
        vMRecordHttp.post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long j0(String str) {
        String installedAppPath = VMBridge.getImpl().getInstalledAppPath(str);
        if (installedAppPath == null || installedAppPath.length() <= 0) {
            return 0L;
        }
        try {
            PackageInfo packageArchiveInfo = net.easyconn.carman.common.base.x.a().getPackageManager().getPackageArchiveInfo(installedAppPath, 1);
            if (packageArchiveInfo == null) {
                return 0L;
            }
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = installedAppPath;
            applicationInfo.publicSourceDir = installedAppPath;
            return new File(installedAppPath).length();
        } catch (Exception e7) {
            L.e("VmMirrorAppHelper", e7);
            return 0L;
        }
    }

    public static VMBridge.InstallAppInfo k0(String str) {
        PackageInfo packageArchiveInfo;
        PackageManager packageManager = net.easyconn.carman.common.base.x.a().getPackageManager();
        String installedAppPath = VMBridge.getImpl().getInstalledAppPath(str);
        if (TextUtils.isEmpty(installedAppPath) || (packageArchiveInfo = packageManager.getPackageArchiveInfo(installedAppPath, 1)) == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = installedAppPath;
        applicationInfo.publicSourceDir = installedAppPath;
        return new VMBridge.InstallAppInfo(packageManager.getApplicationLabel(applicationInfo).toString(), str, packageArchiveInfo.versionCode, packageArchiveInfo.versionName, 0, "", "", "", 0, 0L, 0);
    }

    public static c0 l0() {
        return q.f56152a;
    }

    public static long m0(String str) {
        try {
            File file = new File(net.easyconn.carman.common.base.x.a().getPackageManager().getApplicationInfo(str, 0).sourceDir);
            if (file.isFile() && file.exists()) {
                return file.length();
            }
            return 0L;
        } catch (PackageManager.NameNotFoundException e7) {
            e7.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List n0() {
        List<String> runningAppOrderList = VMBridge.getImpl().getRunningAppOrderList();
        if (runningAppOrderList == null || runningAppOrderList.isEmpty()) {
            return new ArrayList();
        }
        runningAppOrderList.remove(PalaceGridItemTwinSpaceApp.PHONE_WHITE_PACKAGE);
        L.d("VmMirrorAppHelper", "add Apkpure keep alive getRunningAppOrderList: " + Arrays.toString(runningAppOrderList.toArray()));
        return runningAppOrderList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0() {
        if (this.f56108m.size() > 0) {
            String str = (String) this.f56108m.peek();
            for (VMBridge.InstallAppInfo installAppInfo : this.f56106k) {
                if (installAppInfo.packageName.equals(str)) {
                    L.ps("VmMirrorAppHelper", "installNextApk() mToInstallApkSet: " + this.f56108m + ", installAppInfo: " + installAppInfo);
                    VMBridge.getImpl().installApk(installAppInfo);
                    return;
                }
            }
        }
    }

    public boolean A0(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.A.contains(str);
    }

    public boolean B0(AppInfo appInfo) {
        if (this.A.contains(appInfo.getPackage_name())) {
            L.d("VmMirrorAppHelper", "isFilterApp--> DISABLE_APPS contains appInfo:" + appInfo.getName() + ",Unable to support twin space");
            return true;
        }
        if (this.B.contains(appInfo.getPackage_name())) {
            L.d("VmMirrorAppHelper", "isFilterApp--> Launcher App appInfo:" + appInfo.getName() + ",Unable to support twin space");
            return true;
        }
        try {
            ApplicationInfo applicationInfo = net.easyconn.carman.common.base.x.a().getPackageManager().getApplicationInfo(appInfo.getPackage_name(), 128);
            if ((applicationInfo.flags & 1) != 0) {
                L.d("VmMirrorAppHelper", "isFilterApp--> System App appInfo:" + appInfo.getName() + ",Unable to support twin space");
                return true;
            }
            int i7 = applicationInfo.minSdkVersion;
            if (i7 > 25) {
                L.d("VmMirrorAppHelper", "isFilterApp--> appInfo:" + appInfo.getName() + ",minSdkVersion is " + i7 + ",Unable to support twin space");
                return true;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("com.youku.phone");
            File parentFile = new File(applicationInfo.sourceDir).getParentFile();
            Objects.requireNonNull(parentFile);
            File[] fileArrListFiles = parentFile.listFiles();
            if (fileArrListFiles != null) {
                int i8 = 0;
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    if (file.isFile() && name.endsWith(".apk")) {
                        L.d("VmMirrorAppHelper", "apkFile=" + file.getPath());
                        i8++;
                    }
                }
                L.d("VmMirrorAppHelper", "apkFileCount=" + i8);
                return !arrayList.contains(appInfo.getPackage_name()) && i8 > 1;
            }
            return false;
        } catch (Exception e7) {
            L.e("VmMirrorAppHelper", "Exception:" + e7);
            return true;
        }
    }

    public boolean E0() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSizeLong = statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        String fileSize = Formatter.formatFileSize(net.easyconn.carman.common.base.x.a(), blockSizeLong);
        boolean z6 = blockSizeLong < 2147483648L;
        L.d("VmMirrorAppHelper", "isPhoneStorageNotEnough: " + z6 + " ,availableSpace=" + fileSize);
        return z6;
    }

    public boolean F0(String str) {
        boolean zContains = this.f56108m.contains(str);
        L.d("VmMirrorAppHelper", "isToInstall: " + zContains + " ," + str);
        return zContains;
    }

    public boolean G0(String str) {
        if (TextUtils.isEmpty(VMBridge.getImpl().getInstalledAppPath(str))) {
            L.d("VmMirrorAppHelper", "isToUnInstall: return false, vm not install app: " + str);
            return false;
        }
        boolean zContains = this.f56109n.contains(str);
        L.d("VmMirrorAppHelper", "isToUnInstall: " + zContains + " ," + str);
        return zContains;
    }

    public boolean H0(VMBridge.InstallAppInfo installAppInfo) {
        return net.easyconn.carman.mirror.vm.l.d().g(net.easyconn.carman.mirror.vm.l.d().c(installAppInfo, f0(installAppInfo)));
    }

    public void K0(String str, String str2) {
        L.d("VmMirrorAppHelper", "killAppPolicy: pkg=" + str + " ,from=" + str2);
        if (TextUtils.equals(str2, "onAppResume")) {
            L0(str);
        } else if (TextUtils.equals(str2, "topClickDA") || TextUtils.equals(str2, "topClickByPackageName")) {
            M0(str);
        } else {
            TextUtils.equals(str2, "onDestroy");
        }
    }

    public void P0(String str) {
        int i7;
        L.d("VmMirrorAppHelper", "launchApp: " + str + " ,mToLaunchQueueCount=" + this.f56119x.get() + " ,mLastLaunchIsLauncher=" + this.f56120y.get());
        b1(str);
        if (TextUtils.equals(VMBridge.LAUNCHER_PACKAGE_NAME, str)) {
            i7 = this.f56119x.get() <= 0 ? 0 : 1000;
            this.f56119x.addAndGet(1);
            this.f56120y.set(true);
            this.f56114s.sendEmptyMessageDelayed(2, i7);
            return;
        }
        if (this.f56119x.get() > 0 && !this.f56120y.get()) {
            L.d("VmMirrorAppHelper", "launchApp: ignore launch " + str);
            return;
        }
        i7 = this.f56119x.get() <= 0 ? 0 : 1000;
        this.f56119x.addAndGet(1);
        this.f56120y.set(false);
        Message message = new Message();
        message.what = 1;
        message.obj = str;
        this.f56114s.sendMessageDelayed(message, i7);
    }

    public void U0(String str) {
        L.d("VmMirrorAppHelper", "onReceiveChannel: " + str);
        if (this.f56096a.get()) {
            o0.q().t(str, new d());
            return;
        }
        L.e("VmMirrorAppHelper", "onReceiveChannel() return because is not init channel:" + str);
    }

    public void V0(net.easyconn.carman.mirror.vm.m mVar) {
        if (this.f56113r.contains(mVar)) {
            return;
        }
        this.f56113r.add(mVar);
    }

    public void b0() {
        this.f56115t.removeMessages(2);
        this.f56115t.removeMessages(1);
        L.d("VmMirrorAppHelper", "cancelLaunchApp: mToStartAppPkg=" + this.f56116u + " ,mWaitingLauncherOnResume=" + this.f56117v.get());
    }

    public void c1(String str) {
        VMBridge.InstallAppInfo installAppInfo;
        if (this.f56109n.contains(str)) {
            L.d("VmMirrorAppHelper", "unInstallApk return because mToUnInstallApkSet contains " + str);
            return;
        }
        this.f56109n.add(str);
        L.d("VmMirrorAppHelper", "unInstallApk: " + str + " ,mToUnInstallApkSet=" + this.f56109n);
        if (this.f56109n.size() == 1) {
            d1();
            return;
        }
        Iterator it = this.f56106k.iterator();
        while (true) {
            if (!it.hasNext()) {
                installAppInfo = null;
                break;
            }
            installAppInfo = (VMBridge.InstallAppInfo) it.next();
            if (installAppInfo.packageName.equals(str)) {
                installAppInfo.vmInstallState = 7;
                break;
            }
        }
        L.d("VmMirrorAppHelper", "unInstallApk: appInfo=" + installAppInfo);
        if (installAppInfo != null) {
            e0(this.f56113r, new j(new VMBridge.InstallAppInfo(installAppInfo)));
        }
    }

    public void d0(boolean z6) {
        L.d("VmMirrorAppHelper", "changeAudioSource: isOnlyNaviRunning=" + this.D + " ,isVmNaviSpeaking = " + z6);
        if (this.D) {
            net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().e(new j4.x(net.easyconn.carman.common.base.x.a(), z6 ? 1 : 2));
        }
    }

    public void e1(net.easyconn.carman.mirror.vm.m mVar) {
        this.f56113r.remove(mVar);
    }

    public int g0(VMBridge.InstallAppInfo installAppInfo) {
        return net.easyconn.carman.mirror.vm.l.d().e(net.easyconn.carman.mirror.vm.l.d().c(installAppInfo, f0(installAppInfo)));
    }

    public List h0(Context context) {
        this.B.clear();
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            this.B.add(it.next().activityInfo.packageName);
        }
        L.d("VmMirrorAppHelper", "getHomeApps: " + this.B);
        return this.B;
    }

    public VMBridge.InstallAppInfo i0(String str) {
        for (VMBridge.InstallAppInfo installAppInfo : this.f56106k) {
            if (str.equals(installAppInfo.packageName)) {
                return new VMBridge.InstallAppInfo(installAppInfo);
            }
        }
        return null;
    }

    public List o0() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f56106k.iterator();
        while (it.hasNext()) {
            arrayList.add(new VMBridge.InstallAppInfo((VMBridge.InstallAppInfo) it.next()));
        }
        return arrayList;
    }

    public synchronized List p0() {
        try {
            if (this.f56107l.size() == 0) {
                for (VMBridge.InstallAppInfo installAppInfo : VMBridge.getImpl().getVmInstalledAppList()) {
                    if (!A0(installAppInfo.packageName) && !TextUtils.isEmpty(installAppInfo.appName)) {
                        this.f56107l.add(installAppInfo);
                    }
                }
            }
            L.d("VmMirrorAppHelper", "getVmInstalledAppList: " + this.f56107l.size());
        } catch (Throwable th) {
            throw th;
        }
        return this.f56107l;
    }

    public List q0() {
        ArrayList arrayList = new ArrayList();
        List<VMBridge.InstallAppInfo> listO0 = o0();
        for (String str : this.f56108m) {
            for (VMBridge.InstallAppInfo installAppInfo : listO0) {
                int i7 = installAppInfo.vmInstallState;
                if (i7 == 6 || i7 == 1) {
                    if (str.equals(installAppInfo.packageName)) {
                        arrayList.add(new VMBridge.InstallAppInfo(installAppInfo));
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean r0(VMBridge.InstallAppInfo installAppInfo) {
        return net.easyconn.carman.mirror.vm.l.d().f(net.easyconn.carman.mirror.vm.l.d().c(installAppInfo, f0(installAppInfo)));
    }

    public boolean s0() {
        L.d("VmMirrorAppHelper", "hasShowedVmUserApp: " + this.f56102g);
        return this.f56102g;
    }

    public void t0(List list) {
        this.f56103h.clear();
        if (list != null) {
            h0(net.easyconn.carman.common.base.x.a());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = (AppInfo) it.next();
                if (!B0(appInfo)) {
                    this.f56103h.add(new VMBridge.InstallAppInfo(appInfo.getName(), appInfo.getPackage_name(), appInfo.getVersionCode(), appInfo.getVersionName(), 0, "", "", "", 0, m0(appInfo.getPackage_name()), 0));
                }
            }
        }
        L.d("VmMirrorAppHelper", "initAppList() mLocalInstallAppList.size(): " + this.f56103h.size());
        L.d("VmMirrorAppHelper", "initAppList() vmInstalledAppList.size(): " + l0().p0().size());
        o0.q().v(new h());
    }

    public void u0(String str) {
        VMBridge.InstallAppInfo installAppInfo;
        if (this.f56108m.contains(str)) {
            return;
        }
        this.f56108m.add(str);
        L.d("VmMirrorAppHelper", "installApk() mToInstallApkSet: " + str + " ,mToInstallApkSet=" + this.f56108m);
        if (this.f56108m.size() == 1) {
            v0();
            return;
        }
        Iterator it = this.f56106k.iterator();
        while (true) {
            if (!it.hasNext()) {
                installAppInfo = null;
                break;
            }
            installAppInfo = (VMBridge.InstallAppInfo) it.next();
            if (installAppInfo.packageName.equals(str)) {
                installAppInfo.vmInstallState = 6;
                break;
            }
        }
        L.d("VmMirrorAppHelper", "installApk: appInfo=" + installAppInfo);
        if (installAppInfo != null) {
            e0(this.f56113r, new i(new VMBridge.InstallAppInfo(installAppInfo)));
        }
    }

    public boolean w0(VMBridge.InstallAppInfo installAppInfo) {
        return (installAppInfo.type & 8192) == 8192;
    }

    public boolean x0(VMBridge.InstallAppInfo installAppInfo) {
        return (installAppInfo.type & 16384) == 16384;
    }

    public boolean y0(VMBridge.InstallAppInfo installAppInfo) {
        return (installAppInfo.type & 128) == 128;
    }

    public VMBridge.InstallAppInfo z0(String str) {
        for (VMBridge.InstallAppInfo installAppInfo : this.f56104i) {
            if (installAppInfo.packageName.equals(str)) {
                return installAppInfo;
            }
        }
        return null;
    }

    private c0() {
        this.f56096a = new AtomicBoolean(false);
        this.f56097b = false;
        this.f56098c = 5;
        this.f56099d = false;
        this.f56100e = "";
        this.f56101f = "";
        this.f56102g = false;
        this.f56103h = new CopyOnWriteArrayList();
        this.f56104i = new CopyOnWriteArrayList();
        this.f56105j = new CopyOnWriteArrayList();
        this.f56106k = new CopyOnWriteArrayList();
        this.f56107l = new CopyOnWriteArrayList();
        this.f56108m = new LinkedBlockingQueue();
        this.f56109n = new LinkedBlockingQueue();
        this.f56110o = null;
        this.f56111p = null;
        this.f56112q = false;
        this.f56113r = new ArrayList();
        this.f56118w = new HashMap();
        this.f56119x = new AtomicInteger(0);
        this.f56120y = new AtomicBoolean(false);
        VMBridge.VmSwitchStatusCallback vmSwitchStatusCallback = new VMBridge.VmSwitchStatusCallback() { // from class: net.easyconn.carman.mirror.vm.a0
            @Override // net.easyconn.carman.bridge.VMBridge.VmSwitchStatusCallback
            public final void refreshSupportVmSwitch() {
                c0.O0();
            }
        };
        this.f56121z = vmSwitchStatusCallback;
        this.A = Arrays.asList("com.miui.virtualsim", "mark.via", "com.android.vending", "com.google.android.gms", "com.google.ar.core");
        this.B = new ArrayList();
        k kVar = new k();
        this.C = kVar;
        this.D = false;
        c cVar = new c();
        this.E = cVar;
        this.F = new CopyOnWriteArrayList();
        this.G = new e();
        this.f56118w = new HashMap();
        this.f56117v = new AtomicBoolean(false);
        HandlerThread handlerThread = new HandlerThread("VmMirrorAppHelper1");
        handlerThread.start();
        this.f56114s = new o(handlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("VmMirrorAppHelper2");
        handlerThread2.start();
        this.f56115t = new p(handlerThread2.getLooper());
        VmFlowManager.K().t(kVar);
        VMBridge.getImpl().registerAppInstallCallback(cVar);
        VMBridge.getImpl().setProcessStatusCallback(new f());
        VMBridge.getImpl().setRequestPermissionPageStatusCallback(new g());
        o0.q().w(net.easyconn.carman.common.base.x.a());
        boolean z6 = SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), SPConstant.SP_HAS_IMPORT_DEFAULT_APP, false);
        this.f56097b = z6;
        this.f56099d = z6;
        L.d("VmMirrorAppHelper", "construct: mFirstTimeImportDefaultApp=mHasImportDefaultApp=" + this.f56097b);
        VMBridge.getImpl().registerVmSwitchStatusCallback(vmSwitchStatusCallback);
    }
}
