package com.huawei.hms.hatool;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f43475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f43477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f43478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f43479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f43480f;

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f43475a);
        jSONObject.put("eventtime", this.f43478d);
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, this.f43476b);
        jSONObject.put("event_session_name", this.f43479e);
        jSONObject.put("first_session_event", this.f43480f);
        if (TextUtils.isEmpty(this.f43477c)) {
            return null;
        }
        jSONObject.put("properties", new JSONObject(this.f43477c));
        return jSONObject;
    }

    public String b() {
        return this.f43478d;
    }

    public String c() {
        return this.f43475a;
    }

    public JSONObject d() throws JSONException {
        JSONObject jSONObjectA = a();
        jSONObjectA.put("properties", d.b(this.f43477c, d0.f().a()));
        return jSONObjectA;
    }

    public void e(String str) {
        this.f43480f = str;
    }

    public void f(String str) {
        this.f43479e = str;
    }

    public void a(String str) {
        this.f43477c = str;
    }

    public void b(String str) {
        this.f43476b = str;
    }

    public void c(String str) {
        this.f43478d = str;
    }

    public void d(String str) {
        this.f43475a = str;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f43476b = jSONObject.optString(NotificationCompat.CATEGORY_EVENT);
        this.f43477c = jSONObject.optString("properties");
        this.f43477c = d.a(this.f43477c, d0.f().a());
        this.f43475a = jSONObject.optString("type");
        this.f43478d = jSONObject.optString("eventtime");
        this.f43479e = jSONObject.optString("event_session_name");
        this.f43480f = jSONObject.optString("first_session_event");
    }
}
