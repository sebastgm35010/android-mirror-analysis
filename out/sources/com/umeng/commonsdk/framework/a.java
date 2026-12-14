package com.umeng.commonsdk.framework;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.c;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
public class a implements UMImprintChangeCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HandlerThread f46829a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f46830b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f46831c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f46832d = 200;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f46833e = 273;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f46834f = 274;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f46835g = 512;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f46836h = 769;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static FileObserverC0193a f46837i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ConnectivityManager f46838j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static IntentFilter f46839k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f46840l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static ArrayList<UMSenderStateNotify> f46841m = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f46844p = "report_policy";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f46845q = "report_interval";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f46847s = 15;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f46848t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f46849u = 90;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static BroadcastReceiver f46852x;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Object f46842n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static ReentrantLock f46843o = new ReentrantLock();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f46846r = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f46850v = 15;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static Object f46851w = new Object();

    /* JADX INFO: renamed from: com.umeng.commonsdk.framework.a$a, reason: collision with other inner class name */
    static class FileObserverC0193a extends FileObserver {
        public FileObserverC0193a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i7, String str) {
            if ((i7 & 8) != 8) {
                return;
            }
            ULog.d("--->>> envelope file created >>> " + str);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            a.c(273);
        }
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            f46838j = (ConnectivityManager) appContext.getSystemService("connectivity");
        }
        f46852x = new BroadcastReceiver() { // from class: com.umeng.commonsdk.framework.a.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.E, b.a(context).a(), null);
                }
            }
        };
    }

    public a(Context context, Handler handler) {
        if (f46838j == null) {
            Context appContext = UMGlobalContext.getAppContext();
            if (f46838j != null) {
                f46838j = (ConnectivityManager) appContext.getSystemService("connectivity");
            }
        }
        f46831c = handler;
        try {
            if (f46829a == null) {
                HandlerThread handlerThread = new HandlerThread("NetWorkSender");
                f46829a = handlerThread;
                handlerThread.start();
                if (f46837i == null) {
                    FileObserverC0193a fileObserverC0193a = new FileObserverC0193a(UMFrUtils.getEnvelopeDirPath(context));
                    f46837i = fileObserverC0193a;
                    fileObserverC0193a.startWatching();
                    ULog.d("--->>> FileMonitor has already started!");
                }
                j();
                if (f46830b == null) {
                    f46830b = new Handler(f46829a.getLooper()) { // from class: com.umeng.commonsdk.framework.a.3
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i7 = message.what;
                            if (i7 == 273) {
                                ULog.d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                                try {
                                    a.f46843o.tryLock(1L, TimeUnit.SECONDS);
                                    try {
                                        a.n();
                                    } catch (Throwable unused) {
                                    }
                                    a.f46843o.unlock();
                                    return;
                                } catch (Throwable unused2) {
                                    return;
                                }
                            }
                            if (i7 == a.f46834f) {
                                a.l();
                            } else {
                                if (i7 != 512) {
                                    return;
                                }
                                a.m();
                            }
                        }
                    };
                }
                ImprintHandler.getImprintService(context).registImprintCallback(f46844p, this);
                ImprintHandler.getImprintService(context).registImprintCallback(f46845q, this);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    public static int b() {
        int i7;
        synchronized (f46851w) {
            i7 = f46850v;
        }
        return i7;
    }

    public static void c() {
    }

    public static void d() {
        if (f46843o.tryLock()) {
            try {
                b(273);
            } finally {
                f46843o.unlock();
            }
        }
    }

    public static void e() {
        a(f46834f, 3000);
    }

    private void j() {
        synchronized (f46851w) {
            try {
                if ("11".equals(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f46844p, ""))) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                    f46846r = true;
                    f46850v = 15;
                    int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f46845q, "15")).intValue();
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + iIntValue);
                    if (iIntValue < 3 || iIntValue > 90) {
                        f46850v = 15;
                    } else {
                        f46850v = iIntValue * 1000;
                    }
                } else {
                    f46846r = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void k() {
        if (f46829a != null) {
            f46829a = null;
        }
        if (f46830b != null) {
            f46830b = null;
        }
        if (f46831c != null) {
            f46831c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l() {
        int size;
        synchronized (f46842n) {
            try {
                ArrayList<UMSenderStateNotify> arrayList = f46841m;
                if (arrayList != null && (size = arrayList.size()) > 0) {
                    for (int i7 = 0; i7 < size; i7++) {
                        f46841m.get(i7).onSenderIdle();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n() {
        ULog.d("--->>> handleProcessNext: Enter...");
        if (f46840l) {
            Context appContext = UMModuleRegister.getAppContext();
            try {
                if (UMFrUtils.envelopeFileNumber(appContext) > 0) {
                    ULog.d("--->>> The envelope file exists.");
                    if (UMFrUtils.envelopeFileNumber(appContext) > 200) {
                        ULog.d("--->>> Number of envelope files is greater than 200, remove old files first.");
                        UMFrUtils.removeRedundantEnvelopeFiles(appContext, 200);
                    }
                    File envelopeFile = UMFrUtils.getEnvelopeFile(appContext);
                    if (envelopeFile != null) {
                        String path = envelopeFile.getPath();
                        ULog.d("--->>> Ready to send envelope file [" + path + "].");
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> send envelope file [ " + path + "].");
                        if (!new c(appContext).a(envelopeFile)) {
                            ULog.d("--->>> Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.d("--->>> Send envelope file success, delete it.");
                        if (!UMFrUtils.removeEnvelopeFile(envelopeFile)) {
                            ULog.d("--->>> Failed to delete already processed file. We try again after delete failed.");
                            UMFrUtils.removeEnvelopeFile(envelopeFile);
                        }
                        c(273);
                        return;
                    }
                }
                e();
            } catch (Throwable th) {
                UMCrashManager.reportCrash(appContext, th);
            }
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        synchronized (f46851w) {
            try {
                if (f46844p.equals(str)) {
                    if ("11".equals(str2)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                        f46846r = true;
                    } else {
                        f46846r = false;
                    }
                }
                if (f46845q.equals(str)) {
                    int iIntValue = Integer.valueOf(str2).intValue();
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + iIntValue);
                    if (iIntValue < 3 || iIntValue > 90) {
                        f46850v = 15000;
                    } else {
                        f46850v = iIntValue * 1000;
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + f46850v);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(Context context) {
        if (f46838j != null || context == null) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        f46838j = connectivityManager;
        if (connectivityManager != null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> createCMIfNeeded:注册网络状态监听器。");
            b(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(int i7) {
        Handler handler;
        if (!f46840l || (handler = f46830b) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i7;
        f46830b.sendMessage(messageObtainMessage);
    }

    @SuppressLint({"NewApi", "MissingPermission"})
    public static void b(Context context) {
        if (context == null) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> registerNetReceiver: context is null, registerNetReceiver failed.");
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (DeviceConfig.checkPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addTransportType(1).build();
                if (f46838j != null) {
                    final Context applicationContext = context.getApplicationContext();
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 注册网络状态监听器:registerNetworkCallback");
                    f46838j.registerNetworkCallback(networkRequestBuild, new ConnectivityManager.NetworkCallback() { // from class: com.umeng.commonsdk.framework.a.1
                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onAvailable(Network network) {
                            Context context2 = applicationContext;
                            UMWorkDispatch.sendEvent(context2, com.umeng.commonsdk.internal.a.E, b.a(context2).a(), null);
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                            super.onCapabilitiesChanged(network, networkCapabilities);
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public void onLost(Network network) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onLost");
                            Context context2 = applicationContext;
                            UMWorkDispatch.sendEvent(context2, com.umeng.commonsdk.internal.a.E, b.a(context2).a(), null, 2000L);
                        }
                    });
                    return;
                }
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> ACCESS_NETWORK_STATE permission access denied.");
            return;
        }
        if (DeviceConfig.checkPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (f46838j == null || f46839k != null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            f46839k = intentFilter;
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            if (f46852x != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 注册网络状态监听器:registerReceiver");
                context.registerReceiver(f46852x, f46839k);
                return;
            }
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> ACCESS_NETWORK_STATE permission access denied.");
    }

    public static void a(UMSenderStateNotify uMSenderStateNotify) {
        synchronized (f46842n) {
            try {
                if (f46841m == null) {
                    f46841m = new ArrayList<>();
                }
                if (uMSenderStateNotify != null) {
                    for (int i7 = 0; i7 < f46841m.size(); i7++) {
                        if (uMSenderStateNotify == f46841m.get(i7)) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> addConnStateObserver: input item has exist.");
                            return;
                        }
                    }
                    f46841m.add(uMSenderStateNotify);
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(UMModuleRegister.getAppContext(), th);
            }
        }
    }

    public static boolean a() {
        boolean z6;
        synchronized (f46851w) {
            z6 = f46846r;
        }
        return z6;
    }

    public static void a(boolean z6) {
        int size;
        f46840l = z6;
        if (z6) {
            synchronized (f46842n) {
                try {
                    ArrayList<UMSenderStateNotify> arrayList = f46841m;
                    if (arrayList != null && (size = arrayList.size()) > 0) {
                        for (int i7 = 0; i7 < size; i7++) {
                            f46841m.get(i7).onConnectionAvailable();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "网络状态通知：尝试发送 MSG_PROCESS_NEXT");
            d();
            return;
        }
        ULog.i("--->>> network disconnected.");
        f46840l = false;
    }

    private static void b(int i7) {
        Handler handler;
        if (!f46840l || (handler = f46830b) == null || handler.hasMessages(i7)) {
            return;
        }
        Message messageObtainMessage = f46830b.obtainMessage();
        messageObtainMessage.what = i7;
        f46830b.sendMessage(messageObtainMessage);
    }

    private static void a(int i7, long j7) {
        Handler handler;
        if (!f46840l || (handler = f46830b) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i7;
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> sendMsgDelayed: " + j7);
        f46830b.sendMessageDelayed(messageObtainMessage, j7);
    }

    private static void a(int i7, int i8) {
        Handler handler;
        if (!f46840l || (handler = f46830b) == null) {
            return;
        }
        handler.removeMessages(i7);
        Message messageObtainMessage = f46830b.obtainMessage();
        messageObtainMessage.what = i7;
        f46830b.sendMessageDelayed(messageObtainMessage, i8);
    }
}
