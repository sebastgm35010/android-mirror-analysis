package com.umeng.analytics.pro;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class aq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f45952a = "https://aspect-upush.umeng.com/occa/v1/event/report";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f45953b = "https://cnlogs.umeng.com/ext_event";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f45955d;

    public aq(String str, JSONObject jSONObject) {
        this.f45954c = str;
        this.f45955d = jSONObject.toString();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (TextUtils.isEmpty(this.f45955d)) {
                return;
            }
            ap.b(this.f45954c, this.f45955d.getBytes());
        } catch (Throwable unused) {
        }
    }
}
