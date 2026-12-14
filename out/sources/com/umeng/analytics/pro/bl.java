package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class bl implements bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f46137a = "cache_domain";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile String f46138b = "";

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final bl f46139a = new bl();

        private a() {
        }
    }

    public static bl b() {
        return a.f46139a;
    }

    private void d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext());
        if (sharedPreferences != null) {
            f46138b = sharedPreferences.getString(f46137a, "");
        }
    }

    private void e() {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext());
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(f46137a, f46138b).commit();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.bk
    public void a() {
    }

    public String c() {
        return f46138b;
    }

    private bl() {
        d();
    }

    @Override // com.umeng.analytics.pro.bk
    public void a(Throwable th) {
    }

    @Override // com.umeng.analytics.pro.bk
    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("Status") && jSONObject.getInt("Status") == 0 && jSONObject.has("Answer")) {
                String strOptString = jSONObject.optString("Answer");
                String strOptString2 = "";
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                if (jSONObject.has("ip")) {
                    strOptString2 = jSONObject.optString("ip");
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> domain下发结果：" + strOptString);
                if (!TextUtils.isEmpty(strOptString2)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 对应domain下发请求ip：" + strOptString2);
                }
                f46138b = strOptString;
                e();
            }
        } catch (Throwable unused) {
        }
    }
}
