package com.huawei.hms.hatool;

import android.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class g1 extends p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f43358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f43359g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f43360h;

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_rom_ver", this.f43360h);
        jSONObject.put("_emui_ver", this.f43468a);
        jSONObject.put("_model", Build.MODEL);
        jSONObject.put("_mcc", this.f43358f);
        jSONObject.put("_mnc", this.f43359g);
        jSONObject.put("_package_name", this.f43469b);
        jSONObject.put("_app_ver", this.f43470c);
        jSONObject.put("_lib_ver", "2.2.0.313");
        jSONObject.put("_channel", this.f43471d);
        jSONObject.put("_lib_name", "hianalytics");
        jSONObject.put("_oaid_tracking_flag", this.f43472e);
        return jSONObject;
    }

    public void f(String str) {
        this.f43358f = str;
    }

    public void g(String str) {
        this.f43359g = str;
    }

    public void h(String str) {
        this.f43360h = str;
    }
}
