package com.huawei.hianalytics.mn.no.op.mn;

/* JADX INFO: loaded from: classes5.dex */
public class qr {
    private op mn;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private op f42993no;
    private op op;
    private op pq;
    private String qr;

    public qr(String str) {
        this.qr = str;
    }

    public op mn() {
        return this.mn;
    }

    public op no() {
        return this.f42993no;
    }

    public op op() {
        return this.pq;
    }

    public op pq() {
        return this.op;
    }

    public op mn(String str) {
        if (str.equals("oper")) {
            return no();
        }
        if (str.equals("maint")) {
            return mn();
        }
        if (str.equals("diffprivacy")) {
            return pq();
        }
        if (str.equals("preins")) {
            return op();
        }
        com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: ".concat(str));
        return null;
    }

    public void no(op opVar) {
        this.f42993no = opVar;
    }

    public void op(op opVar) {
        this.pq = opVar;
    }

    public void pq(op opVar) {
        this.op = opVar;
    }

    public void mn(op opVar) {
        this.mn = opVar;
    }
}
