package com.google.android.libraries.navigation.internal.up;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.abd.ev;
import com.google.android.libraries.navigation.internal.abd.ex;
import com.google.android.libraries.navigation.internal.abd.ez;
import com.google.android.libraries.navigation.internal.abd.fa;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.sn.v;
import com.google.android.libraries.navigation.internal.tz.y;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.mapbox.maps.plugin.viewport.ViewportConstantsKt;
import java.util.EnumSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class l extends y<v> implements com.google.android.libraries.navigation.internal.uq.b {
    private static final long A;
    private static final long B;
    private final com.google.android.libraries.navigation.internal.hi.d C;
    private final com.google.android.libraries.navigation.internal.aei.a D;
    private final f.a E;
    private final com.google.android.libraries.navigation.internal.rt.a F;
    private com.google.android.libraries.navigation.internal.tz.f G;
    private com.google.android.libraries.navigation.internal.uq.a H;
    private final com.google.android.libraries.navigation.internal.eg.h I;
    private final com.google.android.libraries.navigation.internal.eg.k J;
    private boolean K;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.eh.b f37693x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final at f37694y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected final int f37695z;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        A = timeUnit.toMillis(10L);
        B = timeUnit.toMillis(20L);
    }

    public l(Context context, v vVar, com.google.android.libraries.navigation.internal.eh.b.a aVar, com.google.android.libraries.navigation.internal.aei.a<com.google.android.libraries.navigation.internal.uk.e> aVar2, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.rp.d dVar2, com.google.android.libraries.navigation.internal.rr.h hVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar2, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.tx.m mVar, f.a aVar3, com.google.android.libraries.navigation.internal.gk.d dVar3, com.google.android.libraries.navigation.internal.rt.a aVar4, com.google.android.libraries.navigation.internal.cq.a aVar5, com.google.android.libraries.navigation.internal.eg.k kVar, com.google.android.libraries.navigation.internal.eg.h hVar3, at atVar) {
        super(vVar, context, eVar, dVar3, dVar2, hVar, context.getResources(), bVar, nVar, hVar2, blVar, executor, vVar.f35919a ? ViewportConstantsKt.DEFAULT_TRANSITION_MAX_DURATION_MS : A, aVar5);
        this.K = false;
        this.C = dVar;
        this.D = aVar2;
        this.F = aVar4;
        this.E = aVar3;
        this.J = kVar;
        this.I = hVar3;
        this.f37694y = atVar;
        com.google.android.libraries.navigation.internal.eh.b bVarA = aVar.a(new k(this), false, hVar3, context);
        this.f37693x = bVarA;
        this.f37695z = e(bVarA.f23906b.size());
        this.f37212m = bVarA.f23907c;
        this.f37216q = ab.c(com.google.android.libraries.navigation.internal.adz.i.f15877h);
        com.google.android.libraries.navigation.internal.hi.r rVar = com.google.android.libraries.navigation.internal.hi.y.bS;
        int iA = dVar.a(rVar, 0);
        if (iA < 3) {
            this.f37213n = this.f37206g.getText(com.google.android.libraries.navigation.internal.ef.h.aU);
            dVar.p(rVar, iA + 1);
        }
        com.google.android.libraries.navigation.internal.tz.m mVarX = X();
        mVarX.f37177f = ab.c(com.google.android.libraries.navigation.internal.adz.i.f15881l);
        J(mVarX.a());
        if (vVar.f35919a) {
            com.google.android.libraries.navigation.internal.tz.f fVar = new com.google.android.libraries.navigation.internal.tz.f(dVar3, com.google.android.libraries.navigation.internal.ef.h.X, context.getString(com.google.android.libraries.navigation.internal.ef.h.Y), (ah) null, true, u().booleanValue());
            this.G = fVar;
            fVar.k(ab.c(com.google.android.libraries.navigation.internal.adz.i.f15887r));
        }
    }

    protected static int e(int i7) {
        return (int) Math.ceil(((double) i7) / 2.0d);
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y
    public void K() {
        super.K();
        this.K = false;
        this.f37694y.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.uq.b
    @SuppressLint({"ClickableViewAccessibility"})
    public View.OnTouchListener Y() {
        return new View.OnTouchListener() { // from class: com.google.android.libraries.navigation.internal.up.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                l lVar = this.f37691a;
                lVar.T();
                lVar.S();
                return false;
            }
        };
    }

    @Override // com.google.android.libraries.navigation.internal.uq.b
    public com.google.android.libraries.navigation.internal.ua.b Z() {
        return this.G;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.b
    public com.google.android.libraries.navigation.internal.uq.a aa() {
        return this.H;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.b
    public List<com.google.android.libraries.navigation.internal.ua.c> ab() {
        return this.f37693x.f23906b;
    }

    @SuppressLint({"ClientParametersUsage"})
    public final void ac(fa faVar) {
        Integer numValueOf;
        if (!this.f37203d.u().h()) {
            if (!((com.google.android.libraries.navigation.internal.uk.e) this.D.a()).b()) {
                K();
                return;
            }
            com.google.android.libraries.navigation.internal.rt.a aVar = this.F;
            z zVarG = ((v) this.f37200a).g();
            ez ezVarB = ez.b(faVar.f10330c);
            if (ezVarB == null) {
                ezVarB = ez.UNKNOWN_USER_INCIDENT_TYPE;
            }
            com.google.android.libraries.navigation.internal.acr.y yVarG = com.google.android.libraries.navigation.internal.eg.h.g(ezVarB);
            ar.q(yVarG);
            aVar.d(zVarG, yVarG, Float.valueOf(((v) this.f37200a).f()), ((v) this.f37200a).h(), ((v) this.f37200a).j());
            com.google.android.libraries.navigation.internal.rt.a aVar2 = this.F;
            z zVarG2 = ((v) this.f37200a).g();
            ez ezVarB2 = ez.b(faVar.f10330c);
            if (ezVarB2 == null) {
                ezVarB2 = ez.UNKNOWN_USER_INCIDENT_TYPE;
            }
            com.google.android.libraries.navigation.internal.acr.y yVarG2 = com.google.android.libraries.navigation.internal.eg.h.g(ezVarB2);
            ar.q(yVarG2);
            aVar2.c(zVarG2, yVarG2);
            K();
            return;
        }
        T();
        f.a aVar3 = this.E;
        ez ezVarB3 = ez.b(faVar.f10330c);
        if (ezVarB3 == null) {
            ezVarB3 = ez.UNKNOWN_USER_INCIDENT_TYPE;
        }
        com.google.android.libraries.navigation.internal.acr.y yVarG3 = com.google.android.libraries.navigation.internal.eg.h.g(ezVarB3);
        ar.q(yVarG3);
        com.google.android.libraries.navigation.internal.eg.h hVar = this.I;
        com.google.android.libraries.navigation.internal.eg.c cVar = new com.google.android.libraries.navigation.internal.eg.c(hVar, hVar.d(faVar));
        ex exVarB = ex.b(faVar.f10334g);
        if (exVarB == null) {
            exVarB = ex.UNKNOWN_SEVERITY;
        }
        com.google.android.libraries.navigation.internal.eg.h hVar2 = this.I;
        int iA = ev.a(faVar.f10335h);
        if (iA == 0) {
            iA = ev.f10285a;
        }
        Integer numValueOf2 = null;
        if (iA == 0) {
            throw null;
        }
        switch (iA - 1) {
            case 1:
                numValueOf = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.av);
                break;
            case 2:
                numValueOf = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.ay);
                break;
            case 3:
                numValueOf = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aX);
                break;
            case 4:
                numValueOf = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aH);
                break;
            case 5:
                numValueOf = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aB);
                break;
            case 6:
                numValueOf = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aK);
                break;
            case 7:
                numValueOf = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aE);
                break;
            case 8:
                numValueOf = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aQ);
                break;
            case 11:
            case 12:
                com.google.android.libraries.navigation.internal.eg.a aVar4 = hVar2.f23892b;
            case 9:
            case 10:
            default:
                numValueOf = null;
                break;
        }
        ar.q(numValueOf);
        com.google.android.libraries.navigation.internal.mu.t tVarM = com.google.android.libraries.navigation.internal.mu.j.m(numValueOf.intValue());
        com.google.android.libraries.navigation.internal.eg.h hVar3 = this.I;
        int iA2 = ev.a(faVar.f10335h);
        if (iA2 == 0) {
            iA2 = ev.f10285a;
        }
        int i7 = iA2 - 1;
        if (iA2 == 0) {
            throw null;
        }
        switch (i7) {
            case 1:
                numValueOf2 = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.au);
                break;
            case 2:
                numValueOf2 = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.ax);
                break;
            case 3:
                numValueOf2 = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aW);
                break;
            case 4:
                numValueOf2 = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aG);
                break;
            case 5:
                numValueOf2 = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aA);
                break;
            case 6:
                numValueOf2 = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aJ);
                break;
            case 7:
                numValueOf2 = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aD);
                break;
            case 8:
                numValueOf2 = Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aP);
                break;
            case 11:
            case 12:
                com.google.android.libraries.navigation.internal.eg.a aVar5 = hVar3.f23892b;
                break;
        }
        ar.q(numValueOf2);
        com.google.android.libraries.navigation.internal.mu.t tVarM2 = com.google.android.libraries.navigation.internal.mu.j.m(numValueOf2.intValue());
        cVar.b(exVarB);
        this.H = aVar3.a(this, yVarG3, cVar, tVarM, tVarM2);
        this.K = false;
        this.f37694y.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.uq.b
    public boolean ad() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.b
    public boolean ae() {
        return this.K;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.b
    public boolean af() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    @SuppressLint({"ClientParametersUsage"})
    public void b() {
        super.b();
        com.google.android.libraries.navigation.internal.acr.y yVar = ((v) this.f37200a).f35920b;
        EnumSet enumSetJ = this.C.j(com.google.android.libraries.navigation.internal.hi.y.bL, ez.class);
        er erVarE = this.I.e(this.f37203d.u().f());
        int size = erVarE.size();
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            fa faVar = (fa) erVarE.get(i7);
            ez ezVarB = ez.b(faVar.f10330c);
            if (ezVarB == null) {
                ezVarB = ez.UNKNOWN_USER_INCIDENT_TYPE;
            }
            if (!enumSetJ.contains(ezVarB)) {
                ez ezVarB2 = ez.b(faVar.f10330c);
                if (ezVarB2 == null) {
                    ezVarB2 = ez.UNKNOWN_USER_INCIDENT_TYPE;
                }
                enumSetJ.add(ezVarB2);
                z6 = true;
            }
        }
        if (z6) {
            this.C.o(com.google.android.libraries.navigation.internal.hi.y.bL, enumSetJ);
        }
        this.K = true;
        this.f37694y.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public com.google.android.libraries.navigation.internal.ua.d.c f() {
        return com.google.android.libraries.navigation.internal.ua.d.c.REPORT_INCIDENT;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.b
    public int g() {
        return e(ab().size());
    }
}
