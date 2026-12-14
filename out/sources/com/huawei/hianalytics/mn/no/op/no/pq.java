package com.huawei.hianalytics.mn.no.op.no;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class pq implements rs {
    private String mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private String f42996no;
    private String op;
    private String pq;
    private String qr;
    private String rs;

    public String mn() {
        return this.mn;
    }

    public String no() {
        return this.pq;
    }

    @Override // com.huawei.hianalytics.mn.no.op.no.rs
    public JSONObject op() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.mn);
        jSONObject.put("eventtime", this.pq);
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, this.f42996no);
        jSONObject.put("event_session_name", this.qr);
        jSONObject.put("first_session_event", this.rs);
        if (TextUtils.isEmpty(this.op)) {
            return null;
        }
        jSONObject.put("properties", new JSONObject(this.op));
        return jSONObject;
    }

    public JSONObject pq() throws JSONException {
        JSONObject jSONObjectOp = op();
        jSONObjectOp.put("properties", com.huawei.hianalytics.mn.no.mn.no.mn().mn(com.huawei.hianalytics.mn.no.mn.no.mn.AES).no(com.huawei.hianalytics.mn.no.st.no.mn().op(), this.op));
        return jSONObjectOp;
    }

    public void qr(String str) {
        this.qr = str;
    }

    public void rs(String str) {
        this.rs = str;
    }

    public void mn(String str) {
        this.mn = str;
    }

    public void no(String str) {
        this.f42996no = str;
    }

    public void op(String str) {
        this.op = str;
    }

    public void pq(String str) {
        this.pq = str;
    }

    public void mn(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f42996no = jSONObject.optString(NotificationCompat.CATEGORY_EVENT);
        this.op = jSONObject.optString("properties");
        this.op = com.huawei.hianalytics.mn.no.mn.no.mn().mn(com.huawei.hianalytics.mn.no.mn.no.mn.AES).mn(com.huawei.hianalytics.mn.no.st.no.mn().op(), this.op);
        this.mn = jSONObject.optString("type");
        this.pq = jSONObject.optString("eventtime");
        this.qr = jSONObject.optString("event_session_name");
        this.rs = jSONObject.optString("first_session_event");
    }
}
