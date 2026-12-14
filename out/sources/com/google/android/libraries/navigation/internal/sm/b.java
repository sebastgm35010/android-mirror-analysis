package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.ya.ah;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f35712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f35713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35715d;

    public b(int i7, long j7, List list, Long l6) {
        this.f35715d = i7;
        this.f35712a = er.o(list);
        this.f35714c = j7;
        this.f35713b = l6;
    }

    public final String toString() {
        Locale locale = Locale.US;
        Object[] objArr = new Object[4];
        objArr[0] = this.f35713b;
        objArr[1] = this.f35715d != 1 ? "DROPOFF" : "PICKUP";
        objArr[2] = Long.valueOf(this.f35714c);
        objArr[3] = new ah(",").f(this.f35712a);
        return String.format(locale, "sessionId: 0x%016x, type: %s, timestamp: %d, transactionIds: {%s}", objArr);
    }
}
