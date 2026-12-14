package com.huawei.hianalytics.mn.no.a.no;

import android.content.Context;
import android.util.Pair;
import com.huawei.hianalytics.mn.no.b.qr;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class op implements com.huawei.hianalytics.mn.no.a.op.mn {
    private Context mn = com.huawei.hianalytics.mn.mn.no.a();

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private String f42965no;
    private String op;
    private String pq;

    public op(String str, String str2, String str3) {
        this.f42965no = str;
        this.op = str2;
        this.pq = str3;
    }

    private void mn(String str, List<com.huawei.hianalytics.mn.no.op.no.pq> list) {
        Pair<String, String> pairMn = qr.mn(str);
        new com.huawei.hianalytics.mn.no.pq.no(list, (String) pairMn.first, (String) pairMn.second, this.pq).mn();
    }

    @Override // java.lang.Runnable
    public void run() {
        com.huawei.hianalytics.mn.no.qr.mn.no("EventReportTask", "eventReportTask is running");
        boolean zMn = com.huawei.hianalytics.mn.no.b.no.mn(this.mn);
        if (zMn) {
            com.huawei.hianalytics.mn.no.qr.mn.no("EventReportTask", "workKey is refresh,begin report all data");
            this.op = "alltype";
        }
        Map<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> mapMn = com.huawei.hianalytics.mn.no.pq.qr.mn(this.mn, this.f42965no, this.op);
        if (mapMn.size() == 0) {
            com.huawei.hianalytics.mn.no.qr.mn.mn("EventReportTask", "no have events to report: tag:%s : type:%s", this.f42965no, this.op);
            return;
        }
        for (Map.Entry<String, List<com.huawei.hianalytics.mn.no.op.no.pq>> entry : mapMn.entrySet()) {
            mn(entry.getKey(), entry.getValue());
        }
        if ("alltype".equals(this.op)) {
            com.huawei.hianalytics.mn.no.uv.mn.mn(this.mn, "stat_v2_1", new String[0]);
            com.huawei.hianalytics.mn.no.uv.mn.mn(this.mn, "cached_v2_1", new String[0]);
        } else {
            String strMn = qr.mn(this.f42965no, this.op);
            com.huawei.hianalytics.mn.no.uv.mn.mn(this.mn, "stat_v2_1", strMn);
            com.huawei.hianalytics.mn.no.uv.mn.mn(this.mn, "cached_v2_1", strMn);
        }
        if (zMn) {
            com.huawei.hianalytics.mn.no.qr.mn.no("EventReportTask", "refresh local key");
            com.huawei.hianalytics.mn.no.st.no.mn().no();
            com.huawei.hianalytics.mn.no.pq.mn.mn().mn(com.huawei.hianalytics.mn.no.pq.mn.mn().no());
        }
    }
}
