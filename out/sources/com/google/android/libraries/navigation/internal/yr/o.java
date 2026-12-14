package com.google.android.libraries.navigation.internal.yr;

import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.as;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bz;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public an f40632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private an f40633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private bz f40634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f40635d;

    public o() {
        com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f40633b = aVar;
        this.f40632a = aVar;
        this.f40634c = bz.f39521a;
        this.f40635d = q.f40640i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.concurrent.ScheduledExecutorService] */
    public final q a(br brVar, g gVar, as asVar) {
        boolean z6 = true;
        if (!this.f40633b.g() && !this.f40632a.g()) {
            z6 = false;
        }
        ar.l(z6, "Either executor or scheduledExecutorService needs to be set.");
        return new q(brVar, gVar, asVar, (Executor) this.f40633b.a(this.f40632a).c(), this.f40632a.g() ? this.f40632a.c() : p.f40636a, this.f40634c, this.f40635d);
    }

    public final void b(Executor executor) {
        this.f40633b = an.i(executor);
    }
}
