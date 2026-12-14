package com.google.android.libraries.navigation.internal.ql;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f33766a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ih.e f33767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f33768c;

    public f(com.google.android.libraries.navigation.internal.ih.e eVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f33767b = eVar;
        this.f33768c = bVar;
    }

    public final void a(int i7) {
        Long l6;
        long epochMilli = this.f33768c.g().toEpochMilli();
        Map map = this.f33766a;
        Integer numValueOf = Integer.valueOf(i7);
        long jLongValue = Long.MAX_VALUE;
        if (map.containsKey(numValueOf) && (l6 = (Long) this.f33766a.get(numValueOf)) != null) {
            jLongValue = epochMilli - l6.longValue();
        }
        if (jLongValue > TimeUnit.HOURS.toMillis(12L)) {
            this.f33767b.a(com.google.android.libraries.navigation.internal.za.e.d(i7));
            this.f33766a.put(numValueOf, Long.valueOf(epochMilli));
        }
    }
}
