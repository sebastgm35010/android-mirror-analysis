package com.huawei.hianalytics.mn.no.a.no;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class mn implements com.huawei.hianalytics.mn.no.a.op.mn {
    private byte[] mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private String f42963no;
    private String op;
    private String pq;
    private String qr;
    private List<com.huawei.hianalytics.mn.no.op.no.pq> rs;

    public mn(byte[] bArr, String str, String str2, String str3, String str4, List<com.huawei.hianalytics.mn.no.op.no.pq> list) {
        this.mn = (byte[]) bArr.clone();
        this.f42963no = str;
        this.op = str2;
        this.qr = str3;
        this.pq = str4;
        this.rs = list;
    }

    private com.huawei.hianalytics.mn.no.rs.op mn(Map<String, String> map) {
        return com.huawei.hianalytics.mn.no.rs.no.mn(this.f42963no, this.mn, map);
    }

    private void no() {
        com.huawei.hianalytics.mn.no.a.op.no.mn().mn(new pq(this.rs, this.op, this.pq, this.qr));
    }

    @Override // java.lang.Runnable
    public void run() {
        com.huawei.hianalytics.mn.no.qr.mn.no("DataSendTask", "send data running");
        int iMn = mn(mn()).mn();
        if (iMn != 200) {
            no();
            return;
        }
        com.huawei.hianalytics.mn.no.qr.mn.mn("DataSendTask", "events PostRequest sendevent TYPE : %s, TAG : %s, resultCode: %d ,reqID:" + this.pq, this.qr, this.op, Integer.valueOf(iMn));
    }

    private Map<String, String> mn() {
        return com.huawei.hianalytics.mn.pq.mn.op(this.op, this.qr, this.pq);
    }
}
