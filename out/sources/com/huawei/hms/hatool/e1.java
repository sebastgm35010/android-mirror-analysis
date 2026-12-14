package com.huawei.hms.hatool;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class e1 extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43344b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f43345c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f43346d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f43347e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f43348f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f43349g;

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("androidid", this.f43450a);
        jSONObject.put("oaid", this.f43349g);
        jSONObject.put("uuid", this.f43348f);
        jSONObject.put("upid", this.f43347e);
        jSONObject.put("imei", this.f43344b);
        jSONObject.put("sn", this.f43345c);
        jSONObject.put("udid", this.f43346d);
        return jSONObject;
    }

    public void b(String str) {
        this.f43344b = str;
    }

    public void c(String str) {
        this.f43349g = str;
    }

    public void d(String str) {
        this.f43345c = str;
    }

    public void e(String str) {
        this.f43346d = str;
    }

    public void f(String str) {
        this.f43347e = str;
    }

    public void g(String str) {
        this.f43348f = str;
    }
}
