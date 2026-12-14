package com.google.android.libraries.navigation.internal.gy;

import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements com.google.android.libraries.navigation.internal.gt.f, com.google.android.libraries.navigation.internal.p003if.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f25572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f25573c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ie.g f25577g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f25574d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f25575e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f25576f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final by f25571a = new by();

    public z(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.ie.g gVar, Executor executor) {
        this.f25572b = eVar;
        this.f25577g = gVar;
        this.f25573c = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.gt.f
    public final bh a() {
        bh bhVarH;
        com.google.android.libraries.navigation.internal.gt.b bVarB = b();
        if (Boolean.parseBoolean((String) ((com.google.android.libraries.navigation.internal.gt.a) bVarB).f25235a)) {
            return ax.g(bVarB);
        }
        synchronized (this) {
            bhVarH = ax.h(this.f25571a);
        }
        return bhVarH;
    }

    public final com.google.android.libraries.navigation.internal.gt.b b() {
        if (!this.f25574d.getAndSet(true)) {
            com.google.android.libraries.navigation.internal.ir.e eVar = this.f25572b;
            fv fvVar = new fv();
            fvVar.b(com.google.android.libraries.navigation.internal.gk.r.class, new ab(com.google.android.libraries.navigation.internal.gk.r.class, this, com.google.android.libraries.navigation.internal.io.ap.DANGEROUS_PUBLISHER_THREAD));
            eVar.c(this, fvVar.a());
            this.f25577g.c(this, this.f25573c);
        }
        return new com.google.android.libraries.navigation.internal.gt.a("NonDefaultClientParametersReady", Boolean.toString(this.f25576f));
    }

    public final void c(boolean z6) {
        by byVar;
        if (z6) {
            this.f25576f = true;
            com.google.android.libraries.navigation.internal.gt.b bVarB = b();
            synchronized (this) {
                byVar = this.f25571a;
            }
            byVar.d(bVarB);
            if (this.f25575e.getAndSet(true)) {
                return;
            }
            this.f25572b.e(this);
            this.f25577g.d(this);
        }
    }
}
