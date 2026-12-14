package com.huawei.hianalytics.mn.no.a.no;

import android.content.Context;
import com.huawei.hianalytics.mn.no.b.qr;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class no implements com.huawei.hianalytics.mn.no.a.op.mn {
    private Context mn = com.huawei.hianalytics.mn.mn.no.a();

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private String f42964no;
    private JSONObject op;
    private String pq;
    private String qr;
    private String rs;
    private String st;
    private Boolean tu;

    public no(String str, JSONObject jSONObject, String str2, String str3, long j7) {
        this.f42964no = str;
        this.op = jSONObject;
        this.pq = str2;
        this.qr = str3;
        this.rs = String.valueOf(j7);
        if (com.huawei.hianalytics.mn.mn.mn.qr(str2, "oper")) {
            com.huawei.hianalytics.mn.no.tu.no noVarMn = com.huawei.hianalytics.mn.no.tu.mn.mn().mn(str2, j7);
            this.st = noVarMn.mn();
            this.tu = Boolean.valueOf(noVarMn.no());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        com.huawei.hianalytics.mn.no.qr.mn.no("EventRecordTask", "Begin to run EventRecordTask...");
        int iTu = com.huawei.hianalytics.mn.mn.no.tu();
        int iTu2 = com.huawei.hianalytics.mn.mn.op.tu(this.pq, this.qr);
        if (com.huawei.hianalytics.mn.no.b.no.mn(this.mn, "stat_v2_1", iTu * 1048576)) {
            com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "stat sp file reach max limited size, discard new event");
            com.huawei.hianalytics.mn.no.a.mn.mn.mn().mn("", "alltype");
            return;
        }
        com.huawei.hianalytics.mn.no.op.no.pq pqVar = new com.huawei.hianalytics.mn.no.op.no.pq();
        pqVar.no(this.f42964no);
        pqVar.op(this.op.toString());
        pqVar.mn(this.qr);
        pqVar.pq(this.rs);
        pqVar.qr(this.st);
        Boolean bool = this.tu;
        pqVar.rs(bool == null ? null : String.valueOf(bool));
        try {
            JSONObject jSONObjectPq = pqVar.pq();
            String strMn = qr.mn(this.pq, this.qr);
            try {
                jSONArray = new JSONArray(com.huawei.hianalytics.mn.no.uv.mn.no(this.mn, "stat_v2_1", strMn, ""));
            } catch (JSONException unused) {
                com.huawei.hianalytics.mn.no.qr.mn.no("EventRecordTask", "Cached data corrupted: stat_v2_1");
                jSONArray = new JSONArray();
            }
            jSONArray.put(jSONObjectPq);
            com.huawei.hianalytics.mn.no.uv.mn.mn(this.mn, "stat_v2_1", strMn, jSONArray.toString());
            if (jSONArray.toString().length() > iTu2 * 1024) {
                com.huawei.hianalytics.mn.no.a.mn.mn.mn().mn(this.pq, this.qr);
            }
        } catch (JSONException unused2) {
            com.huawei.hianalytics.mn.no.qr.mn.op("EventRecordTask", "eventRecord toJson error! The record failed.");
        }
    }
}
