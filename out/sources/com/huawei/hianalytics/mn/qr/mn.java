package com.huawei.hianalytics.mn.qr;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class mn extends com.huawei.hianalytics.mn.no.op.no.mn {
    private String st;
    private String op = "";
    private String pq = "";
    private String qr = "";
    private String rs = "";

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    protected String f43015no = "";

    public void no(String str) {
        this.op = str;
    }

    @Override // com.huawei.hianalytics.mn.no.op.no.rs
    public JSONObject op() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("androidid", this.mn);
        jSONObject.put("oaid", this.st);
        jSONObject.put("uuid", this.f43015no);
        jSONObject.put("upid", this.rs);
        jSONObject.put("imei", this.op);
        jSONObject.put("sn", this.pq);
        jSONObject.put("udid", this.qr);
        return jSONObject;
    }

    public void pq(String str) {
        this.rs = str;
    }

    public void qr(String str) {
        this.qr = str;
    }

    public void rs(String str) {
        this.f43015no = str;
    }

    public void st(String str) {
        this.st = str;
    }

    public void op(String str) {
        this.pq = str;
    }
}
