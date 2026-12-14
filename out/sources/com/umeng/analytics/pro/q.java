package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.process.UMProcessDBHelper;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ReportPolicy;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.utils.JSONArraySortUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f46471a = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f46472l = "first_activate_time";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f46473m = "ana_is_f";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f46474n = "thtstart";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f46475o = "dstk_last_time";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f46476p = "dstk_cnt";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f46477q = "gkvc";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f46478r = "ekvc";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f46479t = "-1";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f46480x = "com.umeng.umcrash.UMCrashUtils";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static Class<?> f46481y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static Method f46482z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f46483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f46484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f46485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f46486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f46487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONArray f46488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f46489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f46490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f46491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f46492k;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f46493s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f46494u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f46495v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Object f46496w;

    public static class a {
        public static final int A = 8209;
        public static final int B = 8210;
        public static final int C = 8211;
        public static final int D = 8212;
        public static final int E = 8213;
        public static final int F = 8214;
        public static final int G = 8215;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f46497a = 4097;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f46498b = 4098;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f46499c = 4099;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f46500d = 4100;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f46501e = 4101;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f46502f = 4102;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f46503g = 4103;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f46504h = 4104;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f46505i = 4105;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f46506j = 4106;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f46507k = 4352;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f46508l = 4353;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f46509m = 4354;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f46510n = 4355;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f46511o = 4356;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f46512p = 4357;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f46513q = 4358;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f46514r = 8193;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f46515s = 8194;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final int f46516t = 8195;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final int f46517u = 8196;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f46518v = 8197;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f46519w = 8199;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f46520x = 8200;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int f46521y = 8201;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final int f46522z = 8208;
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final q f46523a = new q();

        private b() {
        }
    }

    static {
        h();
    }

    public static q a(Context context) {
        if (f46471a == null && context != null) {
            f46471a = context.getApplicationContext();
        }
        return b.f46523a;
    }

    private void e(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (2050 == jSONObject.getInt("__t")) {
                if (!a(this.f46492k, this.f46490i)) {
                    return;
                } else {
                    this.f46490i++;
                }
            } else if (2049 == jSONObject.getInt("__t")) {
                if (!a(this.f46492k, this.f46491j)) {
                    return;
                } else {
                    this.f46491j++;
                }
            }
            if (AnalyticsConfig.isRealTimeDebugMode()) {
                if (this.f46488g == null) {
                    this.f46488g = new JSONArray();
                }
                this.f46488g.put(jSONObject);
                k.a(f46471a).a(this.f46488g);
                this.f46488g = new JSONArray();
                return;
            }
            if (this.f46488g.length() >= this.f46487f) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>*** 超过10个事件，事件落库。");
                k.a(f46471a).a(this.f46488g);
                this.f46488g = new JSONArray();
            }
            if (this.f46492k == 0) {
                this.f46492k = System.currentTimeMillis();
            }
            this.f46488g.put(jSONObject);
        } catch (Throwable th) {
            MLog.e(th);
        }
    }

    private void f(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        try {
            if (!jSONObject.getJSONObject(com.umeng.commonsdk.statistics.b.a("header")).has(f.aH)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(com.umeng.commonsdk.statistics.b.a("analytics")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(com.umeng.commonsdk.statistics.b.a("analytics"))) != null && jSONObjectOptJSONObject.length() > 0 && jSONObjectOptJSONObject.has(f.f46310n)) {
                    k.a(f46471a).a(true, false);
                }
                k.a(f46471a).b();
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has(com.umeng.commonsdk.statistics.b.a("analytics"))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(com.umeng.commonsdk.statistics.b.a("analytics"));
                if (jSONObject2.has(f.f46310n) && (jSONObjectOptJSONObject2 = jSONObject2.getJSONArray(f.f46310n).optJSONObject(0)) != null) {
                    String strOptString = jSONObjectOptJSONObject2.optString("id");
                    if (!TextUtils.isEmpty(strOptString)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: really delete instant session data");
                        k.a(f46471a).b(strOptString);
                    }
                }
            }
            k.a(f46471a).b();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> removeAllInstantData: send INSTANT_SESSION_START_CONTINUE event because OVERSIZE.");
            Context context = f46471a;
            UMWorkDispatch.sendEvent(context, a.f46508l, CoreProtocol.getInstance(context), null);
        } catch (Exception unused) {
        }
    }

    private static void h() {
        try {
            Class<?> cls = Class.forName(f46480x);
            f46481y = cls;
            Method declaredMethod = cls.getDeclaredMethod("setPuidAndProvider", String.class, String.class);
            if (declaredMethod != null) {
                f46482z = declaredMethod;
            }
        } catch (Throwable unused) {
        }
    }

    private void i() {
        JSONObject jSONObjectB = b(UMEnvelopeBuild.maxDataSpace(f46471a));
        if (jSONObjectB == null || jSONObjectB.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) jSONObjectB.opt("header");
        JSONObject jSONObject2 = (JSONObject) jSONObjectB.opt("content");
        if (f46471a == null || jSONObject == null || jSONObject2 == null) {
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> constructInstantMessage: request build envelope.");
        JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(f46471a, jSONObject, jSONObject2);
        if (jSONObjectBuildEnvelopeWithExtHeader != null) {
            try {
                if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + jSONObjectBuildEnvelopeWithExtHeader.getInt("exception"));
                }
            } catch (Throwable unused) {
            }
            if (UMConfigure.isDebugLog()) {
                e(jSONObjectBuildEnvelopeWithExtHeader);
            }
            b((Object) jSONObjectBuildEnvelopeWithExtHeader);
        }
    }

    private void j() {
        JSONObject jSONObjectBuildEnvelopeWithExtHeader;
        JSONObject jSONObjectA = a(UMEnvelopeBuild.maxDataSpace(f46471a));
        if (jSONObjectA == null || jSONObjectA.length() < 1) {
            return;
        }
        JSONObject jSONObject = (JSONObject) jSONObjectA.opt("header");
        JSONObject jSONObject2 = (JSONObject) jSONObjectA.opt("content");
        Context context = f46471a;
        if (context == null || jSONObject == null || jSONObject2 == null || (jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(context, jSONObject, jSONObject2)) == null) {
            return;
        }
        try {
            if (jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "Build envelope error code: " + jSONObjectBuildEnvelopeWithExtHeader.getInt("exception"));
            }
        } catch (Throwable unused) {
        }
        if (UMConfigure.isDebugLog()) {
            d(jSONObjectBuildEnvelopeWithExtHeader);
        }
        a((Object) jSONObjectBuildEnvelopeWithExtHeader);
    }

    private JSONObject k() {
        JSONObject jSONObjectL = l();
        if (jSONObjectL != null) {
            try {
                jSONObjectL.put("st", "1");
            } catch (Throwable unused) {
            }
        }
        return jSONObjectL;
    }

    private JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (AnalyticsConfig.mWrapperType != null && AnalyticsConfig.mWrapperVersion != null) {
                jSONObject.put(com.umeng.commonsdk.statistics.b.a("wrapper_version"), AnalyticsConfig.mWrapperVersion);
                jSONObject.put(com.umeng.commonsdk.statistics.b.a("wrapper_type"), AnalyticsConfig.mWrapperType);
            }
            int verticalType = AnalyticsConfig.getVerticalType(f46471a);
            jSONObject.put(com.umeng.commonsdk.statistics.b.a(f.f46305i), verticalType);
            String str = "9.7.4.1+000";
            if (verticalType == 1) {
                String gameSdkVersion = AnalyticsConfig.getGameSdkVersion(f46471a);
                if (!TextUtils.isEmpty(gameSdkVersion)) {
                    str = gameSdkVersion;
                }
                jSONObject.put(com.umeng.commonsdk.statistics.b.a("sdk_version"), str);
            } else {
                jSONObject.put(com.umeng.commonsdk.statistics.b.a("sdk_version"), "9.7.4.1+000");
            }
            String strMD5 = HelperUtils.MD5(AnalyticsConfig.getSecretKey(f46471a));
            if (!TextUtils.isEmpty(strMD5)) {
                jSONObject.put(com.umeng.commonsdk.statistics.b.a("secret"), strMD5);
            }
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(f46471a, "pr_ve", null);
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f46471a);
            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(f46471a, f.at, "");
            if (!TextUtils.isEmpty(strImprintProperty2)) {
                if (AnalyticsConfig.CLEAR_EKV_BL) {
                    jSONObject.put(com.umeng.commonsdk.statistics.b.a(f.av), "");
                } else {
                    jSONObject.put(com.umeng.commonsdk.statistics.b.a(f.av), strImprintProperty2);
                }
            }
            String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(f46471a, f.au, "");
            if (!TextUtils.isEmpty(strImprintProperty3)) {
                if (AnalyticsConfig.CLEAR_EKV_WL) {
                    jSONObject.put(com.umeng.commonsdk.statistics.b.a(f.aw), "");
                } else {
                    jSONObject.put(com.umeng.commonsdk.statistics.b.a(f.aw), strImprintProperty3);
                }
            }
            jSONObject.put(com.umeng.commonsdk.statistics.b.a(f.an), "1.0.0");
            if (s()) {
                jSONObject.put(com.umeng.commonsdk.statistics.b.a("atm"), "1");
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putLong(f46473m, 0L).commit();
                }
            }
            jSONObject.put(com.umeng.commonsdk.statistics.b.a(f.f46308l), m());
            jSONObject.put(com.umeng.commonsdk.statistics.b.a(f.f46309m), n());
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("vers_name", "");
                if (!TextUtils.isEmpty(string)) {
                    String str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (TextUtils.isEmpty(strImprintProperty)) {
                        jSONObject.put(com.umeng.commonsdk.statistics.b.a(f.f46308l), sharedPreferences.getString("vers_pre_version", "0"));
                        jSONObject.put(com.umeng.commonsdk.statistics.b.a(f.f46309m), sharedPreferences.getString("vers_date", str2));
                    }
                    sharedPreferences.edit().putString("pre_version", string).putString("cur_version", DeviceConfig.getAppVersionName(f46471a)).putString("pre_date", str2).remove("vers_name").remove("vers_code").remove("vers_date").remove("vers_pre_version").commit();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    private String m() {
        String string = "0";
        String strImprintProperty = null;
        try {
            strImprintProperty = UMEnvelopeBuild.imprintProperty(f46471a, "pr_ve", null);
            if (!TextUtils.isEmpty(strImprintProperty)) {
                string = strImprintProperty;
            } else {
                if (!TextUtils.isEmpty(this.f46485d)) {
                    return this.f46485d;
                }
                if (this.f46484c == null) {
                    this.f46484c = PreferenceWrapper.getDefault(f46471a);
                }
                String string2 = this.f46484c.getString("pre_version", "");
                String appVersionName = DeviceConfig.getAppVersionName(f46471a);
                if (TextUtils.isEmpty(string2)) {
                    this.f46484c.edit().putString("pre_version", "0").putString("cur_version", appVersionName).commit();
                } else {
                    string = this.f46484c.getString("cur_version", "");
                    if (appVersionName.equals(string)) {
                        string = string2;
                    } else {
                        this.f46484c.edit().putString("pre_version", string).putString("cur_version", appVersionName).commit();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.f46485d = string;
        return string;
    }

    private String n() {
        String strImprintProperty = null;
        try {
            strImprintProperty = UMEnvelopeBuild.imprintProperty(f46471a, "ud_da", null);
            if (TextUtils.isEmpty(strImprintProperty)) {
                if (!TextUtils.isEmpty(this.f46486e)) {
                    return this.f46486e;
                }
                if (this.f46484c == null) {
                    this.f46484c = PreferenceWrapper.getDefault(f46471a);
                }
                String string = this.f46484c.getString("pre_date", "");
                if (TextUtils.isEmpty(string)) {
                    string = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    this.f46484c.edit().putString("pre_date", string).commit();
                } else {
                    String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
                    if (!string.equals(str)) {
                        this.f46484c.edit().putString("pre_date", str).commit();
                        strImprintProperty = str;
                    }
                }
                strImprintProperty = string;
            }
        } catch (Throwable unused) {
        }
        this.f46486e = strImprintProperty;
        return strImprintProperty;
    }

    private void o() {
        try {
            this.f46490i = 0;
            this.f46491j = 0;
            this.f46492k = System.currentTimeMillis();
            PreferenceWrapper.getDefault(f46471a).edit().putLong(f46475o, System.currentTimeMillis()).putInt(f46476p, 0).commit();
        } catch (Throwable unused) {
        }
    }

    private boolean p() {
        try {
            if (!TextUtils.isEmpty(w.a().b())) {
                b(f46471a);
            }
            if (this.f46488g.length() <= 0) {
                return false;
            }
            for (int i7 = 0; i7 < this.f46488g.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = this.f46488g.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                    String strOptString = jSONObjectOptJSONObject.optString("__i");
                    if (TextUtils.isEmpty(strOptString) || f46479t.equals(strOptString)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    private void q() {
        if (this.f46488g.length() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (int i7 = 0; i7 < this.f46488g.length(); i7++) {
                try {
                    JSONObject jSONObject = this.f46488g.getJSONObject(i7);
                    if (jSONObject == null || jSONObject.length() <= 0) {
                        jSONArray.put(jSONObject);
                    } else {
                        String strOptString = jSONObject.optString("__i");
                        boolean zIsEmpty = TextUtils.isEmpty(strOptString);
                        String str = f46479t;
                        if (zIsEmpty || f46479t.equals(strOptString)) {
                            String strB = w.a().b();
                            if (!TextUtils.isEmpty(strB)) {
                                str = strB;
                            }
                            jSONObject.put("__i", str);
                        }
                        jSONArray.put(jSONObject);
                    }
                } catch (Throwable unused) {
                }
            }
            this.f46488g = jSONArray;
        }
    }

    private void r() {
        Context context;
        SharedPreferences sharedPreferences;
        try {
            if (!s() || (context = f46471a) == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null || sharedPreferences.getLong(f46472l, 0L) != 0) {
                return;
            }
            sharedPreferences.edit().putLong(f46472l, System.currentTimeMillis()).commit();
        } catch (Throwable unused) {
        }
    }

    private boolean s() {
        SharedPreferences sharedPreferences;
        try {
            Context context = f46471a;
            return (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null || sharedPreferences.getLong(f46473m, -1L) == 0) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void b() {
    }

    public void c() {
        b(f46471a);
        d();
        a(true);
    }

    public void d() {
        try {
            if (this.f46488g.length() > 0) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>*** flushMemoryData: 事件落库。");
                k.a(f46471a).a(this.f46488g);
                this.f46488g = new JSONArray();
            }
            PreferenceWrapper.getDefault(f46471a).edit().putLong(f46474n, this.f46492k).putInt(f46477q, this.f46490i).putInt(f46478r, this.f46491j).commit();
        } catch (Throwable unused) {
        }
    }

    private q() {
        this.f46483b = null;
        this.f46484c = null;
        this.f46485d = null;
        this.f46486e = null;
        this.f46487f = 10;
        this.f46488g = new JSONArray();
        this.f46489h = 5000;
        this.f46490i = 0;
        this.f46491j = 0;
        this.f46492k = 0L;
        this.f46493s = 28800000L;
        this.f46494u = false;
        this.f46495v = false;
        this.f46496w = new Object();
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f46471a);
            this.f46492k = sharedPreferences.getLong(f46474n, 0L);
            this.f46490i = sharedPreferences.getInt(f46477q, 0);
            this.f46491j = sharedPreferences.getInt(f46478r, 0);
            this.f46483b = new c();
        } catch (Throwable unused) {
        }
    }

    private void b(JSONObject jSONObject) {
        JSONObject jSONObjectF;
        if (k.a(UMGlobalContext.getAppContext(f46471a)).c() || (jSONObjectF = k.a(UMGlobalContext.getAppContext(f46471a)).f()) == null) {
            return;
        }
        String strOptString = jSONObjectF.optString("__av");
        String strOptString2 = jSONObjectF.optString("__vc");
        try {
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject.put(com.umeng.commonsdk.statistics.b.a("app_version"), UMUtils.getAppVersionName(f46471a));
            } else {
                jSONObject.put(com.umeng.commonsdk.statistics.b.a("app_version"), strOptString);
            }
            if (TextUtils.isEmpty(strOptString2)) {
                jSONObject.put(com.umeng.commonsdk.statistics.b.a("version_code"), UMUtils.getAppVersionCode(f46471a));
            } else {
                jSONObject.put(com.umeng.commonsdk.statistics.b.a("version_code"), strOptString2);
            }
        } catch (Throwable unused) {
        }
    }

    private void g(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (jSONObject.getJSONObject(com.umeng.commonsdk.statistics.b.a("header")).has(f.aH)) {
                if (jSONObject.has("content")) {
                    jSONObject = jSONObject.getJSONObject("content");
                }
                if (jSONObject.has(com.umeng.commonsdk.statistics.b.a("analytics"))) {
                    if (!jSONObject.getJSONObject(com.umeng.commonsdk.statistics.b.a("analytics")).has(f.f46310n)) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Error, Should not go to this branch.");
                        return;
                    }
                    k.a(f46471a).i();
                    k.a(f46471a).h();
                    k.a(f46471a).b(true, false);
                    k.a(f46471a).a();
                    return;
                }
                return;
            }
            if (jSONObject.has("content")) {
                jSONObject = jSONObject.getJSONObject("content");
            }
            if (jSONObject.has(com.umeng.commonsdk.statistics.b.a("analytics")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(com.umeng.commonsdk.statistics.b.a("analytics"))) != null && jSONObjectOptJSONObject.length() > 0) {
                if (jSONObjectOptJSONObject.has(f.f46310n)) {
                    k.a(f46471a).b(true, false);
                }
                if (jSONObjectOptJSONObject.has("ekv") || jSONObjectOptJSONObject.has(f.Z)) {
                    k.a(f46471a).h();
                }
                if (jSONObjectOptJSONObject.has("error")) {
                    k.a(f46471a).i();
                }
            }
            k.a(f46471a).a();
        } catch (Exception unused) {
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ReportPolicy.ReportStrategy f46524a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f46525b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f46526c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f46527d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f46528e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ABTest f46529f;

        public c() {
            this.f46529f = null;
            this.f46529f = ABTest.getService(q.f46471a);
        }

        public void a() {
            try {
                int[] iArrA = a(-1, -1);
                this.f46525b = iArrA[0];
                this.f46526c = iArrA[1];
            } catch (Throwable unused) {
            }
        }

        protected void b() {
            int iA;
            Defcon service = Defcon.getService(q.f46471a);
            if (service.isOpen()) {
                ReportPolicy.ReportStrategy reportStrategy = this.f46524a;
                this.f46524a = ((reportStrategy instanceof ReportPolicy.DefconPolicy) && reportStrategy.isValid()) ? this.f46524a : new ReportPolicy.DefconPolicy(StatTracer.getInstance(q.f46471a), service);
            } else {
                boolean z6 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(q.f46471a, "integrated_test", q.f46479t)).intValue() == 1;
                if (UMConfigure.isDebugLog() && z6 && !MLog.DEBUG) {
                    UMLog.mutlInfo(l.K, 3, "\\|", null, null);
                }
                if (MLog.DEBUG && z6) {
                    this.f46524a = new ReportPolicy.DebugPolicy(StatTracer.getInstance(q.f46471a));
                } else if (this.f46529f.isInTest() && "RPT".equals(this.f46529f.getTestName())) {
                    if (this.f46529f.getTestPolicy() != 6) {
                        iA = 0;
                    } else if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(q.f46471a, "test_report_interval", q.f46479t)).intValue() != -1) {
                        iA = a(90000);
                    } else {
                        iA = this.f46526c;
                        if (iA <= 0) {
                            iA = this.f46528e;
                        }
                    }
                    this.f46524a = b(this.f46529f.getTestPolicy(), iA);
                } else {
                    int i7 = this.f46527d;
                    int i8 = this.f46528e;
                    int i9 = this.f46525b;
                    if (i9 != -1) {
                        i8 = this.f46526c;
                        i7 = i9;
                    }
                    this.f46524a = b(i7, i8);
                }
            }
            if (UMConfigure.isDebugLog()) {
                try {
                    ReportPolicy.ReportStrategy reportStrategy2 = this.f46524a;
                    if (reportStrategy2 instanceof ReportPolicy.ReportAtLaunch) {
                        UMLog.mutlInfo(l.I, 3, "", null, null);
                    } else if (reportStrategy2 instanceof ReportPolicy.ReportByInterval) {
                        UMLog.mutlInfo(l.J, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportByInterval) reportStrategy2).getReportInterval() / 1000)});
                    } else if (reportStrategy2 instanceof ReportPolicy.DebugPolicy) {
                        UMLog.mutlInfo(l.L, 3, "", null, null);
                    } else if (reportStrategy2 instanceof ReportPolicy.ReportQuasiRealtime) {
                        UMLog.mutlInfo(l.M, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy.ReportQuasiRealtime) reportStrategy2).getReportInterval() / 1000)});
                    } else {
                        boolean z7 = reportStrategy2 instanceof ReportPolicy.DefconPolicy;
                    }
                } catch (Throwable unused) {
                }
            }
        }

        public ReportPolicy.ReportStrategy c() {
            b();
            return this.f46524a;
        }

        public int[] a(int i7, int i8) {
            int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(q.f46471a, "report_policy", q.f46479t)).intValue();
            int iIntValue2 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(q.f46471a, "report_interval", q.f46479t)).intValue();
            if (iIntValue == -1 || !ReportPolicy.isValid(iIntValue)) {
                return new int[]{i7, i8};
            }
            if (6 == iIntValue) {
                if (iIntValue2 == -1 || iIntValue2 < 90 || iIntValue2 > 86400) {
                    iIntValue2 = 90;
                }
                return new int[]{iIntValue, iIntValue2 * 1000};
            }
            if (11 == iIntValue) {
                if (iIntValue2 == -1 || iIntValue2 < 15 || iIntValue2 > 3600) {
                    iIntValue2 = 15;
                }
                return new int[]{iIntValue, iIntValue2 * 1000};
            }
            return new int[]{i7, i8};
        }

        public int a(int i7) {
            int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(q.f46471a, "test_report_interval", q.f46479t)).intValue();
            return (iIntValue == -1 || iIntValue < 90 || iIntValue > 86400) ? i7 : iIntValue * 1000;
        }

        private ReportPolicy.ReportStrategy b(int i7, int i8) {
            if (i7 == 0) {
                ReportPolicy.ReportStrategy reportStrategy = this.f46524a;
                return reportStrategy instanceof ReportPolicy.ReportRealtime ? reportStrategy : new ReportPolicy.ReportRealtime();
            }
            if (i7 == 1) {
                ReportPolicy.ReportStrategy reportStrategy2 = this.f46524a;
                return reportStrategy2 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy2 : new ReportPolicy.ReportAtLaunch();
            }
            if (i7 == 4) {
                ReportPolicy.ReportStrategy reportStrategy3 = this.f46524a;
                return reportStrategy3 instanceof ReportPolicy.ReportDaily ? reportStrategy3 : new ReportPolicy.ReportDaily(StatTracer.getInstance(q.f46471a));
            }
            if (i7 == 5) {
                ReportPolicy.ReportStrategy reportStrategy4 = this.f46524a;
                return reportStrategy4 instanceof ReportPolicy.ReportWifiOnly ? reportStrategy4 : new ReportPolicy.ReportWifiOnly(q.f46471a);
            }
            if (i7 == 6) {
                ReportPolicy.ReportStrategy reportStrategy5 = this.f46524a;
                if (reportStrategy5 instanceof ReportPolicy.ReportByInterval) {
                    ((ReportPolicy.ReportByInterval) reportStrategy5).setReportInterval(i8);
                    return reportStrategy5;
                }
                return new ReportPolicy.ReportByInterval(StatTracer.getInstance(q.f46471a), i8);
            }
            if (i7 == 8) {
                ReportPolicy.ReportStrategy reportStrategy6 = this.f46524a;
                return reportStrategy6 instanceof ReportPolicy.SmartPolicy ? reportStrategy6 : new ReportPolicy.SmartPolicy(StatTracer.getInstance(q.f46471a));
            }
            if (i7 != 11) {
                ReportPolicy.ReportStrategy reportStrategy7 = this.f46524a;
                return reportStrategy7 instanceof ReportPolicy.ReportAtLaunch ? reportStrategy7 : new ReportPolicy.ReportAtLaunch();
            }
            ReportPolicy.ReportStrategy reportStrategy8 = this.f46524a;
            if (reportStrategy8 instanceof ReportPolicy.ReportQuasiRealtime) {
                ((ReportPolicy.ReportQuasiRealtime) reportStrategy8).setReportInterval(i8);
                return reportStrategy8;
            }
            ReportPolicy.ReportQuasiRealtime reportQuasiRealtime = new ReportPolicy.ReportQuasiRealtime();
            reportQuasiRealtime.setReportInterval(i8);
            return reportQuasiRealtime;
        }
    }

    private void c(JSONObject jSONObject) {
        try {
            if (!k.a(f46471a).e()) {
                JSONObject jSONObjectG = k.a(f46471a).g();
                if (jSONObjectG != null) {
                    String strOptString = jSONObjectG.optString("__av");
                    String strOptString2 = jSONObjectG.optString("__vc");
                    if (TextUtils.isEmpty(strOptString)) {
                        jSONObject.put(com.umeng.commonsdk.statistics.b.a("app_version"), UMUtils.getAppVersionName(f46471a));
                    } else {
                        jSONObject.put(com.umeng.commonsdk.statistics.b.a("app_version"), strOptString);
                    }
                    if (TextUtils.isEmpty(strOptString2)) {
                        jSONObject.put(com.umeng.commonsdk.statistics.b.a("version_code"), UMUtils.getAppVersionCode(f46471a));
                        return;
                    } else {
                        jSONObject.put(com.umeng.commonsdk.statistics.b.a("version_code"), strOptString2);
                        return;
                    }
                }
                return;
            }
            jSONObject.put(com.umeng.commonsdk.statistics.b.a("app_version"), UMUtils.getAppVersionName(f46471a));
            jSONObject.put(com.umeng.commonsdk.statistics.b.a("version_code"), UMUtils.getAppVersionCode(f46471a));
        } catch (Throwable unused) {
        }
    }

    public void a() {
        if (f46471a != null) {
            synchronized (this.f46496w) {
                try {
                    if (this.f46494u) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> network is now available, rebuild instant session data packet.");
                        Context context = f46471a;
                        UMWorkDispatch.sendEvent(context, a.f46508l, CoreProtocol.getInstance(context), null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (this.f46496w) {
                try {
                    if (this.f46495v) {
                        Context context2 = f46471a;
                        UMWorkDispatch.sendEvent(context2, a.f46509m, CoreProtocol.getInstance(context2), null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, Object> f46530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f46531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f46532c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f46533d;

        private d() {
            this.f46530a = null;
            this.f46531b = null;
            this.f46532c = null;
            this.f46533d = 0L;
        }

        public Map<String, Object> a() {
            return this.f46530a;
        }

        public String b() {
            return this.f46532c;
        }

        public String c() {
            return this.f46531b;
        }

        public long d() {
            return this.f46533d;
        }

        public d(String str, Map<String, Object> map, String str2, long j7) {
            this.f46530a = map;
            this.f46531b = str;
            this.f46533d = j7;
            this.f46532c = str2;
        }
    }

    private void h(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has("__ii")) {
                return;
            }
            String strOptString = jSONObject.optString("__ii");
            jSONObject.remove("__ii");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            k.a(f46471a).a(strOptString, obj.toString(), 2);
        } catch (Throwable unused) {
        }
    }

    private void d(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(com.umeng.commonsdk.statistics.b.a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(com.umeng.commonsdk.statistics.b.a("analytics"));
                if (jSONObject4.has("ekv")) {
                    jSONObject3.put("ekv", jSONObject4.getJSONArray("ekv"));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.d("[埋点验证模式]事件:" + jSONObject3.toString());
                        } else {
                            MLog.d("事件:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(f.Z)) {
                    jSONObject3.put(f.Z, jSONObject4.getJSONArray(f.Z));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.d("[埋点验证模式]游戏事件:" + jSONObject3.toString());
                        } else {
                            MLog.d("游戏事件:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has("error")) {
                    jSONObject3.put("error", jSONObject4.getJSONArray("error"));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.d("[埋点验证模式]错误:" + jSONObject3.toString());
                        } else {
                            MLog.d("错误:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(f.f46310n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(f.f46310n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i7);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            if (jSONObject5.has(f.f46317u)) {
                                jSONObject5.remove(f.f46317u);
                            }
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(f.f46310n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.d("[埋点验证模式]会话:" + jSONObject3.toString());
                        } else {
                            MLog.d("会话:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(f.I)) {
                    jSONObject3.put(f.I, jSONObject4.getJSONObject(f.I));
                }
                if (jSONObject4.has(f.L)) {
                    jSONObject3.put(f.L, jSONObject4.getJSONObject(f.L));
                    if (jSONObject3.length() > 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                            MLog.d("[埋点验证模式]账号:" + jSONObject3.toString());
                        } else {
                            MLog.d("账号:" + jSONObject3.toString());
                        }
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has("dplus")) {
                jSONObject3.put("dplus", jSONObject.getJSONObject("dplus"));
            }
            if (jSONObject.has(com.umeng.commonsdk.statistics.b.a("header")) && (jSONObject2 = jSONObject.getJSONObject(com.umeng.commonsdk.statistics.b.a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(com.umeng.commonsdk.statistics.b.a("sdk_version")));
                }
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(com.umeng.commonsdk.statistics.b.a("device_id")));
                }
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(com.umeng.commonsdk.statistics.b.a("device_model")));
                }
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("version_code"))) {
                    jSONObject3.put(WiseOpenHianalyticsData.UNION_VERSION, jSONObject2.getInt(com.umeng.commonsdk.statistics.b.a("version_code")));
                }
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(com.umeng.commonsdk.statistics.b.a("appkey")));
                }
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(com.umeng.commonsdk.statistics.b.a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.d("基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th) {
            MLog.e(th);
        }
    }

    public JSONObject b(long j7) {
        if (TextUtils.isEmpty(aa.a().d(UMGlobalContext.getAppContext(f46471a)))) {
            return null;
        }
        JSONObject jSONObjectB = k.a(UMGlobalContext.getAppContext(f46471a)).b(false);
        String[] strArrA = com.umeng.analytics.c.a(f46471a);
        if (strArrA != null && !TextUtils.isEmpty(strArrA[0]) && !TextUtils.isEmpty(strArrA[1])) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(f.M, strArrA[0]);
                jSONObject.put(f.N, strArrA[1]);
                if (jSONObject.length() > 0) {
                    jSONObjectB.put(f.L, jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
        int iA = t.a().a(f46471a);
        if (jSONObjectB.length() == 1 && jSONObjectB.optJSONObject(f.L) != null && iA != 3) {
            return null;
        }
        t.a().b(jSONObjectB, f46471a);
        if (jSONObjectB.length() <= 0 && iA != 3) {
            return null;
        }
        JSONObject jSONObjectK = k();
        if (jSONObjectK != null) {
            b(jSONObjectK);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (iA == 3) {
                jSONObject3.put("analytics", new JSONObject());
            } else if (jSONObjectB.length() > 0) {
                jSONObject3.put("analytics", jSONObjectB);
            }
            if (jSONObjectK != null && jSONObjectK.length() > 0) {
                jSONObject2.put("header", jSONObjectK);
            }
            if (jSONObject3.length() > 0) {
                jSONObject2.put("content", jSONObject3);
            }
            return b(jSONObject2, j7);
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    private boolean c(boolean z6) {
        if (s() || AnalyticsConfig.isRealTimeDebugMode()) {
            return true;
        }
        if (this.f46483b == null) {
            this.f46483b = new c();
        }
        this.f46483b.a();
        ReportPolicy.ReportStrategy reportStrategyC = this.f46483b.c();
        boolean zShouldSendMessage = reportStrategyC.shouldSendMessage(z6);
        if (zShouldSendMessage) {
            if (((reportStrategyC instanceof ReportPolicy.ReportByInterval) || (reportStrategyC instanceof ReportPolicy.DebugPolicy) || (reportStrategyC instanceof ReportPolicy.ReportQuasiRealtime)) && p()) {
                d();
            }
            if ((reportStrategyC instanceof ReportPolicy.DefconPolicy) && p()) {
                d();
            }
            if (UMConfigure.isDebugLog()) {
                MLog.d("数据发送策略 : " + reportStrategyC.getClass().getSimpleName());
            }
        }
        return zShouldSendMessage;
    }

    private void a(String str, String str2) {
        Method method;
        Class<?> cls = f46481y;
        if (cls == null || (method = f46482z) == null) {
            return;
        }
        try {
            method.invoke(cls, str, str2);
        } catch (Throwable unused) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> reflect call setPuidAndProvider method of crash lib failed.");
        }
    }

    private void e(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.length() <= 0) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has(com.umeng.commonsdk.statistics.b.a("analytics"))) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(com.umeng.commonsdk.statistics.b.a("analytics"));
                if (jSONObject4.has(f.f46310n)) {
                    JSONArray jSONArray = jSONObject4.getJSONArray(f.f46310n);
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                        JSONObject jSONObject5 = jSONArray.getJSONObject(i7);
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            jSONArray2.put(jSONObject5);
                        }
                    }
                    jSONObject3.put(f.f46310n, jSONArray2);
                    if (jSONObject3.length() > 0) {
                        MLog.d("本次启动会话:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
                if (jSONObject4.has(f.L)) {
                    jSONObject3.put(f.L, jSONObject4.getJSONObject(f.L));
                    if (jSONObject3.length() > 0) {
                        MLog.d("本次启动账号:" + jSONObject3.toString());
                        jSONObject3 = new JSONObject();
                    }
                }
            }
            if (jSONObject.has(com.umeng.commonsdk.statistics.b.a("header")) && jSONObject.has(com.umeng.commonsdk.statistics.b.a("header")) && (jSONObject2 = jSONObject.getJSONObject(com.umeng.commonsdk.statistics.b.a("header"))) != null && jSONObject2.length() > 0) {
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("sdk_version"))) {
                    jSONObject3.put("sdk_version", jSONObject2.getString(com.umeng.commonsdk.statistics.b.a("sdk_version")));
                }
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("device_id"))) {
                    jSONObject3.put("device_id", jSONObject2.getString(com.umeng.commonsdk.statistics.b.a("device_id")));
                }
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("device_model"))) {
                    jSONObject3.put("device_model", jSONObject2.getString(com.umeng.commonsdk.statistics.b.a("device_model")));
                }
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("version_code"))) {
                    jSONObject3.put(WiseOpenHianalyticsData.UNION_VERSION, jSONObject2.getInt(com.umeng.commonsdk.statistics.b.a("version_code")));
                }
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("appkey"))) {
                    jSONObject3.put("appkey", jSONObject2.getString(com.umeng.commonsdk.statistics.b.a("appkey")));
                }
                if (jSONObject2.has(com.umeng.commonsdk.statistics.b.a("channel"))) {
                    jSONObject3.put("channel", jSONObject2.getString(com.umeng.commonsdk.statistics.b.a("channel")));
                }
                if (jSONObject3.length() > 0) {
                    MLog.d("本次启动基础信息:" + jSONObject3.toString());
                    jSONObject3 = new JSONObject();
                }
            }
            jSONObject3.length();
        } catch (Throwable th) {
            MLog.e(th);
        }
    }

    public void a(Object obj, int i7) {
        if (com.umeng.commonsdk.utils.c.a()) {
            if (i7 != 4357) {
                return;
            }
            try {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> clean db in silent mode.");
                j.a(f46471a);
                com.umeng.commonsdk.utils.c.c(f46471a);
            } catch (Throwable unused) {
            }
        }
        if (AnalyticsConfig.enable) {
            try {
                if (i7 != 4358) {
                    switch (i7) {
                        case 4097:
                            if (UMUtils.isMainProgress(f46471a)) {
                                if (obj != null) {
                                    e(obj);
                                }
                                if (f46479t.equals(((JSONObject) obj).optString("__i"))) {
                                    return;
                                }
                                a(false);
                                return;
                            }
                            UMProcessDBHelper.getInstance(f46471a).insertEventsInSubProcess(UMFrUtils.getSubProcessName(f46471a), new JSONArray().put(obj));
                            return;
                        case 4098:
                            if (obj != null) {
                                e(obj);
                            }
                            if (f46479t.equals(((JSONObject) obj).optString("__i"))) {
                                return;
                            }
                            a(false);
                            return;
                        case 4099:
                            x.a(f46471a);
                            return;
                        case a.f46500d /* 4100 */:
                            n.c(f46471a);
                            return;
                        case a.f46501e /* 4101 */:
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNIN");
                            a((Object) null, true);
                            g(obj);
                            return;
                        case a.f46502f /* 4102 */:
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_SIGNOFF");
                            a((Object) null, true);
                            f(obj);
                            return;
                        case a.f46503g /* 4103 */:
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> START_SESSION");
                            w.a().a(f46471a, obj);
                            synchronized (this.f46496w) {
                                this.f46495v = true;
                                break;
                            }
                            return;
                        case a.f46504h /* 4104 */:
                            w.a().c(f46471a, obj);
                            return;
                        case a.f46505i /* 4105 */:
                            d();
                            return;
                        case a.f46506j /* 4106 */:
                            h(obj);
                            return;
                        default:
                            switch (i7) {
                                case a.f46507k /* 4352 */:
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> INSTANT_SESSION_START");
                                    w.a().b(f46471a, obj);
                                    synchronized (this.f46496w) {
                                        this.f46494u = true;
                                        break;
                                    }
                                    return;
                                case a.f46508l /* 4353 */:
                                    a(obj, true);
                                    return;
                                case a.f46509m /* 4354 */:
                                    c();
                                    return;
                                case a.f46510n /* 4355 */:
                                    if (!UMUtils.isMainProgress(f46471a)) {
                                        UMProcessDBHelper.getInstance(f46471a).insertEventsInSubProcess(UMFrUtils.getSubProcessName(f46471a), new JSONArray().put(obj));
                                        return;
                                    } else {
                                        if (obj != null) {
                                            e(obj);
                                            d();
                                            return;
                                        }
                                        return;
                                    }
                                case a.f46511o /* 4356 */:
                                    if (obj == null || f46481y == null || f46482z == null) {
                                        return;
                                    }
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> PROFILE_CHANGE_NOTIFY");
                                    String string = "";
                                    String string2 = "";
                                    if (obj instanceof JSONObject) {
                                        JSONObject jSONObject = (JSONObject) obj;
                                        if (jSONObject.has("uid") && jSONObject.has(f.M)) {
                                            string = jSONObject.getString(f.M);
                                            string2 = jSONObject.getString("uid");
                                        }
                                        a(string2, string);
                                        return;
                                    }
                                    return;
                                default:
                                    switch (i7) {
                                        case a.f46516t /* 8195 */:
                                            com.umeng.analytics.b.a().a(obj);
                                            return;
                                        case a.f46517u /* 8196 */:
                                            com.umeng.analytics.b.a().m();
                                            return;
                                        case a.f46518v /* 8197 */:
                                            com.umeng.analytics.b.a().k();
                                            return;
                                        default:
                                            switch (i7) {
                                                case a.f46519w /* 8199 */:
                                                case a.f46520x /* 8200 */:
                                                    com.umeng.analytics.b.a().b(obj);
                                                    return;
                                                case a.f46521y /* 8201 */:
                                                    com.umeng.analytics.b.a().b((Object) null);
                                                    return;
                                                default:
                                                    switch (i7) {
                                                        case a.f46522z /* 8208 */:
                                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> receive DELAY_BUILD_ENVELOPE event.");
                                                            Context context = f46471a;
                                                            UMWorkDispatch.sendEvent(context, a.A, CoreProtocol.getInstance(context), null);
                                                            Context context2 = f46471a;
                                                            UMWorkDispatch.sendEvent(context2, a.f46509m, CoreProtocol.getInstance(context2), null);
                                                            return;
                                                        case a.A /* 8209 */:
                                                            a(obj, false);
                                                            return;
                                                        case a.B /* 8210 */:
                                                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> recv BUILD_ENVELOPE_IMMEDIATELY.");
                                                            if (!UMUtils.isMainProgress(f46471a) || (this.f46483b.c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                                                                return;
                                                            }
                                                            a(true);
                                                            return;
                                                        default:
                                                            switch (i7) {
                                                                case a.E /* 8213 */:
                                                                    if (FieldManager.allow(com.umeng.commonsdk.utils.d.E)) {
                                                                        if (DeviceConfig.getGlobleActivity(f46471a) != null) {
                                                                            w.b(f46471a);
                                                                        }
                                                                        Context context3 = f46471a;
                                                                        UMWorkDispatch.sendEventEx(context3, a.E, CoreProtocol.getInstance(context3), null, 5000L);
                                                                        return;
                                                                    }
                                                                    return;
                                                                case a.F /* 8214 */:
                                                                    if (obj != null && (obj instanceof JSONObject)) {
                                                                        String strOptString = ((JSONObject) obj).optString(AnalyticsConfig.RTD_START_TIME);
                                                                        String strOptString2 = ((JSONObject) obj).optString("period");
                                                                        String strOptString3 = ((JSONObject) obj).optString(AnalyticsConfig.DEBUG_KEY);
                                                                        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
                                                                            return;
                                                                        }
                                                                        Context context4 = f46471a;
                                                                        String str = AnalyticsConfig.RTD_SP_FILE;
                                                                        com.umeng.common.b.a(context4, str, AnalyticsConfig.RTD_START_TIME, strOptString);
                                                                        com.umeng.common.b.a(f46471a, str, "period", strOptString2);
                                                                        com.umeng.common.b.a(f46471a, str, AnalyticsConfig.DEBUG_KEY, strOptString3);
                                                                        return;
                                                                    }
                                                                    return;
                                                                case a.G /* 8215 */:
                                                                    com.umeng.common.b.a(f46471a, AnalyticsConfig.RTD_SP_FILE);
                                                                    return;
                                                                default:
                                                                    return;
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
                }
                if (obj != null && (obj instanceof JSONObject)) {
                    String strOptString4 = ((JSONObject) obj).optString(f.S);
                    Object objOpt = ((JSONObject) obj).opt(f.T);
                    if (TextUtils.isEmpty(strOptString4)) {
                        return;
                    }
                    String[] strArrA = com.umeng.analytics.c.a(f46471a);
                    if (strArrA != null && !TextUtils.isEmpty(strArrA[0]) && !TextUtils.isEmpty(strArrA[1])) {
                        if (f.O.equals(strOptString4)) {
                            com.umeng.analytics.c.a((String) objOpt);
                            return;
                        } else if (f.P.equals(strOptString4)) {
                            com.umeng.analytics.c.b((String) objOpt);
                            return;
                        } else {
                            com.umeng.analytics.c.a(strOptString4, objOpt);
                            return;
                        }
                    }
                    MLog.e("Please call MobclickAgent.onProfileSignIn() function before set user profile property.");
                }
            } catch (Throwable unused2) {
            }
        }
    }

    private void g(Object obj) {
        try {
            b(f46471a);
            d();
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                String string = jSONObject.getString(f.M);
                String string2 = jSONObject.getString("uid");
                long j7 = jSONObject.getLong("ts");
                String[] strArrA = com.umeng.analytics.c.a(f46471a);
                if (strArrA != null && string.equals(strArrA[0]) && string2.equals(strArrA[1])) {
                    return;
                }
                w.a().a(f46471a, j7);
                String strC = aa.a().c(f46471a);
                boolean zB = w.a().b(f46471a, j7, false);
                com.umeng.analytics.c.a(f46471a, string, string2);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + strC);
                w.a().a(f46471a, j7, true);
                if (zB) {
                    w.a().b(f46471a, j7);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public long f() {
        SharedPreferences sharedPreferences;
        long jCurrentTimeMillis = 0;
        try {
            Context context = f46471a;
            if (context == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return 0L;
            }
            long j7 = sharedPreferences.getLong(f46472l, 0L);
            if (j7 == 0) {
                try {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    sharedPreferences.edit().putLong(f46472l, jCurrentTimeMillis).commit();
                    return jCurrentTimeMillis;
                } catch (Throwable unused) {
                }
            }
            return j7;
        } catch (Throwable unused2) {
            return jCurrentTimeMillis;
        }
    }

    public void c(Object obj) {
        b(f46471a);
        d();
        if (d(false)) {
            j();
        }
    }

    private void f(Object obj) {
        try {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && jSONObject.length() > 0) {
                long j7 = jSONObject.getLong("ts");
                b(f46471a);
                d();
                String[] strArrA = com.umeng.analytics.c.a(f46471a);
                if (strArrA == null || TextUtils.isEmpty(strArrA[0]) || TextUtils.isEmpty(strArrA[1])) {
                    return;
                }
                w.a().a(f46471a, j7);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onProfileSignIn: force generate new session: session id = " + aa.a().c(f46471a));
                boolean zB = w.a().b(f46471a, j7, false);
                com.umeng.analytics.c.b(f46471a);
                w.a().a(f46471a, j7, true);
                if (zB) {
                    w.a().b(f46471a, j7);
                }
            }
        } catch (Throwable th) {
            if (MLog.DEBUG) {
                MLog.e(" Excepthon  in  onProfileSignOff", th);
            }
        }
    }

    private JSONObject b(JSONObject jSONObject, long j7) {
        try {
            if (s.a(jSONObject) <= j7) {
                return jSONObject;
            }
            jSONObject = null;
            k.a(f46471a).a(true, false);
            k.a(f46471a).b();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Instant session packet overload !!! ");
            return null;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    public JSONObject b(boolean z6) {
        JSONArray jSONArray;
        JSONObject jSONObjectA = null;
        try {
            jSONObjectA = k.a(f46471a).a(z6);
            if (jSONObjectA == null) {
                jSONObjectA = new JSONObject();
            } else {
                try {
                    boolean zHas = jSONObjectA.has(f.f46310n);
                    jSONObjectA = jSONObjectA;
                    if (zHas) {
                        JSONArray jSONArray2 = jSONObjectA.getJSONArray(f.f46310n);
                        JSONArray jSONArray3 = new JSONArray();
                        int i7 = 0;
                        while (i7 < jSONArray2.length()) {
                            JSONObject jSONObject = (JSONObject) jSONArray2.get(i7);
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(f.f46316t);
                            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(f.f46317u);
                            if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 != null) {
                                jSONObject.put(f.f46316t, jSONArrayOptJSONArray2);
                                jSONObject.remove(f.f46317u);
                            }
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i8 = 0; i8 < jSONArrayOptJSONArray.length(); i8++) {
                                    arrayList.add((JSONObject) jSONArrayOptJSONArray.get(i8));
                                }
                                for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                                    arrayList.add((JSONObject) jSONArrayOptJSONArray2.get(i9));
                                }
                                JSONArraySortUtil jSONArraySortUtil = new JSONArraySortUtil();
                                jSONArraySortUtil.setCompareKey(f.f46320x);
                                Collections.sort(arrayList, jSONArraySortUtil);
                                JSONArray jSONArray4 = new JSONArray();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    jSONArray4.put((JSONObject) it.next());
                                }
                                jSONObject.put(f.f46316t, jSONArray4);
                                jSONObject.remove(f.f46317u);
                            }
                            if (jSONObject.has(f.f46316t)) {
                                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(f.f46316t);
                                int i10 = 0;
                                while (i10 < jSONArrayOptJSONArray3.length()) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i10);
                                    if (jSONObject2.has(f.f46320x)) {
                                        jSONObject2.put("ts", jSONObject2.getLong(f.f46320x));
                                        jSONObject2.remove(f.f46320x);
                                    }
                                    i10++;
                                    jSONArray2 = jSONArray2;
                                }
                                jSONArray = jSONArray2;
                                jSONObject.put(f.f46316t, jSONArrayOptJSONArray3);
                                jSONObject.put(f.f46322z, jSONArrayOptJSONArray3.length());
                            } else {
                                jSONArray = jSONArray2;
                                jSONObject.put(f.f46322z, 0);
                            }
                            jSONArray3.put(jSONObject);
                            i7++;
                            jSONArray2 = jSONArray;
                        }
                        jSONObjectA.put(f.f46310n, jSONArray3);
                        jSONObjectA = jSONObjectA;
                    }
                } catch (Exception e7) {
                    MLog.e("merge pages error");
                    e7.printStackTrace();
                    jSONObjectA = jSONObjectA;
                }
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f46471a);
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("userlevel", "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObjectA.put("userlevel", string);
                }
            }
            String[] strArrA = com.umeng.analytics.c.a(f46471a);
            if (strArrA != null && !TextUtils.isEmpty(strArrA[0]) && !TextUtils.isEmpty(strArrA[1])) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(f.M, strArrA[0]);
                jSONObject3.put(f.N, strArrA[1]);
                if (jSONObject3.length() > 0) {
                    JSONObject jSONObject4 = new JSONObject();
                    String strA = com.umeng.analytics.c.a();
                    if (strA != null) {
                        jSONObject4.put(f.O, strA);
                    }
                    String strB = com.umeng.analytics.c.b();
                    if (strB != null) {
                        jSONObject4.put(f.P, strB);
                    }
                    Map<String, Object> mapC = com.umeng.analytics.c.c(f46471a);
                    if (mapC != null && mapC.size() > 0) {
                        for (String str : mapC.keySet()) {
                            jSONObject4.put(str, mapC.get(str));
                        }
                    }
                    if (jSONObject4.length() > 0) {
                        jSONObject3.put(f.R, jSONObject4);
                    }
                    jSONObjectA.put(f.L, jSONObject3);
                }
            }
            if (ABTest.getService(f46471a).isInTest()) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(ABTest.getService(f46471a).getTestName(), ABTest.getService(f46471a).getGroupInfo());
                jSONObjectA.put(f.K, jSONObject5);
            }
            t.a().a(jSONObjectA, f46471a);
        } catch (Throwable unused) {
        }
        return jSONObjectA;
    }

    public void e() {
        if (d(false)) {
            j();
        }
    }

    public void d(Object obj) {
        r();
        m();
        n();
        a(true);
    }

    private boolean d(boolean z6) {
        if (this.f46483b == null) {
            this.f46483b = new c();
        }
        ReportPolicy.ReportStrategy reportStrategyC = this.f46483b.c();
        if (!(reportStrategyC instanceof ReportPolicy.DefconPolicy)) {
            return true;
        }
        if (z6) {
            return ((ReportPolicy.DefconPolicy) reportStrategyC).shouldSendMessageByInstant();
        }
        return reportStrategyC.shouldSendMessage(false);
    }

    public void b(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0 && (!jSONObject.has("exception") || 101 != jSONObject.getInt("exception"))) {
                    f(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void b(Context context) {
        try {
            k.a(context).d();
            q();
        } catch (Throwable unused) {
        }
    }

    public void a(boolean z6) {
        if (c(z6)) {
            if (!(this.f46483b.c() instanceof ReportPolicy.ReportQuasiRealtime)) {
                if (UMEnvelopeBuild.isReadyBuild(f46471a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> constructMessage()");
                    j();
                    return;
                }
                return;
            }
            if (z6) {
                if (UMEnvelopeBuild.isOnline(f46471a)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> send session start in policy ReportQuasiRealtime.");
                    j();
                    return;
                }
                return;
            }
            if (UMEnvelopeBuild.isReadyBuild(f46471a, UMLogDataProtocol.UMBusinessType.U_APP)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> send normal data in policy ReportQuasiRealtime.");
                j();
            }
        }
    }

    private boolean a(JSONArray jSONArray) {
        int length = jSONArray.length();
        List listAsList = Arrays.asList("$$_onUMengEnterForeground", "$$_onUMengEnterBackground", "$$_onUMengEnterForegroundInitError");
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i8);
                if (jSONObjectOptJSONObject != null && listAsList.contains(jSONObjectOptJSONObject.optString("id"))) {
                    i7++;
                }
            } catch (Throwable unused) {
            }
        }
        return i7 >= length;
    }

    private boolean a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ekv");
        int length = jSONArrayOptJSONArray.length();
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i8);
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(itKeys.next());
                    if (jSONArrayOptJSONArray2 != null && a(jSONArrayOptJSONArray2)) {
                        i7++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return i7 >= length;
    }

    public JSONObject a(long j7) {
        if (TextUtils.isEmpty(aa.a().d(f46471a))) {
            return null;
        }
        JSONObject jSONObjectB = b(false);
        int iA = t.a().a(f46471a);
        if (jSONObjectB.length() > 0) {
            if (jSONObjectB.length() == 1) {
                if (jSONObjectB.optJSONObject(f.L) != null && iA != 3) {
                    return null;
                }
                if (!TextUtils.isEmpty(jSONObjectB.optString("userlevel")) && iA != 3) {
                    return null;
                }
            } else if (jSONObjectB.length() == 2 && jSONObjectB.optJSONObject(f.L) != null && !TextUtils.isEmpty(jSONObjectB.optString("userlevel")) && iA != 3) {
                return null;
            }
            String strOptString = jSONObjectB.optString(f.f46310n);
            String strOptString2 = jSONObjectB.optString(f.Z);
            String strOptString3 = jSONObjectB.optString("ekv");
            if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && a(jSONObjectB)) {
                return null;
            }
        } else if (iA != 3) {
            return null;
        }
        JSONObject jSONObjectL = l();
        if (jSONObjectL != null) {
            c(jSONObjectL);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (iA == 3) {
                jSONObject2.put("analytics", new JSONObject());
            } else if (jSONObjectB.length() > 0) {
                jSONObject2.put("analytics", jSONObjectB);
            }
            if (jSONObjectL != null && jSONObjectL.length() > 0) {
                jSONObject.put("header", jSONObjectL);
            }
            if (jSONObject2.length() > 0) {
                jSONObject.put("content", jSONObject2);
            }
            return a(jSONObject, j7);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    private JSONObject a(JSONObject jSONObject, long j7) {
        try {
            if (s.a(jSONObject) <= j7) {
                return jSONObject;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("header");
            jSONObject2.put(f.aH, s.a(jSONObject));
            jSONObject.put("header", jSONObject2);
            return s.a(f46471a, j7, jSONObject);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    private boolean a(long j7, int i7) {
        if (j7 == 0) {
            return true;
        }
        if (System.currentTimeMillis() - j7 <= 28800000) {
            return i7 < 5000;
        }
        o();
        return true;
    }

    public void a(Object obj) {
        if (obj != null) {
            try {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0 && (!jSONObject.has("exception") || 101 != jSONObject.getInt("exception"))) {
                    g(jSONObject);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void a(Object obj, boolean z6) {
        if (z6) {
            if (d(true)) {
                i();
            }
        } else if (UMEnvelopeBuild.isOnline(f46471a) && d(true)) {
            i();
        }
    }
}
