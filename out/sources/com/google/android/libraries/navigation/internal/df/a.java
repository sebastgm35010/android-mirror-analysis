package com.google.android.libraries.navigation.internal.df;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.libraries.navigation.internal.dl.x;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.kh.c implements com.google.android.libraries.navigation.internal.it.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.di.g f22538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22539b = false;

    public a(com.google.android.libraries.navigation.internal.di.g gVar) {
        this.f22538a = gVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.e, com.google.android.libraries.navigation.internal.it.a
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final com.google.android.libraries.navigation.internal.kh.f c() {
        com.google.android.libraries.navigation.internal.kh.f fVarG = new com.google.android.libraries.navigation.internal.kh.f("car-head").g("timeMs", this.f22538a.f22654c);
        int iB = com.google.android.libraries.navigation.internal.di.f.b(this.f22538a.f22660i);
        if (iB == 0) {
            iB = com.google.android.libraries.navigation.internal.di.f.f22646a;
        }
        if (iB == 0) {
            throw null;
        }
        com.google.android.libraries.navigation.internal.kh.f fVarH = fVarG.d(com.umeng.analytics.pro.f.M, iB - 1).c(TtmlNode.TAG_HEAD, this.f22538a.f22655d).c("sd", this.f22538a.f22656e).c("rot", this.f22538a.f22657f).h("use", this.f22538a.f22658g);
        x xVarI = i();
        if (xVarI != null) {
            fVarH.n("pose", String.format(Locale.US, "%f,%f,%f,%f", Float.valueOf(xVarI.f22878a), Float.valueOf(xVarI.f22879b), Float.valueOf(xVarI.f22880c), Float.valueOf(xVarI.f22881d)));
        }
        return fVarH;
    }

    public final float d() {
        return this.f22538a.f22655d;
    }

    public final float f() {
        return this.f22538a.f22656e;
    }

    public final float g() {
        return this.f22538a.f22657f;
    }

    public final long h() {
        return this.f22538a.f22654c;
    }

    public final x i() {
        com.google.android.libraries.navigation.internal.di.g gVar = this.f22538a;
        if ((gVar.f22653b & 32) == 0) {
            return null;
        }
        com.google.android.libraries.navigation.internal.aed.d dVar = gVar.f22659h;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.aed.d.f16064a;
        }
        return new x((float) dVar.f16066b, (float) dVar.f16067c, (float) dVar.f16068d, (float) dVar.f16069e);
    }

    @Override // com.google.android.libraries.navigation.internal.kh.e
    public final boolean j() {
        return false;
    }

    public final boolean k() {
        return this.f22538a.f22658g;
    }

    public final int l() {
        int iB = com.google.android.libraries.navigation.internal.di.f.b(this.f22538a.f22660i);
        return iB == 0 ? com.google.android.libraries.navigation.internal.di.f.f22646a : iB;
    }

    public final String toString() {
        ak akVarD = al.b(this).d("timeMs", h());
        int iL = l();
        String strA = com.google.android.libraries.navigation.internal.di.f.a(iL);
        if (iL == 0) {
            throw null;
        }
        akVarD.g(com.umeng.analytics.pro.f.M, strA);
        ak akVarE = akVarD.b("heading", d()).b("rateOfTurn", g()).b("headingStdDev", f()).e("shouldUseHeading", k());
        akVarE.g("pose", i());
        return akVarE.toString();
    }
}
