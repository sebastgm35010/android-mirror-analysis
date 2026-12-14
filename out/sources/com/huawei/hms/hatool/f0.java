package com.huawei.hms.hatool;

import java.util.Calendar;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f43350a = 1800000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f43351b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f43352c = null;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f43353a = UUID.randomUUID().toString().replace("-", "");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f43354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f43355c;

        public a(long j7) {
            this.f43353a += "_" + j7;
            this.f43355c = j7;
            this.f43354b = true;
            f0.this.f43351b = false;
        }

        public void a(long j7) {
            if (f0.this.f43351b) {
                f0.this.f43351b = false;
                b(j7);
            } else if (b(this.f43355c, j7) || a(this.f43355c, j7)) {
                b(j7);
            } else {
                this.f43355c = j7;
                this.f43354b = false;
            }
        }

        public final void b(long j7) {
            y.c("hmsSdk", "getNewSession() session is flush!");
            String string = UUID.randomUUID().toString();
            this.f43353a = string;
            this.f43353a = string.replace("-", "");
            this.f43353a += "_" + j7;
            this.f43355c = j7;
            this.f43354b = true;
        }

        public final boolean a(long j7, long j8) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j7);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j8);
            return (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? false : true;
        }

        public final boolean b(long j7, long j8) {
            return j8 - j7 >= f0.this.f43350a;
        }
    }

    public String a() {
        a aVar = this.f43352c;
        if (aVar != null) {
            return aVar.f43353a;
        }
        y.f("hmsSdk", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    }

    public void a(long j7) {
        a aVar = this.f43352c;
        if (aVar != null) {
            aVar.a(j7);
        } else {
            y.c("hmsSdk", "Session is first flush");
            this.f43352c = new a(j7);
        }
    }

    public boolean b() {
        a aVar = this.f43352c;
        if (aVar != null) {
            return aVar.f43354b;
        }
        y.f("hmsSdk", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    }
}
