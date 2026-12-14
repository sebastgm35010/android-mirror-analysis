package com.google.android.libraries.navigation.internal.ft;

import android.location.Location;
import com.google.android.libraries.navigation.internal.p002do.ai;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class p implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24497a = "p";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f24498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f24499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Location f24500d;

    public p(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.mb.b bVar, Location location) {
        this.f24498b = eVar;
        this.f24499c = bVar;
        this.f24500d = location;
    }

    @Override // com.google.android.libraries.navigation.internal.ft.c
    public final void a(t tVar) {
        while (tVar.e()) {
            this.f24500d.setTime(this.f24499c.g().toEpochMilli());
            this.f24500d.setElapsedRealtimeNanos(TimeUnit.MILLISECONDS.toNanos(this.f24499c.c()));
            this.f24498b.b(new ai(6, 6, 30.0f, 30.0f, false));
            this.f24498b.b(new com.google.android.libraries.navigation.internal.p002do.a(this.f24500d));
            tVar.f();
            tVar.g();
        }
    }
}
