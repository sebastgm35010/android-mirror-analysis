package com.huawei.hianalytics.mn.pq;

import android.util.Pair;
import com.huawei.hianalytics.mn.mn.op;
import com.huawei.hianalytics.mn.no.op.no.qr;
import com.huawei.hianalytics.mn.no.pq.pq;
import com.huawei.hianalytics.mn.no.pq.st;
import com.huawei.hianalytics.mn.op.mn.no;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class mn extends pq {

    /* JADX INFO: renamed from: com.huawei.hianalytics.mn.pq.mn$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] mn;

        static {
            int[] iArr = new int[no.values().length];
            mn = iArr;
            try {
                iArr[no.SN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                mn[no.IMEI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                mn[no.UDID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static qr mn(List<com.huawei.hianalytics.mn.no.op.no.pq> list, String str, String str2, String str3, String str4) {
        com.huawei.hianalytics.mn.no.qr.mn.no("hmsSdk", "generate UploadData");
        qr qrVarMn = pq.mn();
        if (qrVarMn == null) {
            return null;
        }
        qrVarMn.mn(no(st.mn().pq(), str, str2, str3));
        qrVarMn.mn(op(str, str2));
        qrVarMn.mn(no(str2, str, str4));
        qrVarMn.mn(op.rs(str, str2));
        qrVarMn.mn(list);
        return qrVarMn;
    }

    protected static com.huawei.hianalytics.mn.qr.no no(String str, String str2, String str3, String str4) {
        com.huawei.hianalytics.mn.qr.no noVarMn = pq.mn(str, str2, str3, str4);
        String strMn = com.huawei.hianalytics.mn.op.no.mn.mn().mn(op.b(str2, str3));
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strMn2 = com.huawei.hianalytics.mn.no.mn.no.mn().mn(com.huawei.hianalytics.mn.mn.no.qr() + strMn + jCurrentTimeMillis);
        noVarMn.no(String.valueOf(jCurrentTimeMillis));
        noVarMn.st(strMn2);
        return noVarMn;
    }

    protected static com.huawei.hianalytics.mn.qr.mn op(String str, String str2) {
        com.huawei.hianalytics.mn.qr.mn mnVarMn = pq.mn(str, str2);
        com.huawei.hianalytics.mn.op.mn.mn mnVarMn2 = com.huawei.hianalytics.mn.op.no.mn.mn().mn(str, str2);
        mnVarMn.rs(com.huawei.hianalytics.mn.op.no.mn.mn().mn(op.b(str, str2)));
        mnVarMn.pq(op.mn(str, str2));
        mnVarMn.st(com.huawei.hianalytics.mn.op.no.mn.mn().op(str, str2));
        int i7 = AnonymousClass1.mn[mnVarMn2.mn().ordinal()];
        if (i7 == 1) {
            mnVarMn.op(mnVarMn2.no());
        } else if (i7 == 2) {
            mnVarMn.no(mnVarMn2.no());
        } else if (i7 == 3) {
            mnVarMn.qr(mnVarMn2.no());
        }
        return mnVarMn;
    }

    protected static com.huawei.hianalytics.mn.qr.op no(String str, String str2, String str3) {
        com.huawei.hianalytics.mn.qr.op opVarMn = pq.mn(str, str2, str3);
        Pair<String, String> pairNo = com.huawei.hianalytics.mn.op.no.mn.mn().no(str2, str);
        opVarMn.rs((String) pairNo.first);
        opVarMn.st((String) pairNo.second);
        opVarMn.tu(com.huawei.hianalytics.mn.no.no.mn.no());
        opVarMn.qr(com.huawei.hianalytics.mn.op.no.mn.mn().rs(str2, str));
        return opVarMn;
    }

    public static Map<String, String> op(String str, String str2, String str3) {
        Map<String, String> mapNo = pq.no(str, str3);
        Map<String, String> mapC = op.c(str, str2);
        if (mapC == null) {
            return mapNo;
        }
        mapNo.putAll(mapC);
        return mapNo;
    }
}
