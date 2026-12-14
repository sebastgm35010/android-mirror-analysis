package com.huawei.hianalytics.mn.no.pq;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class mn {
    private static mn mn = new mn();

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private final Object f42998no = new Object();
    private String op;

    public static mn mn() {
        return mn;
    }

    private String op() {
        return com.huawei.hianalytics.mn.no.mn.no.mn().mn(com.huawei.hianalytics.mn.no.mn.no.mn.AES).mn(com.huawei.hianalytics.mn.no.st.no.mn().op(), com.huawei.hianalytics.mn.no.uv.mn.no(com.huawei.hianalytics.mn.mn.no.a(), "global_v2", "common_prop", ""));
    }

    private void pq() {
        com.huawei.hianalytics.mn.no.uv.mn.mn(com.huawei.hianalytics.mn.mn.no.a(), "global_v2", "common_prop", com.huawei.hianalytics.mn.no.mn.no.mn().mn(com.huawei.hianalytics.mn.no.mn.no.mn.AES).no(com.huawei.hianalytics.mn.no.st.no.mn().op(), this.op));
    }

    public String no() {
        String str;
        synchronized (this.f42998no) {
            try {
                if (TextUtils.isEmpty(this.op)) {
                    this.op = op();
                }
                str = this.op;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public void mn(String str) {
        synchronized (this.f42998no) {
            this.op = str;
            pq();
        }
    }
}
