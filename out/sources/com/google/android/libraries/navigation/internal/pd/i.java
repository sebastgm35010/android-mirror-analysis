package com.google.android.libraries.navigation.internal.pd;

import android.app.ActivityManager;
import android.content.Context;
import android.util.DisplayMetrics;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.navigation.internal.aef.ls;
import com.google.android.libraries.navigation.internal.gc.k;
import com.google.android.libraries.navigation.internal.gc.l;
import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.ps.x;
import com.google.android.libraries.navigation.internal.qd.bi;
import com.google.android.libraries.navigation.internal.qd.bn;
import com.google.android.libraries.navigation.internal.qd.bt;
import com.google.android.libraries.navigation.internal.qd.ce;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Objects;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.google.android.libraries.navigation.internal.nq.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nr.a f31272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ou.c f31273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pn.d f31274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oo.e f31275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qh.h f31276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f31277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ce f31278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ba f31279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qc.a f31280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final br f31281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final br f31282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qj.a f31283l;

    public i(final com.google.android.libraries.navigation.internal.nr.a aVar, final com.google.android.libraries.navigation.internal.qh.h hVar, bt btVar, final com.google.android.libraries.navigation.internal.qe.a aVar2, com.google.android.libraries.navigation.internal.qj.a aVar3, ba baVar) {
        Objects.requireNonNull(aVar);
        com.google.android.libraries.navigation.internal.ou.c cVar = new com.google.android.libraries.navigation.internal.ou.c(new c(aVar));
        this.f31273b = cVar;
        this.f31276e = hVar;
        this.f31283l = aVar3;
        this.f31279h = baVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("SharedMapComponentImpl.<init>");
        try {
            this.f31272a = aVar;
            this.f31274c = new com.google.android.libraries.navigation.internal.pn.d(aVar.u(), aVar.F(), bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pd.d
                /* JADX WARN: Code duplicated, block: B:12:0x0028  */
                /* JADX WARN: Code duplicated, block: B:9:0x001d  */
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    k kVar = l.f24765a;
                    com.google.android.libraries.navigation.internal.nr.a aVar4 = aVar;
                    boolean z6 = true;
                    if (k.a(aVar4.r())) {
                        ls lsVar = aVar4.Z().f17585l;
                        if (lsVar == null) {
                            lsVar = ls.f17544a;
                        }
                        if (!lsVar.f17546b) {
                            if (!aVar4.w().G()) {
                                z6 = false;
                            }
                        }
                    } else if (!aVar4.w().G()) {
                        z6 = false;
                    }
                    return Boolean.valueOf(z6);
                }
            }));
            this.f31277f = new bn(aVar.aa(), new c(aVar), com.google.android.libraries.navigation.internal.iv.a.b(new a(aVar)), com.google.android.libraries.navigation.internal.iv.a.c(aVar.E()), aVar.Q(), com.google.android.libraries.navigation.internal.iv.a.b(new br() { // from class: com.google.android.libraries.navigation.internal.pd.e
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    final com.google.android.libraries.navigation.internal.nr.a aVar4 = aVar;
                    com.google.android.libraries.navigation.internal.mb.b bVarF = aVar4.F();
                    aVar4.r();
                    com.google.android.libraries.navigation.internal.iv.a aVarC = com.google.android.libraries.navigation.internal.iv.a.c(hVar);
                    com.google.android.libraries.navigation.internal.iv.a aVarB = com.google.android.libraries.navigation.internal.iv.a.b(new a(aVar4));
                    com.google.android.libraries.navigation.internal.iv.a aVarC2 = com.google.android.libraries.navigation.internal.iv.a.c(aVar4.E());
                    com.google.android.libraries.navigation.internal.qe.a aVar5 = aVar2;
                    bl blVarS = aVar4.S();
                    bl blVarQ = aVar4.Q();
                    com.google.android.libraries.navigation.internal.iv.a aVarC3 = com.google.android.libraries.navigation.internal.iv.a.c(aVar5);
                    ls lsVar = aVar4.Z().f17585l;
                    if (lsVar == null) {
                        lsVar = ls.f17544a;
                    }
                    return new bi(bVarF, aVarC, aVarB, aVarC2, blVarS, blVarQ, aVarC3, lsVar, new br() { // from class: com.google.android.libraries.navigation.internal.pd.b
                        @Override // com.google.android.libraries.navigation.internal.ya.br
                        public final Object a() {
                            return Integer.valueOf(aVar4.Z().f17598y);
                        }
                    });
                }
            }), aVar.F());
            br brVarA = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pd.f
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    float f7;
                    Context contextR = aVar.r();
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("SharedMapComponentImpl.shouldEnableCopyrights");
                    try {
                        float f8 = contextR.getResources().getDisplayMetrics().densityDpi;
                        DisplayMetrics displayMetrics = contextR.getResources().getDisplayMetrics();
                        if (Math.abs(displayMetrics.xdpi - f8) / f8 > 0.25d || Math.abs(displayMetrics.ydpi - f8) / f8 > 0.25d) {
                            f7 = f8;
                        } else {
                            f8 = displayMetrics.xdpi;
                            f7 = displayMetrics.ydpi;
                        }
                        float f9 = displayMetrics.widthPixels / f8;
                        float f10 = displayMetrics.heightPixels / f7;
                        boolean z6 = (f9 * f9) + (f10 * f10) >= 49.0f;
                        if (dVarB2 != null) {
                            Trace.endSection();
                        }
                        return Boolean.valueOf(z6);
                    } catch (Throwable th) {
                        if (dVarB2 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
            });
            this.f31282k = brVarA;
            this.f31278g = new ce(aVar.r().getResources(), baVar, aVar2, aVar.ab(), com.google.android.libraries.navigation.internal.iv.a.c(aVar.x()), aVar.u(), aVar.E(), new c(aVar), aVar.aa(), cVar, aVar.F(), aVar.S(), aVar.Q(), brVarA, bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pd.g
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    i iVar = this.f31270a;
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("SharedMapComponentImpl.getMaxJavaHeapSizeImpl");
                    try {
                        int memoryClass = ((ActivityManager) iVar.f31272a.r().getSystemService(EasyDriveProp.ACTIVITY)).getMemoryClass();
                        if (dVarB2 != null) {
                            Trace.endSection();
                        }
                        return Integer.valueOf(memoryClass);
                    } catch (Throwable th) {
                        if (dVarB2 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
            }), com.google.android.libraries.navigation.internal.iv.a.c(aVar.y()), com.google.android.libraries.navigation.internal.iv.a.c(aVar.v()), btVar, aVar.V(), aVar.U(), aVar.X(), aVar.w());
            this.f31280i = new com.google.android.libraries.navigation.internal.qc.a();
            br brVarA2 = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.pd.h
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    com.google.android.libraries.navigation.internal.nr.a aVar4 = aVar;
                    Objects.requireNonNull(aVar4);
                    cm cmVar = new cm(new c(aVar4));
                    cmVar.b();
                    return cmVar;
                }
            });
            this.f31281j = brVarA2;
            this.f31275d = new com.google.android.libraries.navigation.internal.oo.e(brVarA2);
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB == null) {
                throw th;
            }
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a
    public final ba g() {
        return this.f31279h;
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a
    public final com.google.android.libraries.navigation.internal.oo.e h() {
        return this.f31275d;
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a
    public final com.google.android.libraries.navigation.internal.ou.c i() {
        return this.f31273b;
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a
    public final com.google.android.libraries.navigation.internal.pn.d j() {
        return this.f31274c;
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a
    public final x k() {
        return this.f31277f;
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a
    public final cm l() {
        return (cm) this.f31281j.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a
    public final com.google.android.libraries.navigation.internal.qc.a m() {
        return this.f31280i;
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a
    public final ce n() {
        return this.f31278g;
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a, com.google.android.libraries.navigation.internal.qh.i
    public final com.google.android.libraries.navigation.internal.qh.h o() {
        return this.f31276e;
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a
    public final com.google.android.libraries.navigation.internal.qj.a p() {
        return this.f31283l;
    }

    @Override // com.google.android.libraries.navigation.internal.nq.a
    public final br q() {
        return this.f31282k;
    }
}
