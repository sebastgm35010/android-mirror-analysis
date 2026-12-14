package com.google.android.libraries.navigation.internal.tq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.geo.navcore.ui.header.views.l;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bo;
import com.google.android.libraries.navigation.internal.bs.bw;
import com.google.android.libraries.navigation.internal.ef.h;
import com.google.android.libraries.navigation.internal.hw.m;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mu.ae;
import com.google.android.libraries.navigation.internal.mu.x;
import com.google.android.libraries.navigation.internal.qi.g;
import com.google.android.libraries.navigation.internal.qi.k;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a implements com.google.android.libraries.navigation.internal.tr.a, g {
    private boolean A;
    private com.google.android.libraries.navigation.internal.rg.b B;
    private boolean C;
    private boolean D;
    private boolean E;
    private com.google.android.libraries.navigation.internal.tr.a F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f36772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tr.a.InterfaceC0117a f36773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tr.a.b f36774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tr.a.d f36775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f36776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tt.c f36777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tt.c f36778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ug.b f36779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hw.c f36780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tr.a.c f36781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tt.d f36782k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bo.d.a f36783l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final bn f36784m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final l f36785n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C0116a f36786o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tw.g f36787p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bo.d.a f36788q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f36789r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f36790s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private CharSequence f36791u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f36792v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.google.android.libraries.geo.navcore.ui.header.views.d f36793w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f36794x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f36795y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f36796z;

    /* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.tq.a$a, reason: collision with other inner class name */
    public class C0116a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36798b;

        public C0116a(int i7, int i8) {
            this.f36797a = i7;
            this.f36798b = i8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006a  */
    public a(com.google.android.libraries.navigation.internal.tw.g gVar, com.google.android.libraries.navigation.internal.hw.c cVar, com.google.android.libraries.navigation.internal.bq.d dVar, C0116a c0116a, com.google.android.libraries.navigation.internal.tr.a.InterfaceC0117a interfaceC0117a, com.google.android.libraries.navigation.internal.tr.a.b bVar, com.google.android.libraries.navigation.internal.tr.a.d dVar2, com.google.android.libraries.navigation.internal.tt.d dVar3, com.google.android.libraries.navigation.internal.tt.d.a aVar, com.google.android.libraries.navigation.internal.ug.c cVar2, com.google.android.libraries.navigation.internal.gk.d dVar4, com.google.android.libraries.navigation.internal.ch.c cVar3, Context context, bn bnVar, com.google.android.libraries.navigation.internal.tp.a aVar2, com.google.android.libraries.navigation.internal.tr.a.c cVar4, boolean z6, com.google.android.libraries.navigation.internal.tr.a aVar3, Runnable runnable, Runnable runnable2, boolean z7, boolean z8, int i7) {
        com.google.android.libraries.navigation.internal.bo.d.a aVarE;
        com.google.android.libraries.navigation.internal.ug.b bVarE;
        this.f36772a = context;
        this.f36784m = bnVar;
        this.f36787p = gVar;
        this.f36780i = cVar;
        this.f36781j = cVar4;
        boolean z9 = bnVar == aVar2.f36738h.c().f34055c;
        this.E = z9;
        this.f36786o = c0116a;
        this.f36773b = interfaceC0117a;
        this.f36774c = bVar;
        this.f36775d = dVar2;
        this.f36782k = dVar3;
        this.f36785n = new l(bnVar, gVar);
        this.f36777f = aVar.a(false, z9);
        this.f36778g = aVar.a(true, z9);
        this.f36776e = runnable2;
        this.f36789r = i7;
        bn bnVar2 = bnVar.M;
        if (z9) {
            int i8 = bw.f21083a;
            if (bnVar.f21036d == com.google.android.libraries.navigation.internal.zp.l.DESTINATION || bnVar2 == null || ((bnVar2.f21046n > 60 && bnVar2.f21044l > 500) || bnVar2.f21036d == com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_EXIT || bnVar2 == null || !com.google.android.libraries.navigation.internal.bo.d.g(bnVar2))) {
                aVarE = null;
            } else {
                aVarE = com.google.android.libraries.navigation.internal.bo.d.e(bnVar2);
            }
        } else {
            aVarE = null;
        }
        this.f36788q = aVarE;
        this.f36783l = com.google.android.libraries.navigation.internal.bo.d.g(bnVar) ? com.google.android.libraries.navigation.internal.bo.d.e(bnVar) : null;
        com.google.android.libraries.navigation.internal.rg.b bVarC = aVar2.f36738h.c();
        this.B = bVarC;
        bm.a aVar4 = bVarC.f34054b.M;
        if (cVar2 == null) {
            bVarE = null;
        } else {
            ar.r(cVar3, "Should be set if directionsStepViewModelImplFactory is");
            bVarE = com.google.android.libraries.navigation.internal.ug.b.e(cVar2, cVar3, context, bnVar, this.B.f34054b, cVar, aVar4, dVar, z6, null, null);
        }
        this.f36779h = bVarE;
        I(z6);
        this.f36790s = z7;
        if (this.E) {
            J(aVar2);
        } else {
            this.D = false;
            this.f36795y = null;
            this.f36796z = null;
            this.f36794x = null;
            this.C = N(bnVar, this.B.f34056d, false);
            L();
        }
        this.F = aVar3;
    }

    private final void L() {
        com.google.android.libraries.navigation.internal.rg.b bVar = this.B;
        bm.a aVar = bVar.f34054b.M;
        boolean z6 = this.E;
        int i7 = z6 ? bVar.f34058f : this.f36784m.f21044l;
        this.f36791u = z(i7, aVar, this.f36786o, this.f36780i, this.A, false, j(), Boolean.valueOf(z6), this.f36772a);
        this.f36792v = this.f36780i.d(i7, aVar, true, false);
    }

    private final void M() {
        com.google.android.libraries.navigation.internal.tw.a aVar;
        bn bnVar;
        C0116a c0116a = this.f36786o;
        int i7 = this.A ? c0116a.f36798b : c0116a.f36797a;
        bn bnVar2 = this.f36784m;
        com.google.android.libraries.navigation.internal.tw.g gVar = this.f36787p;
        com.google.android.libraries.navigation.internal.tw.a aVar2 = new com.google.android.libraries.navigation.internal.tw.a(this.f36772a, 1, 1, -1, true, null, true, i7, 0.6f, 1.0f, 0.75f, 0, null, null);
        gVar.g(bw.c(bnVar2), aVar2);
        CharSequence charSequence = (CharSequence) aVar2.a().get(0);
        Context context = this.f36772a;
        com.google.android.libraries.navigation.internal.hw.c cVar = this.f36780i;
        com.google.android.libraries.navigation.internal.tw.g gVar2 = this.f36787p;
        bn bnVar3 = this.f36784m;
        com.google.android.libraries.navigation.internal.rg.b bVar = this.B;
        C0116a c0116a2 = this.f36786o;
        com.google.android.libraries.navigation.internal.tw.a aVar3 = new com.google.android.libraries.navigation.internal.tw.a(context, 1, 1, -1, true, null, true, this.A ? c0116a2.f36798b : c0116a2.f36797a, 0.6f, 1.0f, 0.75f, -1, com.google.android.libraries.navigation.internal.iv.a.c(cVar), bVar.f34054b.M);
        int i8 = bVar.f34058f;
        String string = gVar2.f36953e.getResources().getString(h.H);
        int iIndexOf = string.indexOf("{0}");
        int iIndexOf2 = string.indexOf("{1}");
        String strSubstring = string.substring(0, Math.min(iIndexOf, iIndexOf2));
        if (aq.c(strSubstring)) {
            aVar = aVar3;
        } else {
            aVar = aVar3;
            aVar.g(strSubstring);
        }
        if (iIndexOf < iIndexOf2) {
            aVar.e(i8);
            bnVar = bnVar3;
        } else {
            bnVar = bnVar3;
            gVar2.c(bnVar, aVar);
        }
        int i9 = iIndexOf + 3;
        int i10 = iIndexOf2 + 3;
        String strSubstring2 = string.substring(Math.min(i9, i10), Math.max(iIndexOf, iIndexOf2));
        if (!aq.c(strSubstring2)) {
            aVar.g(strSubstring2);
        }
        if (iIndexOf < iIndexOf2) {
            gVar2.c(bnVar, aVar);
        } else {
            aVar.e(i8);
        }
        String strSubstring3 = string.substring(Math.max(i9, i10));
        if (!aq.c(strSubstring3)) {
            aVar.g(strSubstring3);
        }
        CharSequence charSequence2 = (CharSequence) aVar.a().get(0);
        this.f36794x = TextUtils.concat(charSequence, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, charSequence2);
        this.f36795y = charSequence;
        this.f36796z = charSequence2;
    }

    private final boolean N(bn bnVar, boolean z6, boolean z7) {
        if (this.f36790s) {
            return false;
        }
        if (!z7) {
            return true;
        }
        int i7 = bw.f21083a;
        return bnVar.d() == null || z6;
    }

    public static CharSequence z(int i7, bm.a aVar, C0116a c0116a, com.google.android.libraries.navigation.internal.hw.c cVar, boolean z6, boolean z7, com.google.android.libraries.navigation.internal.tr.a.d dVar, Boolean bool, Context context) {
        m.a aVar2 = new m.a();
        m.a aVar3 = new m.a();
        int i8 = z6 ? c0116a.f36798b : c0116a.f36797a;
        x xVarB = dVar.b(bool.booleanValue());
        Float fValueOf = null;
        Integer numValueOf = xVarB != null ? Integer.valueOf(((ae) xVarB).f29046a) : null;
        x xVarA = dVar.a(bool.booleanValue());
        Integer numValueOf2 = xVarA != null ? Integer.valueOf(((ae) xVarA).f29046a) : null;
        if (numValueOf2 == null) {
            numValueOf2 = Integer.valueOf(i8);
        }
        com.google.android.libraries.navigation.internal.mu.a aVarG = dVar.g();
        Float fValueOf2 = aVarG != null ? Float.valueOf(aVarG.a(context)) : null;
        com.google.android.libraries.navigation.internal.mu.a aVarF = dVar.f();
        Float fValueOf3 = aVarF != null ? Float.valueOf(aVarF.a(context)) : null;
        if (fValueOf3 != null && fValueOf2 != null && fValueOf2.floatValue() > 0.0f) {
            fValueOf = Float.valueOf(fValueOf3.floatValue() / fValueOf2.floatValue());
        }
        if (fValueOf == null) {
            fValueOf = Float.valueOf(0.6f);
        }
        aVar2.c();
        if (numValueOf != null) {
            aVar2.d(numValueOf.intValue());
        }
        aVar3.e(fValueOf.floatValue());
        aVar3.d(numValueOf2.intValue());
        return i7 > 0 ? cVar.g(i7, aVar, aVar2, aVar3) : "";
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public CharSequence A() {
        return this.f36791u;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public CharSequence B() {
        return this.f36792v;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public CharSequence C() {
        return this.f36794x;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public CharSequence D() {
        return this.f36795y;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public CharSequence E() {
        return this.f36796z;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public CharSequence F() {
        return this.f36784m.f21051s;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public String G() {
        if (!o().booleanValue()) {
            return this.f36784m.f21049q;
        }
        com.google.android.libraries.navigation.internal.hw.b bVar = new com.google.android.libraries.navigation.internal.hw.b(this.f36772a);
        bVar.a(B());
        bVar.a(this.f36784m.f21049q);
        return bVar.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public String H() {
        return this.f36784m.f21048p.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public void I(boolean z6) {
        if (this.A != z6 || this.f36793w == null) {
            this.A = z6;
            bn bnVar = this.f36784m;
            int i7 = bw.f21083a;
            List list = !bnVar.B.isEmpty() ? this.f36784m.B : null;
            com.google.android.libraries.navigation.internal.tt.d dVar = this.f36782k;
            u().booleanValue();
            this.f36793w = new com.google.android.libraries.geo.navcore.ui.header.views.d(list, dVar, this.A ? this.f36778g : this.f36777f);
            if (x().booleanValue()) {
                M();
            }
            if (o().booleanValue()) {
                L();
            }
        }
    }

    public void J(com.google.android.libraries.navigation.internal.tp.a aVar) {
        com.google.android.libraries.navigation.internal.sn.h hVar;
        this.D = aVar.f36741k;
        if (!this.E || (hVar = aVar.f36738h) == null) {
            return;
        }
        this.B = hVar.c();
        L();
        e eVar = new e(this);
        boolean z6 = this.D && hVar.e();
        bo boVarC = bw.c(this.f36784m);
        if (!z6 || boVarC == null) {
            this.f36795y = null;
            this.f36796z = null;
            this.f36794x = null;
        } else {
            M();
        }
        bn bnVar = this.f36784m;
        boolean z7 = this.D;
        this.C = N(bnVar, z7 && this.B.f34056d, z7);
        if (eVar.t().equals(t()) && eVar.v().equals(v())) {
            return;
        }
        this.F = eVar;
    }

    public void K(com.google.android.libraries.navigation.internal.tp.a aVar) {
        com.google.android.libraries.navigation.internal.sn.h hVar = aVar.f36738h;
        if (hVar != null) {
            this.E = this.f36784m == hVar.c().f34055c;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qi.g
    public void a(k kVar) {
        this.f36776e.run();
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public int b(int i7, boolean z6, boolean z7) {
        return this.f36789r + h().b(z7, q().booleanValue(), y().booleanValue()) + 48;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public int c() {
        return this.f36789r;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public com.google.android.libraries.navigation.internal.bo.d.a d() {
        return this.f36783l;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public com.google.android.libraries.navigation.internal.bo.d.a e() {
        return this.f36788q;
    }

    public bn f() {
        return this.f36784m;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public cs.a g() {
        this.f36781j.i(this.f36784m);
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public com.google.android.libraries.navigation.internal.tr.a.InterfaceC0117a h() {
        return this.f36773b;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public com.google.android.libraries.navigation.internal.tr.a.b i() {
        return this.f36774c;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public com.google.android.libraries.navigation.internal.tr.a.d j() {
        return this.f36775d;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public com.google.android.libraries.navigation.internal.tr.a k() {
        return this.F;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public com.google.android.libraries.geo.navcore.ui.header.views.d l() {
        return this.f36793w;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public l m() {
        return this.f36785n;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public com.google.android.libraries.navigation.internal.uh.b n() {
        return this.f36779h;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public Boolean o() {
        CharSequence charSequence = this.f36791u;
        boolean z6 = false;
        if (charSequence != null && charSequence.length() > 0) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public Boolean p() {
        return Boolean.valueOf(this.f36783l != null);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public Boolean q() {
        return Boolean.valueOf(this.E);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    @SuppressLint({"ClientParametersUsage"})
    public Boolean r() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public Boolean s() {
        return Boolean.valueOf(this.f36790s);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public Boolean t() {
        boolean z6 = false;
        if (this.f36793w.f5471a != null && this.C && !x().booleanValue()) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public Boolean u() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public Boolean v() {
        boolean z6 = false;
        if (this.f36788q != null && this.D && this.C && !x().booleanValue() && !t().booleanValue() && !s().booleanValue()) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public Boolean w() {
        return Boolean.valueOf(this.D);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public Boolean x() {
        boolean z6 = false;
        if (this.f36794x != null && this.f36795y != null && this.f36796z != null) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a
    public Boolean y() {
        return Boolean.valueOf(this.A);
    }
}
