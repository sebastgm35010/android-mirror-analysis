package com.google.android.libraries.navigation.internal.wf;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.geo.mapcore.internal.ui.CompassButtonView;
import com.google.android.material.badge.BadgeDrawable;
import com.google.common.primitives.SignedBytes;
import net.easyconn.carman.utils.Protocol;

/* JADX INFO: loaded from: classes4.dex */
public class di extends com.google.android.libraries.navigation.internal.mk.bt<dm> {
    public static final com.google.android.libraries.navigation.internal.mu.a A;
    public static final com.google.android.libraries.navigation.internal.mu.a B;
    public static final com.google.android.libraries.navigation.internal.mu.a C;
    public static final com.google.android.libraries.navigation.internal.mu.a D;
    public static final com.google.android.libraries.navigation.internal.mu.a E;
    public static final com.google.android.libraries.navigation.internal.mu.a F;
    public static final com.google.android.libraries.navigation.internal.mu.a G;
    public static final com.google.android.libraries.navigation.internal.mu.a H;
    public static final com.google.android.libraries.navigation.internal.mu.a I;
    public static final com.google.android.libraries.navigation.internal.mu.a J;
    public static final com.google.android.libraries.navigation.internal.mu.a K;
    public static final com.google.android.libraries.navigation.internal.mu.a L;
    public static final com.google.android.libraries.navigation.internal.mu.a M;
    public static final com.google.android.libraries.navigation.internal.mu.a N;
    public static final com.google.android.libraries.navigation.internal.mu.a O;
    public static final com.google.android.libraries.navigation.internal.mu.a P;
    public static final com.google.android.libraries.navigation.internal.mu.a Q;
    public static final com.google.android.libraries.navigation.internal.mu.a R;
    public static final com.google.android.libraries.navigation.internal.mu.ap S;
    public static final com.google.android.libraries.navigation.internal.mu.ap T;
    public static final com.google.android.libraries.navigation.internal.mu.ap U;
    private static final com.google.android.libraries.navigation.internal.mk.by V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38349a = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38350b = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38351c = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38352d = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38353f = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38354g = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38355h = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38356i = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38357j = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38358k = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38359l = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38360m = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38361n = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38362o = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38363p = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mk.cc f38364q = new com.google.android.libraries.navigation.internal.mk.cc();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f38365r = com.google.android.libraries.navigation.internal.mu.a.g(40);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f38366s = com.google.android.libraries.navigation.internal.mu.a.g(20);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f38367t = com.google.android.libraries.navigation.internal.mu.a.g(20);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f38368u = com.google.android.libraries.navigation.internal.mu.a.g(12);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f38369v = com.google.android.libraries.navigation.internal.mu.a.g(40);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f38370w = com.google.android.libraries.navigation.internal.mu.a.g(16);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f38371x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f38372y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f38373z;

