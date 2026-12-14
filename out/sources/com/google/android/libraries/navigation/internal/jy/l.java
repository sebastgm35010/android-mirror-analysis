package com.google.android.libraries.navigation.internal.jy;

import android.database.sqlite.SQLiteDatabase;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.aef.ld;
import com.google.android.libraries.navigation.internal.aef.le;
import com.google.android.libraries.navigation.internal.hc.ao;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class l extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f27256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27257b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ao f27258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Executor f27259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f27260g;

    public l(com.google.android.libraries.navigation.internal.dq.c cVar, ao aoVar, Executor executor, t tVar, com.google.android.libraries.navigation.internal.mb.b bVar, boolean z6) {
        super(cVar);
        this.f27258e = aoVar;
        this.f27259f = executor;
        this.f27256a = tVar;
        this.f27260g = bVar;
        this.f27257b = true;
    }

    private final boolean j(com.google.android.libraries.navigation.internal.fz.h hVar) {
        return hVar.f() && hVar.equals(f());
    }

    @Override // com.google.android.libraries.navigation.internal.jy.p
    protected final void a(com.google.android.libraries.navigation.internal.fz.h hVar, com.google.android.libraries.navigation.internal.jv.c cVar, y yVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GmmServerLoggingClient.process");
        try {
            i(hVar, cVar, yVar);
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.jy.p
    protected final void b(o oVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GmmServerLoggingClient.send");
        try {
            com.google.android.libraries.navigation.internal.fz.h hVar = ((b) oVar).f27235a;
            if (!hVar.g() || hVar.equals(f())) {
                ld ldVar = (ld) le.f17506a.q();
                nk it = ((b) oVar).f27236b.iterator();
                while (it.hasNext()) {
                    lc lcVarE = ((com.google.android.libraries.navigation.internal.jv.c) it.next()).e();
                    if (!ldVar.f15117b.G()) {
                        ldVar.x();
                    }
                    le leVar = (le) ldVar.f15117b;
                    lcVarE.getClass();
                    bz bzVar = leVar.f17509c;
                    if (!bzVar.c()) {
                        leVar.f17509c = bi.y(bzVar);
                    }
                    leVar.f17509c.add(lcVarE);
                }
                long jC = this.f27260g.c();
                if (!ldVar.f15117b.G()) {
                    ldVar.x();
                }
                le leVar2 = (le) ldVar.f15117b;
                leVar2.f17508b |= 1;
                leVar2.f17510d = jC;
                boolean zJ = j(hVar);
                if (!ldVar.f15117b.G()) {
                    ldVar.x();
                }
                le leVar3 = (le) ldVar.f15117b;
                leVar3.f17508b |= 2;
                leVar3.f17511e = zJ;
                com.google.android.libraries.navigation.internal.gt.c cVarB = this.f27258e.b();
                cVarB.f25241e = true != hVar.f() ? null : hVar;
                com.google.android.libraries.navigation.internal.go.f fVar = (com.google.android.libraries.navigation.internal.go.f) com.google.android.libraries.navigation.internal.go.i.f25076a.q();
                boolean zJ2 = j(hVar);
                if (!fVar.f15117b.G()) {
                    fVar.x();
                }
                com.google.android.libraries.navigation.internal.go.i iVar = (com.google.android.libraries.navigation.internal.go.i) fVar.f15117b;
                iVar.f25078b |= 1;
                iVar.f25079c = zJ2;
                cVarB.f25237a = (com.google.android.libraries.navigation.internal.go.i) fVar.v();
                com.google.android.libraries.navigation.internal.go.j jVar = (com.google.android.libraries.navigation.internal.go.j) com.google.android.libraries.navigation.internal.go.k.f25088a.q();
                int i7 = ((com.google.android.libraries.navigation.internal.go.k) jVar.f15117b).f25092d;
                if (((b) oVar).f27237c == y.HIGH) {
                    com.google.android.libraries.navigation.internal.gt.c cVarB2 = this.f27258e.b();
                    int i8 = i7 + 1;
                    if (!jVar.f15117b.G()) {
                        jVar.x();
                    }
                    com.google.android.libraries.navigation.internal.go.k kVar = (com.google.android.libraries.navigation.internal.go.k) jVar.f15117b;
                    kVar.f25090b |= 2;
                    kVar.f25092d = i8;
                    cVarB2.a((com.google.android.libraries.navigation.internal.go.k) jVar.v());
                }
                this.f27258e.c().a((le) ldVar.v(), new k(this, oVar), this.f27259f);
                com.google.android.libraries.navigation.internal.gt.c cVarB3 = this.f27258e.b();
                if (!jVar.f15117b.G()) {
                    jVar.x();
                }
                com.google.android.libraries.navigation.internal.go.k kVar2 = (com.google.android.libraries.navigation.internal.go.k) jVar.f15117b;
                kVar2.f25090b |= 2;
                kVar2.f25092d = i7;
                cVarB3.a((com.google.android.libraries.navigation.internal.go.k) jVar.v());
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jy.p
    protected final boolean c() {
        return true;
    }

    public final void d() {
        t tVar = this.f27256a;
        final i iVar = tVar.f27277c;
        Objects.requireNonNull(iVar);
        tVar.a(new com.google.android.libraries.navigation.internal.hr.b() { // from class: com.google.android.libraries.navigation.internal.jy.s
            @Override // com.google.android.libraries.navigation.internal.hr.b
            public final Object a(Object obj, Object obj2) {
                final long jLongValue = ((Long) obj).longValue();
                final long jLongValue2 = ((Long) obj2).longValue();
                return iVar.a(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.jy.f
                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                    public final Object a(Object obj3) {
                        return ((SQLiteDatabase) obj3).query("userevent3_table", i.f27247a, "timestamp > ?", new String[]{Long.toString(jLongValue)}, null, null, "timestamp", Long.toString(jLongValue2));
                    }
                });
            }
        });
        h(this.f27256a.f27278d, y.HIGH);
    }

    public final void e(final com.google.android.libraries.navigation.internal.fz.h hVar) {
        final t tVar = this.f27256a;
        tVar.a(new com.google.android.libraries.navigation.internal.hr.b() { // from class: com.google.android.libraries.navigation.internal.jy.r
            @Override // com.google.android.libraries.navigation.internal.hr.b
            public final Object a(Object obj, Object obj2) {
                final long jLongValue = ((Long) obj).longValue();
                final long jLongValue2 = ((Long) obj2).longValue();
                final com.google.android.libraries.navigation.internal.fz.h hVar2 = hVar;
                return tVar.f27277c.a(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.jy.e
                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                    public final Object a(Object obj3) {
                        return ((SQLiteDatabase) obj3).query("userevent3_table", i.f27247a, "user_account_id = ? AND timestamp > ?", new String[]{i.b(hVar2), Long.toString(jLongValue)}, null, null, "timestamp", Long.toString(jLongValue2));
                    }
                });
            }
        });
        h(this.f27256a.f27278d, y.HIGH);
    }
}
