package com.huawei.hianalytics.mn.op.no;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class mn {

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private static mn f43013no;
    private Context mn;

    /* JADX INFO: renamed from: com.huawei.hianalytics.mn.op.no.mn$mn, reason: collision with other inner class name */
    static class C0148mn extends no {
        String mn;

        /* JADX INFO: renamed from: no, reason: collision with root package name */
        String f43014no;

        public C0148mn(String str, String str2) {
            this.mn = str;
            this.f43014no = str2;
        }

        @Override // com.huawei.hianalytics.mn.op.no.no
        public String mn() {
            return com.huawei.hianalytics.mn.mn.mn.no(this.mn, this.f43014no);
        }

        @Override // com.huawei.hianalytics.mn.op.no.no
        public String no() {
            return com.huawei.hianalytics.mn.mn.mn.mn(this.mn, this.f43014no);
        }

        @Override // com.huawei.hianalytics.mn.op.no.no
        public String op() {
            return com.huawei.hianalytics.mn.mn.mn.pq(this.mn, this.f43014no);
        }

        @Override // com.huawei.hianalytics.mn.op.no.no
        public int pq() {
            return (com.huawei.hianalytics.mn.mn.mn.tu(this.mn, this.f43014no) ? 4 : 0) | (com.huawei.hianalytics.mn.mn.mn.st(this.mn, this.f43014no) ? 2 : 0) | (com.huawei.hianalytics.mn.mn.mn.a(this.mn, this.f43014no) ? 1 : 0);
        }

        @Override // com.huawei.hianalytics.mn.op.no.no
        public String mn(String str) {
            return com.huawei.hianalytics.mn.no.mn.no.mn().mn(str);
        }
    }

    public com.huawei.hianalytics.mn.op.mn.mn mn(String str, String str2) {
        return new C0148mn(str, str2).mn(this.mn);
    }

    public Pair<String, String> no(String str, String str2) {
        if (!com.huawei.hianalytics.mn.mn.mn.rs(str, str2)) {
            return new Pair<>("", "");
        }
        String strE = com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().e();
        String strF = com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().f();
        if (!TextUtils.isEmpty(strE) && !TextUtils.isEmpty(strF)) {
            return new Pair<>(strE, strF);
        }
        Pair<String, String> pairSt = op.st(this.mn);
        com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().c((String) pairSt.first);
        com.huawei.hianalytics.mn.no.op.mn.mn.mn().op().d((String) pairSt.second);
        return pairSt;
    }

    public String op(String str, String str2) {
        return pq.no(str, str2);
    }

    public String pq(String str, String str2) {
        return com.huawei.hianalytics.mn.no.no.no.mn(this.mn, str, str2);
    }

    public String qr(String str, String str2) {
        return com.huawei.hianalytics.mn.no.no.no.no(this.mn, str, str2);
    }

    public String rs(String str, String str2) {
        return pq.mn(str, str2);
    }

    public static mn mn() {
        mn mnVar;
        synchronized (mn.class) {
            try {
                if (f43013no == null) {
                    f43013no = new mn();
                }
                mnVar = f43013no;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mnVar;
    }

    public String mn(boolean z6) {
        if (!z6) {
            return "";
        }
        String strSt = com.huawei.hianalytics.mn.mn.no.st();
        if (TextUtils.isEmpty(strSt)) {
            strSt = com.huawei.hianalytics.mn.no.uv.mn.no(this.mn, "global_v2", "uuid", "");
            if (TextUtils.isEmpty(strSt)) {
                strSt = UUID.randomUUID().toString().replace("-", "");
                com.huawei.hianalytics.mn.no.uv.mn.mn(this.mn, "global_v2", "uuid", strSt);
            }
            com.huawei.hianalytics.mn.mn.no.mn(strSt);
        }
        return strSt;
    }

    public void mn(Context context) {
        if (this.mn == null) {
            this.mn = context;
        }
    }
}
