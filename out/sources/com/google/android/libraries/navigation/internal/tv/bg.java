package com.google.android.libraries.navigation.internal.tv;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.android.apps.gmm.base.views.squeezedlabel.SqueezedLabelView;
import com.google.android.libraries.geo.navcore.ui.header.views.ManeuverImageView;
import com.google.android.libraries.geo.navcore.ui.header.views.MultiIconView;
import com.google.android.libraries.geo.navcore.ui.header.views.NextTurnTextView;
import com.google.android.libraries.geo.navcore.ui.header.views.StepCueView;
import com.google.android.libraries.navigation.internal.mk.bk;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.bz;
import com.google.android.libraries.navigation.internal.mk.cc;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.mk.da;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mu.bh;
import com.google.android.libraries.navigation.internal.ys.cf;

/* JADX INFO: loaded from: classes4.dex */
public final class bg extends bt<com.google.android.libraries.navigation.internal.tr.a> implements com.google.android.libraries.navigation.internal.xv.e {
    private static final dd A;
    private static final com.google.android.libraries.geo.navcore.ui.header.views.m B;
    private static final dd C;
    private static final dd D;
    private static final dd E;
    private static final dd F;
    private static final dd G;
    private static final dd H;
    private static final dd I;
    private static final dd J;
    private static final dd K;
    private static final dd L;
    private static final dd M;
    private static final dd N;
    private static final dd O;
    private static final dd P;
    private static final dd Q;
    private static final dd R;
    private static final dd S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.mu.ap f36896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.ap f36897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f36898d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f36899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final bh f36900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.x f36901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.ap f36902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.ap f36903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.ap f36904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Typeface f36905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final dd f36906m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final dd f36907n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.an.c f36908o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final dd f36909p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.a f36911r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final cc f36912s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final cc f36913t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.an.b f36914u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final dd f36915v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final dd f36916w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final dd f36917x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final dd f36918y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final dd f36919z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f36910q = com.google.android.libraries.navigation.internal.wo.b.d("QuantumNavigationHeaderStepLayout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.ap f36895a = com.google.android.libraries.navigation.internal.mu.a.g(88);

    static {
        com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(96);
        f36896b = aVarG;
        f36897c = com.google.android.libraries.navigation.internal.mu.p.c(aVarG, com.google.android.libraries.navigation.internal.mu.a.g(48));
        f36898d = com.google.android.libraries.navigation.internal.mu.a.g(30);
        f36899f = com.google.android.libraries.navigation.internal.mu.a.g(28);
        f36911r = com.google.android.libraries.navigation.internal.mu.a.g(16);
        f36900g = com.google.android.libraries.navigation.internal.ee.a.f23737a;
        f36901h = com.google.android.libraries.navigation.internal.y.a.r();
        f36902i = com.google.android.libraries.navigation.internal.mu.a.i(16);
        f36903j = com.google.android.libraries.navigation.internal.mu.a.g(24);
        f36904k = com.google.android.libraries.navigation.internal.mu.a.g(28);
        Typeface typeface = com.google.android.libraries.navigation.internal.mk.ad.f28714e;
        f36905l = typeface;
        f36912s = new cc();
        f36913t = new cc();
        f36906m = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.tv.bb
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return Boolean.valueOf(bg.i(context));
            }
        });
        f36907n = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.tv.s
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                boolean z6 = true;
                if (!com.google.android.libraries.navigation.internal.mk.aq.b(context) && (!com.google.android.libraries.navigation.internal.ni.a.b(context) || !com.google.android.libraries.navigation.internal.ni.a.c(context))) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        });
        f36908o = com.google.android.libraries.navigation.internal.an.c.f20321a;
        com.google.android.libraries.navigation.internal.an.b bVar = new com.google.android.libraries.navigation.internal.an.b();
        bVar.f20318i = com.google.android.libraries.navigation.internal.j.a.f26773a;
        bVar.f20319j = 330;
        bVar.f20320k = 500;
        f36914u = bVar;
        f36915v = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.tv.aa
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                int iB = aVar.b(48, false, ((Boolean) bg.f36907n.a(aVar)).booleanValue());
                if (!aVar.q().booleanValue()) {
                    return bg.f36908o;
                }
                com.google.android.libraries.navigation.internal.tr.a aVarK = aVar.k();
                if (aVarK == null) {
                    return bg.d(iB);
                }
                if (aVar.t().equals(aVarK.t())) {
                    return bg.f36908o;
                }
                return aVar.t().booleanValue() ? bg.d(iB) : bg.h(iB);
            }
        });
        f36916w = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ab
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a aVarK = aVar.k();
                boolean z6 = true;
                if (!aVar.t().booleanValue() && (aVarK == null || !aVarK.t().booleanValue())) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        f36917x = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ac
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVarK;
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                return (aVar.t().booleanValue() || (aVarK = aVar.k()) == null || !aVarK.t().booleanValue()) ? aVar.l() : aVarK.l();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        f36918y = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ad
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a aVarK = aVar.k();
                boolean z6 = true;
                if (!aVar.v().booleanValue() && (aVarK == null || !aVarK.v().booleanValue())) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        f36919z = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ae
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVarK;
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                return (aVar.v().booleanValue() || (aVarK = aVar.k()) == null || !aVarK.v().booleanValue()) ? aVar.e() : aVarK.e();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        A = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.af
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                int iB = aVar.b(48, false, true);
                if (!aVar.q().booleanValue()) {
                    return bg.f36908o;
                }
                com.google.android.libraries.navigation.internal.tr.a aVarK = aVar.k();
                if (aVarK == null) {
                    return bg.d(iB);
                }
                if (aVar.v().equals(aVarK.v())) {
                    return bg.f36908o;
                }
                return aVar.v().booleanValue() ? bg.d(iB) : bg.h(iB);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        B = new com.google.android.libraries.geo.navcore.ui.header.views.m(com.google.android.libraries.navigation.internal.ui.h.f37489a, com.google.android.libraries.navigation.internal.ui.h.f37490b, com.google.android.libraries.navigation.internal.ui.h.f37491c, com.google.android.libraries.navigation.internal.ui.h.f37492d, com.google.android.libraries.navigation.internal.ui.h.f37493e, typeface, com.google.android.libraries.navigation.internal.mu.a.g(0));
        f36909p = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ag
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                boolean z6 = false;
                if (!aVar.x().booleanValue() && (aVar.o().booleanValue() || aVar.p().booleanValue())) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        C = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ai
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                return aVar.h().a(true, false, aVar.q().booleanValue(), aVar.y().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        D = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.tv.bc
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                return aVar.h().a(false, ((Boolean) bg.f36907n.a(aVar)).booleanValue(), aVar.q().booleanValue(), aVar.y().booleanValue());
            }
        });
        E = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.tv.bd
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                return Integer.valueOf((int) ((aVar.h().b(((Boolean) bg.f36907n.a(aVar)).booleanValue(), aVar.q().booleanValue(), aVar.y().booleanValue()) + 48) * context.getResources().getDisplayMetrics().density));
            }
        });
        F = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.be
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                return aVar.h().a(false, true, aVar.q().booleanValue(), aVar.y().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        G = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.tv.bf
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                return Integer.valueOf((int) ((aVar.h().b(true, aVar.q().booleanValue(), aVar.y().booleanValue()) + 48) * context.getResources().getDisplayMetrics().density));
            }
        });
        H = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.m
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                return aVar.i().a(aVar.q().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        I = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.n
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                return aVar.i().b(aVar.q().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        J = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.o
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a.d dVarJ = aVar.j();
                aVar.q().booleanValue();
                bh bhVarL = dVarJ.l();
                return bhVarL == null ? bg.f36900g : bhVarL;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        K = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.p
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.mu.x xVarD = aVar.j().d(aVar.q().booleanValue());
                return xVarD == null ? bg.f36901h : xVarD;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        L = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.q
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a.d dVarJ = aVar.j();
                aVar.q().booleanValue();
                com.google.android.libraries.navigation.internal.mu.a aVarK = dVarJ.k();
                return aVarK == null ? bg.f36902i : aVarK;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        M = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.r
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a.d dVarJ = aVar.j();
                aVar.q().booleanValue();
                bh bhVarE = dVarJ.e();
                return bhVarE == null ? new com.google.android.libraries.navigation.internal.mu.bg(null) : bhVarE;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        N = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.t
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a.d dVarJ = aVar.j();
                aVar.q().booleanValue();
                com.google.android.libraries.navigation.internal.mu.a aVarG2 = dVarJ.g();
                return aVarG2 == null ? bg.f36903j : aVarG2;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        O = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.tv.u
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a.d dVarJ = aVar.j();
                aVar.q().booleanValue();
                com.google.android.libraries.navigation.internal.mu.a aVarG2 = dVarJ.g();
                if (aVarG2 == null) {
                    return bg.f36904k;
                }
                float fA = aVarG2.a(context) / context.getResources().getDisplayMetrics().density;
                com.google.android.libraries.navigation.internal.mu.ap apVar2 = bg.f36904k;
                return com.google.android.libraries.navigation.internal.mu.a.f(fA * (apVar2.a(context) / apVar2.a(context)));
            }
        });
        P = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.tv.v
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a.d dVarJ = aVar.j();
                aVar.q().booleanValue();
                bh bhVarJ = dVarJ.j();
                Typeface typeface2 = bhVarJ != null ? ((com.google.android.libraries.navigation.internal.mu.bg) bhVarJ).f29072a : null;
                return typeface2 == null ? bg.f36905l : typeface2;
            }
        });
        Q = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.x
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                return aVar.j().c(aVar.q().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        R = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.y
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a.d dVarJ = aVar.j();
                aVar.q().booleanValue();
                bh bhVarJ = dVarJ.j();
                return bhVarJ == null ? new com.google.android.libraries.navigation.internal.mu.bg(null) : bhVarJ;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        S = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.z
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.mu.x xVarC = aVar.j().c(aVar.q().booleanValue());
                return xVarC == null ? com.google.android.libraries.navigation.internal.y.a.r() : xVarC;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
    }

    public static com.google.android.libraries.navigation.internal.an.c d(int i7) {
        com.google.android.libraries.navigation.internal.an.b bVar = f36914u;
        bVar.a(com.google.android.libraries.navigation.internal.mu.a.g(-i7), com.google.android.libraries.navigation.internal.mu.a.g(0));
        return new com.google.android.libraries.navigation.internal.an.c(bVar);
    }

    public static com.google.android.libraries.navigation.internal.an.c h(int i7) {
        com.google.android.libraries.navigation.internal.an.b bVar = f36914u;
        bVar.a(com.google.android.libraries.navigation.internal.mu.a.g(0), com.google.android.libraries.navigation.internal.mu.a.g(-i7));
        return new com.google.android.libraries.navigation.internal.an.c(bVar);
    }

    public static boolean i(Context context) {
        if (com.google.android.libraries.navigation.internal.mk.aq.c(context)) {
            return true;
        }
        return com.google.android.libraries.navigation.internal.ni.a.b(context) && com.google.android.libraries.navigation.internal.ni.a.c(context);
    }

    @SafeVarargs
    private static com.google.android.libraries.navigation.internal.mp.g j(com.google.android.libraries.navigation.internal.mp.m... mVarArr) {
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(View.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(3)), com.google.android.libraries.navigation.internal.mk.ah.o(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.c.f23765x)));
        eVar.e(mVarArr);
        return eVar;
    }

    private static final com.google.android.libraries.navigation.internal.mp.k k() {
        return new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.aM(Integer.valueOf(com.google.android.libraries.navigation.internal.f.i.f24307a)), com.google.android.libraries.navigation.internal.mk.ah.aO(com.google.android.libraries.navigation.internal.y.a.r())});
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAj = com.google.android.libraries.navigation.internal.mk.ah.aj(com.google.android.libraries.navigation.internal.mu.a.g(88));
        com.google.android.libraries.navigation.internal.mp.w wVarQ = com.google.android.libraries.navigation.internal.mk.ah.Q(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.aj
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((Boolean) bg.f36906m.a((com.google.android.libraries.navigation.internal.tr.a) csVar)).booleanValue() ? bg.f36895a : bg.f36896b;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAa = com.google.android.libraries.navigation.internal.mk.ah.aa(bz.h());
        cf cfVar = com.google.android.libraries.navigation.internal.adz.i.S;
        com.google.android.libraries.navigation.internal.mp.w wVarB = com.google.android.libraries.navigation.internal.af.d.b(cfVar);
        com.google.android.libraries.navigation.internal.mp.w wVarAk = com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ak
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        com.google.android.libraries.navigation.internal.mp.w wVarK = com.google.android.libraries.navigation.internal.mk.ah.K(4);
        dd ddVar = f36909p;
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr = {wVarAe, wVarAj, wVarQ, wVarAa, wVarB, wVarAk, wVarK, com.google.android.libraries.navigation.internal.mk.ah.G(ddVar)};
        com.google.android.libraries.navigation.internal.mp.w wVarAn = com.google.android.libraries.navigation.internal.mk.ah.an(1);
        com.google.android.libraries.navigation.internal.mp.w wVarH = com.google.android.libraries.navigation.internal.mk.ah.H(17);
        com.google.android.libraries.navigation.internal.mp.w wVarAv = com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(8));
        com.google.android.libraries.navigation.internal.mp.w wVarAt = com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(8));
        dd ddVar2 = C;
        com.google.android.libraries.navigation.internal.mp.w wVarM = com.google.android.libraries.navigation.internal.mk.ah.m(ddVar2);
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(ManeuverImageView.class, com.google.android.libraries.navigation.internal.ac.c.b(), com.google.android.libraries.navigation.internal.mk.ah.G(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.l
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).p();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), ManeuverImageView.a(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.w
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).d();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), ManeuverImageView.b(H), com.google.android.libraries.navigation.internal.mk.ah.K(2));
        com.google.android.libraries.navigation.internal.mp.w wVarAe2 = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAJ = com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ah
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).A();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.k kVarK = k();
        com.google.android.libraries.navigation.internal.mp.w wVarK2 = com.google.android.libraries.navigation.internal.mk.ah.K(2);
        Boolean bool = Boolean.TRUE;
        com.google.android.libraries.navigation.internal.mp.w wVarD = com.google.android.libraries.navigation.internal.mk.ah.D(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarG = com.google.android.libraries.navigation.internal.mk.ah.G(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.as
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).o();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAS = com.google.android.libraries.navigation.internal.mk.ah.aS(M);
        dd ddVar3 = f36906m;
        com.google.android.libraries.navigation.internal.mp.e eVar2 = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarAn, wVarH, wVarAv, wVarAt, wVarM, eVar, new com.google.android.libraries.navigation.internal.mp.e(SqueezedLabelView.class, wVarAe2, wVarS, wVarAJ, kVarK, wVarK2, wVarD, wVarG, wVarAS, new com.google.android.libraries.navigation.internal.mp.r(ddVar3, SqueezedLabelView.a(N), SqueezedLabelView.a(O)), com.google.android.libraries.navigation.internal.mk.ah.ah(1), com.google.android.libraries.navigation.internal.mk.ah.L(Boolean.FALSE), com.google.android.libraries.navigation.internal.mk.ah.Y(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ba
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return com.google.android.libraries.navigation.internal.mu.a.g(((Boolean) bg.f36906m.a((com.google.android.libraries.navigation.internal.tr.a) csVar)).booleanValue() ? 0 : 4);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })));
        eVar2.e(mVarArr);
        com.google.android.libraries.navigation.internal.mp.w wVarAe3 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarQ2 = com.google.android.libraries.navigation.internal.mk.ah.Q(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ao
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((Boolean) bg.f36906m.a((com.google.android.libraries.navigation.internal.tr.a) csVar)).booleanValue() ? bg.f36895a : bg.f36897c;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAa2 = com.google.android.libraries.navigation.internal.mk.ah.aa(bz.g(), bz.q(eVar2));
        com.google.android.libraries.navigation.internal.mp.w wVarE = ch.e(com.google.android.libraries.navigation.internal.mk.e.ALIGN_WITH_PARENT_IF_MISSING, bool);
        com.google.android.libraries.navigation.internal.mp.w wVarH2 = com.google.android.libraries.navigation.internal.mk.ah.H(8388627);
        com.google.android.libraries.navigation.internal.mp.w wVarK3 = com.google.android.libraries.navigation.internal.mk.ah.K(4);
        com.google.android.libraries.navigation.internal.mp.w wVarAu = com.google.android.libraries.navigation.internal.mk.ah.au(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ap
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                return com.google.android.libraries.navigation.internal.mu.a.g((((Boolean) bg.f36906m.a(aVar)).booleanValue() && ((Boolean) bg.f36909p.a(aVar)).booleanValue()) ? 0 : 10);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAt2 = com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(15));
        com.google.android.libraries.navigation.internal.mp.w wVarM2 = com.google.android.libraries.navigation.internal.mk.ah.m(ddVar2);
        com.google.android.libraries.navigation.internal.mp.w wVarB2 = com.google.android.libraries.navigation.internal.af.d.b(cfVar);
        com.google.android.libraries.navigation.internal.mp.aa aaVar = new com.google.android.libraries.navigation.internal.mp.aa(f36912s);
        com.google.android.libraries.navigation.internal.mp.w wVarAk2 = com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ak
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        com.google.android.libraries.navigation.internal.mp.y yVarA = bk.a(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.aq
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).x();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]);
        dd ddVar4 = new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ar
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).m();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        com.google.android.libraries.geo.navcore.ui.header.views.b bVar = com.google.android.libraries.geo.navcore.ui.header.views.b.STEP_CUE;
        cx cxVar = com.google.android.libraries.geo.navcore.ui.header.views.a.f5453a;
        com.google.android.libraries.navigation.internal.mp.ac acVar = new com.google.android.libraries.navigation.internal.mp.ac(bVar, ddVar4, cxVar);
        com.google.android.libraries.navigation.internal.mp.ac acVar2 = new com.google.android.libraries.navigation.internal.mp.ac(com.google.android.libraries.geo.navcore.ui.header.views.b.ALLOW_TWO_LINES, ddVar3, cxVar);
        com.google.android.libraries.navigation.internal.mp.w wVarF = ch.f(com.google.android.libraries.geo.navcore.ui.header.views.b.STEP_CUE_VIEW_STYLE, B, cxVar);
        com.google.android.libraries.navigation.internal.mp.ac acVar3 = new com.google.android.libraries.navigation.internal.mp.ac(com.google.android.libraries.geo.navcore.ui.header.views.b.TYPEFACE, P, cxVar);
        dd ddVar5 = Q;
        com.google.android.libraries.navigation.internal.mp.e eVar3 = new com.google.android.libraries.navigation.internal.mp.e(StepCueView.class, wVarAe3, wVarQ2, wVarAa2, wVarE, wVarH2, wVarK3, wVarAu, wVarAt2, wVarM2, wVarB2, aaVar, wVarAk2, yVarA, acVar, acVar2, wVarF, acVar3, new com.google.android.libraries.navigation.internal.mp.ac(com.google.android.libraries.geo.navcore.ui.header.views.b.TEXT_COLOR, ddVar5, cxVar), new com.google.android.libraries.navigation.internal.mp.ac(com.google.android.libraries.geo.navcore.ui.header.views.b.STEP_CUE_SECONDARY_TEXT_COLOR, ddVar5, cxVar), new com.google.android.libraries.navigation.internal.mp.ac(com.google.android.libraries.geo.navcore.ui.header.views.b.STEP_CUE_FIRST_ROW_TEXT_SIZE, new dd() { // from class: com.google.android.libraries.navigation.internal.tv.at
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a.d dVarJ = aVar.j();
                aVar.q().booleanValue();
                return dVarJ.h();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, cxVar), new com.google.android.libraries.navigation.internal.mp.ac(com.google.android.libraries.geo.navcore.ui.header.views.b.STEP_CUE_SECOND_ROW_TEXT_SIZE, new dd() { // from class: com.google.android.libraries.navigation.internal.tv.au
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVar = bg.f36895a;
                com.google.android.libraries.navigation.internal.tr.a.d dVarJ = aVar.j();
                aVar.q().booleanValue();
                return dVarJ.i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, cxVar));
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr2 = {com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.Q(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.av
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((Boolean) bg.f36906m.a((com.google.android.libraries.navigation.internal.tr.a) csVar)).booleanValue() ? bg.f36895a : bg.f36897c;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aa(bz.h()), com.google.android.libraries.navigation.internal.mk.ah.H(16), com.google.android.libraries.navigation.internal.af.d.b(cfVar), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ak
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.K(4), bk.b(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.al
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).x();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0])};
        com.google.android.libraries.navigation.internal.mp.w wVarAv2 = com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(15));
        com.google.android.libraries.navigation.internal.mp.w wVarAt3 = com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(15));
        com.google.android.libraries.navigation.internal.mp.w wVarM3 = com.google.android.libraries.navigation.internal.mk.ah.m(ddVar2);
        com.google.android.libraries.navigation.internal.mp.w wVarH3 = com.google.android.libraries.navigation.internal.mk.ah.H(8388611);
        com.google.android.libraries.navigation.internal.mp.w wVarAn2 = com.google.android.libraries.navigation.internal.mk.ah.an(1);
        com.google.android.libraries.navigation.internal.mp.w wVarAe4 = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarS2 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.k kVarK2 = k();
        com.google.android.libraries.navigation.internal.mp.w wVarB3 = SqueezedLabelView.b(f36898d);
        com.google.android.libraries.navigation.internal.mu.a aVar = f36911r;
        com.google.android.libraries.navigation.internal.mp.w wVarC = SqueezedLabelView.c(aVar);
        com.google.android.libraries.navigation.internal.mp.w wVarAE = com.google.android.libraries.navigation.internal.mk.ah.aE(bool);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        com.google.android.libraries.navigation.internal.mp.w wVarA = com.google.android.libraries.navigation.internal.mk.ah.A(truncateAt);
        com.google.android.libraries.navigation.internal.mp.w wVarAJ2 = com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ax
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).D();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        dd ddVar6 = R;
        com.google.android.libraries.navigation.internal.mp.w wVarAS2 = com.google.android.libraries.navigation.internal.mk.ah.aS(ddVar6);
        dd ddVar7 = S;
        com.google.android.libraries.navigation.internal.mp.e eVar4 = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarAv2, wVarAt3, wVarM3, wVarH3, wVarAn2, new com.google.android.libraries.navigation.internal.mp.e(SqueezedLabelView.class, wVarAe4, wVarS2, kVarK2, wVarB3, wVarC, wVarAE, wVarA, wVarAJ2, wVarAS2, com.google.android.libraries.navigation.internal.mk.ah.aN(ddVar7), com.google.android.libraries.navigation.internal.mk.ah.G(ddVar3)), new com.google.android.libraries.navigation.internal.mp.e(SqueezedLabelView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), k(), SqueezedLabelView.a(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ay
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((Boolean) bg.f36906m.a((com.google.android.libraries.navigation.internal.tr.a) csVar)).booleanValue() ? bg.f36898d : bg.f36899f;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), SqueezedLabelView.c(aVar), com.google.android.libraries.navigation.internal.mk.ah.aE(bool), com.google.android.libraries.navigation.internal.mk.ah.A(truncateAt), com.google.android.libraries.navigation.internal.mk.ah.aS(ddVar6), com.google.android.libraries.navigation.internal.mk.ah.aN(ddVar7), com.google.android.libraries.navigation.internal.mk.ah.aI(new by() { // from class: com.google.android.libraries.navigation.internal.tv.az
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.tr.a aVar2 = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                return ((Boolean) bg.f36906m.a(aVar2)).booleanValue() ? aVar2.E() : aVar2.C();
            }
        })));
        eVar4.e(mVarArr2);
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr3 = {com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), new com.google.android.libraries.navigation.internal.mp.aa(f36913t), com.google.android.libraries.navigation.internal.mk.ah.K(4), new com.google.android.libraries.navigation.internal.mp.r(ddVar3, com.google.android.libraries.navigation.internal.mk.ah.aa(bz.m(eVar3), bz.h()), com.google.android.libraries.navigation.internal.mk.ah.aa(bz.m(eVar3), bz.q(eVar2))), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.ak
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }))};
        com.google.android.libraries.navigation.internal.mp.e eVar5 = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.G(f36916w), com.google.android.libraries.navigation.internal.mk.ah.an(1), new com.google.android.libraries.navigation.internal.mp.e(MultiIconView.class, com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.aw
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((Boolean) bg.f36907n.a((com.google.android.libraries.navigation.internal.tr.a) csVar)).booleanValue() ? -1 : -2);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.Q(E), com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(14)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(14)), com.google.android.libraries.navigation.internal.mk.ah.m(D), new com.google.android.libraries.navigation.internal.mp.ac(com.google.android.libraries.geo.navcore.ui.header.views.b.MULTI_ICON_VIEW_ICONS, f36917x, cxVar)), j(com.google.android.libraries.navigation.internal.mk.ah.F(f36907n)), com.google.android.libraries.navigation.internal.an.c.a(f36915v), com.google.android.libraries.navigation.internal.mk.ah.K(4));
        eVar5.e(mVarArr3);
        com.google.android.libraries.navigation.internal.mp.g gVarJ = j(com.google.android.libraries.navigation.internal.mk.ah.aa(bz.h(), bz.m(eVar2), bz.e(eVar2)), com.google.android.libraries.navigation.internal.mk.ah.G(ddVar));
        com.google.android.libraries.navigation.internal.mp.e eVar6 = new com.google.android.libraries.navigation.internal.mp.e(View.class, com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(3)), com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(51)), com.google.android.libraries.navigation.internal.mk.ah.o(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.c.f23755n)), com.google.android.libraries.navigation.internal.mk.ah.aa(bz.m(eVar3), bz.e(eVar2)), com.google.android.libraries.navigation.internal.mk.ah.F(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.am
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.tr.a aVar2 = (com.google.android.libraries.navigation.internal.tr.a) csVar;
                boolean z6 = true;
                if (!((Boolean) bg.f36906m.a(aVar2)).booleanValue() && !aVar2.x().booleanValue()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        com.google.android.libraries.navigation.internal.mp.g gVarJ2 = j(new com.google.android.libraries.navigation.internal.mp.r(ddVar3, com.google.android.libraries.navigation.internal.mk.ah.aa(bz.g(), bz.m(eVar3), bz.k(eVar3)), com.google.android.libraries.navigation.internal.mk.ah.aa(bz.g(), bz.m(eVar3), bz.q(eVar6))), com.google.android.libraries.navigation.internal.mk.ah.F(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.al
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).x();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        com.google.android.libraries.navigation.internal.mp.g gVarJ3 = j(com.google.android.libraries.navigation.internal.mk.ah.aa(bz.m(eVar4), bz.k(eVar4), bz.e(eVar4)), com.google.android.libraries.navigation.internal.mk.ah.G(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.al
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).x();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr4 = {com.google.android.libraries.navigation.internal.mk.ah.ae(-2), new com.google.android.libraries.navigation.internal.mp.r(ddVar3, com.google.android.libraries.navigation.internal.mk.ah.aa(bz.h(), bz.m(eVar3)), com.google.android.libraries.navigation.internal.mk.ah.aa(bz.q(eVar2), bz.m(eVar3)))};
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr5 = {com.google.android.libraries.navigation.internal.mk.ah.aS(J), com.google.android.libraries.navigation.internal.mk.ah.Q(G), com.google.android.libraries.navigation.internal.mk.ah.m(F), com.google.android.libraries.navigation.internal.mk.ah.G(f36918y)};
        com.google.android.libraries.navigation.internal.mp.e eVar7 = new com.google.android.libraries.navigation.internal.mp.e(NextTurnTextView.class, com.google.android.libraries.navigation.internal.mk.ah.H(17), com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(10)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(10)), ManeuverImageView.a(f36919z), com.google.android.libraries.navigation.internal.an.c.a(A), ManeuverImageView.b(I), com.google.android.libraries.navigation.internal.mk.ah.aN(K), com.google.android.libraries.navigation.internal.mk.ah.aP(L), ch.f(com.google.android.libraries.geo.navcore.ui.header.views.b.NEXT_TURN_TEXT_VIEW_STYLE, new com.google.android.libraries.geo.navcore.ui.header.views.i(), cxVar), com.google.android.libraries.navigation.internal.mk.ah.K(4));
        eVar7.e(mVarArr5);
        eVar7.e(mVarArr4);
        return new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, gVarJ2, eVar6, gVarJ, gVarJ3, eVar5, eVar7, eVar2, eVar3, eVar4, com.google.android.libraries.navigation.internal.mk.ah.x(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.an
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).G();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f36910q;
    }
}
