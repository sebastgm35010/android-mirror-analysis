package com.umeng.ccg;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Handler f46650a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f46651b = 101;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f46652c = 102;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f46653d = 103;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f46654e = 104;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f46655f = 105;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f46656g = 106;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f46657h = 107;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f46658i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f46659j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f46660k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f46661l = 201;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f46662m = 202;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f46663n = 203;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f46664o = 301;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f46665p = 302;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f46666q = 303;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f46667r = 304;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f46668s = 305;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static HandlerThread f46669t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static HashMap<Integer, a> f46670u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f46671v = 256;

    public interface a {
        void a(Object obj, int i7);
    }

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Message message) {
        int i7 = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i7 / 100);
        HashMap<Integer, a> map = f46670u;
        if (map == null) {
            return;
        }
        a aVar = map.containsKey(numValueOf) ? f46670u.get(numValueOf) : null;
        if (aVar != null) {
            aVar.a(obj, i7);
        }
    }

    public static void a(Context context, int i7, int i8, a aVar, Object obj, long j7) {
        if (context == null || aVar == null) {
            return;
        }
        if (f46670u == null) {
            f46670u = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i8 / 100);
        if (!f46670u.containsKey(numValueOf)) {
            f46670u.put(numValueOf, aVar);
        }
        if (f46669t == null || f46650a == null) {
            a();
        }
        try {
            Handler handler = f46650a;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i7;
                messageObtainMessage.arg1 = i8;
                messageObtainMessage.obj = obj;
                f46650a.sendMessageDelayed(messageObtainMessage, j7);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, int i7, a aVar, Object obj) {
        a(context, 256, i7, aVar, obj, 0L);
    }

    public static void a(Context context, int i7, a aVar, Object obj, long j7) {
        a(context, 256, i7, aVar, obj, j7);
    }

    private static synchronized void a() {
        try {
            if (f46669t == null) {
                HandlerThread handlerThread = new HandlerThread("ccg_dispatch");
                f46669t = handlerThread;
                handlerThread.start();
                if (f46650a == null) {
                    f46650a = new Handler(f46669t.getLooper()) { // from class: com.umeng.ccg.c.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            if (message.what != 256) {
                                return;
                            }
                            c.b(message);
                        }
                    };
                }
            }
        } catch (Throwable unused) {
        }
    }
}
