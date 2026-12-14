package com.huawei.hianalytics.mn.mn;

import com.huawei.hianalytics.mn.no.op.mn.qr;

/* JADX INFO: loaded from: classes5.dex */
public abstract class mn {
    public static boolean a(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.no noVarB = b(str, str2);
        return noVarB != null && noVarB.no();
    }

    private static com.huawei.hianalytics.mn.no.op.mn.no b(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarMn;
        qr qrVarMn = com.huawei.hianalytics.mn.no.op.mn.mn.mn().mn(str);
        if (qrVarMn == null || (opVarMn = qrVarMn.mn(str2)) == null) {
            return null;
        }
        return opVarMn.no();
    }

    public static String mn(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.no noVarB = b(str, str2);
        return noVarB != null ? noVarB.qr() : "";
    }

    public static String no(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.no noVarB = b(str, str2);
        return noVarB != null ? noVarB.rs() : "";
    }

    public static String op(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.no noVarB = b(str, str2);
        return noVarB != null ? noVarB.st() : "";
    }

    public static String pq(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.no noVarB = b(str, str2);
        return noVarB != null ? noVarB.tu() : "";
    }

    public static boolean qr(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarMn;
        qr qrVarMn = com.huawei.hianalytics.mn.no.op.mn.mn.mn().mn(str);
        if (qrVarMn == null || (opVarMn = qrVarMn.mn(str2)) == null) {
            return false;
        }
        return opVarMn.qr();
    }

    public static boolean rs(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarMn;
        qr qrVarMn = com.huawei.hianalytics.mn.no.op.mn.mn.mn().mn(str);
        if (qrVarMn == null || (opVarMn = qrVarMn.mn(str2)) == null) {
            return false;
        }
        return opVarMn.rs();
    }

    public static boolean st(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.no noVarB = b(str, str2);
        return noVarB != null && noVarB.mn();
    }

    public static boolean tu(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.no noVarB = b(str, str2);
        return noVarB != null && noVarB.op();
    }

    public static boolean uv(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.no noVarB = b(str, str2);
        return noVarB != null && noVarB.pq();
    }
}
