package com.google.android.libraries.navigation.internal.gy;

import com.google.android.libraries.navigation.internal.di.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements com.google.android.libraries.navigation.internal.gt.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public by f25545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.di.k f25546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.di.aj f25547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile aq f25548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.mb.b f25549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f25550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference f25551g = new AtomicReference(p.NEW);

    public q(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ir.e eVar) {
        this.f25549e = bVar;
        this.f25550f = eVar;
    }

    private static void e(List list, aq aqVar) {
        if (aqVar != null) {
            list.add(aqVar);
        }
    }

    private final void f() {
        AtomicReference atomicReference = this.f25551g;
        p pVar = p.NEW;
        p pVar2 = p.REGISTERING;
        if (o.a(atomicReference, pVar, pVar2)) {
            com.google.android.libraries.navigation.internal.ir.e eVar = this.f25550f;
            fv fvVar = new fv();
            com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.DANGEROUS_PUBLISHER_THREAD;
            fvVar.b(com.google.android.libraries.navigation.internal.di.l.class, new s(0, com.google.android.libraries.navigation.internal.di.l.class, this, apVar));
            fvVar.b(com.google.android.libraries.navigation.internal.di.ak.class, new s(1, com.google.android.libraries.navigation.internal.di.ak.class, this, apVar));
            fvVar.b(com.google.android.libraries.navigation.internal.di.af.class, new s(2, com.google.android.libraries.navigation.internal.di.af.class, this, apVar));
            eVar.c(this, fvVar.a());
            if (o.a(this.f25551g, pVar2, p.ACTIVE)) {
                return;
            }
            ar.k(this.f25551g.get() == p.DESTROYED);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gt.f
    public final bh a() {
        f();
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.gt.b bVarC = c();
                if (bVarC != null) {
                    return ax.g(bVarC);
                }
                by byVar = this.f25545a;
                if (byVar != null) {
                    return ax.h(byVar);
                }
                by byVar2 = new by();
                this.f25545a = byVar2;
                return ax.h(byVar2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final synchronized com.google.android.libraries.navigation.internal.di.k b() {
        return this.f25546b;
    }

    public final com.google.android.libraries.navigation.internal.gt.b c() {
        com.google.android.libraries.navigation.internal.di.k kVar = this.f25546b;
        if (kVar == null || com.google.android.libraries.navigation.internal.di.ap.c(kVar, this.f25549e)) {
            return null;
        }
        return d();
    }

    public final com.google.android.libraries.navigation.internal.gt.b d() {
        com.google.android.libraries.navigation.internal.di.k kVar;
        f();
        synchronized (this) {
            kVar = this.f25546b;
        }
        ArrayList arrayList = new ArrayList(4);
        e(arrayList, kVar);
        e(arrayList, this.f25547c);
        e(arrayList, this.f25548d);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new com.google.android.libraries.navigation.internal.gt.a("X-Geo", arrayList);
    }
}
