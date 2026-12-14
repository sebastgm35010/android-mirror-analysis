package com.huawei.hianalytics.mn.op.no;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class no {
    private com.huawei.hianalytics.mn.op.mn.mn mn(int i7, Context context) {
        String strNo;
        if ((i7 & 4) != 0 && (i7 & 1) != 0) {
            return new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.UDID, mn(no(context)));
        }
        if ((i7 & 1) != 0) {
            strNo = no(context);
            if (!TextUtils.isEmpty(strNo)) {
                return new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.SN, strNo);
            }
        } else {
            strNo = "";
        }
        if ((i7 & 2) == 0) {
            return new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.EMPTY, strNo);
        }
        return new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.IMEI, op(context));
    }

    private com.huawei.hianalytics.mn.op.mn.mn no(int i7, Context context) {
        String strOp;
        if (i7 != 0) {
            strOp = rs();
            if (!TextUtils.isEmpty(strOp)) {
                return new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.UDID, strOp);
            }
        } else {
            strOp = "";
        }
        if ((i7 & 2) != 0) {
            strOp = op(context);
            if (!TextUtils.isEmpty(strOp)) {
                return new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.IMEI, strOp);
            }
        }
        if ((i7 & 1) == 0) {
            return new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.EMPTY, strOp);
        }
        return new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.SN, no(context));
    }

    private String op(Context context) {
        com.huawei.hianalytics.mn.no.op.mn.pq pqVarOp = com.huawei.hianalytics.mn.no.op.mn.mn.mn().op();
        if (TextUtils.isEmpty(pqVarOp.st())) {
            pqVarOp.pq(op.qr(context));
        }
        return pqVarOp.st();
    }

    private boolean qr() {
        com.huawei.hianalytics.mn.no.op.mn.pq pqVarOp = com.huawei.hianalytics.mn.no.op.mn.mn.mn().op();
        if (TextUtils.isEmpty(pqVarOp.rs())) {
            pqVarOp.op(com.huawei.hianalytics.mn.no.no.mn.mn());
        }
        return !TextUtils.isEmpty(pqVarOp.rs());
    }

    private String rs() {
        com.huawei.hianalytics.mn.no.op.mn.pq pqVarOp = com.huawei.hianalytics.mn.no.op.mn.mn.mn().op();
        if (TextUtils.isEmpty(pqVarOp.tu())) {
            pqVarOp.qr(op.op());
        }
        return pqVarOp.tu();
    }

    public abstract String mn();

    public abstract String mn(String str);

    public abstract String no();

    public abstract String op();

    public abstract int pq();

    private String no(Context context) {
        com.huawei.hianalytics.mn.no.op.mn.pq pqVarOp = com.huawei.hianalytics.mn.no.op.mn.mn.mn().op();
        if (TextUtils.isEmpty(pqVarOp.pq())) {
            pqVarOp.mn(op.rs(context));
        }
        return pqVarOp.pq();
    }

    public com.huawei.hianalytics.mn.op.mn.mn mn(Context context) {
        String strMn = mn();
        if (!TextUtils.isEmpty(strMn)) {
            return new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.UDID, strMn);
        }
        String strNo = no();
        if (!TextUtils.isEmpty(strNo)) {
            return new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.IMEI, strNo);
        }
        boolean zQr = qr();
        String strOp = op();
        if (TextUtils.isEmpty(strOp)) {
            return zQr ? no(pq(), context) : mn(pq(), context);
        }
        return zQr ? new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.SN, strOp) : new com.huawei.hianalytics.mn.op.mn.mn(com.huawei.hianalytics.mn.op.mn.no.UDID, mn(strOp));
    }
}
