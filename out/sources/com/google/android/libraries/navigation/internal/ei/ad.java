package com.google.android.libraries.navigation.internal.ei;

import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.dd;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends bt<com.google.android.libraries.navigation.internal.uq.a> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.x f23913a = com.google.android.libraries.navigation.internal.mu.ae.d(1797875);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.x f23917f = com.google.android.libraries.navigation.internal.mu.ae.d(ViewCompat.MEASURED_SIZE_MASK);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.x f23918g = com.google.android.libraries.navigation.internal.mu.ae.d(15528958);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.x f23919h = com.google.android.libraries.navigation.internal.mu.ae.d(743376);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.x f23914b = com.google.android.libraries.navigation.internal.mu.ae.d(541344);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f23915c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ei.ad");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f23920i = com.google.android.libraries.navigation.internal.wo.b.d("ReportIncidentPromptConfirmationLayoutV2");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.ap f23921j = com.google.android.libraries.navigation.internal.mu.z.b(20.0d);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.ap f23922k = com.google.android.libraries.navigation.internal.mu.a.g(32);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final View.AccessibilityDelegate f23923l = new z();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.ap f23916d = com.google.android.libraries.navigation.internal.mu.a.g(28);

    final class a extends bt<com.google.android.libraries.navigation.internal.al.a> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f23924a = com.google.android.libraries.navigation.internal.wo.b.d("ProgressBarLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            return new com.google.android.libraries.navigation.internal.mp.e(ProgressBar.class, new com.google.android.libraries.navigation.internal.mp.o(com.google.android.libraries.navigation.internal.f.i.f24308b), com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.ah.az(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.aa
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return new com.google.android.libraries.navigation.internal.mu.ba(ad.f23913a, ad.f23914b, ad.f23916d);
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.ay(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ab
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.al.a) csVar).b();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.ag(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ac
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.al.a) csVar).a();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }));
        }

        @Override // com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f23924a;
        }
    }

    private static com.google.android.libraries.navigation.internal.mp.g d(com.google.android.libraries.navigation.internal.mp.m mVar) {
        return new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.y.c.j()), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.y.c.j()), ch.e(com.google.android.libraries.navigation.internal.mk.e.TEXT_APPEARANCE, new com.google.android.libraries.navigation.internal.mk.b(com.google.android.libraries.navigation.internal.f.a.f24198b)), com.google.android.libraries.navigation.internal.y.e.k(), mVar);
    }

    private static com.google.android.libraries.navigation.internal.mp.k h(dd ddVar) {
        com.google.android.libraries.navigation.internal.mp.w wVarJ = com.google.android.libraries.navigation.internal.mk.ah.j(0);
        com.google.android.libraries.navigation.internal.mk.ag agVarA = com.google.android.libraries.navigation.internal.af.d.a();
        agVarA.f28718a = Float.valueOf(1.0f);
        agVarA.b(300);
        agVarA.f28724g = new com.google.android.libraries.navigation.internal.mk.af() { // from class: com.google.android.libraries.navigation.internal.ei.o
            @Override // com.google.android.libraries.navigation.internal.mk.af
            public final void a(View view, cs csVar) {
                com.google.android.libraries.navigation.internal.mu.x xVar = ad.f23913a;
                view.sendAccessibilityEvent(8);
                ((com.google.android.libraries.navigation.internal.uq.a) csVar).c();
            }
        };
        com.google.android.libraries.navigation.internal.mp.w wVarA = agVarA.a();
        com.google.android.libraries.navigation.internal.mk.ag agVarA2 = com.google.android.libraries.navigation.internal.af.d.a();
        agVarA2.f28718a = Float.valueOf(0.0f);
        agVarA2.b(0);
        return new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{wVarJ, new com.google.android.libraries.navigation.internal.mp.r(ddVar, wVarA, agVarA2.a())});
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarA = com.google.android.libraries.navigation.internal.ah.b.a(com.google.android.libraries.navigation.internal.ju.ab.c(com.google.android.libraries.navigation.internal.adz.i.f15878i));
        Boolean bool = Boolean.TRUE;
        com.google.android.libraries.navigation.internal.mp.w wVarK = com.google.android.libraries.navigation.internal.mk.ah.k(bool);
        com.google.android.libraries.navigation.internal.mp.y yVarB = com.google.android.libraries.navigation.internal.mk.bk.b(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.q
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mp.w wVarAn = com.google.android.libraries.navigation.internal.mk.ah.an(1);
        com.google.android.libraries.navigation.internal.mp.w wVarAe2 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS2 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarH = com.google.android.libraries.navigation.internal.mk.ah.H(17);
        com.google.android.libraries.navigation.internal.mu.ap apVar = f23921j;
        com.google.android.libraries.navigation.internal.mp.w wVarAo = com.google.android.libraries.navigation.internal.mk.ah.ao(apVar, apVar, apVar, apVar);
        com.google.android.libraries.navigation.internal.mp.w wVarD = com.google.android.libraries.navigation.internal.mk.ah.D(bool);
        Boolean bool2 = Boolean.FALSE;
        com.google.android.libraries.navigation.internal.mp.w wVarT = com.google.android.libraries.navigation.internal.mk.ah.t(bool2);
        com.google.android.libraries.navigation.internal.mp.k kVarH = h(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.q
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAn2 = com.google.android.libraries.navigation.internal.mk.ah.an(0);
        com.google.android.libraries.navigation.internal.mp.w wVarAe3 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS3 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarH2 = com.google.android.libraries.navigation.internal.mk.ah.H(16);
        com.google.android.libraries.navigation.internal.mp.w wVarU = com.google.android.libraries.navigation.internal.mk.ah.U(com.google.android.libraries.navigation.internal.mu.a.g(12));
        com.google.android.libraries.navigation.internal.mu.ap apVar2 = f23922k;
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarAn2, wVarAe3, wVarS3, wVarH2, wVarU, new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, com.google.android.libraries.navigation.internal.mk.ah.ad(apVar2), com.google.android.libraries.navigation.internal.mk.ah.R(apVar2), com.google.android.libraries.navigation.internal.mk.ah.P(1), com.google.android.libraries.navigation.internal.mk.ah.aF(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.v
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).h();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), d(com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.w
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })));
        com.google.android.libraries.navigation.internal.mp.w wVarAn3 = com.google.android.libraries.navigation.internal.mk.ah.an(0);
        com.google.android.libraries.navigation.internal.mp.w wVarAe4 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS4 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAd = com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(0));
        com.google.android.libraries.navigation.internal.mp.w wVarR = com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(56));
        Float fValueOf = Float.valueOf(1.0f);
        com.google.android.libraries.navigation.internal.mp.w wVarAb = com.google.android.libraries.navigation.internal.mk.ah.ab(fValueOf);
        com.google.android.libraries.navigation.internal.mp.w wVarV = com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(6));
        com.google.android.libraries.navigation.internal.mu.x xVar = f23918g;
        com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(1);
        com.google.android.libraries.navigation.internal.mu.ap apVar3 = f23916d;
        com.google.android.libraries.navigation.internal.mp.w wVarN = com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.ai.c.b(xVar, xVar, aVarG, apVar3));
        com.google.android.libraries.navigation.internal.mp.w wVarE = com.google.android.libraries.navigation.internal.mk.ah.E(com.google.android.libraries.navigation.internal.y.d.a(apVar3));
        com.google.android.libraries.navigation.internal.mp.w wVarAe5 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS5 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAi = com.google.android.libraries.navigation.internal.mk.ah.ai(com.google.android.libraries.navigation.internal.y.c.c());
        com.google.android.libraries.navigation.internal.mp.w wVarH3 = com.google.android.libraries.navigation.internal.mk.ah.H(17);
        com.google.android.libraries.navigation.internal.mp.w wVarP = com.google.android.libraries.navigation.internal.mk.ah.P(16);
        com.google.android.libraries.navigation.internal.mp.w wVarAt = com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(4));
        com.google.android.libraries.navigation.internal.mp.k kVarA = com.google.android.libraries.navigation.internal.y.e.a();
        com.google.android.libraries.navigation.internal.mp.w wVarD2 = com.google.android.libraries.navigation.internal.y.e.d();
        com.google.android.libraries.navigation.internal.mp.w wVarAQ = com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.g(18));
        com.google.android.libraries.navigation.internal.mp.w wVarL = com.google.android.libraries.navigation.internal.mk.ah.L(bool2);
        com.google.android.libraries.navigation.internal.mp.w wVarAO = com.google.android.libraries.navigation.internal.mk.ah.aO(f23919h);
        int i7 = com.google.android.libraries.navigation.internal.ef.h.ba;
        com.google.android.libraries.navigation.internal.mp.e eVar2 = new com.google.android.libraries.navigation.internal.mp.e(TextView.class, wVarAe5, wVarS5, wVarAi, wVarH3, wVarP, wVarAt, kVarA, wVarD2, wVarAQ, wVarL, wVarAO, com.google.android.libraries.navigation.internal.mk.ah.aK(Integer.valueOf(i7)));
        com.google.android.libraries.navigation.internal.mp.w wVarA2 = com.google.android.libraries.navigation.internal.ah.b.a(com.google.android.libraries.navigation.internal.ju.ab.c(com.google.android.libraries.navigation.internal.adz.i.f15894y));
        View.AccessibilityDelegate accessibilityDelegate = f23923l;
        com.google.android.libraries.navigation.internal.mp.e eVar3 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAd, wVarR, wVarAb, wVarV, wVarN, wVarE, eVar2, wVarA2, com.google.android.libraries.navigation.internal.mk.ah.g(accessibilityDelegate), com.google.android.libraries.navigation.internal.mk.ah.y(Integer.valueOf(i7)), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.x
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).d();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })));
        com.google.android.libraries.navigation.internal.mp.w wVarAd2 = com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(0));
        com.google.android.libraries.navigation.internal.mp.w wVarR2 = com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(56));
        com.google.android.libraries.navigation.internal.mp.w wVarAb2 = com.google.android.libraries.navigation.internal.mk.ah.ab(fValueOf);
        com.google.android.libraries.navigation.internal.mp.w wVarX = com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(6));
        com.google.android.libraries.navigation.internal.mp.w wVarE2 = com.google.android.libraries.navigation.internal.mk.ah.E(com.google.android.libraries.navigation.internal.y.d.a(apVar3));
        com.google.android.libraries.navigation.internal.mp.j jVarC = com.google.android.libraries.navigation.internal.mk.ah.c(new a(), new dd() { // from class: com.google.android.libraries.navigation.internal.ei.y
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).a();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mp.w wVarAe6 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS6 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAi2 = com.google.android.libraries.navigation.internal.mk.ah.ai(com.google.android.libraries.navigation.internal.y.c.c());
        com.google.android.libraries.navigation.internal.mp.w wVarH4 = com.google.android.libraries.navigation.internal.mk.ah.H(17);
        com.google.android.libraries.navigation.internal.mp.w wVarP2 = com.google.android.libraries.navigation.internal.mk.ah.P(16);
        com.google.android.libraries.navigation.internal.mp.w wVarAt2 = com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(4));
        com.google.android.libraries.navigation.internal.mp.k kVarA2 = com.google.android.libraries.navigation.internal.y.e.a();
        com.google.android.libraries.navigation.internal.mp.w wVarD3 = com.google.android.libraries.navigation.internal.y.e.d();
        com.google.android.libraries.navigation.internal.mp.w wVarAQ2 = com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.g(18));
        com.google.android.libraries.navigation.internal.mp.w wVarL2 = com.google.android.libraries.navigation.internal.mk.ah.L(bool2);
        com.google.android.libraries.navigation.internal.mp.w wVarAO2 = com.google.android.libraries.navigation.internal.mk.ah.aO(f23917f);
        int i8 = com.google.android.libraries.navigation.internal.ef.h.P;
        com.google.android.libraries.navigation.internal.mp.e eVar4 = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, yVarB, wVarAn, wVarAe2, wVarS2, wVarH, wVarAo, wVarD, wVarT, kVarH, eVar, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarAn3, wVarAe4, wVarS4, eVar3, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAd2, wVarR2, wVarAb2, wVarX, wVarE2, jVarC, new com.google.android.libraries.navigation.internal.mp.e(TextView.class, wVarAe6, wVarS6, wVarAi2, wVarH4, wVarP2, wVarAt2, kVarA2, wVarD3, wVarAQ2, wVarL2, wVarAO2, com.google.android.libraries.navigation.internal.mk.ah.aK(Integer.valueOf(i8))), com.google.android.libraries.navigation.internal.ah.b.a(com.google.android.libraries.navigation.internal.ju.ab.c(com.google.android.libraries.navigation.internal.adz.i.f15882m)), com.google.android.libraries.navigation.internal.mk.ah.g(accessibilityDelegate), com.google.android.libraries.navigation.internal.mk.ah.y(Integer.valueOf(i8)), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.p
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).b();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })))));
        com.google.android.libraries.navigation.internal.mp.y yVarA = com.google.android.libraries.navigation.internal.mk.bk.a(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.q
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mp.w wVarAn4 = com.google.android.libraries.navigation.internal.mk.ah.an(0);
        com.google.android.libraries.navigation.internal.mp.w wVarAe7 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS7 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarH5 = com.google.android.libraries.navigation.internal.mk.ah.H(16);
        com.google.android.libraries.navigation.internal.mp.w wVarAo2 = com.google.android.libraries.navigation.internal.mk.ah.ao(apVar, apVar, apVar, apVar);
        com.google.android.libraries.navigation.internal.mp.w wVarD4 = com.google.android.libraries.navigation.internal.mk.ah.D(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT2 = com.google.android.libraries.navigation.internal.mk.ah.t(bool2);
        com.google.android.libraries.navigation.internal.mp.w wVarV2 = com.google.android.libraries.navigation.internal.mk.ah.v(bool2);
        com.google.android.libraries.navigation.internal.mp.k kVarH2 = h(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.r
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.x xVar2 = ad.f23913a;
                return Boolean.valueOf(!((com.google.android.libraries.navigation.internal.uq.a) csVar).i().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarR3 = com.google.android.libraries.navigation.internal.mk.ah.R(apVar2);
        com.google.android.libraries.navigation.internal.mp.w wVarAd3 = com.google.android.libraries.navigation.internal.mk.ah.ad(apVar2);
        com.google.android.libraries.navigation.internal.mp.w wVarZ = com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(8));
        com.google.android.libraries.navigation.internal.mp.w wVarU2 = com.google.android.libraries.navigation.internal.mk.ah.U(com.google.android.libraries.navigation.internal.mu.a.g(8));
        com.google.android.libraries.navigation.internal.mu.a aVarG2 = com.google.android.libraries.navigation.internal.mu.a.g(8);
        com.google.android.libraries.navigation.internal.mp.w wVarAo3 = com.google.android.libraries.navigation.internal.mk.ah.ao(aVarG2, aVarG2, aVarG2, aVarG2);
        dd ddVar = new dd() { // from class: com.google.android.libraries.navigation.internal.ei.s
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.x xVar2 = ad.f23913a;
                return Boolean.valueOf(!((com.google.android.libraries.navigation.internal.uq.a) csVar).i().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        com.google.android.libraries.navigation.internal.mk.af afVar = new com.google.android.libraries.navigation.internal.mk.af() { // from class: com.google.android.libraries.navigation.internal.ei.t
            @Override // com.google.android.libraries.navigation.internal.mk.af
            public final void a(View view, cs csVar) {
                com.google.android.libraries.navigation.internal.mu.x xVar2 = ad.f23913a;
                AnimatedVectorDrawableCompat animatedVectorDrawableCompatCreate = AnimatedVectorDrawableCompat.create(view.getContext(), com.google.android.libraries.navigation.internal.ef.c.f23742a);
                if (animatedVectorDrawableCompatCreate == null) {
                    ((com.google.android.libraries.navigation.internal.ye.h) ad.f23915c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(406)).p("Animated drawable not found. Cannot perform animation.");
                } else {
                    ((ImageView) view).setImageDrawable(animatedVectorDrawableCompatCreate);
                    animatedVectorDrawableCompatCreate.start();
                }
            }
        };
        Float fValueOf2 = Float.valueOf(0.0f);
        com.google.android.libraries.navigation.internal.mp.w wVarAB = com.google.android.libraries.navigation.internal.mk.ah.aB(fValueOf2);
        com.google.android.libraries.navigation.internal.mp.w wVarAC = com.google.android.libraries.navigation.internal.mk.ah.aC(fValueOf2);
        com.google.android.libraries.navigation.internal.mk.ag agVar = new com.google.android.libraries.navigation.internal.mk.ag();
        agVar.f28722e = fValueOf;
        agVar.f28723f = fValueOf;
        agVar.c(400L);
        agVar.b(300);
        agVar.f28719b = new OvershootInterpolator();
        agVar.f28724g = afVar;
        com.google.android.libraries.navigation.internal.mp.w wVarA3 = agVar.a();
        com.google.android.libraries.navigation.internal.mk.ag agVarA = com.google.android.libraries.navigation.internal.af.d.a();
        agVarA.f28722e = fValueOf2;
        agVarA.f28723f = fValueOf2;
        agVarA.b(0);
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAe, wVarS, wVarA, wVarK, eVar4, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, yVarA, wVarAn4, wVarAe7, wVarS7, wVarH5, wVarAo2, wVarD4, wVarT2, wVarV2, kVarH2, new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, wVarR3, wVarAd3, wVarZ, wVarU2, wVarAo3, new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{wVarAB, wVarAC, new com.google.android.libraries.navigation.internal.mp.r(ddVar, wVarA3, agVarA.a())}), com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.mu.ai.a(com.google.android.libraries.navigation.internal.y.a.d()))), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.an(1), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), d(com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.u
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.a) csVar).f();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.y.c.j()), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.y.c.j()), com.google.android.libraries.navigation.internal.y.e.b(), com.google.android.libraries.navigation.internal.y.e.j(), com.google.android.libraries.navigation.internal.mk.ah.aK(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.h.aY))))));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f23920i;
    }
}
