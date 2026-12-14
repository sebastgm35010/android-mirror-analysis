package com.umeng.analytics.pro;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.easyconn.carman.utils.FileUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@TargetApi(14)
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f46444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f46453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f46454c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.umeng.analytics.vshelper.a f46455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Application.ActivityLifecycleCallbacks f46456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<String, Long> f46457h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f46458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f46459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f46460n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static JSONArray f46447i = new JSONArray();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Object f46448j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Application f46449k = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f46445d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static int f46446e = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f46450o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Object f46451p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static bm f46452q = new com.umeng.analytics.vshelper.b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final n f46462a = new n();

        private a() {
        }
    }

    static /* synthetic */ int a(n nVar) {
        int i7 = nVar.f46460n;
        nVar.f46460n = i7 - 1;
        return i7;
    }

    static /* synthetic */ int b(n nVar) {
        int i7 = nVar.f46459m;
        nVar.f46459m = i7 - 1;
        return i7;
    }

    static /* synthetic */ int e(n nVar) {
        int i7 = nVar.f46460n;
        nVar.f46460n = i7 + 1;
        return i7;
    }

    static /* synthetic */ int f(n nVar) {
        int i7 = nVar.f46459m;
        nVar.f46459m = i7 + 1;
        return i7;
    }

    private void g() {
        if (this.f46458l) {
            return;
        }
        this.f46458l = true;
        if (f46449k != null) {
            f46449k.registerActivityLifecycleCallbacks(this.f46456g);
        }
    }

    private n() {
        this.f46457h = new HashMap();
        this.f46458l = false;
        this.f46453b = false;
        this.f46454c = false;
        this.f46459m = 0;
        this.f46460n = 0;
        this.f46455f = PageNameMonitor.getInstance();
        this.f46456g = new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.analytics.pro.n.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                n.f46452q.a(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (FieldManager.allow(com.umeng.commonsdk.utils.d.F)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger enabled.");
                    synchronized (n.f46451p) {
                        try {
                            if (n.f46450o) {
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger disabled.");
                }
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
                    if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.MANUAL) {
                        com.umeng.analytics.b.a().i();
                    }
                } else {
                    n.this.c(activity);
                    com.umeng.analytics.b.a().i();
                    n.this.f46453b = false;
                    n.f46452q.d(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (FieldManager.allow(com.umeng.commonsdk.utils.d.F)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger enabled.");
                    synchronized (n.f46451p) {
                        try {
                            if (n.f46450o) {
                                boolean unused = n.f46450o = false;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    n.this.a(activity);
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger disabled.");
                    n.this.a(activity);
                }
                n.f46452q.c(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) throws JSONException {
                if (activity != null) {
                    if (n.this.f46459m <= 0) {
                        if (n.f46445d == null) {
                            n.f46445d = UUID.randomUUID().toString();
                        }
                        if (n.f46446e == -1) {
                            n.f46446e = activity.isTaskRoot() ? 1 : 0;
                        }
                        if (n.f46446e == 0 && UMUtils.isMainProgress(activity)) {
                            HashMap map = new HashMap();
                            map.put("activityName", activity.toString());
                            map.put("pid", Integer.valueOf(Process.myPid()));
                            map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            com.umeng.analytics.b bVarA = com.umeng.analytics.b.a();
                            if (bVarA != null) {
                                bVarA.a((Context) activity, "$$_onUMengEnterForegroundInitError", (Map<String, Object>) map);
                            }
                            n.f46446e = -2;
                            if (UMConfigure.isDebugLog()) {
                                UMLog.mutlInfo(2, l.ar);
                            }
                        } else if (n.f46446e == 1 || !UMUtils.isMainProgress(activity)) {
                            HashMap map2 = new HashMap();
                            map2.put("pairUUID", n.f46445d);
                            map2.put("pid", Integer.valueOf(Process.myPid()));
                            map2.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            map2.put("activityName", activity.toString());
                            if (com.umeng.analytics.b.a() != null) {
                                com.umeng.analytics.b.a().a((Context) activity, "$$_onUMengEnterForeground", (Map<String, Object>) map2);
                            }
                        }
                    }
                    if (n.this.f46460n < 0) {
                        n.e(n.this);
                    } else {
                        n.f(n.this);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) throws JSONException {
                UMLog uMLog = UMConfigure.umDebugLog;
                MobclickAgent.PageMode pageMode = MobclickAgent.PageMode.AUTO;
                if (activity != null) {
                    if (activity.isChangingConfigurations()) {
                        n.a(n.this);
                        return;
                    }
                    n.b(n.this);
                    if (n.this.f46459m <= 0) {
                        if (n.f46446e == 0 && UMUtils.isMainProgress(activity)) {
                            return;
                        }
                        int i7 = n.f46446e;
                        if (i7 == 1 || (i7 == 0 && !UMUtils.isMainProgress(activity))) {
                            HashMap map = new HashMap();
                            map.put("pairUUID", n.f46445d);
                            map.put("reason", "Normal");
                            map.put("pid", Integer.valueOf(Process.myPid()));
                            map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            map.put("activityName", activity.toString());
                            com.umeng.analytics.b bVarA = com.umeng.analytics.b.a();
                            if (bVarA != null) {
                                bVarA.a((Context) activity, "$$_onUMengEnterBackground", (Map<String, Object>) map);
                            }
                            if (n.f46445d != null) {
                                n.f46445d = null;
                            }
                        }
                    }
                }
            }
        };
        synchronized (this) {
            try {
                if (f46449k != null) {
                    g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c() {
        c((Activity) null);
        b();
    }

    public void b(Context context) {
        synchronized (f46451p) {
            if (f46450o) {
                f46450o = false;
                Activity globleActivity = DeviceConfig.getGlobleActivity(context);
                if (globleActivity == null) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 无前台Activity，直接退出。");
                    return;
                }
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 补救成功，前台Activity名：" + globleActivity.getLocalClassName());
                a(globleActivity);
                return;
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: firstResumeCall = false，直接返回。");
        }
    }

    public static void c(Context context) {
        String string;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f46448j) {
                    string = f46447i.toString();
                    f46447i = new JSONArray();
                }
                if (string.length() > 0) {
                    jSONObject.put(g.d.a.f46368c, new JSONArray(string));
                    k.a(context).a(w.a().c(), jSONObject, k.a.AUTOPAGE);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public boolean a() {
        return this.f46458l;
    }

    public static synchronized n a(Context context) {
        try {
            if (f46449k == null && context != null) {
                if (context instanceof Activity) {
                    f46449k = ((Activity) context).getApplication();
                } else if (context instanceof Application) {
                    f46449k = (Application) context;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return a.f46462a;
    }

    public static void a(Context context, String str) {
        if (f46446e == 1 && UMUtils.isMainProgress(context)) {
            HashMap map = new HashMap();
            map.put("pairUUID", f46445d);
            map.put("reason", str);
            if (f46445d != null) {
                f46445d = null;
            }
            if (context != null) {
                map.put("pid", Integer.valueOf(Process.myPid()));
                map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(context) ? 1 : 0));
                map.put("Context", context.toString());
                com.umeng.analytics.b.a().a(context, "$$_onUMengEnterBackground", (Map<String, Object>) map);
            }
        }
    }

    public void b() {
        this.f46458l = false;
        if (f46449k != null) {
            f46449k.unregisterActivityLifecycleCallbacks(this.f46456g);
            f46449k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Activity activity) {
        long jLongValue;
        long jCurrentTimeMillis;
        try {
            synchronized (this.f46457h) {
                try {
                    if (f46444a == null && activity != null) {
                        f46444a = activity.getPackageName() + FileUtils.FILE_EXTENSION_SEPARATOR + activity.getLocalClassName();
                    }
                    if (TextUtils.isEmpty(f46444a) || !this.f46457h.containsKey(f46444a)) {
                        jLongValue = 0;
                        jCurrentTimeMillis = 0;
                    } else {
                        jLongValue = this.f46457h.get(f46444a).longValue();
                        jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                        this.f46457h.remove(f46444a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (f46448j) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(f.f46318v, f46444a);
                    jSONObject.put("duration", jCurrentTimeMillis);
                    jSONObject.put(f.f46320x, jLongValue);
                    jSONObject.put("type", 0);
                    f46447i.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    private void b(Activity activity) {
        f46444a = activity.getPackageName() + FileUtils.FILE_EXTENSION_SEPARATOR + activity.getLocalClassName();
        synchronized (this.f46457h) {
            this.f46457h.put(f46444a, Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity) {
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.MANUAL) {
                synchronized (f46451p) {
                    com.umeng.analytics.b.a().h();
                }
                return;
            }
            return;
        }
        if (activity != null) {
            String str = activity.getPackageName() + FileUtils.FILE_EXTENSION_SEPARATOR + activity.getLocalClassName();
            this.f46455f.activityResume(str);
            if (this.f46453b) {
                this.f46453b = false;
                if (!TextUtils.isEmpty(f46444a)) {
                    if (f46444a.equals(str)) {
                        return;
                    }
                    b(activity);
                    synchronized (f46451p) {
                        com.umeng.analytics.b.a().h();
                    }
                    return;
                }
                f46444a = str;
                return;
            }
            b(activity);
            synchronized (f46451p) {
                com.umeng.analytics.b.a().h();
            }
        }
    }
}
