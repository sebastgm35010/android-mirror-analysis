package com.google.android.libraries.navigation.internal.ty;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.google.android.apps.gmm.locationsharing.resources.R;
import com.google.android.libraries.navigation.internal.mk.bz;
import com.google.android.libraries.navigation.internal.mk.cc;
import com.google.android.libraries.navigation.internal.mk.cg;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.da;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.ua.d.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class at<T extends com.google.android.libraries.navigation.internal.ua.d.b> extends com.google.android.libraries.navigation.internal.mk.bt<T> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final cc f36994b = new cc();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final cc f36995c = new cc();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f36996d = com.google.android.libraries.navigation.internal.mu.a.g(28);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f36997f = com.google.android.libraries.navigation.internal.mu.a.g(32);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f36998g = com.google.android.libraries.navigation.internal.mu.a.g(56);

    final class a extends at<com.google.android.libraries.navigation.internal.ua.d.b> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f36999a = com.google.android.libraries.navigation.internal.wo.b.d("DefaultPreferredPromptButtonWithoutTimeoutLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            return at.l(i(com.google.android.libraries.navigation.internal.y.a.b(), com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.ya.a.f39427a), new com.google.android.libraries.navigation.internal.mp.aa(at.f36995c));
        }

        @Override // com.google.android.libraries.navigation.internal.ty.at, com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f36999a;
        }
    }

    final class b extends com.google.android.libraries.navigation.internal.mk.bt<com.google.android.libraries.navigation.internal.al.a> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f37000a = com.google.android.libraries.navigation.internal.wo.b.d("DefaultPromptButtonProgressBarLayout");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.mu.x f37001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.mu.x f37002c;

        public b(com.google.android.libraries.navigation.internal.mu.x xVar, com.google.android.libraries.navigation.internal.mu.x xVar2) {
            super(xVar, xVar2);
            this.f37001b = xVar;
            this.f37002c = xVar2;
        }

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            com.google.android.libraries.navigation.internal.mu.x xVar = this.f37002c;
            final dd ddVarA = da.a(this.f37001b);
            final dd ddVarA2 = da.a(xVar);
            com.google.android.libraries.navigation.internal.mp.o oVar = new com.google.android.libraries.navigation.internal.mp.o(com.google.android.libraries.navigation.internal.f.i.f24308b);
            com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-1);
            cc ccVar = at.f36994b;
            return new com.google.android.libraries.navigation.internal.mp.e(ProgressBar.class, oVar, wVarS, com.google.android.libraries.navigation.internal.mk.ah.aa(bz.j(ccVar), bz.d(ccVar)), com.google.android.libraries.navigation.internal.mk.ah.az(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.au
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    com.google.android.libraries.navigation.internal.al.a aVar = (com.google.android.libraries.navigation.internal.al.a) csVar;
                    return new com.google.android.libraries.navigation.internal.mu.ba((com.google.android.libraries.navigation.internal.mu.x) ddVarA.a(aVar), (com.google.android.libraries.navigation.internal.mu.x) ddVarA2.a(aVar), at.f36996d);
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.ay(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.av
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.al.a) csVar).b();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.ag(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.aw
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
            return f37000a;
        }
    }

    class c extends at<com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f37004h = com.google.android.libraries.navigation.internal.wo.b.d("DefaultPromptButtonWithTimeoutLayout");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final dd f37003a = da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.ty.be
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d interfaceC0118d = (com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar;
                boolean z6 = false;
                if (com.google.android.libraries.navigation.internal.mk.aq.b(context) && !interfaceC0118d.l().booleanValue()) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }
        });

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected com.google.android.libraries.navigation.internal.mp.g a() {
            com.google.android.libraries.navigation.internal.mu.x xVarB = com.google.android.libraries.navigation.internal.y.a.b();
            com.google.android.libraries.navigation.internal.mu.x xVarF = com.google.android.libraries.navigation.internal.mu.j.f(com.google.android.libraries.navigation.internal.w.a.f38135e);
            return d(new b(xVarB, xVarF), xVarB, da.a(xVarF));
        }

        @Override // com.google.android.libraries.navigation.internal.ty.at, com.google.android.libraries.navigation.internal.xv.e
        public com.google.android.libraries.navigation.internal.wo.b c() {
            return f37004h;
        }

        final com.google.android.libraries.navigation.internal.mp.g d(com.google.android.libraries.navigation.internal.mk.bt btVar, com.google.android.libraries.navigation.internal.mu.x xVar, dd ddVar) {
            com.google.android.libraries.navigation.internal.mu.x xVarR = com.google.android.libraries.navigation.internal.y.a.r();
            com.google.android.libraries.navigation.internal.mp.m[] mVarArr = {i(xVar, com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.ya.an.i(btVar))};
            Boolean bool = Boolean.FALSE;
            com.google.android.libraries.navigation.internal.mp.w wVarT = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
            com.google.android.libraries.navigation.internal.mp.w wVarV = com.google.android.libraries.navigation.internal.mk.ah.v(bool);
            com.google.android.libraries.navigation.internal.mp.w wVarR = com.google.android.libraries.navigation.internal.mk.ah.R(at.f36998g);
            dd ddVar2 = f37003a;
            com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
            Float fValueOf = Float.valueOf(0.0f);
            com.google.android.libraries.navigation.internal.mp.k kVarA = ch.a(ddVar2, new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{wVarAe, com.google.android.libraries.navigation.internal.mk.ah.ab(fValueOf)}), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.ae(0), com.google.android.libraries.navigation.internal.mk.ah.ab(Float.valueOf(1.0f))}));
            com.google.android.libraries.navigation.internal.mp.w wVarAu = com.google.android.libraries.navigation.internal.mk.ah.au(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.ax
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((Boolean) at.c.f37003a.a((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar)).booleanValue() ? com.google.android.libraries.navigation.internal.mu.a.g(0) : com.google.android.libraries.navigation.internal.y.c.e();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            });
            com.google.android.libraries.navigation.internal.mp.w wVarAt = com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.y.c.e());
            com.google.android.libraries.navigation.internal.mp.w wVarT2 = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
            com.google.android.libraries.navigation.internal.mp.w wVarG = com.google.android.libraries.navigation.internal.mk.ah.G(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.ay
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).m();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            });
            com.google.android.libraries.navigation.internal.mp.w wVarAe2 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
            com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-1);
            com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.d.f23790w)), com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.ah.p(ddVar));
            dd ddVarA = da.a(xVarR);
            dd ddVar3 = new dd() { // from class: com.google.android.libraries.navigation.internal.ty.az
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).h();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            };
            dd ddVar4 = new dd() { // from class: com.google.android.libraries.navigation.internal.ty.ba
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).q();
                    return null;
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            };
            com.google.android.libraries.navigation.internal.mp.m[] mVarArr2 = {com.google.android.libraries.navigation.internal.mk.ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.d.f23791x)), com.google.android.libraries.navigation.internal.mk.ah.j(fValueOf)};
            com.google.android.libraries.navigation.internal.mp.e eVar2 = new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.aa(bz.n()), com.google.android.libraries.navigation.internal.y.e.a(), com.google.android.libraries.navigation.internal.y.e.d(), com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.g(18)), com.google.android.libraries.navigation.internal.mk.ah.L(bool), com.google.android.libraries.navigation.internal.mk.ah.aN(ddVarA), com.google.android.libraries.navigation.internal.mk.ah.aJ(ddVar3));
            com.google.android.libraries.navigation.internal.mp.w wVarAa = com.google.android.libraries.navigation.internal.mk.ah.aa(new com.google.android.libraries.navigation.internal.mk.ak(0, eVar2.d()), new com.google.android.libraries.navigation.internal.mk.ak(8, eVar2.d()));
            com.google.android.libraries.navigation.internal.mu.a aVar = at.f36997f;
            com.google.android.libraries.navigation.internal.mp.e eVar3 = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, ch.c(com.google.android.libraries.navigation.internal.mk.e.LAYOUT_WIDTH, new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.ty.aq
                @Override // com.google.android.libraries.navigation.internal.mk.by
                public final Object a(cs csVar, Context context) {
                    com.google.android.libraries.navigation.internal.ua.d.b bVar = (com.google.android.libraries.navigation.internal.ua.d.b) csVar;
                    int i7 = -1;
                    if (com.google.android.libraries.navigation.internal.mk.aq.b(context) && !bVar.l().booleanValue()) {
                        i7 = -2;
                    }
                    return Integer.valueOf(i7);
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.S(-1), ch.a(at.h(), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(8)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(8))}), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(2)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(2))})), new com.google.android.libraries.navigation.internal.mp.aa(at.f36994b), new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, wVarAa, com.google.android.libraries.navigation.internal.mk.ah.ad(aVar), com.google.android.libraries.navigation.internal.mk.ah.R(aVar), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(8)), com.google.android.libraries.navigation.internal.mk.ah.aU(ddVarA), com.google.android.libraries.navigation.internal.mk.ah.aF(new am())), eVar2, new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.bk.a(new cg(ddVar4), new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.aa(bz.m(eVar2), bz.n()), com.google.android.libraries.navigation.internal.y.e.a(), com.google.android.libraries.navigation.internal.y.e.d(), com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.g(18)), com.google.android.libraries.navigation.internal.mk.ah.L(bool), com.google.android.libraries.navigation.internal.mk.ah.aN(ddVarA), com.google.android.libraries.navigation.internal.mk.ah.aJ(ddVar4)));
            eVar3.e(mVarArr2);
            com.google.android.libraries.navigation.internal.mp.e eVar4 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarT2, wVarG, wVarAe2, wVarS, eVar, eVar3);
            com.google.android.libraries.navigation.internal.mp.e eVar5 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bb
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).c();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            })), com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bc
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).d();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), ch.d(com.google.android.libraries.navigation.internal.ah.c.LOGGED_IMPRESSION_SINK, new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bd
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).e();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }));
            eVar5.e(mVarArr);
            return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarT, wVarV, wVarR, kVarA, wVarAu, wVarAt, eVar4, eVar5);
        }
    }

    final class d extends at<com.google.android.libraries.navigation.internal.ua.d.b> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f37005a = com.google.android.libraries.navigation.internal.wo.b.d("DefaultPromptButtonWithoutTimeoutLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            return at.l(new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.an
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return Integer.valueOf(true != ((Boolean) at.h().a((com.google.android.libraries.navigation.internal.ua.d.b) csVar)).booleanValue() ? -1 : -2);
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.ah.m(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.ao
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    com.google.android.libraries.navigation.internal.aj.a aVar;
                    com.google.android.libraries.navigation.internal.aj.a aVar2;
                    com.google.android.libraries.navigation.internal.mu.x xVarE;
                    com.google.android.libraries.navigation.internal.mu.x xVarE2;
                    com.google.android.libraries.navigation.internal.ua.d.b bVar = (com.google.android.libraries.navigation.internal.ua.d.b) csVar;
                    cc ccVar = at.f36994b;
                    if (bVar.k() == null) {
                        xVarE = com.google.android.libraries.navigation.internal.mu.ae.e();
                        xVarE2 = com.google.android.libraries.navigation.internal.mu.ae.e();
                    } else {
                        if (bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.EXIT_NAV_AND_ETA_SHARING) {
                            aVar = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.p(), com.google.android.libraries.navigation.internal.y.a.o());
                            aVar2 = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.p(), com.google.android.libraries.navigation.internal.y.a.o());
                        } else {
                            aVar = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.y.a.a());
                            aVar2 = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.mu.j.f(com.google.android.libraries.navigation.internal.w.a.f38146p), com.google.android.libraries.navigation.internal.y.a.f());
                        }
                        xVarE = aVar;
                        xVarE2 = aVar2;
                    }
                    return com.google.android.libraries.navigation.internal.ai.c.b(xVarE, xVarE2, com.google.android.libraries.navigation.internal.mu.a.g(1), com.google.android.libraries.navigation.internal.mu.a.g(32));
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), at.k(null, new ap(), new com.google.android.libraries.navigation.internal.mp.m[0])), com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.y.d.b()), new com.google.android.libraries.navigation.internal.mp.aa(at.f36995c));
        }

        @Override // com.google.android.libraries.navigation.internal.ty.at, com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f37005a;
        }
    }

    final class e extends com.google.android.libraries.navigation.internal.mk.bt<com.google.android.libraries.navigation.internal.ua.d> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f37006a = com.google.android.libraries.navigation.internal.wo.b.d("EmptySpacingButtonLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            return new com.google.android.libraries.navigation.internal.mp.e(View.class, com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(0)), com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(0)), com.google.android.libraries.navigation.internal.mk.ah.ab(Float.valueOf(1.0f)), com.google.android.libraries.navigation.internal.mk.ah.F(da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.ty.bf
                @Override // com.google.android.libraries.navigation.internal.mk.by
                public final Object a(cs csVar, Context context) {
                    com.google.android.libraries.navigation.internal.ua.d dVar = (com.google.android.libraries.navigation.internal.ua.d) csVar;
                    boolean z6 = false;
                    if (com.google.android.libraries.navigation.internal.mk.aq.b(context) && !dVar.u().booleanValue()) {
                        z6 = true;
                    }
                    return Boolean.valueOf(z6);
                }
            })));
        }

        @Override // com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f37006a;
        }
    }

    final class f extends c implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f37007h = com.google.android.libraries.navigation.internal.wo.b.d("NavigationPromptButtonWithTimeoutLayout");

        @Override // com.google.android.libraries.navigation.internal.ty.at.c, com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            com.google.android.libraries.navigation.internal.aj.a aVar = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.d(), com.google.android.libraries.navigation.internal.y.a.e());
            com.google.android.libraries.navigation.internal.aj.a aVar2 = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.e(), com.google.android.libraries.navigation.internal.y.a.d());
            return d(new b(aVar, aVar2), aVar, da.a(aVar2));
        }

        @Override // com.google.android.libraries.navigation.internal.ty.at.c, com.google.android.libraries.navigation.internal.ty.at, com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f37007h;
        }
    }

    public static dd h() {
        return da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.ty.ar
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.ua.d.b bVar = (com.google.android.libraries.navigation.internal.ua.d.b) csVar;
                boolean z6 = false;
                if (com.google.android.libraries.navigation.internal.mk.aq.b(context) && !bVar.l().booleanValue()) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }
        });
    }

    static /* synthetic */ com.google.android.libraries.navigation.internal.mu.ah j(com.google.android.libraries.navigation.internal.ua.d.b bVar) {
        if (bVar.k() == null) {
            return null;
        }
        com.google.android.libraries.navigation.internal.ua.d.b.a aVar = com.google.android.libraries.navigation.internal.ua.d.b.a.ACCEPT;
        switch (bVar.k()) {
            case ACCEPT:
                return com.google.android.libraries.navigation.internal.aj.e.b(com.google.android.libraries.navigation.internal.f.d.f24236f, com.google.android.libraries.navigation.internal.f.d.f24237g);
            case DISMISS:
                return com.google.android.libraries.navigation.internal.aj.e.b(com.google.android.libraries.navigation.internal.f.d.f24238h, com.google.android.libraries.navigation.internal.f.d.f24239i);
            case EDIT:
                int i7 = com.google.android.libraries.navigation.internal.f.d.f24247q;
                return new com.google.android.libraries.navigation.internal.aj.b(com.google.android.libraries.navigation.internal.mu.j.i(i7, com.google.android.libraries.navigation.internal.y.a.p()), com.google.android.libraries.navigation.internal.mu.j.i(i7, com.google.android.libraries.navigation.internal.y.a.c()));
            case EXIT:
                int i8 = com.google.android.libraries.navigation.internal.fm.a.f24409c;
                return new com.google.android.libraries.navigation.internal.aj.b(com.google.android.libraries.navigation.internal.mu.j.i(i8, com.google.android.libraries.navigation.internal.y.a.p()), com.google.android.libraries.navigation.internal.mu.j.i(i8, com.google.android.libraries.navigation.internal.y.a.c()));
            case NAVIGATE:
                return new com.google.android.libraries.navigation.internal.aj.b(com.google.android.libraries.navigation.internal.mu.j.i(com.google.android.libraries.navigation.internal.w.b.quantum_gm_ic_navigation_black_24, com.google.android.libraries.navigation.internal.y.a.l()), com.google.android.libraries.navigation.internal.mu.j.i(com.google.android.libraries.navigation.internal.w.b.quantum_gm_ic_navigation_black_24, com.google.android.libraries.navigation.internal.y.a.j()));
            case REPLACE_STOP:
                int i9 = com.google.android.libraries.navigation.internal.ef.c.f23756o;
                return new com.google.android.libraries.navigation.internal.aj.b(com.google.android.libraries.navigation.internal.mu.j.i(i9, com.google.android.libraries.navigation.internal.y.a.l()), com.google.android.libraries.navigation.internal.mu.j.i(i9, com.google.android.libraries.navigation.internal.y.a.j()));
            case ADD_STOP:
                int i10 = com.google.android.libraries.navigation.internal.fm.a.f24408b;
                return new com.google.android.libraries.navigation.internal.aj.b(com.google.android.libraries.navigation.internal.mu.j.i(i10, com.google.android.libraries.navigation.internal.y.a.l()), com.google.android.libraries.navigation.internal.mu.j.i(i10, com.google.android.libraries.navigation.internal.y.a.j()));
            case REMOVE_STOP:
            case SEARCH:
            default:
                return null;
            case REROUTE:
                return com.google.android.libraries.navigation.internal.aj.e.b(com.google.android.libraries.navigation.internal.ef.c.f23752k, com.google.android.libraries.navigation.internal.ef.c.f23753l);
            case ADD_PARKING:
                int i11 = com.google.android.libraries.navigation.internal.fm.a.f24408b;
                return new com.google.android.libraries.navigation.internal.aj.b(com.google.android.libraries.navigation.internal.mu.j.i(i11, com.google.android.libraries.navigation.internal.y.a.b()), com.google.android.libraries.navigation.internal.mu.j.i(i11, com.google.android.libraries.navigation.internal.y.a.r()));
            case SHARE:
                return new com.google.android.libraries.navigation.internal.aj.b(com.google.android.libraries.navigation.internal.mu.j.i(R.drawable.ic_person_share_icon, com.google.android.libraries.navigation.internal.y.a.a()), com.google.android.libraries.navigation.internal.mu.j.i(R.drawable.ic_person_share_icon, com.google.android.libraries.navigation.internal.y.a.r()));
        }
    }

    public static final com.google.android.libraries.navigation.internal.mp.g k(com.google.android.libraries.navigation.internal.mu.x xVar, dd ddVar, com.google.android.libraries.navigation.internal.mp.m... mVarArr) {
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr2 = new com.google.android.libraries.navigation.internal.mp.m[7];
        mVarArr2[0] = com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.ai
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((Boolean) at.h().a((com.google.android.libraries.navigation.internal.ua.d.b) csVar)).booleanValue() ? -1 : -2);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        mVarArr2[1] = com.google.android.libraries.navigation.internal.mk.ah.S(-1);
        mVarArr2[2] = ch.a(h(), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(8)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(8))}), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(6)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(6))}));
        mVarArr2[3] = com.google.android.libraries.navigation.internal.mk.ah.H(17);
        mVarArr2[4] = new com.google.android.libraries.navigation.internal.mp.aa(f36994b);
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr3 = new com.google.android.libraries.navigation.internal.mp.m[7];
        mVarArr3[0] = com.google.android.libraries.navigation.internal.mk.bk.a(new cg(new am()), new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mu.a aVar = f36997f;
        mVarArr3[1] = com.google.android.libraries.navigation.internal.mk.ah.ad(aVar);
        mVarArr3[2] = com.google.android.libraries.navigation.internal.mk.ah.R(aVar);
        mVarArr3[3] = com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(4));
        mVarArr3[4] = com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(8));
        mVarArr3[5] = xVar == null ? com.google.android.libraries.navigation.internal.mk.ah.aU(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.aj
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.aj.a aVar2;
                com.google.android.libraries.navigation.internal.ua.d.b bVar = (com.google.android.libraries.navigation.internal.ua.d.b) csVar;
                cc ccVar = at.f36994b;
                if (bVar.k() == null) {
                    return com.google.android.libraries.navigation.internal.mu.ae.e();
                }
                if (bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.EXIT || bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.EDIT) {
                    aVar2 = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.p(), com.google.android.libraries.navigation.internal.y.a.o());
                } else if (bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.ADD_PARKING || bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.NAV_CORE_ARRIVAL) {
                    aVar2 = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.b(), com.google.android.libraries.navigation.internal.y.a.r());
                } else {
                    aVar2 = bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.EXIT_NAV_AND_ETA_SHARING ? new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.y.a.a()) : new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.a(), com.google.android.libraries.navigation.internal.y.a.r());
                }
                return aVar2;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }) : com.google.android.libraries.navigation.internal.mk.ah.aV(xVar);
        mVarArr3[6] = com.google.android.libraries.navigation.internal.mk.ah.aF(new am());
        mVarArr2[5] = new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, mVarArr3);
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr4 = new com.google.android.libraries.navigation.internal.mp.m[10];
        mVarArr4[0] = com.google.android.libraries.navigation.internal.mk.ah.ae(-2);
        mVarArr4[1] = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        mVarArr4[2] = ch.e(com.google.android.libraries.navigation.internal.mk.e.MAX_WIDTH, com.google.android.libraries.navigation.internal.mu.p.b(new com.google.android.libraries.navigation.internal.mu.ab(), Float.valueOf(0.33f)));
        mVarArr4[3] = com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(4));
        mVarArr4[4] = com.google.android.libraries.navigation.internal.y.e.a();
        mVarArr4[5] = com.google.android.libraries.navigation.internal.y.e.d();
        mVarArr4[6] = com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.g(18));
        mVarArr4[7] = com.google.android.libraries.navigation.internal.mk.ah.L(Boolean.FALSE);
        mVarArr4[8] = xVar == null ? com.google.android.libraries.navigation.internal.mk.ah.aN(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.aj
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.aj.a aVar2;
                com.google.android.libraries.navigation.internal.ua.d.b bVar = (com.google.android.libraries.navigation.internal.ua.d.b) csVar;
                cc ccVar = at.f36994b;
                if (bVar.k() == null) {
                    return com.google.android.libraries.navigation.internal.mu.ae.e();
                }
                if (bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.EXIT || bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.EDIT) {
                    aVar2 = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.p(), com.google.android.libraries.navigation.internal.y.a.o());
                } else if (bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.ADD_PARKING || bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.NAV_CORE_ARRIVAL) {
                    aVar2 = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.b(), com.google.android.libraries.navigation.internal.y.a.r());
                } else {
                    aVar2 = bVar.k() == com.google.android.libraries.navigation.internal.ua.d.b.a.EXIT_NAV_AND_ETA_SHARING ? new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.y.a.a()) : new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.a(), com.google.android.libraries.navigation.internal.y.a.r());
                }
                return aVar2;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }) : com.google.android.libraries.navigation.internal.mk.ah.aO(xVar);
        mVarArr4[9] = com.google.android.libraries.navigation.internal.mk.ah.aJ(ddVar);
        mVarArr2[6] = new com.google.android.libraries.navigation.internal.mp.e(TextView.class, mVarArr4);
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, mVarArr2);
        eVar.e(mVarArr);
        return eVar;
    }

    static final com.google.android.libraries.navigation.internal.mp.g l(com.google.android.libraries.navigation.internal.mp.m... mVarArr) {
        com.google.android.libraries.navigation.internal.mp.w wVarR = com.google.android.libraries.navigation.internal.mk.ah.R(f36998g);
        com.google.android.libraries.navigation.internal.mp.k kVarA = ch.a(h(), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.ab(Float.valueOf(0.0f))}), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.ae(0), com.google.android.libraries.navigation.internal.mk.ah.ab(Float.valueOf(1.0f))}));
        com.google.android.libraries.navigation.internal.mp.w wVarAu = com.google.android.libraries.navigation.internal.mk.ah.au(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.ae
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((Boolean) at.h().a((com.google.android.libraries.navigation.internal.ua.d.b) csVar)).booleanValue() ? com.google.android.libraries.navigation.internal.mu.a.g(0) : com.google.android.libraries.navigation.internal.y.c.e();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAt = com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.y.c.e());
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.ak
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d.b) csVar).c();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.al
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d.b) csVar).d();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        eVar.e(mVarArr);
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarR, kVarA, wVarAu, wVarAt, eVar);
    }

    public com.google.android.libraries.navigation.internal.wo.b c() {
        throw null;
    }

    final com.google.android.libraries.navigation.internal.mp.g i(com.google.android.libraries.navigation.internal.mu.x xVar, com.google.android.libraries.navigation.internal.mu.x xVar2, com.google.android.libraries.navigation.internal.ya.an anVar) {
        com.google.android.libraries.navigation.internal.mp.m mVarC;
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr = new com.google.android.libraries.navigation.internal.mp.m[6];
        mVarArr[0] = com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.as
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((Boolean) at.h().a((com.google.android.libraries.navigation.internal.ua.d.b) csVar)).booleanValue() ? -1 : -2);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        mVarArr[1] = com.google.android.libraries.navigation.internal.mk.ah.S(-1);
        mVarArr[2] = com.google.android.libraries.navigation.internal.mr.g.b(f36996d);
        mVarArr[3] = ch.d(com.google.android.libraries.navigation.internal.mr.b.CARD_ELEVATION, new dd() { // from class: com.google.android.libraries.navigation.internal.ty.af
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                cc ccVar = at.f36994b;
                return com.google.android.libraries.navigation.internal.mu.a.g(((com.google.android.libraries.navigation.internal.ua.d.b) csVar).m().booleanValue() ? 0 : 2);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        mVarArr[4] = com.google.android.libraries.navigation.internal.mr.g.a(xVar);
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr2 = new com.google.android.libraries.navigation.internal.mp.m[4];
        mVarArr2[0] = com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.ag
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((Boolean) at.h().a((com.google.android.libraries.navigation.internal.ua.d.b) csVar)).booleanValue() ? -1 : -2);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        mVarArr2[1] = com.google.android.libraries.navigation.internal.mk.ah.S(-1);
        if (anVar.g()) {
            mVarC = com.google.android.libraries.navigation.internal.mk.ah.c((com.google.android.libraries.navigation.internal.mk.bt) anVar.c(), new dd() { // from class: com.google.android.libraries.navigation.internal.ty.ah
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    cc ccVar = at.f36994b;
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) ((com.google.android.libraries.navigation.internal.ua.d.b) csVar)).b();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }, new com.google.android.libraries.navigation.internal.mp.m[0]);
        } else {
            mVarC = com.google.android.libraries.navigation.internal.mp.m.f28975e;
        }
        mVarArr2[2] = mVarC;
        mVarArr2[3] = k(xVar2, new ap(), new com.google.android.libraries.navigation.internal.mp.m[0]);
        mVarArr[5] = new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, mVarArr2);
        return new com.google.android.libraries.navigation.internal.mp.e(CardView.class, mVarArr);
    }
}
