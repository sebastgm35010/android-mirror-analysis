package com.huawei.hianalytics.mn.no.pq;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class st {
    private static st mn = new st();

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private mn f43002no = new mn();

    class mn {
        String mn;

        /* JADX INFO: renamed from: no, reason: collision with root package name */
        String f43003no;
        String op;
        long pq = 0;

        mn() {
        }

        void mn(long j7) {
            st.this.f43002no.pq = j7;
        }

        void no(String str) {
            st.this.f43002no.f43003no = str;
        }

        void op(String str) {
            st.this.f43002no.op = str;
        }

        void mn(String str) {
            st.this.f43002no.mn = str;
        }
    }

    private String rs() throws Throwable {
        InputStream inputStreamOpen;
        Throwable th;
        try {
            inputStreamOpen = com.huawei.hianalytics.mn.mn.no.a().getResources().getAssets().open("hianalytics_njjn");
            try {
                try {
                    String strMn = com.huawei.hianalytics.mn.no.b.pq.mn(inputStreamOpen);
                    com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) inputStreamOpen);
                    return strMn;
                } catch (IOException unused) {
                    com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "read pubKey error,the file is corrupted");
                    com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) inputStreamOpen);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) inputStreamOpen);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpen = null;
        } catch (Throwable th3) {
            inputStreamOpen = null;
            th = th3;
            com.huawei.hianalytics.mn.no.b.pq.mn((Closeable) inputStreamOpen);
            throw th;
        }
    }

    public void no() throws Throwable {
        long jQr = qr();
        if (jQr != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jQr > 43200000) {
                String str = this.f43002no.mn;
                String strNo = com.huawei.hianalytics.mn.no.mn.no.mn().no(com.huawei.hianalytics.mn.no.mn.no.mn.AES);
                String strNo2 = com.huawei.hianalytics.mn.no.mn.no.mn().mn(com.huawei.hianalytics.mn.no.mn.no.mn.RSA).no(str, strNo);
                this.f43002no.mn(jCurrentTimeMillis);
                this.f43002no.no(strNo);
                this.f43002no.op(strNo2);
                return;
            }
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String strRs = rs();
        if (TextUtils.isEmpty(strRs)) {
            com.huawei.hianalytics.mn.no.qr.mn.op("hmsSdk", "get rsa pubkey config error");
            return;
        }
        String strNo3 = com.huawei.hianalytics.mn.no.mn.no.mn().no(com.huawei.hianalytics.mn.no.mn.no.mn.AES);
        String strNo4 = com.huawei.hianalytics.mn.no.mn.no.mn().mn(com.huawei.hianalytics.mn.no.mn.no.mn.RSA).no(strRs, strNo3);
        this.f43002no.mn(strRs);
        this.f43002no.mn(jCurrentTimeMillis2);
        this.f43002no.no(strNo3);
        this.f43002no.op(strNo4);
    }

    public String op() {
        return this.f43002no.f43003no;
    }

    public String pq() {
        return this.f43002no.op;
    }

    public long qr() {
        return this.f43002no.pq;
    }

    public static st mn() {
        return mn;
    }
}
