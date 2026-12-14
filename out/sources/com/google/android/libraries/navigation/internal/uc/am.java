package com.google.android.libraries.navigation.internal.uc;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.mk.bk;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.dd;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends bt<com.google.android.libraries.navigation.internal.ue.f> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f37382w = com.google.android.libraries.navigation.internal.wo.b.d("RedesignedSpeedLimitLayout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37361a = com.google.android.libraries.navigation.internal.mu.a.i(60);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37362b = com.google.android.libraries.navigation.internal.mu.a.i(55);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37363c = com.google.android.libraries.navigation.internal.mu.a.i(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37364d = com.google.android.libraries.navigation.internal.mu.a.i(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37365f = com.google.android.libraries.navigation.internal.mu.a.i(10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37366g = com.google.android.libraries.navigation.internal.mu.a.h(27.5d);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.x f37367h = com.google.android.libraries.navigation.internal.mu.ae.d(1120284);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.x f37383x = com.google.android.libraries.navigation.internal.mu.ae.d(14906368);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.x f37384y = com.google.android.libraries.navigation.internal.mu.ae.d(15898880);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.x f37385z = com.google.android.libraries.navigation.internal.mu.ae.d(14233637);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37368i = com.google.android.libraries.navigation.internal.mu.a.i(50);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37369j = com.google.android.libraries.navigation.internal.mu.a.i(55);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37370k = com.google.android.libraries.navigation.internal.mu.a.i(13);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37371l = com.google.android.libraries.navigation.internal.mu.a.i(11);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37372m = com.google.android.libraries.navigation.internal.mu.a.i(26);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37373n = com.google.android.libraries.navigation.internal.mu.a.i(25);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37374o = com.google.android.libraries.navigation.internal.mu.a.i(9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37375p = com.google.android.libraries.navigation.internal.mu.a.i(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37376q = com.google.android.libraries.navigation.internal.mu.a.i(7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37377r = com.google.android.libraries.navigation.internal.mu.a.i(0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37378s = com.google.android.libraries.navigation.internal.mu.a.i(14);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37379t = com.google.android.libraries.navigation.internal.mu.a.i(10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37380u = com.google.android.libraries.navigation.internal.mu.a.i(8);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f37381v = com.google.android.libraries.navigation.internal.mu.a.i(6);

    private static com.google.android.libraries.navigation.internal.mp.w d() {
        return com.google.android.libraries.navigation.internal.mk.ah.as(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.ae
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                if (fVar.k().booleanValue()) {
                    return fVar.j().booleanValue() ? am.f37376q : am.f37377r;
                }
                return com.google.android.libraries.navigation.internal.mu.a.i(0);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
    }

    private static com.google.android.libraries.navigation.internal.mp.w h() {
        return com.google.android.libraries.navigation.internal.mk.ah.au(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.af
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                if (fVar.k().booleanValue()) {
                    return fVar.j().booleanValue() ? am.f37374o : am.f37375p;
                }
                return com.google.android.libraries.navigation.internal.mu.a.i(0);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        com.google.android.libraries.navigation.internal.mp.w wVarG = com.google.android.libraries.navigation.internal.mk.ah.G(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.ai
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).p();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarZ = com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.i(4));
        com.google.android.libraries.navigation.internal.mp.w wVarAd = com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.ue.c.f37407b);
        com.google.android.libraries.navigation.internal.mp.w wVarQ = com.google.android.libraries.navigation.internal.mk.ah.Q(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.a
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).j().booleanValue() ? am.f37361a : am.f37362b;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarD = ch.d(com.google.android.libraries.navigation.internal.mk.e.ON_ATTACH_STATE_CHANGE_LISTENER, new dd() { // from class: com.google.android.libraries.navigation.internal.uc.g
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).a();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarD2 = ch.d(com.google.android.libraries.navigation.internal.mk.e.ON_PRE_DRAW_CALLBACK, new dd() { // from class: com.google.android.libraries.navigation.internal.uc.k
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).d();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        final dd ddVar = new dd() { // from class: com.google.android.libraries.navigation.internal.uc.t
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).j().booleanValue() ? am.f37365f : am.f37366g;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        com.google.android.libraries.navigation.internal.mp.w wVarL = com.google.android.libraries.navigation.internal.mk.ah.l(new by() { // from class: com.google.android.libraries.navigation.internal.uc.w
            /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.navigation.internal.mu.ap, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v3, types: [com.google.android.libraries.navigation.internal.mu.ap, java.lang.Object] */
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                dd ddVar2 = ddVar;
                return new com.google.android.libraries.navigation.internal.aj.b(com.google.android.libraries.navigation.internal.ac.a.a(ddVar2.a(fVar), com.google.android.libraries.navigation.internal.mu.ae.d(fVar.q().intValue())), com.google.android.libraries.navigation.internal.ac.a.b(ddVar2.a(fVar), com.google.android.libraries.navigation.internal.mu.ae.d(fVar.r().intValue())));
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarL2 = com.google.android.libraries.navigation.internal.mk.ah.l(new by() { // from class: com.google.android.libraries.navigation.internal.uc.x
            /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.navigation.internal.mu.ap, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v3, types: [com.google.android.libraries.navigation.internal.mu.ap, java.lang.Object] */
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                dd ddVar2 = ddVar;
                return new com.google.android.libraries.navigation.internal.aj.b(com.google.android.libraries.navigation.internal.ac.a.a(ddVar2.a(fVar), com.google.android.libraries.navigation.internal.mu.ae.d(fVar.u().intValue())), com.google.android.libraries.navigation.internal.ac.a.b(ddVar2.a(fVar), com.google.android.libraries.navigation.internal.mu.ae.d(fVar.v().intValue())));
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarM = com.google.android.libraries.navigation.internal.mk.ah.m(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.y
            /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.libraries.navigation.internal.mu.ap, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r7v2, types: [com.google.android.libraries.navigation.internal.mu.ap, java.lang.Object] */
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                dd ddVar2 = ddVar;
                ?? A = ddVar2.a(fVar);
                com.google.android.libraries.navigation.internal.mu.ap apVar = com.google.android.libraries.navigation.internal.ac.a.f11173a;
                int i7 = com.google.android.libraries.navigation.internal.f.b.H;
                com.google.android.libraries.navigation.internal.mu.ah ahVarC = com.google.android.libraries.navigation.internal.ac.a.c(com.google.android.libraries.navigation.internal.ai.c.b(com.google.android.libraries.navigation.internal.mu.j.f(i7), com.google.android.libraries.navigation.internal.mu.j.f(i7), com.google.android.libraries.navigation.internal.mu.a.g(0), A), com.google.android.libraries.navigation.internal.mu.j.f(com.google.android.libraries.navigation.internal.f.b.f24207i), A, com.google.android.libraries.navigation.internal.ac.a.f11174b);
                ?? A2 = ddVar2.a(fVar);
                int i8 = com.google.android.libraries.navigation.internal.f.b.G;
                return new com.google.android.libraries.navigation.internal.aj.b(ahVarC, com.google.android.libraries.navigation.internal.ac.a.c(com.google.android.libraries.navigation.internal.ai.c.b(com.google.android.libraries.navigation.internal.mu.j.f(i8), com.google.android.libraries.navigation.internal.mu.j.f(i8), com.google.android.libraries.navigation.internal.mu.a.g(0), A2), com.google.android.libraries.navigation.internal.mu.j.f(com.google.android.libraries.navigation.internal.f.b.f24219u), A2, com.google.android.libraries.navigation.internal.ac.a.f11173a));
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarG, wVarZ, wVarAd, wVarQ, wVarD, wVarD2, new com.google.android.libraries.navigation.internal.mp.r(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.aa
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Boolean.TRUE;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.r(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.al
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).o();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.r(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.ab
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, wVarL, new com.google.android.libraries.navigation.internal.mp.r(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.ac
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).m();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, wVarL2, wVarM)), com.google.android.libraries.navigation.internal.mk.ah.m(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.z
            /* JADX WARN: Type inference failed for: r5v2, types: [com.google.android.libraries.navigation.internal.mu.ap, java.lang.Object] */
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.x xVarR = com.google.android.libraries.navigation.internal.y.a.r();
                com.google.android.libraries.navigation.internal.mu.x xVar = am.f37367h;
                return com.google.android.libraries.navigation.internal.ai.c.b(new com.google.android.libraries.navigation.internal.aj.a(xVarR, xVar), new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), xVar), com.google.android.libraries.navigation.internal.mu.a.i(0), ddVar.a((com.google.android.libraries.navigation.internal.ue.f) csVar));
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), wVarM), new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.d.f23792y)), bk.b(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.m
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                Boolean boolK = ((com.google.android.libraries.navigation.internal.ue.f) csVar).k();
                boolK.booleanValue();
                return boolK;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.as(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.r
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                if (fVar.o().booleanValue()) {
                    return com.google.android.libraries.navigation.internal.mu.a.i(0);
                }
                return fVar.j().booleanValue() ? am.f37363c : am.f37364d;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.C(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.n
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).h();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.b
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).e();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.r(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.o
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.p
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).b();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.c(new bd(), new dd() { // from class: com.google.android.libraries.navigation.internal.uc.q
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).f();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0])), new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.C(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.n
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).h();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.J(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.aj
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true == ((com.google.android.libraries.navigation.internal.ue.f) csVar).k().booleanValue() ? 2 : 1);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.w(new by() { // from class: com.google.android.libraries.navigation.internal.uc.ak
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                return String.format(Locale.US, context.getResources().getString(com.google.android.libraries.navigation.internal.ef.h.bg) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + context.getResources().getQuantityString(fVar.y().intValue(), fVar.z().intValue()), fVar.B());
            }
        }), new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.d.f23793z)), bk.b(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.al
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).o();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.b
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).e();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.r(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.al
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).o();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.J(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.c
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((com.google.android.libraries.navigation.internal.ue.f) csVar).k().booleanValue() ? 2 : 1);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.w(new by() { // from class: com.google.android.libraries.navigation.internal.uc.ak
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                return String.format(Locale.US, context.getResources().getString(com.google.android.libraries.navigation.internal.ef.h.bg) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + context.getResources().getQuantityString(fVar.y().intValue(), fVar.z().intValue()), fVar.B());
            }
        }), com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.d
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).c();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.ah.W(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.u
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                if (fVar.k().booleanValue()) {
                    return fVar.j().booleanValue() ? com.google.android.libraries.navigation.internal.mu.p.b(am.f37374o, Float.valueOf(-1.0f)) : com.google.android.libraries.navigation.internal.mu.p.b(am.f37375p, Float.valueOf(-1.0f));
                }
                return com.google.android.libraries.navigation.internal.mu.a.i(0);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.P(Integer.valueOf(GravityCompat.END)), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.ah.P(17), com.google.android.libraries.navigation.internal.mk.ah.H(17), ch.d(com.google.android.libraries.navigation.internal.mk.e.MIN_WIDTH, new dd() { // from class: com.google.android.libraries.navigation.internal.uc.s
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                if (fVar.k().booleanValue() && fVar.j().booleanValue()) {
                    return fVar.l().booleanValue() ? am.f37369j : am.f37368i;
                }
                return com.google.android.libraries.navigation.internal.ue.c.f37407b;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), h(), d(), com.google.android.libraries.navigation.internal.mk.ah.aq(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.ah
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).j().booleanValue() ? am.f37378s : am.f37379t;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aM(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.i.f23878g)), com.google.android.libraries.navigation.internal.mk.ah.aP(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.v
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).j().booleanValue() ? am.f37372m : am.f37373n;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aN(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.ad
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                if (fVar.m().booleanValue()) {
                    return fVar.i().booleanValue() ? new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.mu.ae.d(fVar.s().intValue()), com.google.android.libraries.navigation.internal.mu.ae.d(fVar.t().intValue())) : new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.mu.ae.d(fVar.w().intValue()), com.google.android.libraries.navigation.internal.mu.ae.d(fVar.x().intValue()));
                }
                return new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.n(), com.google.android.libraries.navigation.internal.y.a.f());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.K(2), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.e
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).B();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.P(81), com.google.android.libraries.navigation.internal.mk.ah.H(17), h(), d(), com.google.android.libraries.navigation.internal.mk.ah.aq(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.ag
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).j().booleanValue() ? am.f37380u : am.f37381v;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aM(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.i.f23872a)), com.google.android.libraries.navigation.internal.mk.ah.aP(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.l
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).j().booleanValue() ? am.f37370k : am.f37371l;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aR(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.f
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return 1;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.r(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.h
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                Boolean boolI = ((com.google.android.libraries.navigation.internal.ue.f) csVar).i();
                boolI.booleanValue();
                return boolI;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, ch.c(com.google.android.libraries.navigation.internal.mk.e.TEXT_COLOR, new by() { // from class: com.google.android.libraries.navigation.internal.uc.i
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.ue.f fVar = (com.google.android.libraries.navigation.internal.ue.f) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar = am.f37361a;
                return new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.mu.ae.d(fVar.s().intValue()), com.google.android.libraries.navigation.internal.mu.ae.d(fVar.t().intValue()));
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aO(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.n(), com.google.android.libraries.navigation.internal.y.a.f()))), com.google.android.libraries.navigation.internal.mk.ah.K(2), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.uc.j
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ue.f) csVar).A();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })))));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f37382w;
    }
}
