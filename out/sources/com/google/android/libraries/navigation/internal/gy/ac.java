package com.google.android.libraries.navigation.internal.gy;

import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements com.google.android.libraries.navigation.internal.gt.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private by f25433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.di.z f25434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f25435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f25436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f25437e = new AtomicBoolean(false);

    public ac(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ir.e eVar) {
        this.f25435c = bVar;
        this.f25436d = eVar;
    }

    private final com.google.android.libraries.navigation.internal.gt.b d() {
        com.google.android.libraries.navigation.internal.di.z zVar = this.f25434b;
        if (zVar == null) {
            return null;
        }
        if (com.google.android.libraries.navigation.internal.di.ap.d(zVar, zVar.f22750a, this.f25435c)) {
            return null;
        }
        return b();
    }

    private final void e() {
        if (this.f25437e.getAndSet(true)) {
            return;
        }
        com.google.android.libraries.navigation.internal.ir.e eVar = this.f25436d;
        fv fvVar = new fv();
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.DANGEROUS_PUBLISHER_THREAD;
        fvVar.b(com.google.android.libraries.navigation.internal.di.l.class, new ae(0, com.google.android.libraries.navigation.internal.di.l.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.di.aa.class, new ae(1, com.google.android.libraries.navigation.internal.di.aa.class, this, apVar));
        eVar.c(this, fvVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.gt.f
    public final bh a() {
        e();
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.gt.b bVarD = d();
                if (bVarD != null) {
                    return ax.g(bVarD);
                }
                by byVar = this.f25433a;
                if (byVar != null) {
                    return ax.h(byVar);
                }
                by byVar2 = new by();
                this.f25433a = byVar2;
                return ax.h(byVar2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final com.google.android.libraries.navigation.internal.gt.b b() {
        e();
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.di.z zVar = this.f25434b;
                if (zVar == null) {
                    return null;
                }
                return new com.google.android.libraries.navigation.internal.gt.a("X-Geo", ht.d(zVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(com.google.android.libraries.navigation.internal.di.z zVar) {
        com.google.android.libraries.navigation.internal.gt.b bVarD;
        by byVar;
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.di.z zVar2 = this.f25434b;
                if (zVar2 != null && zVar2.k() >= zVar.k()) {
                    zVar = zVar2;
                }
                this.f25434b = zVar;
                bVarD = d();
                byVar = null;
                if (bVarD != null) {
                    by byVar2 = this.f25433a;
                    this.f25433a = null;
                    byVar = byVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (byVar != null) {
            byVar.d(bVarD);
        }
    }
}
