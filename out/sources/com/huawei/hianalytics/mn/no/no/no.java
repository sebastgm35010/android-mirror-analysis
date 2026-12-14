package com.huawei.hianalytics.mn.no.no;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.mn.no.op.mn.pq;

/* JADX INFO: loaded from: classes5.dex */
public abstract class no {
    public static String mn(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(com.huawei.hianalytics.mn.mn.mn.op(str, str2))) {
            return com.huawei.hianalytics.mn.mn.mn.op(str, str2);
        }
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "getAndroidId(): to getConfigByType()");
        return op(context, str, str2);
    }

    public static String no(Context context, String str, String str2) {
        if (!str2.equals("oper") && !str2.equals("maint") && !str2.equals("diffprivacy") && !str2.equals("preins")) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "getChannel(): Invalid type: ".concat(str2));
            return "";
        }
        return pq(context, str, str2);
    }

    private static String op(Context context, String str, String str2) {
        if (!com.huawei.hianalytics.mn.mn.mn.uv(str, str2)) {
            return "";
        }
        if (TextUtils.isEmpty(com.huawei.hianalytics.mn.mn.no.op())) {
            com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().rs(mn.op(context));
        }
        return com.huawei.hianalytics.mn.mn.no.op();
    }

    private static String pq(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(com.huawei.hianalytics.mn.mn.op.no(str, str2))) {
            return com.huawei.hianalytics.mn.mn.op.no(str, str2);
        }
        pq pqVarOp = com.huawei.hianalytics.mn.no.op.mn.mn.mn().op();
        if (TextUtils.isEmpty(pqVarOp.qr())) {
            String strPq = mn.pq(context);
            if (!com.huawei.hianalytics.mn.no.b.op.mn("channel", strPq, 256)) {
                strPq = "";
            }
            pqVarOp.no(strPq);
        }
        return pqVarOp.qr();
    }
}
