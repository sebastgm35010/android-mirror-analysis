package com.huawei.hianalytics.mn.no.pq;

import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class rs {
    private String mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private String f43001no;
    private String op;
    private String pq;
    private long qr;

    public rs(String str, String str2, String str3, String str4, long j7) {
        this.mn = str;
        this.f43001no = str2;
        this.op = str3;
        this.pq = str4;
        this.qr = j7;
    }

    public void mn() {
        com.huawei.hianalytics.mn.no.qr.mn.no("StreamEventHandler", "Begin to handle stream events...");
        com.huawei.hianalytics.mn.no.op.no.pq pqVar = new com.huawei.hianalytics.mn.no.op.no.pq();
        pqVar.no(this.op);
        pqVar.mn(this.f43001no);
        pqVar.op(this.pq);
        pqVar.pq(String.valueOf(this.qr));
        if ("oper".equals(this.f43001no) && com.huawei.hianalytics.mn.mn.mn.qr(this.mn, "oper")) {
            com.huawei.hianalytics.mn.no.tu.no noVarMn = com.huawei.hianalytics.mn.no.tu.mn.mn().mn(this.mn, this.qr);
            String strMn = noVarMn.mn();
            Boolean boolValueOf = Boolean.valueOf(noVarMn.no());
            pqVar.qr(strMn);
            pqVar.rs(String.valueOf(boolValueOf));
        }
        String strReplace = UUID.randomUUID().toString().replace("-", "");
        ArrayList arrayList = new ArrayList();
        arrayList.add(pqVar);
        new op(this.mn, this.f43001no, com.huawei.hianalytics.mn.mn.no.rs(), arrayList, strReplace).mn();
    }
}
