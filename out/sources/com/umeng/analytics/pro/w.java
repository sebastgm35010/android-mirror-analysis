package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.process.UMProcessDBDatasSender;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class w implements aa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f46551a = "session_start_time";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f46552b = "session_end_time";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f46553c = "session_id";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f46554d = "pre_session_id";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f46555e = "a_start_time";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f46556f = "a_end_time";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f46557g = "fg_count";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f46558h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Context f46559i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f46560j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static long f46561k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f46562l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static long f46563m;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final w f46564a = new w();

        private a() {
        }
    }

    public static w a() {
        return a.f46564a;
    }

    public static void b(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f46559i);
        if (sharedPreferences != null) {
            long j7 = sharedPreferences.getLong(f46557g, 0L);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit != null) {
                editorEdit.putLong(f46557g, j7 + 1);
                editorEdit.commit();
            }
        }
    }

    private void d(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putLong(f46557g, 0L);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    private String e(Context context) {
        if (f46559i == null && context != null) {
            f46559i = context.getApplicationContext();
        }
        String strD = aa.a().d(f46559i);
        try {
            f(context);
            q.a(f46559i).d((Object) null);
        } catch (Throwable unused) {
        }
        return strD;
    }

    private void f(Context context) {
        q.a(context).b(context);
        q.a(context).d();
    }

    public void c(Context context, Object obj) {
        try {
            if (f46559i == null && context != null) {
                f46559i = context.getApplicationContext();
            }
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return;
            }
            if (sharedPreferences.getLong(f46555e, 0L) == 0) {
                MLog.e("onPause called before onResume");
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onEndSessionInternal: write activity end time = " + jLongValue);
            editorEdit.putLong(f46556f, jLongValue);
            editorEdit.putLong(f46552b, jLongValue);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    private w() {
        aa.a().a(this);
    }

    public static long a(Context context) {
        try {
            return PreferenceWrapper.getDefault(context).getLong(f46557g, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public void a(Context context, long j7) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f46559i);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putLong(f46551a, j7);
        editorEdit.commit();
    }

    public void b(Context context, Object obj) {
        long jLongValue;
        try {
            if (f46559i == null) {
                f46559i = UMGlobalContext.getAppContext(context);
            }
            if (obj == null) {
                jLongValue = System.currentTimeMillis();
            } else {
                jLongValue = ((Long) obj).longValue();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f46559i);
            if (sharedPreferences == null) {
                return;
            }
            f46561k = sharedPreferences.getLong(f46556f, 0L);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime: " + f46561k);
            String string = sharedPreferences.getString(f.aF, "");
            String appVersionName = UMUtils.getAppVersionName(f46559i);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (editorEdit == null) {
                return;
            }
            if (!TextUtils.isEmpty(string) && !string.equals(appVersionName)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> requestNewInstantSessionIf: version upgrade");
                editorEdit.putLong(f46551a, jLongValue);
                editorEdit.commit();
                q.a(f46559i).a((Object) null, true);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> force generate new session: session id = " + aa.a().c(f46559i));
                f46560j = true;
                a(f46559i, jLongValue, true);
                return;
            }
            if (aa.a().e(f46559i)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> More then 30 sec from last session.");
                f46560j = true;
                editorEdit.putLong(f46551a, jLongValue);
                editorEdit.commit();
                a(f46559i, jLongValue, false);
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> less then 30 sec from last session, do nothing.");
            f46560j = false;
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, Object obj) {
        SharedPreferences.Editor editorEdit;
        try {
            if (f46559i == null && context != null) {
                f46559i = context.getApplicationContext();
            }
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f46559i);
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
                return;
            }
            String string = sharedPreferences.getString(f.aF, "");
            String appVersionName = UMUtils.getAppVersionName(f46559i);
            if (TextUtils.isEmpty(string)) {
                editorEdit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                editorEdit.putString(f.aF, appVersionName);
                editorEdit.commit();
            } else if (!string.equals(appVersionName)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onStartSessionInternal: upgrade version: " + string + "-> " + appVersionName);
                int i7 = sharedPreferences.getInt("versioncode", 0);
                String string2 = sharedPreferences.getString("pre_date", "");
                String string3 = sharedPreferences.getString("pre_version", "");
                String string4 = sharedPreferences.getString(f.aF, "");
                editorEdit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                editorEdit.putString(f.aF, appVersionName);
                editorEdit.putString("vers_date", string2);
                editorEdit.putString("vers_pre_version", string3);
                editorEdit.putString("cur_version", string4);
                editorEdit.putInt("vers_code", i7);
                editorEdit.putString("vers_name", string);
                editorEdit.commit();
                if (f46562l) {
                    f46562l = false;
                }
                if (f46560j) {
                    f46560j = false;
                    b(f46559i, jLongValue, true);
                    b(f46559i, jLongValue);
                    return;
                }
                return;
            }
            if (f46560j) {
                f46560j = false;
                if (f46562l) {
                    f46562l = false;
                }
                f46558h = e(context);
                MLog.d("创建新会话: " + f46558h);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "mSessionChanged flag has been set, Start new session: " + f46558h);
                return;
            }
            f46558h = sharedPreferences.getString("session_id", null);
            editorEdit.putLong(f46555e, jLongValue);
            editorEdit.putLong(f46556f, 0L);
            editorEdit.commit();
            MLog.d("延续上一个会话: " + f46558h);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "Extend current session: " + f46558h);
            if (f46562l) {
                f46562l = false;
                if (FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
                    Context context2 = f46559i;
                    UMWorkDispatch.sendEventEx(context2, q.a.E, CoreProtocol.getInstance(context2), null, 0L);
                }
            }
            f(context);
            q.a(f46559i).a(false);
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public String c(Context context) {
        try {
            if (f46558h == null) {
                return PreferenceWrapper.getDefault(context).getString("session_id", null);
            }
        } catch (Throwable unused) {
        }
        return f46558h;
    }

    @Deprecated
    public String c() {
        return c(f46559i);
    }

    public boolean b(Context context, long j7, boolean z6) {
        String strA;
        long j8;
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null || (strA = aa.a().a(f46559i)) == null) {
                return false;
            }
            long j9 = sharedPreferences.getLong(f46555e, 0L);
            long j10 = sharedPreferences.getLong(f46556f, 0L);
            if (j9 <= 0 || j10 != 0) {
                return false;
            }
            try {
                if (z6) {
                    j8 = f46561k;
                    if (j8 == 0) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime = 0, In-app upgrade, use currentTime: = " + j7);
                        j8 = j7;
                    } else {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime != 0, app upgrade, use lastActivityEndTime: = " + f46561k);
                    }
                    c(f46559i, Long.valueOf(j8));
                } else {
                    c(f46559i, Long.valueOf(j7));
                    j8 = j7;
                }
                JSONObject jSONObject = new JSONObject();
                if (z6) {
                    jSONObject.put(g.d.a.f46372g, j8);
                } else {
                    jSONObject.put(g.d.a.f46372g, j7);
                }
                JSONObject jSONObjectB = com.umeng.analytics.b.a().b();
                if (jSONObjectB != null && jSONObjectB.length() > 0) {
                    jSONObject.put("__sp", jSONObjectB);
                }
                JSONObject jSONObjectC = com.umeng.analytics.b.a().c();
                if (jSONObjectC != null && jSONObjectC.length() > 0) {
                    jSONObject.put("__pp", jSONObjectC);
                }
                if (FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** foregroundCount = " + f46563m);
                    jSONObject.put(g.d.a.f46373h, f46563m);
                    f46563m = 0L;
                } else {
                    jSONObject.put(g.d.a.f46373h, 0L);
                }
                k.a(context).a(strA, jSONObject, k.a.END);
                q.a(f46559i).e();
            } catch (Throwable unused) {
            }
            return true;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public String a(Context context, long j7, boolean z6) {
        String strB = aa.a().b(context);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onInstantSessionInternal: current session id = " + strB);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", j7);
            JSONObject jSONObjectB = com.umeng.analytics.b.a().b();
            if (jSONObjectB != null && jSONObjectB.length() > 0) {
                jSONObject.put("__sp", jSONObjectB);
            }
            JSONObject jSONObjectC = com.umeng.analytics.b.a().c();
            if (jSONObjectC != null && jSONObjectC.length() > 0) {
                jSONObject.put("__pp", jSONObjectC);
            }
            k.a(context).a(strB, jSONObject, k.a.INSTANTSESSIONBEGIN);
            q.a(context).a(jSONObject, z6);
        } catch (Throwable unused) {
        }
        return strB;
    }

    public void b(Context context, long j7) {
        if (PreferenceWrapper.getDefault(context) == null) {
            return;
        }
        try {
            q.a(f46559i).c((Object) null);
        } catch (Throwable unused) {
        }
    }

    @Deprecated
    public String b() {
        return f46558h;
    }

    @Override // com.umeng.analytics.pro.aa.a
    public void a(String str, String str2, long j7, long j8, long j9) {
        a(f46559i, str2, j7, j8, j9);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "saveSessionToDB: complete");
        if (AnalyticsConstants.SUB_PROCESS_EVENT) {
            Context context = f46559i;
            UMWorkDispatch.sendEvent(context, UMProcessDBDatasSender.UM_PROCESS_EVENT_KEY, UMProcessDBDatasSender.getInstance(context), Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.umeng.analytics.pro.aa.a
    public void a(String str, long j7, long j8, long j9) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(str, j7);
    }

    private void a(Context context, String str, long j7, long j8, long j9) {
        if (TextUtils.isEmpty(f46558h)) {
            f46558h = aa.a().a(f46559i);
        }
        if (TextUtils.isEmpty(str) || str.equals(f46558h)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(g.d.a.f46372g, j8);
            jSONObject.put(g.d.a.f46373h, j9);
            JSONObject jSONObjectB = com.umeng.analytics.b.a().b();
            if (jSONObjectB != null && jSONObjectB.length() > 0) {
                jSONObject.put("__sp", jSONObjectB);
            }
            JSONObject jSONObjectC = com.umeng.analytics.b.a().c();
            if (jSONObjectC != null && jSONObjectC.length() > 0) {
                jSONObject.put("__pp", jSONObjectC);
            }
            k.a(context).a(f46558h, jSONObject, k.a.END);
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__e", j7);
            k.a(context).a(str, jSONObject2, k.a.BEGIN);
            if (FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
                f46563m = j9;
                d(context);
                Context context2 = f46559i;
                UMWorkDispatch.sendEventEx(context2, q.a.E, CoreProtocol.getInstance(context2), null, 0L);
            }
        } catch (Exception unused2) {
        }
        f46558h = str;
    }

    private void a(String str, long j7) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f46559i);
        if (sharedPreferences == null) {
            return;
        }
        long j8 = sharedPreferences.getLong(f46552b, 0L);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__ii", str);
            jSONObject.put("__e", j7);
            jSONObject.put(g.d.a.f46372g, j8);
            double[] location = AnalyticsConfig.getLocation();
            if (location != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(f.C, location[0]);
                jSONObject2.put(f.D, location[1]);
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject.put(g.d.a.f46370e, jSONObject2);
            }
            Class<?> cls = Class.forName("android.net.TrafficStats");
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getUidRxBytes", cls2);
            Method method2 = cls.getMethod("getUidTxBytes", cls2);
            int i7 = f46559i.getApplicationInfo().uid;
            if (i7 == -1) {
                return;
            }
            long jLongValue = ((Long) method.invoke(null, Integer.valueOf(i7))).longValue();
            long jLongValue2 = ((Long) method2.invoke(null, Integer.valueOf(i7))).longValue();
            if (jLongValue > 0 && jLongValue2 > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(f.H, jLongValue);
                jSONObject3.put(f.G, jLongValue2);
                jSONObject.put(g.d.a.f46369d, jSONObject3);
            }
            k.a(f46559i).a(str, jSONObject, k.a.NEWSESSION);
            x.a(f46559i);
            n.c(f46559i);
        } catch (Throwable unused) {
        }
    }
}
