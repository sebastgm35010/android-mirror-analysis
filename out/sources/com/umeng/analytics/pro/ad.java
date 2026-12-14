package com.umeng.analytics.pro;

import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class ad extends ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f45906b;

    public ad(String str, ArrayList<ac> arrayList) {
        super(str, arrayList);
        this.f45905a = "";
        this.f45906b = "";
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.aj
    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectA = super.a(str, jSONObject);
        if (jSONObjectA != null) {
            try {
                jSONObjectA.put(com.umeng.ccg.a.f46638v, this.f45905a);
                jSONObjectA.put("action", this.f45906b);
            } catch (Throwable unused) {
            }
        }
        return jSONObjectA;
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.aj
    public void b(String str, JSONObject jSONObject) {
        super.b(str, jSONObject);
        if (jSONObject.has("action")) {
            d(jSONObject.optString("action"));
        }
        if (jSONObject.has(com.umeng.ccg.a.f46638v)) {
            c(jSONObject.optString(com.umeng.ccg.a.f46638v));
        }
    }

    public void c(String str) {
        this.f45905a = str;
    }

    public String d() {
        return this.f45905a;
    }

    public String e() {
        return this.f45906b;
    }

    public void d(String str) {
        this.f45906b = str;
    }
}
