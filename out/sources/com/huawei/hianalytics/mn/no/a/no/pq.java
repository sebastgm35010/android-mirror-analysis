package com.huawei.hianalytics.mn.no.a.no;

import com.huawei.hianalytics.mn.no.b.qr;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class pq implements com.huawei.hianalytics.mn.no.a.op.mn {
    private String mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private String f42966no;
    private String op;
    private List<com.huawei.hianalytics.mn.no.op.no.pq> pq;

    public pq(List<com.huawei.hianalytics.mn.no.op.no.pq> list, String str, String str2, String str3) {
        this.mn = str;
        this.f42966no = str2;
        this.op = str3;
        this.pq = list;
    }

    private void mn() {
        com.huawei.hianalytics.mn.no.uv.mn.mn(com.huawei.hianalytics.mn.mn.no.a(), "backup_event", qr.mn(this.mn, this.op, this.f42966no));
    }

    @Override // java.lang.Runnable
    public void run() {
        List<com.huawei.hianalytics.mn.no.op.no.pq> list = this.pq;
        if (list == null || list.size() == 0) {
            com.huawei.hianalytics.mn.no.qr.mn.no("FailedEventHandlerTask", "failed events is empty");
            return;
        }
        if (com.huawei.hianalytics.mn.no.b.no.mn(com.huawei.hianalytics.mn.mn.no.a(), "cached_v2_1", com.huawei.hianalytics.mn.mn.no.uv() * 1048576)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("FailedEventHandlerTask", "The cacheFile is full,Can not writing data! reqID:" + this.f42966no);
            return;
        }
        String strMn = qr.mn(this.mn, this.op);
        List<com.huawei.hianalytics.mn.no.op.no.pq> list2 = com.huawei.hianalytics.mn.no.pq.qr.no(com.huawei.hianalytics.mn.mn.no.a(), "cached_v2_1", strMn).get(strMn);
        if (list2 != null && list2.size() != 0) {
            this.pq.addAll(list2);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<com.huawei.hianalytics.mn.no.op.no.pq> it = this.pq.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().pq());
            } catch (JSONException unused) {
                com.huawei.hianalytics.mn.no.qr.mn.op("FailedEventHandlerTask", "event to json error");
            }
        }
        String string = jSONArray.toString();
        if (string.length() > com.huawei.hianalytics.mn.mn.no.tu() * 1048576) {
            com.huawei.hianalytics.mn.no.qr.mn.op("FailedEventHandlerTask", "this failed data is too long,can not writing it");
            this.pq = null;
            return;
        }
        com.huawei.hianalytics.mn.no.qr.mn.no("FailedEventHandlerTask", "data send failed, write to cache file...reqID:" + this.f42966no);
        com.huawei.hianalytics.mn.no.uv.mn.mn(com.huawei.hianalytics.mn.mn.no.a(), "cached_v2_1", strMn, string);
        mn();
    }
}
