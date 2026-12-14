package com.google.android.libraries.navigation.internal.sc;

import android.app.Application;
import android.content.Context;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.aef.gy;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.hx;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.in;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bi;
import java.util.EnumMap;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ae f35291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f35292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f35293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bi f35294e = new bi(new Callable() { // from class: com.google.android.libraries.navigation.internal.sc.r
        @Override // java.util.concurrent.Callable
        public final Object call() throws y, z {
            u uVar = this.f35285a;
            z zVar = uVar.f35293d;
            if (zVar != null) {
                throw zVar;
            }
            y yVar = uVar.f35292c;
            if (yVar != null) {
                throw yVar;
            }
            ae aeVar = uVar.f35291b;
            Objects.requireNonNull(aeVar);
            return aeVar;
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.bl.j f35295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f35296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gc.d f35297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bl.o f35298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Executor f35299j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bl.m f35300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ak f35301l;

    public u(Application application, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gc.d dVar, com.google.android.libraries.navigation.internal.bl.o oVar, Executor executor, com.google.android.libraries.navigation.internal.bl.m mVar, ak akVar) {
        this.f35290a = application;
        this.f35296g = bVar;
        this.f35297h = dVar;
        this.f35298i = oVar;
        this.f35299j = executor;
        this.f35300k = mVar;
        this.f35301l = akVar;
    }

    final bh a(ab abVar) {
        id idVarA;
        if (abVar.i() != null) {
            return ax.e();
        }
        com.google.android.libraries.navigation.internal.di.o oVarB = abVar.b();
        boolean z6 = oVarB == null || (!oVarB.n().f22728b && (!oVarB.s() || oVarB.f22706d > 50.0f));
        long epochMilli = this.f35296g.g().toEpochMilli();
        ak akVar = this.f35301l;
        if (abVar.d() == null || abVar.j() == null) {
            bd bdVarA = abVar.a();
            Objects.requireNonNull(bdVarA);
            com.google.android.libraries.navigation.internal.adh.x xVarG = abVar.g();
            Double dM = abVar.m();
            com.google.android.libraries.navigation.internal.acv.n nVarF = abVar.f();
            com.google.android.libraries.navigation.internal.di.o oVarB2 = abVar.b();
            Objects.requireNonNull(oVarB2);
            boolean zR = abVar.r();
            hx hxVarK = abVar.k();
            in inVarL = abVar.l();
            Objects.requireNonNull(inVarL);
            abVar.e();
            com.google.android.libraries.navigation.internal.adh.x xVarH = abVar.h();
            abVar.s();
            EnumMap enumMapP = abVar.p();
            Integer numN = abVar.n();
            com.google.android.libraries.navigation.internal.bx.b bVarA = akVar.f35192b.a(bdVarA.N, bdVarA.f20980h);
            bVarA.f21420a = xVarG;
            bVarA.f21421b = nVarF;
            bVarA.f21422c = enumMapP;
            if (xVarH != null) {
                bVarA.b(xVarH);
            }
            if (dM != null) {
                bVarA.c(bdVarA.S, dM.doubleValue());
            }
            com.google.android.libraries.navigation.internal.bv.b bVarA2 = akVar.a(oVarB2, bVarA.a(), zR, bdVarA.F(), true, bdVarA.f20987o, null, numN, true);
            er erVarQ = er.q(gy.SVG_INCIDENT_LIGHT);
            com.google.android.libraries.navigation.internal.bl.q qVar = akVar.f35193c;
            er erVar = lr.f40142a;
            idVarA = qVar.a(bVarA2, inVarL, erVarQ, hxVarK, false, false);
        } else if (abVar.c() != null) {
            idVarA = akVar.d(akVar.b(abVar));
        } else {
            com.google.android.libraries.navigation.internal.di.o oVarB3 = abVar.b();
            hv hvVarJ = abVar.j();
            Objects.requireNonNull(hvVarJ);
            com.google.android.libraries.navigation.internal.adh.x xVarG2 = abVar.g();
            boolean zR2 = abVar.r();
            hx hxVarK2 = abVar.k();
            er erVarD = abVar.d();
            Objects.requireNonNull(erVarD);
            er erVarC = abVar.c();
            com.google.android.libraries.navigation.internal.bx.c cVar = akVar.f35192b;
            jy jyVar = hvVarJ.f17150f;
            if (jyVar == null) {
                jyVar = jy.f14297a;
            }
            com.google.android.libraries.navigation.internal.acv.al alVarB = com.google.android.libraries.navigation.internal.acv.al.b(jyVar.f14300c);
            if (alVarB == null) {
                alVarB = com.google.android.libraries.navigation.internal.acv.al.MIXED;
            }
            com.google.android.libraries.navigation.internal.bx.b bVarA3 = cVar.a(hvVarJ, alVarB);
            bVarA3.f21420a = xVarG2;
            com.google.android.libraries.navigation.internal.bv.b bVarA4 = akVar.a(oVarB3, bVarA3.a(), zR2, erVarD, false, ak.c(erVarC), null, null, true);
            er erVarQ2 = er.q(gy.SVG_INCIDENT_LIGHT);
            com.google.android.libraries.navigation.internal.bl.q qVar2 = akVar.f35193c;
            er erVar2 = lr.f40142a;
            idVarA = qVar2.a(bVarA4, null, erVarQ2, hxVarK2, false, false);
        }
        this.f35295f = this.f35300k.a(idVarA, z6, epochMilli, new s(this, z6, epochMilli), false);
        if (!com.google.android.libraries.navigation.internal.bl.m.b(idVarA)) {
            com.google.android.libraries.navigation.internal.bl.j jVar = this.f35295f;
            Objects.requireNonNull(jVar);
            return ax.f(new y(jVar, this.f35290a, com.google.android.libraries.navigation.internal.gh.j.SINGLE_REQUEST_FATAL_ERROR));
        }
        if (!this.f35297h.d()) {
            return ax.f(new z(com.google.android.libraries.navigation.internal.gh.j.SINGLE_REQUEST_FATAL_ERROR));
        }
        com.google.android.libraries.navigation.internal.bl.o oVar = this.f35298i;
        com.google.android.libraries.navigation.internal.bl.j jVar2 = this.f35295f;
        Objects.requireNonNull(jVar2);
        ax.m(this.f35294e, new t(oVar.a(jVar2)), this.f35299j);
        return this.f35294e;
    }
}
