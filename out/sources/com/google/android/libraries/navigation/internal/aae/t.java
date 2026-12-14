package com.google.android.libraries.navigation.internal.aae;

import android.os.SystemClock;
import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bc;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f6195a = "t";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f6196b = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicInteger f6197c = new AtomicInteger(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.a f6198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f6199e = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final StringBuilder f6200f;

    public t(List list, com.google.android.libraries.navigation.internal.aad.a aVar) {
        this.f6198d = aVar;
        synchronized (this) {
            try {
                StringBuilder sb = new StringBuilder("DRD");
                this.f6200f = sb;
                sb.append("(");
                sb.append(f6197c.incrementAndGet());
                sb.append("): ");
                String str = "";
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    n nVar = (n) it.next();
                    this.f6200f.append(str);
                    str = "|";
                    this.f6200f.append(nVar.h());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f6199e;
        this.f6200f.append(SearchAddress.SEPARATOR);
        if (jElapsedRealtime < 1000) {
            this.f6200f.append("<1s");
            return;
        }
        StringBuilder sb = this.f6200f;
        sb.append(jElapsedRealtime / 1000);
        sb.append(bc.aH);
    }

    public final synchronized void b(int i7) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f6199e;
            if (i7 >= 8192) {
                int i8 = (int) jElapsedRealtime;
                if (i8 <= f6196b) {
                    int millis = (((int) TimeUnit.SECONDS.toMillis(1L)) * i7) / i8;
                    com.google.android.libraries.navigation.internal.aad.p.f(f6195a, 3);
                }
            }
            this.f6200f.append(SearchAddress.SEPARATOR);
            if (i7 < 1000) {
                this.f6200f.append("<1kb");
            } else {
                StringBuilder sb = this.f6200f;
                sb.append(i7 / 1000);
                sb.append("kb");
            }
            com.google.android.libraries.navigation.internal.aad.p.f(f6195a, 3);
        } catch (Throwable th) {
            throw th;
        }
    }
}
