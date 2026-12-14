package com.huawei.hianalytics.mn.no.pq;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class op {
    private String mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private String f43000no;
    private String op;
    private List<com.huawei.hianalytics.mn.no.op.no.pq> pq;
    private String qr;

    public op(String str, String str2, String str3, List<com.huawei.hianalytics.mn.no.op.no.pq> list, String str4) {
        this.mn = str;
        this.f43000no = str2;
        this.op = str3;
        this.pq = list;
        this.qr = str4;
    }

    private String mn(String str, String str2) {
        String str3;
        String strOp = com.huawei.hianalytics.mn.mn.op.op(str, str2);
        if (TextUtils.isEmpty(strOp)) {
            com.huawei.hianalytics.mn.no.qr.mn.mn("DataReportHandler", "No report address,TAG : %s,TYPE: %s ", str, str2);
            return "";
        }
        if ("oper".equals(str2)) {
            str3 = "{url}/common/hmshioperqrt";
        } else if ("maint".equals(str2)) {
            str3 = "{url}/common/hmshimaintqrt";
        } else {
            if (!"diffprivacy".equals(str2)) {
                return "";
            }
            str3 = "{url}/common/common2";
        }
        return str3.replace("{url}", strOp);
    }

    private JSONArray no() {
        JSONArray jSONArray = new JSONArray();
        Iterator<com.huawei.hianalytics.mn.no.op.no.pq> it = this.pq.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().pq());
            } catch (JSONException unused) {
                com.huawei.hianalytics.mn.no.qr.mn.no("DataReportHandler", "handleEvents: json error,Abandon this data");
            }
        }
        return jSONArray;
    }

    private void op() {
        if (com.huawei.hianalytics.mn.no.b.no.mn(com.huawei.hianalytics.mn.mn.no.a(), "backup_event", 5242880)) {
            com.huawei.hianalytics.mn.no.qr.mn.no("DataReportHandler", "backup file reach max limited size, discard new event ");
            return;
        }
        JSONArray jSONArrayNo = no();
        String strMn = com.huawei.hianalytics.mn.no.b.qr.mn(this.mn, this.f43000no, this.qr);
        com.huawei.hianalytics.mn.no.qr.mn.no("DataReportHandler", "Update data cached into backup,spKey: ".concat(String.valueOf(strMn)));
        com.huawei.hianalytics.mn.no.uv.mn.mn(com.huawei.hianalytics.mn.mn.no.a(), "backup_event", strMn, jSONArrayNo.toString());
    }

    private com.huawei.hianalytics.mn.no.op.no.qr pq() {
        return com.huawei.hianalytics.mn.pq.mn.mn(this.pq, this.mn, this.f43000no, this.qr, this.op);
    }

    public void mn() {
        String strMn = mn(this.mn, this.f43000no);
        if (TextUtils.isEmpty(strMn) && !"preins".equals(this.f43000no)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("DataReportHandler", "collectUrl is empty");
            return;
        }
        if (!"_hms_config_tag".equals(this.mn) && !"_openness_config_tag".equals(this.mn)) {
            op();
        }
        com.huawei.hianalytics.mn.no.op.no.qr qrVarPq = pq();
        if (qrVarPq == null) {
            com.huawei.hianalytics.mn.no.a.op.no.mn().mn(new com.huawei.hianalytics.mn.no.a.no.pq(this.pq, this.mn, this.qr, this.f43000no));
            return;
        }
        byte[] bArrMn = mn(qrVarPq);
        if (bArrMn.length == 0) {
            com.huawei.hianalytics.mn.no.qr.mn.op("DataReportHandler", "request body is empty");
        } else {
            com.huawei.hianalytics.mn.no.a.op.no.no().mn(new com.huawei.hianalytics.mn.no.a.no.mn(bArrMn, strMn, this.mn, this.f43000no, this.qr, this.pq));
        }
    }

    private byte[] mn(com.huawei.hianalytics.mn.no.op.no.qr qrVar) {
        String str;
        try {
            JSONObject jSONObjectOp = qrVar.op();
            if (jSONObjectOp != null) {
                return com.huawei.hianalytics.mn.no.b.pq.mn(jSONObjectOp.toString().getBytes("UTF-8"));
            }
            com.huawei.hianalytics.mn.no.qr.mn.op("DataReportHandler", "uploadEvents is null");
            return new byte[0];
        } catch (UnsupportedEncodingException unused) {
            str = "sendData(): getBytes - Unsupported coding format!!";
            com.huawei.hianalytics.mn.no.qr.mn.op("DataReportHandler", str);
            return new byte[0];
        } catch (JSONException unused2) {
            str = "uploadEvents to json error";
            com.huawei.hianalytics.mn.no.qr.mn.op("DataReportHandler", str);
            return new byte[0];
        }
    }
}
