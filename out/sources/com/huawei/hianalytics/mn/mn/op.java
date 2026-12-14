package com.huawei.hianalytics.mn.mn;

import com.huawei.hianalytics.mn.no.op.mn.qr;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class op {
    public static boolean a(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        if (opVarF != null) {
            return opVarF.f();
        }
        return false;
    }

    public static boolean b(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        if (opVarF != null) {
            return opVarF.d();
        }
        return true;
    }

    public static Map<String, String> c(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        if (opVarF != null) {
            return opVarF.mn();
        }
        return null;
    }

    public static String d(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        return opVarF != null ? opVarF.g() : "";
    }

    public static long e(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        if (opVarF != null) {
            return opVarF.h();
        }
        return 0L;
    }

    private static com.huawei.hianalytics.mn.no.op.mn.op f(String str, String str2) {
        qr qrVarMn = com.huawei.hianalytics.mn.no.op.mn.mn.mn().mn(str);
        if (qrVarMn == null) {
            return null;
        }
        if (!"alltype".equals(str2)) {
            return qrVarMn.mn(str2);
        }
        com.huawei.hianalytics.mn.no.op.mn.op opVarMn = qrVarMn.mn("oper");
        return opVarMn == null ? qrVarMn.mn("maint") : opVarMn;
    }

    public static String mn(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        return opVarF != null ? opVarF.c() : "";
    }

    public static String no(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        return opVarF != null ? opVarF.st() : "";
    }

    public static String op(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        return opVarF != null ? opVarF.tu() : "";
    }

    public static String pq(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        return opVarF != null ? opVarF.uv() : "";
    }

    public static String qr(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        return opVarF != null ? opVarF.a() : "";
    }

    public static String rs(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        return opVarF != null ? opVarF.b() : "";
    }

    public static int st(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        if (opVarF != null) {
            return opVarF.op();
        }
        return 7;
    }

    public static int tu(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        if (opVarF != null) {
            return opVarF.pq();
        }
        return 10;
    }

    public static boolean uv(String str, String str2) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        if (opVarF != null) {
            return opVarF.e();
        }
        return true;
    }

    public static void mn(String str, String str2, long j7) {
        com.huawei.hianalytics.mn.no.op.mn.op opVarF = f(str, str2);
        if (opVarF != null) {
            opVarF.mn(j7);
        }
    }
}
