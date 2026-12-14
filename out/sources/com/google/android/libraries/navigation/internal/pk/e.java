package com.google.android.libraries.navigation.internal.pk;

import com.google.android.libraries.geo.mapcore.renderer.eo;
import com.google.android.libraries.geo.mapcore.renderer.eq;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.n;
import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f31940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dp f31941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ai f31942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ph.a f31943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qi.g f31944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ph.d f31945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31946g;

    public e(float f7, float f8, com.google.android.libraries.navigation.internal.ph.a aVar, er erVar, dp dpVar, ai aiVar, com.google.android.libraries.navigation.internal.ph.d dVar, com.google.android.libraries.navigation.internal.qi.g gVar, boolean z6) {
        super(f7, f8);
        this.f31940a = erVar;
        this.f31941b = dpVar;
        this.f31942c = aiVar;
        this.f31943d = aVar;
        this.f31945f = dVar;
        this.f31944e = gVar;
        this.f31946g = z6;
    }

    public static e b(com.google.android.libraries.navigation.internal.ph.a aVar, er erVar, dp dpVar, ai aiVar, com.google.android.libraries.navigation.internal.ph.d dVar, com.google.android.libraries.navigation.internal.qi.g gVar, boolean z6) {
        n nVar;
        if (z6 && aiVar != null && (nVar = aiVar.A) != null && (nVar.f12447b & 1) != 0) {
            eq eqVarF = aVar.f(dpVar, erVar, aiVar, dVar, gVar);
            if (eqVarF == null || eqVarF.a() <= 0) {
                return null;
            }
            e eVar = new e(eqVarF.f5017a, eqVarF.f5018b, aVar, erVar, dpVar, aiVar, dVar, gVar, true);
            eqVarF.c();
            return eVar;
        }
        eo eoVarC = aVar.c(dpVar, erVar, aiVar, dVar, gVar);
        if (eoVarC == null) {
            return null;
        }
        float f7 = eoVarC.f4997e;
        float f8 = eoVarC.f5000h;
        e eVar2 = new e(eoVarC.f4996d * f8, f7 * f8, aVar, erVar, dpVar, aiVar, dVar, gVar, false);
        eoVarC.c();
        return eVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.pk.i
    public final eq j() {
        boolean z6 = this.f31946g;
        com.google.android.libraries.navigation.internal.ph.a aVar = this.f31943d;
        dp dpVar = this.f31941b;
        er erVar = this.f31940a;
        ai aiVar = this.f31942c;
        com.google.android.libraries.navigation.internal.ph.d dVar = this.f31945f;
        com.google.android.libraries.navigation.internal.qi.g gVar = this.f31944e;
        if (z6) {
            return aVar.f(dpVar, erVar, aiVar, dVar, gVar);
        }
        eo eoVarC = aVar.c(dpVar, erVar, aiVar, dVar, gVar);
        if (eoVarC != null) {
            return new eq(er.q(eoVarC));
        }
        return null;
    }
}
