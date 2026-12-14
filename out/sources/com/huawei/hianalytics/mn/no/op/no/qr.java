package com.huawei.hianalytics.mn.no.op.no;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.f;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class qr implements rs {
    private List<pq> mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private no f42997no;
    private op op;
    private rs pq;
    private String qr = "";
    private String rs;

    public qr(String str) {
        this.rs = str;
    }

    public void mn(no noVar) {
        this.f42997no = noVar;
    }

    @Override // com.huawei.hianalytics.mn.no.op.no.rs
    public JSONObject op() throws JSONException {
        String str;
        List<pq> list = this.mn;
        if (list == null || list.size() == 0) {
            str = "Not have actionEvent to send";
        } else if (this.f42997no == null || this.op == null || this.pq == null) {
            str = "model in wrong format";
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", this.f42997no.op());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectOp = this.pq.op();
            jSONObjectOp.put("properties", this.op.op());
            try {
                jSONObjectOp.put("events_global_properties", new JSONObject(this.qr));
            } catch (JSONException unused) {
                jSONObjectOp.put("events_global_properties", this.qr);
            }
            jSONObject2.put("events_common", jSONObjectOp);
            JSONArray jSONArray = new JSONArray();
            Iterator<pq> it = this.mn.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOp2 = it.next().op();
                if (jSONObjectOp2 != null) {
                    jSONArray.put(jSONObjectOp2);
                } else {
                    com.huawei.hianalytics.mn.no.qr.mn.op("EventUploadModel", "custom event is empty,delete this event");
                }
            }
            jSONObject2.put(f.ax, jSONArray);
            try {
                String strMn = com.huawei.hianalytics.mn.no.mn.no.mn().mn(com.huawei.hianalytics.mn.no.mn.no.mn.AES).mn(this.rs, com.huawei.hianalytics.mn.no.b.pq.mn(jSONObject2.toString().getBytes("UTF-8")));
                if (TextUtils.isEmpty(strMn)) {
                    com.huawei.hianalytics.mn.no.qr.mn.op("EventUploadModel", "eventInfo encrypt failed,report over!");
                    return null;
                }
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, strMn);
                return jSONObject;
            } catch (UnsupportedEncodingException unused2) {
                str = "getBitZip(): Unsupported coding : utf-8";
            }
        }
        com.huawei.hianalytics.mn.no.qr.mn.op("EventUploadModel", str);
        return null;
    }

    public void mn(op opVar) {
        this.op = opVar;
    }

    public void mn(com.huawei.hianalytics.mn.qr.mn mnVar) {
        this.pq = mnVar;
    }

    public void mn(String str) {
        if (str != null) {
            this.qr = str;
        }
    }

    public void mn(List<pq> list) {
        this.mn = list;
    }
}