    static {
        com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(5);
        f38371x = aVarG;
        com.google.android.libraries.navigation.internal.mu.a aVarG2 = com.google.android.libraries.navigation.internal.mu.a.g(8);
        f38372y = aVarG2;
        f38373z = com.google.android.libraries.navigation.internal.mu.a.i(26);
        A = com.google.android.libraries.navigation.internal.mu.a.i(14);
        B = com.google.android.libraries.navigation.internal.mu.a.i(14);
        C = com.google.android.libraries.navigation.internal.mu.a.i(24);
        D = com.google.android.libraries.navigation.internal.mu.a.i(14);
        E = com.google.android.libraries.navigation.internal.mu.a.i(14);
        F = com.google.android.libraries.navigation.internal.mu.a.i(24);
        G = com.google.android.libraries.navigation.internal.mu.a.i(22);
        H = com.google.android.libraries.navigation.internal.mu.a.g(20);
        I = com.google.android.libraries.navigation.internal.mu.a.g(8);
        J = com.google.android.libraries.navigation.internal.mu.a.g(9);
        K = com.google.android.libraries.navigation.internal.mu.a.g(7);
        L = com.google.android.libraries.navigation.internal.mu.a.i(30);
        M = com.google.android.libraries.navigation.internal.mu.a.i(30);
        N = com.google.android.libraries.navigation.internal.mu.a.g(238);
        O = com.google.android.libraries.navigation.internal.mu.a.g(171);
        P = com.google.android.libraries.navigation.internal.mu.a.g(24);
        Q = com.google.android.libraries.navigation.internal.mu.a.g(12);
        R = com.google.android.libraries.navigation.internal.mu.a.g(20);
        S = com.google.android.libraries.navigation.internal.mu.j.k(com.google.android.libraries.navigation.internal.f.c.f24227c);
        T = com.google.android.libraries.navigation.internal.mu.j.k(com.google.android.libraries.navigation.internal.f.c.f24226b);
        U = com.google.android.libraries.navigation.internal.mu.p.c(new com.google.android.libraries.navigation.internal.mu.n(com.google.android.libraries.navigation.internal.tv.bg.f36897c, aVarG2, aVarG2), aVarG);
        V = new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.bq
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                dm dmVar = (dm) csVar;
                com.google.android.libraries.navigation.internal.mk.cc ccVar = di.f38349a;
                com.google.android.libraries.navigation.internal.tr.a.InterfaceC0117a interfaceC0117aC = dmVar.c();
                if (interfaceC0117aC != null) {
                    return interfaceC0117aC.a(false, false, true, dmVar.u().booleanValue());
                }
                return null;
            }
        };
        com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.cb
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.td.l lVar;
                com.google.android.libraries.navigation.internal.td.l lVar2;
                com.google.android.libraries.navigation.internal.td.l lVar3;
                com.google.android.libraries.navigation.internal.td.r rVar;
                com.google.android.libraries.navigation.internal.td.r rVar2;
                com.google.android.libraries.navigation.internal.td.r rVar3;
                com.google.android.libraries.navigation.internal.td.r rVar4;
                com.google.android.libraries.navigation.internal.mu.x xVarB;
                com.google.android.libraries.navigation.internal.mu.x xVarA;
                dm dmVar = (dm) csVar;
                com.google.android.libraries.navigation.internal.td.k kVarM = com.google.android.libraries.navigation.internal.td.l.m();
                kVarM.b(ViewCompat.MEASURED_STATE_MASK);
                kVarM.d(-7829368);
                kVarM.c(-1);
                kVarM.e();
                com.google.android.libraries.navigation.internal.td.l lVarA = kVarM.a();
                com.google.android.libraries.navigation.internal.td.k kVarM2 = com.google.android.libraries.navigation.internal.td.l.m();
                kVarM2.b(-1);
                kVarM2.d(-7829368);
                kVarM2.c(ViewCompat.MEASURED_STATE_MASK);
                kVarM2.e();
                com.google.android.libraries.navigation.internal.td.l lVarA2 = kVarM2.a();
                com.google.android.libraries.navigation.internal.td.k kVarM3 = com.google.android.libraries.navigation.internal.td.l.m();
                kVarM3.b(ViewCompat.MEASURED_STATE_MASK);
                kVarM3.c(-1);
                com.google.android.libraries.navigation.internal.td.l lVarA3 = kVarM3.a();
                com.google.android.libraries.navigation.internal.td.q qVarH = com.google.android.libraries.navigation.internal.td.r.h();
                qVarH.f(26);
                qVarH.g(1);
                Typeface typeface = Typeface.DEFAULT;
                qVarH.h(typeface);
                qVarH.d(14);
                qVarH.e(1);
                qVarH.b(14);
                qVarH.c(1);
                com.google.android.libraries.navigation.internal.td.r rVarA = qVarH.a();
                com.google.android.libraries.navigation.internal.td.q qVarH2 = com.google.android.libraries.navigation.internal.td.r.h();
                qVarH2.f(24);
                qVarH2.g(0);
                qVarH2.h(typeface);
                qVarH2.d(14);
                qVarH2.e(0);
                qVarH2.b(14);
                qVarH2.c(0);
                com.google.android.libraries.navigation.internal.td.r rVarA2 = qVarH2.a();
                com.google.android.libraries.navigation.internal.td.q qVarH3 = com.google.android.libraries.navigation.internal.td.r.h();
                qVarH3.f(24);
                qVarH3.g(0);
                qVarH3.h(typeface);
                qVarH3.d(14);
                qVarH3.b(14);
                com.google.android.libraries.navigation.internal.td.r rVarA3 = qVarH3.a();
                com.google.android.libraries.navigation.internal.td.q qVarH4 = com.google.android.libraries.navigation.internal.td.r.h();
                qVarH4.f(24);
                qVarH4.g(0);
                qVarH4.h(typeface);
                qVarH4.d(24);
                qVarH4.e(0);
                qVarH4.b(24);
                qVarH4.c(0);
                com.google.android.libraries.navigation.internal.td.r rVarA4 = qVarH4.a();
                com.google.android.libraries.navigation.internal.td.e eVar = new com.google.android.libraries.navigation.internal.td.e();
                eVar.a(16);
                eVar.f36436b = lVarA;
                eVar.f36437c = lVarA2;
                eVar.f36438d = lVarA3;
                eVar.f36439e = rVarA;
                eVar.f36440f = rVarA2;
                eVar.f36441g = 102;
                eVar.f36448n = (byte) (eVar.f36448n | 2);
                eVar.f36442h = rVarA4;
                eVar.d(-1);
                eVar.b(ViewCompat.MEASURED_STATE_MASK);
                eVar.f36445k = rVarA3;
                eVar.c(16);
                eVar.f36448n = (byte) (eVar.f36448n | 96);
                com.google.android.libraries.navigation.internal.mu.a aVar = di.f38370w;
                eVar.a(aVar.e(context));
                com.google.android.libraries.navigation.internal.wk.d dVarJ = dmVar.j();
                com.google.android.libraries.navigation.internal.wk.c cVar = dmVar.u().booleanValue() ? com.google.android.libraries.navigation.internal.wk.c.NIGHT : com.google.android.libraries.navigation.internal.wk.c.DAY;
                com.google.android.libraries.navigation.internal.td.k kVarM4 = com.google.android.libraries.navigation.internal.td.l.m();
                kVarM4.b(dVarJ.a(com.google.android.libraries.navigation.internal.wk.a.PRIMARY, cVar).b(context));
                com.google.android.libraries.navigation.internal.wk.a aVar2 = com.google.android.libraries.navigation.internal.wk.a.SECONDARY;
                kVarM4.d(dVarJ.a(aVar2, cVar).b(context));
                kVarM4.c(-1);
                kVarM4.e();
                com.google.android.libraries.navigation.internal.tr.a.d dVarE = dmVar.e();
                if (dVarE != null) {
                    com.google.android.libraries.navigation.internal.mu.x xVarC = dVarE.c(true);
                    if (xVarC != null) {
                        ((com.google.android.libraries.navigation.internal.td.a) kVarM4).f36382f = com.google.android.libraries.navigation.internal.ya.an.i(Integer.valueOf(((com.google.android.libraries.navigation.internal.mu.ae) xVarC).f29046a));
                    }
                    com.google.android.libraries.navigation.internal.mu.x xVarB2 = dVarE.b(true);
                    if (xVarB2 != null) {
                        ((com.google.android.libraries.navigation.internal.td.a) kVarM4).f36379c = com.google.android.libraries.navigation.internal.ya.an.i(Integer.valueOf(((com.google.android.libraries.navigation.internal.mu.ae) xVarB2).f29046a));
                    }
                    com.google.android.libraries.navigation.internal.mu.x xVarA2 = dVarE.a(true);
                    if (xVarA2 != null) {
                        ((com.google.android.libraries.navigation.internal.td.a) kVarM4).f36380d = com.google.android.libraries.navigation.internal.ya.an.i(Integer.valueOf(((com.google.android.libraries.navigation.internal.mu.ae) xVarA2).f29046a));
                    }
                }
                com.google.android.libraries.navigation.internal.tr.a.b bVarD = dmVar.d();
                if (bVarD != null && (xVarA = bVarD.a(true)) != null) {
                    ((com.google.android.libraries.navigation.internal.td.a) kVarM4).f36381e = com.google.android.libraries.navigation.internal.ya.an.i(Integer.valueOf(xVarA.b(context)));
                }
                eVar.f36436b = kVarM4.a();
                com.google.android.libraries.navigation.internal.td.k kVarM5 = com.google.android.libraries.navigation.internal.td.l.m();
                kVarM5.b(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.i(), com.google.android.libraries.navigation.internal.y.a.j()).b(context));
                kVarM5.d(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.j(), com.google.android.libraries.navigation.internal.y.a.k()).b(context));
                kVarM5.c(-1);
                kVarM5.e();
                eVar.f36437c = kVarM5.a();
                com.google.android.libraries.navigation.internal.td.k kVarM6 = com.google.android.libraries.navigation.internal.td.l.m();
                kVarM6.b(com.google.android.libraries.navigation.internal.y.a.j().b(context));
                kVarM6.c(-1);
                eVar.f36438d = kVarM6.a();
                com.google.android.libraries.navigation.internal.ui.j jVar = (com.google.android.libraries.navigation.internal.ui.j) dmVar.e();
                com.google.android.libraries.navigation.internal.mu.bh bhVar = jVar.f37506a;
                Typeface typeface2 = bhVar != null ? ((com.google.android.libraries.navigation.internal.mu.bg) bhVar).f29072a : null;
                if (typeface2 == null) {
                    typeface2 = com.google.android.libraries.navigation.internal.mk.ad.f28714e;
                }
                com.google.android.libraries.navigation.internal.mu.a aVar3 = jVar.f37507b;
                if (aVar3 == null) {
                    aVar3 = di.f38373z;
                }
                com.google.android.libraries.navigation.internal.td.q qVarH5 = com.google.android.libraries.navigation.internal.td.r.h();
                qVarH5.f(aVar3.e(context));
                qVarH5.g(1);
                qVarH5.h(typeface2);
                qVarH5.d(di.A.e(context));
                qVarH5.e(1);
                qVarH5.b(di.B.e(context));
                qVarH5.c(1);
                eVar.f36439e = qVarH5.a();
                com.google.android.libraries.navigation.internal.tr.a.d dVarE2 = dmVar.e();
                Typeface typefaceI = di.i(dVarE2);
                com.google.android.libraries.navigation.internal.mu.a aVar4 = ((com.google.android.libraries.navigation.internal.ui.j) dVarE2).f37508c;
                if (aVar4 == null) {
                    aVar4 = di.C;
                }
                com.google.android.libraries.navigation.internal.td.q qVarH6 = com.google.android.libraries.navigation.internal.td.r.h();
                qVarH6.f(aVar4.e(context));
                qVarH6.g(0);
                qVarH6.h(typefaceI);
                qVarH6.d(di.D.e(context));
                qVarH6.e(0);
                qVarH6.b(di.E.e(context));
                qVarH6.c(0);
                eVar.f36440f = qVarH6.a();
                com.google.android.libraries.navigation.internal.tr.a.d dVarE3 = dmVar.e();
                Typeface typefaceI2 = di.i(dVarE3);
                com.google.android.libraries.navigation.internal.ui.j jVar2 = (com.google.android.libraries.navigation.internal.ui.j) dVarE3;
                com.google.android.libraries.navigation.internal.mu.a aVar5 = jVar2.f37511f;
                if (aVar5 == null) {
                    aVar5 = di.F;
                }
                com.google.android.libraries.navigation.internal.mu.a aVar6 = jVar2.f37512g;
                if (aVar6 == null) {
                    aVar6 = di.F;
                }
                com.google.android.libraries.navigation.internal.td.q qVarH7 = com.google.android.libraries.navigation.internal.td.r.h();
                qVarH7.f(aVar5.e(context));
                qVarH7.g(0);
                qVarH7.h(typefaceI2);
                qVarH7.d(di.F.e(context));
                qVarH7.e(0);
                qVarH7.b(aVar6.e(context));
                qVarH7.c(0);
                eVar.f36442h = qVarH7.a();
                com.google.android.libraries.navigation.internal.mu.x xVarD = dmVar.e().d(true);
                eVar.d(xVarD != null ? ((com.google.android.libraries.navigation.internal.mu.ae) xVarD).f29046a : -1);
                eVar.b(dmVar.j().a(aVar2, dmVar.u().booleanValue() ? com.google.android.libraries.navigation.internal.wk.c.NIGHT : com.google.android.libraries.navigation.internal.wk.c.DAY).b(context));
                com.google.android.libraries.navigation.internal.tr.a.d dVarE4 = dmVar.e();
                Typeface typefaceI3 = di.i(dVarE4);
                com.google.android.libraries.navigation.internal.mu.a aVar7 = ((com.google.android.libraries.navigation.internal.ui.j) dVarE4).f37510e;
                if (aVar7 == null) {
                    aVar7 = di.G;
                }
                com.google.android.libraries.navigation.internal.td.q qVarH8 = com.google.android.libraries.navigation.internal.td.r.h();
                qVarH8.f(aVar7.e(context));
                qVarH8.g(0);
                qVarH8.h(typefaceI3);
                eVar.f36445k = qVarH8.a();
                eVar.c(aVar.e(context));
                com.google.android.libraries.navigation.internal.tr.a.b bVarD2 = dmVar.d();
                if (bVarD2 != null && (xVarB = bVarD2.b(true)) != null) {
                    eVar.f36447m = com.google.android.libraries.navigation.internal.ya.an.i(Integer.valueOf(xVarB.b(context)));
                }
                if (eVar.f36448n == 127 && (lVar = eVar.f36436b) != null && (lVar2 = eVar.f36437c) != null && (lVar3 = eVar.f36438d) != null && (rVar = eVar.f36439e) != null && (rVar2 = eVar.f36440f) != null && (rVar3 = eVar.f36442h) != null && (rVar4 = eVar.f36445k) != null) {
                    return new com.google.android.libraries.navigation.internal.td.f(eVar.f36435a, lVar, lVar2, lVar3, rVar, rVar2, eVar.f36441g, rVar3, eVar.f36443i, eVar.f36444j, rVar4, eVar.f36446l, eVar.f36447m);
                }
                StringBuilder sb = new StringBuilder();
                if ((eVar.f36448n & 1) == 0) {
                    sb.append(" cornerRadius");
                }
                if (eVar.f36436b == null) {
                    sb.append(" currentStepColorScheme");
                }
                if (eVar.f36437c == null) {
                    sb.append(" futureStepColorScheme");
                }
                if (eVar.f36438d == null) {
                    sb.append(" statusColorScheme");
                }
                if (eVar.f36439e == null) {
                    sb.append(" primaryCueAppearance");
                }
                if (eVar.f36440f == null) {
                    sb.append(" secondaryCueAppearance");
                }
                if ((eVar.f36448n & 2) == 0) {
                    sb.append(" laneGuidanceHintAlpha");
                }
                if (eVar.f36442h == null) {
                    sb.append(" distanceTextAppearance");
                }
                if ((eVar.f36448n & 4) == 0) {
                    sb.append(" nextStepForegroundColor");
                }
                if ((eVar.f36448n & 8) == 0) {
                    sb.append(" nextStepBackgroundColor");
                }
                if (eVar.f36445k == null) {
                    sb.append(" nextStepTextAppearance");
                }
                if ((eVar.f36448n & 16) == 0) {
                    sb.append(" nextStepCornerRadius");
                }
                if ((eVar.f36448n & 32) == 0) {
                    sb.append(" outlineWidth");
                }
                if ((eVar.f36448n & SignedBytes.MAX_POWER_OF_TWO) == 0) {
                    sb.append(" focusOutlineWidth");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
        });
        com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.cm
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.td.c cVar = new com.google.android.libraries.navigation.internal.td.c();
                cVar.f36402a = com.google.android.libraries.navigation.internal.td.t.e();
                cVar.f36403b = com.google.android.libraries.navigation.internal.td.t.e();
                cVar.f36404c = com.google.android.libraries.navigation.internal.td.t.e();
                cVar.f36405d = com.google.android.libraries.navigation.internal.td.t.e();
                cVar.f36406e = com.google.android.libraries.navigation.internal.td.t.e();
                cVar.f36407f = com.google.android.libraries.navigation.internal.td.t.e();
                cVar.e(30);
                cVar.f(30);
                cVar.f36408g = com.google.android.libraries.navigation.internal.mu.a.g(72).d(context);
                cVar.f36414m = (short) (cVar.f36414m | 8);
                cVar.f36409h = com.google.android.libraries.navigation.internal.mu.a.g(72).d(context);
                cVar.f36414m = (short) (cVar.f36414m | 16);
                cVar.f36410i = com.google.android.libraries.navigation.internal.mu.a.g(36).d(context);
                cVar.f36414m = (short) (cVar.f36414m | 32);
                cVar.f36411j = com.google.android.libraries.navigation.internal.mu.a.g(36).d(context);
                cVar.f36414m = (short) (cVar.f36414m | 65);
                cVar.f36412k = com.google.android.libraries.navigation.internal.td.n.r(37, context);
                cVar.f36414m = (short) (cVar.f36414m | Protocol.REQ_START_H264);
                cVar.c(com.google.android.libraries.navigation.internal.td.n.r(6, context));
                cVar.d(0.8648649f);
                cVar.f36413l = 0.8648649f;
                cVar.f36414m = (short) (cVar.f36414m | 1024);
                com.google.android.libraries.navigation.internal.td.i iVar = new com.google.android.libraries.navigation.internal.td.i();
                com.google.android.libraries.navigation.internal.mu.a aVar = di.I;
                iVar.d(aVar.e(context));
                iVar.e(0);
                iVar.c(aVar.e(context));
                iVar.b(0);
                cVar.f36402a = iVar.a();
                cVar.c(di.J.e(context));
                com.google.android.libraries.navigation.internal.td.i iVar2 = new com.google.android.libraries.navigation.internal.td.i();
                iVar2.d(0);
                iVar2.e(0);
                iVar2.c(0);
                iVar2.b(0);
                cVar.f36405d = iVar2.a();
                com.google.android.libraries.navigation.internal.td.i iVar3 = new com.google.android.libraries.navigation.internal.td.i();
                com.google.android.libraries.navigation.internal.mu.a aVar2 = di.H;
                iVar3.d(aVar2.e(context));
                iVar3.e(aVar.e(context));
                iVar3.c(aVar2.e(context));
                iVar3.b(aVar.e(context));
                cVar.f36406e = iVar3.a();
                com.google.android.libraries.navigation.internal.td.i iVar4 = new com.google.android.libraries.navigation.internal.td.i();
                iVar4.d(0);
                iVar4.e(aVar.e(context));
                iVar4.c(0);
                iVar4.b(aVar.e(context));
                cVar.f36403b = iVar4.a();
                com.google.android.libraries.navigation.internal.td.i iVar5 = new com.google.android.libraries.navigation.internal.td.i();
                iVar5.d(aVar2.e(context));
                com.google.android.libraries.navigation.internal.mu.a aVar3 = di.K;
                iVar5.e(aVar3.e(context));
                iVar5.c(aVar2.e(context));
                iVar5.b(aVar3.e(context));
                cVar.f36407f = iVar5.a();
                cVar.f(di.L.d(context));
                cVar.e(di.M.d(context));
                cVar.d(Math.max(cVar.a(), 0.8648649f));
                return cVar.b();
            }
        });
    }

    static int c(Context context) {
        return com.google.android.libraries.navigation.internal.mu.a.f(context.getResources().getConfiguration().screenWidthDp * 0.5f).e(context);
    }

    public static boolean d(Context context) {
        return com.google.android.libraries.navigation.internal.mk.aq.c(context);
    }

    public static boolean h(dm dmVar, Context context) {
        return dmVar.l().booleanValue() && d(context);
    }

    public static Typeface i(com.google.android.libraries.navigation.internal.tr.a.d dVar) {
        com.google.android.libraries.navigation.internal.mu.bh bhVar;
        Typeface typeface;
        return (dVar == null || (bhVar = ((com.google.android.libraries.navigation.internal.ui.j) dVar).f37509d) == null || (typeface = ((com.google.android.libraries.navigation.internal.mu.bg) bhVar).f29072a) == null) ? com.google.android.libraries.navigation.internal.mk.ad.f28714e : typeface;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(f38351c), com.google.android.libraries.navigation.internal.mk.ah.N(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.bz
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).o();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.i()), com.google.android.libraries.navigation.internal.mk.ah.ac(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.cl
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                return Integer.valueOf(com.google.android.libraries.navigation.internal.mk.aq.b(context) ? di.c(context) : -1);
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.ax(com.google.android.libraries.navigation.internal.mu.a.g(0)), com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(0)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(0)), new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(f38362o), com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.tv.bg.f36895a), com.google.android.libraries.navigation.internal.mk.ah.G(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.dg
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                return Boolean.valueOf(di.h((dm) csVar, context));
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.l(V)), com.google.android.libraries.navigation.internal.mk.ah.c(new com.google.android.libraries.navigation.internal.tv.k(), new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.da
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).f();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]));
        com.google.android.libraries.navigation.internal.mp.e eVar2 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(f38353f), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.f()), com.google.android.libraries.navigation.internal.mk.ah.ac(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.db
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                return Integer.valueOf(com.google.android.libraries.navigation.internal.mk.aq.b(context) ? di.c(context) : -1);
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.S(-2));
        com.google.android.libraries.navigation.internal.mp.e eVar3 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(f38352d), com.google.android.libraries.navigation.internal.mk.ah.G(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.br
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).n();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.f()), com.google.android.libraries.navigation.internal.mk.ah.ac(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.bs
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                return Integer.valueOf(com.google.android.libraries.navigation.internal.mk.aq.b(context) ? di.c(context) : -1);
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.c(new com.google.android.libraries.navigation.internal.tu.f(), new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.dh
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).h();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]));
        com.google.android.libraries.navigation.internal.mp.e eVar4 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.F(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.bt
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                com.google.android.libraries.navigation.internal.mk.cc ccVar = di.f38349a;
                return Boolean.valueOf(!((dm) csVar).n().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.ac(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.bu
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                return Integer.valueOf(com.google.android.libraries.navigation.internal.mk.aq.b(context) ? di.c(context) : -1);
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.R(f38371x), com.google.android.libraries.navigation.internal.mk.ah.o(Integer.valueOf(com.google.android.libraries.navigation.internal.f.d.f24231a)), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.c(eVar3)));
        com.google.android.libraries.navigation.internal.mp.e eVar5 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(f38360m), com.google.android.libraries.navigation.internal.mk.ch.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.bv
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.mk.cc ccVar = di.f38349a;
                return ((dm) csVar).n();
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.c(eVar3)), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.f())), com.google.android.libraries.navigation.internal.mk.ah.ac(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.bw
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                return Integer.valueOf(com.google.android.libraries.navigation.internal.mk.aq.b(context) ? di.c(context) : -1);
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.S(-2));
        com.google.android.libraries.navigation.internal.mp.j jVarC = com.google.android.libraries.navigation.internal.mk.ah.c(new com.google.android.libraries.navigation.internal.wh.b(), new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.bx
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).k();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2));
        com.google.android.libraries.navigation.internal.mp.w wVarG = com.google.android.libraries.navigation.internal.mk.ah.G(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.by
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                dm dmVar = (dm) csVar;
                com.google.android.libraries.navigation.internal.mk.cc ccVar = di.f38349a;
                boolean z6 = true;
                if (!dmVar.m().booleanValue() && !dmVar.p(com.google.android.libraries.navigation.internal.aef.dr.a.UPPER_RIGHT, com.google.android.libraries.navigation.internal.mk.aq.b(context)).booleanValue()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        }));
        com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarAW = com.google.android.libraries.navigation.internal.mk.ah.aW(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.ca
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                dm dmVar = (dm) csVar;
                com.google.android.libraries.navigation.internal.mk.cc ccVar = di.f38349a;
                if (!dmVar.o().booleanValue() || di.h(dmVar, context) || com.google.android.libraries.navigation.internal.mk.aq.b(context)) {
                    return com.google.android.libraries.navigation.internal.mu.a.g(0);
                }
                return di.d(context) ? com.google.android.libraries.navigation.internal.tv.bg.f36895a : com.google.android.libraries.navigation.internal.tv.bg.f36897c;
            }
        }));
        com.google.android.libraries.navigation.internal.mk.cc ccVar = f38349a;
        com.google.android.libraries.navigation.internal.mp.aa aaVar = new com.google.android.libraries.navigation.internal.mp.aa(ccVar);
        com.google.android.libraries.navigation.internal.mp.w wVarG2 = com.google.android.libraries.navigation.internal.mk.ah.G(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cc
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).m();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAa = com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.g());
        com.google.android.libraries.navigation.internal.mu.a aVar = f38365r;
        com.google.android.libraries.navigation.internal.mp.w wVarAd = com.google.android.libraries.navigation.internal.mk.ah.ad(aVar);
        com.google.android.libraries.navigation.internal.mp.w wVarR = com.google.android.libraries.navigation.internal.mk.ah.R(aVar);
        com.google.android.libraries.navigation.internal.mp.w wVarZ = com.google.android.libraries.navigation.internal.mk.ah.Z(f38366s);
        com.google.android.libraries.navigation.internal.mu.a aVar2 = f38367t;
        com.google.android.libraries.navigation.internal.mp.e eVar6 = new com.google.android.libraries.navigation.internal.mp.e(CompassButtonView.class, aaVar, wVarG2, wVarAa, wVarAd, wVarR, wVarZ, com.google.android.libraries.navigation.internal.mk.ah.V(aVar2));
        com.google.android.libraries.navigation.internal.mk.cc ccVar2 = f38364q;
        com.google.android.libraries.navigation.internal.mp.aa aaVar2 = new com.google.android.libraries.navigation.internal.mp.aa(ccVar2);
        com.google.android.libraries.navigation.internal.mp.w wVarAe2 = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarS2 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mu.a aVar3 = Q;
        com.google.android.libraries.navigation.internal.mp.e eVar7 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, wVarG, wVarAe, wVarS, wVarAW, eVar6, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, aaVar2, jVarC, wVarAe2, wVarS2, com.google.android.libraries.navigation.internal.mk.ah.V(aVar3), com.google.android.libraries.navigation.internal.mk.bk.b(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.cd
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.mk.cc ccVar3 = di.f38349a;
                return ((dm) csVar).p(com.google.android.libraries.navigation.internal.aef.dr.a.UPPER_RIGHT, com.google.android.libraries.navigation.internal.mk.aq.b(context));
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.l(ccVar), com.google.android.libraries.navigation.internal.mk.bz.g()), com.google.android.libraries.navigation.internal.mk.ah.ax(P)));
        com.google.android.libraries.navigation.internal.mp.aa aaVar3 = new com.google.android.libraries.navigation.internal.mp.aa(f38350b);
        com.google.android.libraries.navigation.internal.mp.w wVarF = com.google.android.libraries.navigation.internal.mk.ah.F(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.ce
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                dm dmVar = (dm) csVar;
                com.google.android.libraries.navigation.internal.mk.cc ccVar3 = di.f38349a;
                boolean z6 = true;
                if (!dmVar.q().booleanValue() && !dmVar.z()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAe3 = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarS3 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mu.ap apVar = S;
        com.google.android.libraries.navigation.internal.mp.w wVarAv = com.google.android.libraries.navigation.internal.mk.ah.av(apVar);
        com.google.android.libraries.navigation.internal.mp.w wVarAt = com.google.android.libraries.navigation.internal.mk.ah.at(apVar);
        com.google.android.libraries.navigation.internal.mu.ap apVar2 = T;
        com.google.android.libraries.navigation.internal.mp.w wVarAr = com.google.android.libraries.navigation.internal.mk.ah.ar(apVar2);
        com.google.android.libraries.navigation.internal.mp.w wVarF2 = com.google.android.libraries.navigation.internal.mk.ah.F(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cf
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                dm dmVar = (dm) csVar;
                com.google.android.libraries.navigation.internal.mk.cc ccVar3 = di.f38349a;
                boolean z6 = true;
                if (!dmVar.q().booleanValue() && !dmVar.z()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        int i7 = com.google.android.libraries.navigation.internal.f.d.f24244n;
        com.google.android.libraries.navigation.internal.mp.e eVar8 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, aaVar3, wVarF, wVarAe3, wVarS3, wVarAv, wVarAt, wVarAr, new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, wVarF2, com.google.android.libraries.navigation.internal.mk.ah.aH(Integer.valueOf(i7)), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2)));
        com.google.android.libraries.navigation.internal.mp.aa aaVar4 = new com.google.android.libraries.navigation.internal.mp.aa(f38361n);
        com.google.android.libraries.navigation.internal.mp.w wVarG3 = com.google.android.libraries.navigation.internal.mk.ah.G(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cg
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).r();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAe4 = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarS4 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAv2 = com.google.android.libraries.navigation.internal.mk.ah.av(apVar);
        com.google.android.libraries.navigation.internal.mp.w wVarAt2 = com.google.android.libraries.navigation.internal.mk.ah.at(apVar);
        com.google.android.libraries.navigation.internal.mp.w wVarAr2 = com.google.android.libraries.navigation.internal.mk.ah.ar(apVar2);
        Boolean bool = Boolean.FALSE;
        com.google.android.libraries.navigation.internal.mp.e eVar9 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, aaVar4, wVarG3, wVarAe4, wVarS4, wVarAv2, wVarAt2, wVarAr2, com.google.android.libraries.navigation.internal.mk.ah.t(bool), com.google.android.libraries.navigation.internal.mk.ah.v(bool), com.google.android.libraries.navigation.internal.mk.ah.d(new com.google.android.libraries.navigation.internal.uc.ao(), new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.ch
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]));
        com.google.android.libraries.navigation.internal.mp.w wVarG4 = com.google.android.libraries.navigation.internal.mk.ah.G(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.ci
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).q();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.aa aaVar5 = new com.google.android.libraries.navigation.internal.mp.aa(f38357j);
        com.google.android.libraries.navigation.internal.mp.w wVarAe5 = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarS5 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(12);
        com.google.android.libraries.navigation.internal.mp.w wVarAo = com.google.android.libraries.navigation.internal.mk.ah.ao(aVarG, aVarG, aVarG, aVarG);
        com.google.android.libraries.navigation.internal.mp.w wVarAe6 = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarS6 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        int i8 = com.google.android.libraries.navigation.internal.f.d.f24246p;
        com.google.android.libraries.navigation.internal.mp.e eVar10 = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.an(1), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.c(eVar2), com.google.android.libraries.navigation.internal.mk.bz.h()), com.google.android.libraries.navigation.internal.mk.ah.aW(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.ck
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                dm dmVar = (dm) csVar;
                com.google.android.libraries.navigation.internal.mu.ap apVarG = com.google.android.libraries.navigation.internal.mu.a.g(0);
                if (!com.google.android.libraries.navigation.internal.mk.aq.b(context)) {
                    return apVarG;
                }
                if (dmVar.n().booleanValue()) {
                    apVarG = com.google.android.libraries.navigation.internal.mu.p.c(apVarG, di.U);
                }
                return com.google.android.libraries.navigation.internal.mu.p.c(apVarG, new com.google.android.libraries.navigation.internal.mu.a(com.google.android.libraries.navigation.internal.mu.a.c(0, 0, dmVar.a())));
            }
        })), eVar9, eVar8, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarG4, aaVar5, wVarAe5, wVarS5, wVarAo, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAe6, wVarS6, com.google.android.libraries.navigation.internal.mk.ah.n(new com.google.android.libraries.navigation.internal.aj.b(com.google.android.libraries.navigation.internal.mu.j.g(i8), com.google.android.libraries.navigation.internal.mu.j.h(i8, com.google.android.libraries.navigation.internal.mu.j.f(com.google.android.libraries.navigation.internal.f.b.f24218t)))), new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ch.e(com.google.android.libraries.navigation.internal.mk.e.BACKGROUND_COLOR, Integer.valueOf(R.color.transparent)), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, new com.google.android.libraries.navigation.internal.mp.aa(f38356i), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.R(f38369v), com.google.android.libraries.navigation.internal.mk.ah.P(Integer.valueOf(BadgeDrawable.BOTTOM_START)), com.google.android.libraries.navigation.internal.mk.ah.H(16), com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(6)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(14)), com.google.android.libraries.navigation.internal.mk.ch.e(com.google.android.libraries.navigation.internal.mk.e.TEXT, com.google.android.libraries.navigation.internal.mu.j.m(com.google.android.libraries.navigation.internal.ef.h.as)), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cj
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                ((dm) csVar).b();
                return null;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), com.google.android.libraries.navigation.internal.mk.ch.e(com.google.android.libraries.navigation.internal.mk.e.DRAWABLE_START, com.google.android.libraries.navigation.internal.mu.j.g(com.google.android.libraries.navigation.internal.ef.c.f23760s)), com.google.android.libraries.navigation.internal.y.e.d(), com.google.android.libraries.navigation.internal.mk.ah.aO(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.b(), com.google.android.libraries.navigation.internal.y.a.r())), com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.y.d.b()))))), new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(f38358k), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2)));
        com.google.android.libraries.navigation.internal.mp.e eVar11 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(f38359l), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.c(eVar2), com.google.android.libraries.navigation.internal.mk.bz.g()));
        com.google.android.libraries.navigation.internal.mp.e eVar12 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.ar(R), com.google.android.libraries.navigation.internal.mk.ah.at(aVar3), com.google.android.libraries.navigation.internal.mk.ah.av(aVar3), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.c(eVar11), com.google.android.libraries.navigation.internal.mk.bz.g()), com.google.android.libraries.navigation.internal.mk.bk.b(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.cn
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.mk.cc ccVar3 = di.f38349a;
                return ((dm) csVar).p(com.google.android.libraries.navigation.internal.aef.dr.a.LOWER_RIGHT, com.google.android.libraries.navigation.internal.mk.aq.b(context));
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]), jVarC);
        com.google.android.libraries.navigation.internal.mp.e eVar13 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(f38363p), com.google.android.libraries.navigation.internal.mk.ah.G(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.co
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return Boolean.valueOf(((dm) csVar).z());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.c(eVar11), com.google.android.libraries.navigation.internal.mk.bz.g()), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.at(apVar), com.google.android.libraries.navigation.internal.mk.ah.ar(apVar2), com.google.android.libraries.navigation.internal.mk.ah.av(apVar), new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, com.google.android.libraries.navigation.internal.mk.ah.G(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.co
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return Boolean.valueOf(((dm) csVar).z());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aH(Integer.valueOf(i7)), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2)));
        com.google.android.libraries.navigation.internal.mp.e eVar14 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(f38354g), com.google.android.libraries.navigation.internal.mk.ah.G(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cp
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).s();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.f()), com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2));
        com.google.android.libraries.navigation.internal.mp.e eVar15 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(f38355h), com.google.android.libraries.navigation.internal.mk.bk.b(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cq
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).t();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.m(eVar), com.google.android.libraries.navigation.internal.mk.bz.f(), com.google.android.libraries.navigation.internal.mk.bz.g()), com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.P(Integer.valueOf(BadgeDrawable.BOTTOM_END)), com.google.android.libraries.navigation.internal.mk.ah.H(16), com.google.android.libraries.navigation.internal.mk.ah.aq(com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.cr
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                return Integer.valueOf(com.google.android.libraries.navigation.internal.mu.j.k(di.d(context) ? com.google.android.libraries.navigation.internal.ef.b.f23741c : com.google.android.libraries.navigation.internal.ef.b.f23740b).e(context));
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.c(new gs(), new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cs
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]));
        com.google.android.libraries.navigation.internal.mp.e eVar16 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, eVar7, eVar2, eVar13, eVar12, eVar10, eVar11, com.google.android.libraries.navigation.internal.mk.ch.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.ct
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                dm dmVar = (dm) csVar;
                boolean z6 = false;
                if (di.h(dmVar, context) && dmVar.o().booleanValue()) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.m(eVar)), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.i())), com.google.android.libraries.navigation.internal.mk.ch.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.cu
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                return Boolean.valueOf(com.google.android.libraries.navigation.internal.mk.aq.b(context));
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.f()), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.c(eVar5))), com.google.android.libraries.navigation.internal.mk.ah.au(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cv
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).x();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aw(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cx
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).y();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.as(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cy
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).w();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aq(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.cz
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                return ((dm) csVar).v();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        final com.google.android.libraries.navigation.internal.mk.dd ddVarB = com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.cw
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.mk.cc ccVar3 = di.f38349a;
                return ((dm) csVar).p(com.google.android.libraries.navigation.internal.aef.dr.a.UPPER_LEFT_ABSOLUTE_POSITION, com.google.android.libraries.navigation.internal.mk.aq.b(context));
            }
        });
        final com.google.android.libraries.navigation.internal.mk.dd ddVarB2 = com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.dc
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.mk.cc ccVar3 = di.f38349a;
                return ((dm) csVar).p(com.google.android.libraries.navigation.internal.aef.dr.a.UPPER_LEFT_ABSOLUTE_POSITION_PRE_ADAPTIVE_TURN_CARDS, com.google.android.libraries.navigation.internal.mk.aq.b(context));
            }
        });
        final com.google.android.libraries.navigation.internal.mk.dd ddVarB3 = com.google.android.libraries.navigation.internal.mk.da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.wf.dd
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.mk.cc ccVar3 = di.f38349a;
                return ((dm) csVar).p(com.google.android.libraries.navigation.internal.aef.dr.a.UPPER_RIGHT_ABSOLUTE_POSITION, com.google.android.libraries.navigation.internal.mk.aq.b(context));
            }
        });
        return new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, eVar, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(ccVar2), com.google.android.libraries.navigation.internal.mk.bk.b(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.de
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                dm dmVar = (dm) csVar;
                com.google.android.libraries.navigation.internal.mk.cc ccVar3 = di.f38349a;
                boolean z6 = true;
                if (!((Boolean) ddVarB.a(dmVar)).booleanValue() && !((Boolean) ddVarB3.a(dmVar)).booleanValue() && !((Boolean) ddVarB2.a(dmVar)).booleanValue()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.i()), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), new com.google.android.libraries.navigation.internal.mp.r(ddVarB2, com.google.android.libraries.navigation.internal.mk.ah.Z(O), com.google.android.libraries.navigation.internal.mk.ah.Z(N)), new com.google.android.libraries.navigation.internal.mp.r(ddVarB, com.google.android.libraries.navigation.internal.mk.ah.X(aVar2), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(0))), new com.google.android.libraries.navigation.internal.mp.r(ddVarB3, com.google.android.libraries.navigation.internal.mk.ah.V(aVar3), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(0))), new com.google.android.libraries.navigation.internal.mp.r(ddVarB2, com.google.android.libraries.navigation.internal.mk.ah.X(f38368u), new com.google.android.libraries.navigation.internal.mp.r(ddVarB, com.google.android.libraries.navigation.internal.mk.ah.X(aVar2), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(0)))), new com.google.android.libraries.navigation.internal.mp.r(new com.google.android.libraries.navigation.internal.mk.dd() { // from class: com.google.android.libraries.navigation.internal.wf.df
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(com.google.android.libraries.navigation.internal.mk.cs csVar) {
                dm dmVar = (dm) csVar;
                com.google.android.libraries.navigation.internal.mk.cc ccVar3 = di.f38349a;
                boolean z6 = true;
                if (!((Boolean) ddVarB.a(dmVar)).booleanValue() && !((Boolean) ddVarB2.a(dmVar)).booleanValue()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.h()), com.google.android.libraries.navigation.internal.mk.ah.aa(com.google.android.libraries.navigation.internal.mk.bz.g())), jVarC), eVar16, eVar5, eVar3, eVar4, eVar14, eVar15);
    }
}
