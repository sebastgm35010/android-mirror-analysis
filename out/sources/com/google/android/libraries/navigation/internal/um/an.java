package com.google.android.libraries.navigation.internal.um;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.libraries.navigation.internal.mk.aq;
import com.google.android.libraries.navigation.internal.mk.be;
import com.google.android.libraries.navigation.internal.mk.bk;
import com.google.android.libraries.navigation.internal.mk.bs;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.bz;
import com.google.android.libraries.navigation.internal.mk.cc;
import com.google.android.libraries.navigation.internal.mk.cg;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.da;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends bt<com.google.android.libraries.navigation.internal.uq.d> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cc f37609b = new cc();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final cc f37610h = new cc();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final cc f37611i = new cc();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final cc f37612j = new cc();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f37605c = com.google.android.libraries.navigation.internal.wo.b.d("VotableTrafficIncidentPromptLayout");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.a f37606d = com.google.android.libraries.navigation.internal.mu.a.g(36);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.a f37607f = com.google.android.libraries.navigation.internal.mu.a.g(12);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.a f37608g = com.google.android.libraries.navigation.internal.mu.a.g(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dd f37604a = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.um.ac
        @Override // com.google.android.libraries.navigation.internal.mk.by
        public final Object a(cs csVar, Context context) {
            com.google.android.libraries.navigation.internal.uq.d dVar = (com.google.android.libraries.navigation.internal.uq.d) csVar;
            boolean z6 = false;
            if (aq.b(context) && dVar.u().booleanValue()) {
                z6 = true;
            }
            return Boolean.valueOf(z6);
        }
    });

    final class a extends bt<com.google.android.libraries.navigation.internal.al.a> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f37613a = com.google.android.libraries.navigation.internal.wo.b.d("CircularProgressBarLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(ProgressBar.class, new com.google.android.libraries.navigation.internal.mp.o(com.google.android.libraries.navigation.internal.f.i.f24308b), ch.e(com.google.android.libraries.navigation.internal.mk.e.PROGRESS_DRAWABLE, new com.google.android.libraries.navigation.internal.ty.n.a(com.google.android.libraries.navigation.internal.mu.j.h(com.google.android.libraries.navigation.internal.f.d.f24238h, new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.n(), com.google.android.libraries.navigation.internal.y.a.h())), com.google.android.libraries.navigation.internal.mu.a.g(6), com.google.android.libraries.navigation.internal.mu.a.g(2), new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.k(), com.google.android.libraries.navigation.internal.y.a.h()))), com.google.android.libraries.navigation.internal.mk.ah.ay(new dd() { // from class: com.google.android.libraries.navigation.internal.um.al
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.al.a) csVar).b();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.ag(new dd() { // from class: com.google.android.libraries.navigation.internal.um.am
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.al.a) csVar).a();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }));
            eVar.e(com.google.android.libraries.navigation.internal.mk.ah.ap(0, 0, 0, 0));
            return eVar;
        }

        @Override // com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f37613a;
        }
    }

    final class b extends bt<com.google.android.libraries.navigation.internal.ua.d.b> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f37614a = com.google.android.libraries.navigation.internal.wo.b.d("DismissButtonLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            return new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, an.d(), com.google.android.libraries.navigation.internal.mk.ah.aV(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.n(), com.google.android.libraries.navigation.internal.y.a.h())), com.google.android.libraries.navigation.internal.mk.ah.aA(ImageView.ScaleType.CENTER), com.google.android.libraries.navigation.internal.mk.ah.aH(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.c.f23766y)));
        }

        @Override // com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f37614a;
        }
    }

    final class c extends bt<com.google.android.libraries.navigation.internal.am.c> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f37615a = com.google.android.libraries.navigation.internal.wo.b.d("TertiaryTextItemLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            return new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.y.e.b(), com.google.android.libraries.navigation.internal.y.e.j(), com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.i(16)), com.google.android.libraries.navigation.internal.mk.ah.ah(2), com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(6)), com.google.android.libraries.navigation.internal.mk.ah.A(TextUtils.TruncateAt.END), com.google.android.libraries.navigation.internal.mk.ah.L(Boolean.FALSE), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.um.ao
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.am.c) csVar).a();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.aL(5));
        }

        @Override // com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f37615a;
        }
    }

    final class d extends bt<com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f37616a = com.google.android.libraries.navigation.internal.wo.b.d("TimeoutDismissButtonLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, an.d(), com.google.android.libraries.navigation.internal.mk.ah.c(new a(), new dd() { // from class: com.google.android.libraries.navigation.internal.um.ap
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).b();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }, new com.google.android.libraries.navigation.internal.mp.m[0]));
        }

        @Override // com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f37616a;
        }
    }

    public static com.google.android.libraries.navigation.internal.mp.k d() {
        return new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.y.c.c()), com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.y.c.c()), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(26)), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.um.aa
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d.b) csVar).c();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), com.google.android.libraries.navigation.internal.ah.b.a(com.google.android.libraries.navigation.internal.ju.ab.c(com.google.android.libraries.navigation.internal.adz.o.f16001p)), com.google.android.libraries.navigation.internal.mk.ah.x(new dd() { // from class: com.google.android.libraries.navigation.internal.um.ab
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d.b) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.n.b.c(com.google.android.libraries.navigation.internal.y.b.b(), com.google.android.libraries.navigation.internal.mu.ae.e(), com.google.android.libraries.navigation.internal.n.b.f29170a))});
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.aH(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.c.f23764w)));
        eVar.e(com.google.android.libraries.navigation.internal.mk.ah.F(da.b(new by() { // from class: com.google.android.libraries.navigation.internal.um.k
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                boolean z6 = true;
                if (!((Boolean) an.f37604a.a((com.google.android.libraries.navigation.internal.uq.d) csVar)).booleanValue() && !com.google.android.libraries.navigation.internal.aj.e.d(context)) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        })));
        com.google.android.libraries.navigation.internal.mp.w wVarC = ch.c(com.google.android.libraries.navigation.internal.mk.e.CLICKABLE, new by() { // from class: com.google.android.libraries.navigation.internal.um.m
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return Boolean.valueOf(!aq.b(context));
            }
        });
        Boolean bool = Boolean.FALSE;
        com.google.android.libraries.navigation.internal.mp.w wVarV = com.google.android.libraries.navigation.internal.mk.ah.v(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarAc = com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.um.q
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).E();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarS2 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarV2 = com.google.android.libraries.navigation.internal.mk.ah.v(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT2 = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarAe2 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS3 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAi = com.google.android.libraries.navigation.internal.mk.ah.ai(com.google.android.libraries.navigation.internal.mu.j.k(com.google.android.libraries.navigation.internal.ef.b.f23739a));
        com.google.android.libraries.navigation.internal.mp.w wVarZ = com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(5));
        dd ddVar = f37604a;
        com.google.android.libraries.navigation.internal.mp.k kVarA = ch.a(ddVar, new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(8)), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(8))}), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(0)), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(0))}));
        com.google.android.libraries.navigation.internal.mp.w wVarAu = com.google.android.libraries.navigation.internal.mk.ah.au(new dd() { // from class: com.google.android.libraries.navigation.internal.um.r
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).D();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAs = com.google.android.libraries.navigation.internal.mk.ah.as(new dd() { // from class: com.google.android.libraries.navigation.internal.um.s
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).C();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAq = com.google.android.libraries.navigation.internal.mk.ah.aq(new dd() { // from class: com.google.android.libraries.navigation.internal.um.t
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).B();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarN = com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.ty.n.i(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.y.a.a())));
        com.google.android.libraries.navigation.internal.mp.w wVarZ2 = com.google.android.libraries.navigation.internal.mk.ah.z(com.google.android.libraries.navigation.internal.ui.a.f37466a);
        com.google.android.libraries.navigation.internal.mp.m mVarD = com.google.android.libraries.navigation.internal.ty.n.d();
        com.google.android.libraries.navigation.internal.mp.m mVarH = com.google.android.libraries.navigation.internal.ty.n.h();
        com.google.android.libraries.navigation.internal.mp.w wVarD = com.google.android.libraries.navigation.internal.mk.ah.D(Boolean.TRUE);
        com.google.android.libraries.navigation.internal.mp.w wVarV3 = com.google.android.libraries.navigation.internal.mk.ah.v(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT3 = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.mp.e eVar2 = new com.google.android.libraries.navigation.internal.mp.e(ProgressBar.class, new com.google.android.libraries.navigation.internal.mp.aa(this.f37609b), com.google.android.libraries.navigation.internal.mk.ah.H(49), com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.y.c.h()), com.google.android.libraries.navigation.internal.mk.ah.P(17), com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(82)));
        com.google.android.libraries.navigation.internal.mp.y yVarA = bk.a(new dd() { // from class: com.google.android.libraries.navigation.internal.um.u
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).t();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mp.w wVarAe3 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS4 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarE = ch.e(com.google.android.libraries.navigation.internal.mk.e.ON_PRE_DRAW_APPLY_CALLBACK, new com.google.android.libraries.navigation.internal.mk.c() { // from class: com.google.android.libraries.navigation.internal.um.z
            @Override // com.google.android.libraries.navigation.internal.mk.c
            public final void a(View view, boolean z6) {
                View view2 = (View) view.getParent().getParent();
                View viewA = be.a(view2, this.f37645a.f37609b);
                if (viewA == null || view2 == null) {
                    return;
                }
                int height = view.getHeight() - viewA.getHeight();
                viewA.setVisibility(8);
                if (height > 0) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationY", height, 0.0f);
                    objectAnimatorOfFloat.setDuration(250L);
                    objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    objectAnimatorOfFloat.start();
                }
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarB = com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.um.w
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).j();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarT4 = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarY = com.google.android.libraries.navigation.internal.mk.ah.Y(da.b(new by() { // from class: com.google.android.libraries.navigation.internal.um.x
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return com.google.android.libraries.navigation.internal.mu.a.g((aq.c(context) || ((com.google.android.libraries.navigation.internal.uq.d) csVar).u().booleanValue()) ? 30 : 16);
            }
        }));
        com.google.android.libraries.navigation.internal.mp.w wVarU = com.google.android.libraries.navigation.internal.mk.ah.U(com.google.android.libraries.navigation.internal.mu.a.g(8));
        com.google.android.libraries.navigation.internal.mp.aa aaVar = new com.google.android.libraries.navigation.internal.mp.aa(this.f37610h);
        com.google.android.libraries.navigation.internal.mp.w wVarS5 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAn = com.google.android.libraries.navigation.internal.mk.ah.an(1);
        com.google.android.libraries.navigation.internal.mp.w wVarB2 = ch.b(new by() { // from class: com.google.android.libraries.navigation.internal.um.y
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.uq.d dVar = (com.google.android.libraries.navigation.internal.uq.d) csVar;
                boolean z6 = true;
                if (!aq.c(context) && !dVar.u().booleanValue()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.aa(bz.i(), bz.h(), bz.r(this.f37612j)), com.google.android.libraries.navigation.internal.mk.ah.aa(bz.p(), bz.h(), bz.r(this.f37611i)));
        com.google.android.libraries.navigation.internal.mu.a aVar = f37606d;
        com.google.android.libraries.navigation.internal.mp.w wVarX = com.google.android.libraries.navigation.internal.mk.ah.X(aVar);
        com.google.android.libraries.navigation.internal.mp.y yVarA2 = bk.a(new dd() { // from class: com.google.android.libraries.navigation.internal.um.v
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).aa();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mp.w wVarAM = com.google.android.libraries.navigation.internal.mk.ah.aM(Integer.valueOf(R.string.common_google_play_services_unknown_issue));
        com.google.android.libraries.navigation.internal.mp.w wVarK = com.google.android.libraries.navigation.internal.y.e.k();
        com.google.android.libraries.navigation.internal.mp.w wVarAQ = com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.i(20));
        com.google.android.libraries.navigation.internal.mp.w wVarAh = com.google.android.libraries.navigation.internal.mk.ah.ah(2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        com.google.android.libraries.navigation.internal.mp.e eVar3 = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, aaVar, wVarS5, wVarAn, wVarB2, wVarX, new com.google.android.libraries.navigation.internal.mp.e(TextView.class, yVarA2, wVarAM, wVarK, wVarAQ, wVarAh, com.google.android.libraries.navigation.internal.mk.ah.A(truncateAt), com.google.android.libraries.navigation.internal.mk.ah.L(bool), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.um.ad
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).x();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aL(5)), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, bk.a(new dd() { // from class: com.google.android.libraries.navigation.internal.um.ae
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.uq.d dVar = (com.google.android.libraries.navigation.internal.uq.d) csVar;
                dd ddVar2 = an.f37604a;
                dVar.r().booleanValue();
                return Boolean.valueOf(ch.g(dVar.A()));
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.Y(new dd() { // from class: com.google.android.libraries.navigation.internal.um.af
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                dd ddVar2 = an.f37604a;
                return com.google.android.libraries.navigation.internal.mu.a.g(((com.google.android.libraries.navigation.internal.uq.d) csVar).aa().booleanValue() ? 0 : 6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.y.e.b(), com.google.android.libraries.navigation.internal.y.e.j(), com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.i(16)), com.google.android.libraries.navigation.internal.mk.ah.ah(2), com.google.android.libraries.navigation.internal.mk.ah.A(truncateAt), com.google.android.libraries.navigation.internal.mk.ah.L(bool), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.um.ag
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).A();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aL(5)), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.an(1), bk.a(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.um.ah
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).H();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.af(e())));
        com.google.android.libraries.navigation.internal.mp.aa aaVar2 = new com.google.android.libraries.navigation.internal.mp.aa(this.f37611i);
        com.google.android.libraries.navigation.internal.mp.w wVarAc2 = com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.um.ai
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((Boolean) an.f37604a.a((com.google.android.libraries.navigation.internal.uq.d) csVar)).booleanValue() ? -2 : -1);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarS6 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarZ3 = com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.y.c.e());
        com.google.android.libraries.navigation.internal.mp.w wVarU2 = com.google.android.libraries.navigation.internal.mk.ah.U(com.google.android.libraries.navigation.internal.y.c.e());
        com.google.android.libraries.navigation.internal.mp.w wVarX2 = com.google.android.libraries.navigation.internal.mk.ah.X(aVar);
        com.google.android.libraries.navigation.internal.mp.w wVarV4 = com.google.android.libraries.navigation.internal.mk.ah.V(aVar);
        com.google.android.libraries.navigation.internal.mp.w wVarB3 = ch.b(new by() { // from class: com.google.android.libraries.navigation.internal.um.aj
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.uq.d dVar = (com.google.android.libraries.navigation.internal.uq.d) csVar;
                boolean z6 = true;
                if (!aq.c(context) && !dVar.u().booleanValue()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.aa(bz.l(this.f37610h)), com.google.android.libraries.navigation.internal.mk.ah.aa(bz.p(), bz.r(this.f37612j)));
        j jVar = new j();
        dd ddVar2 = new dd() { // from class: com.google.android.libraries.navigation.internal.um.ak
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).Y();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        com.google.android.libraries.navigation.internal.mu.a aVar2 = f37608g;
        com.google.android.libraries.navigation.internal.mp.w wVarV5 = com.google.android.libraries.navigation.internal.mk.ah.V(aVar2);
        com.google.android.libraries.navigation.internal.mp.w wVarAd = com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(0));
        Float fValueOf = Float.valueOf(1.0f);
        com.google.android.libraries.navigation.internal.mp.k kVar = new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{wVarAd, com.google.android.libraries.navigation.internal.mk.ah.ab(fValueOf)});
        com.google.android.libraries.navigation.internal.mu.a aVar3 = j.f37635d;
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAe, wVarS, eVar, wVarC, wVarV, wVarT, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAc, wVarS2, wVarV2, wVarT2, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAe2, wVarS3, wVarAi, wVarZ, kVarA, wVarAu, wVarAs, wVarAq, wVarN, wVarZ2, mVarD, mVarH, wVarD, wVarV3, wVarT3, eVar2, new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, yVarA, wVarAe3, wVarS4, wVarE, wVarB, wVarT4, wVarY, wVarU, eVar3, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, aaVar2, wVarAc2, wVarS6, wVarZ3, wVarU2, wVarX2, wVarV4, wVarB3, com.google.android.libraries.navigation.internal.mk.ah.d(jVar, ddVar2, wVarV5, ch.a(ddVar, kVar, new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.ad(aVar3), com.google.android.libraries.navigation.internal.mk.ah.ab(fValueOf)}))), com.google.android.libraries.navigation.internal.mk.ah.d(new j(), new dd() { // from class: com.google.android.libraries.navigation.internal.um.l
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).Z();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.X(aVar2), ch.a(ddVar, new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(0)), com.google.android.libraries.navigation.internal.mk.ah.ab(fValueOf)}), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.ad(aVar3), com.google.android.libraries.navigation.internal.mk.ah.ab(fValueOf)})))), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, new com.google.android.libraries.navigation.internal.mp.aa(this.f37612j), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.X(f37607f), ch.b(new by() { // from class: com.google.android.libraries.navigation.internal.um.n
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                com.google.android.libraries.navigation.internal.uq.d dVar = (com.google.android.libraries.navigation.internal.uq.d) csVar;
                boolean z6 = true;
                if (!aq.c(context) && !dVar.u().booleanValue()) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.aa(bz.i(), bz.g()), com.google.android.libraries.navigation.internal.mk.ah.aa(bz.p(), bz.g())), com.google.android.libraries.navigation.internal.mk.ah.d(new d(), new dd() { // from class: com.google.android.libraries.navigation.internal.um.o
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).p();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.c(new b(), new dd() { // from class: com.google.android.libraries.navigation.internal.um.p
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).o();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.G(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.um.o
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.d) csVar).p();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }))))))));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f37605c;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final /* bridge */ /* synthetic */ void m(int i7, cs csVar, bs bsVar) {
        nk it = ((er) ((com.google.android.libraries.navigation.internal.uq.d) csVar).H()).iterator();
        while (it.hasNext()) {
            bsVar.b(new c(), (com.google.android.libraries.navigation.internal.am.c) it.next());
        }
    }
}
