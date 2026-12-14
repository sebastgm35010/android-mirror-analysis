package com.google.android.libraries.navigation.internal.dy;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.di.ap;

/* JADX INFO: loaded from: classes4.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f23424a;

    public t(z zVar) {
        this.f23424a = zVar;
    }

    public static final void g() {
        com.google.android.libraries.navigation.internal.db.a aVar = com.google.android.libraries.navigation.internal.db.a.TRAFFIC;
        throw null;
    }

    public final void a(com.google.android.libraries.navigation.internal.p002do.p pVar) {
        z zVar = this.f23424a;
        if (zVar.f23442l) {
            com.google.android.libraries.navigation.internal.dx.l lVar = zVar.f23448r;
            if ((lVar instanceof com.google.android.libraries.navigation.internal.dx.p) && ((com.google.android.libraries.navigation.internal.dx.p) lVar).q(pVar)) {
                synchronized (this.f23424a.f23447q) {
                    try {
                        z zVar2 = this.f23424a;
                        if (zVar2.f23447q.f23693p) {
                            zVar2.s();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void b(com.google.android.libraries.navigation.internal.df.a aVar) {
        if (this.f23424a.f23442l) {
            if (aVar.l() == com.google.android.libraries.navigation.internal.di.f.f22647b) {
                this.f23424a.f23438h = aVar.h();
            } else if (aVar.h() - this.f23424a.f23438h < 500) {
                return;
            }
            com.google.android.libraries.navigation.internal.dx.l lVar = this.f23424a.f23448r;
            if ((lVar instanceof com.google.android.libraries.navigation.internal.dx.p) && ((com.google.android.libraries.navigation.internal.dx.p) lVar).p(aVar)) {
                synchronized (this.f23424a.f23447q) {
                    try {
                        z zVar = this.f23424a;
                        if (zVar.f23447q.f23693p) {
                            zVar.s();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void c(com.google.android.libraries.navigation.internal.di.p pVar) {
        z zVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MyLocationController.onGmmLocationEvent");
        try {
            z zVar2 = this.f23424a;
            com.google.android.libraries.navigation.internal.di.o oVarD = pVar.d();
            if (oVarD != null) {
                zVar2.f23436f.c(oVarD, oVarD.k());
            }
            com.google.android.libraries.navigation.internal.di.o oVarD2 = pVar.d();
            z zVar3 = this.f23424a;
            zVar3.f23446p = oVarD2 != null;
            if (oVarD2 == null) {
                zVar3.A = null;
                zVar3.q();
                synchronized (this.f23424a.f23447q) {
                    this.f23424a.f23447q.b();
                }
            } else {
                com.google.android.libraries.navigation.internal.no.i iVar = zVar3.f23441k;
                if (iVar == null) {
                    ((com.google.android.libraries.navigation.internal.ye.h) z.f23431a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(396)).p("mapContainer is null in onGmmLocationEvent().");
                } else {
                    zVar3.A = oVarD2;
                    iVar.k();
                    z zVar4 = this.f23424a;
                    if (!(zVar4.f23432b.f16515j ? ap.c(zVar4.A, zVar4.f23434d) : ap.b(zVar4.A.l(), this.f23424a.f23434d.g().toEpochMilli()))) {
                        com.google.android.libraries.navigation.internal.no.i iVar2 = this.f23424a.f23441k;
                        if (iVar2.f29387x.compareAndSet(false, true)) {
                            iVar2.f29386w.i();
                        }
                    }
                    synchronized (this.f23424a) {
                        try {
                            z zVar5 = this.f23424a;
                            if (!zVar5.f23445o) {
                                zVar5.i();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    z zVar6 = this.f23424a;
                    boolean zM = zVar6.f23448r.m(zVar6.A);
                    synchronized (this.f23424a.f23447q) {
                        try {
                            long jL = this.f23424a.A.A() ? this.f23424a.A.l() : this.f23424a.f23434d.g().toEpochMilli();
                            z zVar7 = this.f23424a;
                            zVar7.f23447q.f23688k = jL;
                            long jK = zVar7.A.k();
                            zVar = this.f23424a;
                            zVar.f23447q.f23689l = jK;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (zM) {
                        zVar.s();
                    }
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th3) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    public final void d(com.google.android.libraries.navigation.internal.dd.d dVar) {
        m mVar = this.f23424a.f23443m;
        boolean z6 = dVar.f22432b;
        mVar.f23391q = z6;
        mVar.f23392r = dVar.f22433c;
        if (mVar.f23385k != null) {
            com.google.android.libraries.navigation.internal.ea.ad adVar = mVar.f23385k;
            adVar.f23506b = z6;
            if (!z6) {
                adVar.f23510f = null;
            }
        }
        this.f23424a.s();
    }

    public final void e() {
        this.f23424a.i();
        this.f23424a.s();
    }

    public final void f() {
        this.f23424a.i();
    }
}
