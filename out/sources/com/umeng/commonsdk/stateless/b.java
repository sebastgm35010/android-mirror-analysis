package com.umeng.commonsdk.stateless;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.IntentFilter;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.File;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f46918a = 273;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f46919b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HandlerThread f46920c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Handler f46921d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f46923f = 274;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f46924g = 275;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f46925h = 512;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static a f46926i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static IntentFilter f46927j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile boolean f46928k = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Object f46922e = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static LinkedList<String> f46929l = new LinkedList<>();

    static class a extends FileObserver {
        public a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i7, String str) {
            if ((i7 & 8) != 8) {
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            b.a(b.f46923f);
        }
    }

    public b(Context context) {
        synchronized (f46922e) {
            if (context != null) {
                try {
                    try {
                        Context applicationContext = context.getApplicationContext();
                        f46919b = applicationContext;
                        if (applicationContext != null && f46920c == null) {
                            HandlerThread handlerThread = new HandlerThread("SL-NetWorkSender");
                            f46920c = handlerThread;
                            handlerThread.start();
                            if (f46926i == null) {
                                String str = f46919b.getFilesDir() + File.separator + com.umeng.commonsdk.stateless.a.f46913f;
                                File file = new File(str);
                                if (!file.exists()) {
                                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓目录不存在，创建之。");
                                    file.mkdir();
                                }
                                a aVar = new a(str);
                                f46926i = aVar;
                                aVar.startWatching();
                                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓File Monitor启动.");
                            }
                            if (f46921d == null) {
                                f46921d = new Handler(f46920c.getLooper()) { // from class: com.umeng.commonsdk.stateless.b.1
                                    @Override // android.os.Handler
                                    public void handleMessage(Message message) {
                                        int i7 = message.what;
                                        if (i7 != 512) {
                                            switch (i7) {
                                                case b.f46918a /* 273 */:
                                                    b.l();
                                                    return;
                                                case b.f46923f /* 274 */:
                                                    b.n();
                                                    return;
                                                case b.f46924g /* 275 */:
                                                    b.p();
                                                    break;
                                                default:
                                                    return;
                                            }
                                        }
                                        b.q();
                                    }
                                };
                            }
                        }
                    } catch (Throwable th) {
                        UMCrashManager.reportCrash(context, th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void a(boolean z6) {
        f46928k = z6;
        if (!z6) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>网络断连： 2号数据仓");
        } else {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>网络可用： 触发2号数据仓信封消费动作。");
            b(f46923f);
        }
    }

    public static void b(int i7) {
        Handler handler;
        try {
            if (!f46928k || (handler = f46921d) == null || handler.hasMessages(i7)) {
                return;
            }
            Message messageObtainMessage = f46921d.obtainMessage();
            messageObtainMessage.what = i7;
            f46921d.sendMessage(messageObtainMessage);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f46919b, th);
        }
    }

    public static void c() {
        b(f46924g);
    }

    public static void d() {
        b(512);
    }

    private static void i() {
        File[] fileArrC = d.c(f46919b);
        if (fileArrC != null) {
            if (f46929l.size() > 0) {
                f46929l.clear();
            }
            for (File file : fileArrC) {
                f46929l.add(file.getAbsolutePath());
            }
        }
    }

    private static String j() {
        String str = null;
        try {
            String strPeek = f46929l.peek();
            if (strPeek == null) {
                return strPeek;
            }
            try {
                f46929l.removeFirst();
                return strPeek;
            } catch (Throwable unused) {
                str = strPeek;
                return str;
            }
        } catch (Throwable unused2) {
        }
    }

    @TargetApi(9)
    private static void k() {
        String strPollFirst;
        byte[] bArrA;
        if (f46929l.size() <= 0) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> todoList无内容，无需处理。");
            return;
        }
        do {
            strPollFirst = f46929l.pollFirst();
            if (!TextUtils.isEmpty(strPollFirst)) {
                File file = new File(strPollFirst);
                if (file.exists()) {
                    c cVar = new c(f46919b);
                    try {
                        bArrA = d.a(strPollFirst);
                    } catch (Exception unused) {
                        bArrA = null;
                    }
                    String name = file.getName();
                    String strSubstring = !TextUtils.isEmpty(name) ? name.substring(0, 1) : bc.aN;
                    String strC = d.c(d.d(name));
                    if (SdkVersion.SDK_TYPE == 0) {
                        cVar.a();
                    } else {
                        com.umeng.commonsdk.stateless.a.f46914g = com.umeng.commonsdk.stateless.a.f46917j;
                        cVar.b();
                    }
                    if (cVar.a(bArrA, strC, com.umeng.commonsdk.vchannel.a.f47203c.equalsIgnoreCase(strC) ? com.umeng.commonsdk.vchannel.a.f47201a : com.umeng.commonsdk.stateless.a.f46915h, strSubstring) && !file.delete()) {
                        file.delete();
                    }
                } else {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 信封文件不存在，处理下一个文件。");
                }
            }
        } while (strPollFirst != null);
        f46929l.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l() {
        File fileA;
        byte[] bArrA;
        if (!f46928k || f46919b == null) {
            return;
        }
        do {
            try {
                fileA = d.a(f46919b);
                if (fileA != null && fileA.getParentFile() != null && !TextUtils.isEmpty(fileA.getParentFile().getName())) {
                    c cVar = new c(f46919b);
                    String str = new String(Base64.decode(fileA.getParentFile().getName(), 0));
                    if (com.umeng.commonsdk.internal.a.f46855a.equalsIgnoreCase(str) || com.umeng.commonsdk.internal.a.f46856b.equalsIgnoreCase(str) || com.umeng.commonsdk.internal.a.H.equalsIgnoreCase(str)) {
                        new File(fileA.getAbsolutePath()).delete();
                    } else {
                        ULog.i("walle", "[stateless] handleProcessNext, pathUrl is " + str);
                        try {
                            bArrA = d.a(fileA.getAbsolutePath());
                        } catch (Exception unused) {
                            bArrA = null;
                        }
                        String str2 = bc.aN;
                        if (UMServerURL.PATH_SHARE.equalsIgnoreCase(str)) {
                            str2 = bc.aH;
                        }
                        if (UMServerURL.PATH_PUSH_LAUNCH.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_REGIST.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_LOG.equalsIgnoreCase(str)) {
                            str2 = "p";
                        }
                        if (SdkVersion.SDK_TYPE == 0) {
                            cVar.a();
                        } else {
                            com.umeng.commonsdk.stateless.a.f46914g = com.umeng.commonsdk.stateless.a.f46917j;
                            cVar.b();
                        }
                        if (!cVar.a(bArrA, str, com.umeng.commonsdk.vchannel.a.f47203c.equalsIgnoreCase(str) ? com.umeng.commonsdk.vchannel.a.f47201a : com.umeng.commonsdk.stateless.a.f46915h, str2)) {
                            ULog.i("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.i("walle", "[stateless] Send envelope file success, delete it.");
                        File file = new File(fileA.getAbsolutePath());
                        if (!file.delete()) {
                            ULog.i("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                            file.delete();
                        }
                    }
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f46919b, th);
            }
        } while (fileA != null);
        m();
    }

    private static void m() {
        try {
            File file = new File(f46919b.getFilesDir() + File.separator + com.umeng.commonsdk.stateless.a.f46912e);
            if (file.exists() && file.isDirectory()) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：删除stateless目录。");
                d.a(file);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n() {
        if (!f46928k || f46919b == null) {
            return;
        }
        i();
        k();
        c();
    }

    private static void o() {
        try {
            File file = new File(f46919b.getFilesDir() + File.separator + com.umeng.commonsdk.stateless.a.f46912e);
            if (file.exists() && file.isDirectory()) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>2号数据仓：检测到stateless目录。");
                b(f46918a);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p() {
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q() {
    }

    public static boolean a() {
        synchronized (f46922e) {
            try {
                return f46926i != null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b() {
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>信封构建成功： 触发2号数据仓信封消费动作。");
        b(f46923f);
    }

    public static void a(int i7) {
        Handler handler;
        if (!f46928k || (handler = f46921d) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = i7;
        f46921d.sendMessage(messageObtainMessage);
    }
}
