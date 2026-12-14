package com.huawei.hms.hatool;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f1 extends o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f43357g = "";

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocol_version", "1");
        jSONObject.put("compress_mode", "1");
        jSONObject.put("serviceid", this.f43454d);
        jSONObject.put("appid", this.f43451a);
        jSONObject.put("hmac", this.f43357g);
        jSONObject.put("chifer", this.f43456f);
        jSONObject.put("timestamp", this.f43452b);
        jSONObject.put("servicetag", this.f43453c);
        jSONObject.put("requestid", this.f43455e);
        return jSONObject;
    }

    public void g(String str) {
        this.f43357g = str;
    }
}
