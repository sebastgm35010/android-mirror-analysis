package com.huawei.hianalytics.mn.qr;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class no extends com.huawei.hianalytics.mn.no.op.no.no {
    private String st = "";

    @Override // com.huawei.hianalytics.mn.no.op.no.rs
    public JSONObject op() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocol_version", "1");
        jSONObject.put("compress_mode", "1");
        jSONObject.put("serviceid", this.pq);
        jSONObject.put("appid", this.mn);
        jSONObject.put("hmac", this.st);
        jSONObject.put("chifer", this.rs);
        jSONObject.put("timestamp", this.f42994no);
        jSONObject.put("servicetag", this.op);
        jSONObject.put("requestid", this.qr);
        return jSONObject;
    }

    public void st(String str) {
        this.st = str;
    }
}
