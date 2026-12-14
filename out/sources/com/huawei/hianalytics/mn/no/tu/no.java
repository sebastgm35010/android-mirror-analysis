package com.huawei.hianalytics.mn.no.tu;

import java.util.Calendar;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class no {
    private long mn = 1800000;

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private long f43009no = 30000;
    private volatile boolean op = false;
    private volatile long pq = 0;
    private mn qr = null;

    class mn {
        String mn = UUID.randomUUID().toString().replace("-", "");

        /* JADX INFO: renamed from: no, reason: collision with root package name */
        boolean f43010no;
        private long pq;

        mn(long j7) {
            this.mn += "_" + j7;
            this.pq = j7;
            this.f43010no = true;
            no.this.op = false;
        }

        private void no(long j7) {
            com.huawei.hianalytics.mn.no.qr.mn.no("SessionWrapper", "getNewSession() session is flush!");
            String string = UUID.randomUUID().toString();
            this.mn = string;
            this.mn = string.replace("-", "");
            this.mn += "_" + j7;
            this.pq = j7;
            this.f43010no = true;
        }

        void mn(long j7) {
            if (no.this.op) {
                no.this.op = false;
                no(j7);
            } else if (no(this.pq, j7) || mn(this.pq, j7)) {
                no(j7);
            } else {
                this.pq = j7;
                this.f43010no = false;
            }
        }

        private boolean mn(long j7, long j8) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j7);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j8);
            return (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? false : true;
        }

        private boolean no(long j7, long j8) {
            return j8 - j7 >= no.this.mn;
        }
    }

    public String mn() {
        mn mnVar = this.qr;
        if (mnVar != null) {
            return mnVar.mn;
        }
        com.huawei.hianalytics.mn.no.qr.mn.op("SessionWrapper", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    }

    public void op() {
        this.qr = null;
        this.pq = 0L;
        this.op = false;
    }

    void mn(long j7) {
        mn mnVar = this.qr;
        if (mnVar != null) {
            mnVar.mn(j7);
        } else {
            com.huawei.hianalytics.mn.no.qr.mn.no("SessionWrapper", "Session is first flush");
            this.qr = new mn(j7);
        }
    }

    public boolean no() {
        mn mnVar = this.qr;
        if (mnVar != null) {
            return mnVar.f43010no;
        }
        com.huawei.hianalytics.mn.no.qr.mn.op("SessionWrapper", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    }
}
