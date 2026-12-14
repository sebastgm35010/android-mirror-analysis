package com.google.android.libraries.navigation.internal.ei;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.apps.gmm.base.components.gmmrecyclerview.GmmRecyclerView;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.cg;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.da;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.yc.em;
import java.util.Iterator;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
public final class bb extends bt<com.google.android.libraries.navigation.internal.uq.b> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f23928d = com.google.android.libraries.navigation.internal.wo.b.d("ReportIncidentPromptLayoutV4");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.a f23929f = com.google.android.libraries.navigation.internal.mu.a.g(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.a f23930g = com.google.android.libraries.navigation.internal.mu.a.g(22);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.a f23931h = com.google.android.libraries.navigation.internal.mu.a.g(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.a f23925a = com.google.android.libraries.navigation.internal.mu.a.g(56);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mu.a f23932i = com.google.android.libraries.navigation.internal.mu.a.g(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final dd f23926b = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.ei.ao
        @Override // com.google.android.libraries.navigation.internal.mk.by
        public final Object a(cs csVar, Context context) {
            com.google.android.libraries.navigation.internal.mu.a aVar = bb.f23925a;
            boolean z6 = false;
            if (((com.google.android.libraries.navigation.internal.uq.b) csVar).u().booleanValue() && com.google.android.libraries.navigation.internal.mk.aq.b(context)) {
                z6 = true;
            }
            return Boolean.valueOf(z6);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f23927c = new ax();

    final class a extends com.google.android.libraries.navigation.internal.ty.at<com.google.android.libraries.navigation.internal.ua.d.b> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f23933a = com.google.android.libraries.navigation.internal.wo.b.d("DismissButtonLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            com.google.android.libraries.navigation.internal.mu.a aVar = bb.f23925a;
            com.google.android.libraries.navigation.internal.mp.w wVarAd = com.google.android.libraries.navigation.internal.mk.ah.ad(aVar);
            com.google.android.libraries.navigation.internal.mp.w wVarR = com.google.android.libraries.navigation.internal.mk.ah.R(aVar);
            com.google.android.libraries.navigation.internal.mp.w wVarV = com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(18));
            com.google.android.libraries.navigation.internal.mp.w wVarB = com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ay
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.b) csVar).d();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            });
            com.google.android.libraries.navigation.internal.mp.w wVarX = com.google.android.libraries.navigation.internal.mk.ah.x(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.az
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.b) csVar).i();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            });
            com.google.android.libraries.navigation.internal.mp.w wVarN = com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.y.d.c());
            com.google.android.libraries.navigation.internal.mp.w wVarAG = com.google.android.libraries.navigation.internal.mk.ah.aG(com.google.android.libraries.navigation.internal.ai.c.a(com.google.android.libraries.navigation.internal.mu.j.i(com.google.android.libraries.navigation.internal.f.d.f24239i, com.google.android.libraries.navigation.internal.jl.a.f26875b), 0.6f, com.google.android.libraries.navigation.internal.jl.a.f26874a));
            com.google.android.libraries.navigation.internal.mp.w wVarAA = com.google.android.libraries.navigation.internal.mk.ah.aA(ImageView.ScaleType.FIT_CENTER);
            com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(0);
            return new com.google.android.libraries.navigation.internal.mp.e(ImageButton.class, wVarAd, wVarR, wVarV, wVarB, wVarX, wVarN, wVarAG, wVarAA, com.google.android.libraries.navigation.internal.mk.ah.ao(aVarG, aVarG, aVarG, aVarG), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ba
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.b) csVar).c();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            })));
        }

        @Override // com.google.android.libraries.navigation.internal.ty.at, com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f23933a;
        }
    }

    final class b extends com.google.android.libraries.navigation.internal.ty.at<com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f23934a = com.google.android.libraries.navigation.internal.wo.b.d("DismissButtonWithProgressLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            com.google.android.libraries.navigation.internal.mu.a aVar = bb.f23925a;
            return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ad(aVar), com.google.android.libraries.navigation.internal.mk.ah.R(aVar), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(18)), com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.bc
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).d();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.g(bb.f23927c), com.google.android.libraries.navigation.internal.mk.ah.x(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.bd
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).i();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.y.d.c()), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.be
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).c();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            })), com.google.android.libraries.navigation.internal.mk.ah.c(new e(), new dd() { // from class: com.google.android.libraries.navigation.internal.ei.bf
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d) csVar).b();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }, new com.google.android.libraries.navigation.internal.mp.m[0]), new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.ah.aG(com.google.android.libraries.navigation.internal.mu.ai.d(com.google.android.libraries.navigation.internal.mu.j.i(com.google.android.libraries.navigation.internal.f.d.f24239i, com.google.android.libraries.navigation.internal.jl.a.f26875b), 0.6f)), com.google.android.libraries.navigation.internal.mk.ah.aA(ImageView.ScaleType.FIT_CENTER)));
        }

        @Override // com.google.android.libraries.navigation.internal.ty.at, com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f23934a;
        }
    }

    final class c extends bt<com.google.android.libraries.navigation.internal.ua.c> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f23936b = com.google.android.libraries.navigation.internal.wo.b.d("IncidentItemLayout");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.mu.a f23937c = com.google.android.libraries.navigation.internal.mu.a.g(48);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.mu.a f23938d = com.google.android.libraries.navigation.internal.mu.a.g(10);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.mu.a f23939f = com.google.android.libraries.navigation.internal.mu.a.g(6);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.mu.a f23940g = com.google.android.libraries.navigation.internal.mu.a.g(8);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.google.android.libraries.navigation.internal.mu.a f23935a = com.google.android.libraries.navigation.internal.mu.a.g(16);

        private static com.google.android.libraries.navigation.internal.mp.g d(com.google.android.libraries.navigation.internal.mp.m... mVarArr) {
            com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.P(1), com.google.android.libraries.navigation.internal.mk.ah.H(1), com.google.android.libraries.navigation.internal.mk.ah.ax(f23939f), com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(4)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(4)), com.google.android.libraries.navigation.internal.mk.ah.A(TextUtils.TruncateAt.END), com.google.android.libraries.navigation.internal.y.e.b(), com.google.android.libraries.navigation.internal.mk.ah.ah(2), com.google.android.libraries.navigation.internal.mk.ah.aD(Boolean.FALSE), com.google.android.libraries.navigation.internal.mk.ah.aT(com.google.android.libraries.navigation.internal.y.e.f39425a), com.google.android.libraries.navigation.internal.mk.ah.aO(com.google.android.libraries.navigation.internal.jl.a.f26878e), com.google.android.libraries.navigation.internal.mk.ah.aJ(new bi()));
            eVar.e(mVarArr);
            return eVar;
        }

        private static com.google.android.libraries.navigation.internal.mp.g h() {
            com.google.android.libraries.navigation.internal.mu.a aVar = f23937c;
            return new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, com.google.android.libraries.navigation.internal.mk.ah.ad(aVar), com.google.android.libraries.navigation.internal.mk.ah.R(aVar), com.google.android.libraries.navigation.internal.mk.ah.P(1), com.google.android.libraries.navigation.internal.mk.ah.aF(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.bk
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.c) csVar).d();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }));
        }

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
            com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
            com.google.android.libraries.navigation.internal.mu.a aVar = f23938d;
            return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAe, wVarS, com.google.android.libraries.navigation.internal.mk.ah.ao(aVar, aVar, aVar, aVar), com.google.android.libraries.navigation.internal.mk.ah.T(f23940g), com.google.android.libraries.navigation.internal.mk.ah.ak(new com.google.android.libraries.navigation.internal.mk.aa(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.bg
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.c) csVar).b();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            })), com.google.android.libraries.navigation.internal.mk.ah.m(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.bh
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    com.google.android.libraries.navigation.internal.mu.at atVar = new com.google.android.libraries.navigation.internal.mu.at(new Object[]{0});
                    com.google.android.libraries.navigation.internal.mu.a aVar2 = bb.c.f23935a;
                    com.google.android.libraries.navigation.internal.mu.av avVar = new com.google.android.libraries.navigation.internal.mu.av(new Object[]{aVar2}, aVar2);
                    com.google.android.libraries.navigation.internal.aj.a aVar3 = com.google.android.libraries.navigation.internal.jl.a.f26882i;
                    com.google.android.libraries.navigation.internal.mu.ah[] ahVarArr = {new com.google.android.libraries.navigation.internal.mu.ax(new com.google.android.libraries.navigation.internal.mu.aw[]{atVar, avVar, new com.google.android.libraries.navigation.internal.mu.au(new Object[]{aVar3}, aVar3)}), com.google.android.libraries.navigation.internal.y.d.a(aVar2)};
                    return new com.google.android.libraries.navigation.internal.mu.al(ahVarArr, ahVarArr);
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.g(bb.f23927c), com.google.android.libraries.navigation.internal.mk.ah.x(new bi()), com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.bj
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.ua.c) csVar).a();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.an(1), com.google.android.libraries.navigation.internal.mk.ah.aY(4), h(), d(ch.e(com.google.android.libraries.navigation.internal.mk.e.LINES, 2))), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.an(1), com.google.android.libraries.navigation.internal.mk.ah.P(16), h(), d(new com.google.android.libraries.navigation.internal.mp.m[0])));
        }

        @Override // com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f23936b;
        }
    }

    final class d extends bt<com.google.android.libraries.navigation.internal.ua.c> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f23941a = com.google.android.libraries.navigation.internal.wo.b.d("InvisibleIncidentItemLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            com.google.android.libraries.navigation.internal.mp.g gVarA = new c().a();
            gVarA.e(com.google.android.libraries.navigation.internal.mk.ah.aY(4));
            return gVarA;
        }

        @Override // com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f23941a;
        }
    }

    final class e extends bt<com.google.android.libraries.navigation.internal.al.a> implements com.google.android.libraries.navigation.internal.xv.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.wo.b f23942a = com.google.android.libraries.navigation.internal.wo.b.d("ProgressBarLayout");

        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final com.google.android.libraries.navigation.internal.mp.g a() {
            return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.mu.ai.a(com.google.android.libraries.navigation.internal.jl.a.f26874a)), new com.google.android.libraries.navigation.internal.mp.e(ProgressBar.class, new com.google.android.libraries.navigation.internal.mp.o(com.google.android.libraries.navigation.internal.f.i.f24308b), com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.ah.az(da.b(new by() { // from class: com.google.android.libraries.navigation.internal.ei.bl
                @Override // com.google.android.libraries.navigation.internal.mk.by
                public final Object a(cs csVar, Context context) {
                    return new com.google.android.libraries.navigation.internal.mu.ba(com.google.android.libraries.navigation.internal.mu.ae.e(), com.google.android.libraries.navigation.internal.jl.a.f26875b, bb.f23925a);
                }
            })), com.google.android.libraries.navigation.internal.mk.ah.j(Float.valueOf(0.16f)), com.google.android.libraries.navigation.internal.mk.ah.ay(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.bm
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.al.a) csVar).b();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            }), com.google.android.libraries.navigation.internal.mk.ah.ag(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.bn
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.al.a) csVar).a();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            })));
        }

        @Override // com.google.android.libraries.navigation.internal.xv.e
        public final com.google.android.libraries.navigation.internal.wo.b c() {
            return f23942a;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-1);
        Boolean bool = Boolean.FALSE;
        com.google.android.libraries.navigation.internal.mp.w wVarS2 = com.google.android.libraries.navigation.internal.mk.ah.s(bool);
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(View.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-1), com.google.android.libraries.navigation.internal.mk.bk.b(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.as
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.uq.b) csVar).ae());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.mu.y.a(com.google.android.libraries.navigation.internal.y.a.a(), 0.6f)));
        com.google.android.libraries.navigation.internal.mp.w wVarAc = com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ai
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).E();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarS3 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarP = com.google.android.libraries.navigation.internal.mk.ah.P(80);
        com.google.android.libraries.navigation.internal.mp.e eVar2 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.aH(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.c.f23764w))));
        eVar2.e(com.google.android.libraries.navigation.internal.mk.bk.a(da.b(new by() { // from class: com.google.android.libraries.navigation.internal.ei.aj
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                boolean z6 = true;
                if (!((Boolean) bb.f23926b.a((com.google.android.libraries.navigation.internal.uq.b) csVar)).booleanValue() && !com.google.android.libraries.navigation.internal.aj.e.d(context)) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]));
        com.google.android.libraries.navigation.internal.mp.w wVarY = com.google.android.libraries.navigation.internal.mk.ah.Y(da.b(new by() { // from class: com.google.android.libraries.navigation.internal.ei.ak
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                if (com.google.android.libraries.navigation.internal.ab.b.f8419a == null) {
                    com.google.android.libraries.navigation.internal.ab.b.f8419a = new com.google.android.libraries.navigation.internal.ab.b(com.google.android.libraries.navigation.internal.ab.a.TOP);
                }
                return 0;
            }
        }));
        com.google.android.libraries.navigation.internal.mp.w wVarV = com.google.android.libraries.navigation.internal.mk.ah.v(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.mp.y yVarA = com.google.android.libraries.navigation.internal.mk.bk.a(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.al
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).Z();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mp.w wVarAe2 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS4 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        dd ddVar = f23926b;
        com.google.android.libraries.navigation.internal.mp.k kVar = new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(8)), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(8)), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(8))});
        com.google.android.libraries.navigation.internal.mu.a aVar = f23929f;
        com.google.android.libraries.navigation.internal.mp.k kVarA = ch.a(ddVar, kVar, new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.Z(aVar), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(0)), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(0))}));
        com.google.android.libraries.navigation.internal.mp.w wVarV2 = com.google.android.libraries.navigation.internal.mk.ah.v(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT2 = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.ty.ad adVar = new com.google.android.libraries.navigation.internal.ty.ad();
        final dd ddVar2 = new dd() { // from class: com.google.android.libraries.navigation.internal.ei.al
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).Z();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        com.google.android.libraries.navigation.internal.mp.e eVar3 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, yVarA, wVarAe2, wVarS4, kVarA, wVarV2, wVarT2, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, new com.google.android.libraries.navigation.internal.mp.j(adVar, new by() { // from class: com.google.android.libraries.navigation.internal.mk.o
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return ddVar2.a(csVar);
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.bk.a(new cg(ddVar2), new com.google.android.libraries.navigation.internal.mp.m[0])));
        com.google.android.libraries.navigation.internal.mp.w wVarI = com.google.android.libraries.navigation.internal.mk.ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.d.f23782o));
        com.google.android.libraries.navigation.internal.mp.y yVarB = com.google.android.libraries.navigation.internal.mk.bk.b(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.al
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).Z();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mp.w wVarAe3 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS5 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAi = com.google.android.libraries.navigation.internal.mk.ah.ai(com.google.android.libraries.navigation.internal.mu.j.k(com.google.android.libraries.navigation.internal.ef.b.f23739a));
        com.google.android.libraries.navigation.internal.mp.k kVarA2 = ch.a(ddVar, new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(8)), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(8)), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(8))}), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.Z(aVar), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.mu.a.g(0)), com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.mu.a.g(0))}));
        com.google.android.libraries.navigation.internal.mp.w wVarB = com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.am
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).j();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarN = com.google.android.libraries.navigation.internal.mk.ah.n(com.google.android.libraries.navigation.internal.ty.n.i(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.y.a.a())));
        com.google.android.libraries.navigation.internal.mp.w wVarZ = com.google.android.libraries.navigation.internal.mk.ah.z(com.google.android.libraries.navigation.internal.ui.a.f37466a);
        com.google.android.libraries.navigation.internal.mp.m mVarD = com.google.android.libraries.navigation.internal.ty.n.d();
        com.google.android.libraries.navigation.internal.mp.m mVarH = com.google.android.libraries.navigation.internal.ty.n.h();
        Boolean bool2 = Boolean.TRUE;
        com.google.android.libraries.navigation.internal.mp.w wVarD = com.google.android.libraries.navigation.internal.mk.ah.D(bool2);
        com.google.android.libraries.navigation.internal.mp.w wVarV3 = com.google.android.libraries.navigation.internal.mk.ah.v(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT3 = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarK = com.google.android.libraries.navigation.internal.mk.ah.k(bool2);
        com.google.android.libraries.navigation.internal.mp.w wVarAe4 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS6 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAn = com.google.android.libraries.navigation.internal.mk.ah.an(1);
        com.google.android.libraries.navigation.internal.mp.w wVarZ2 = com.google.android.libraries.navigation.internal.mk.ah.Z(f23931h);
        com.google.android.libraries.navigation.internal.mp.w wVarAe5 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS7 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAn2 = com.google.android.libraries.navigation.internal.mk.ah.an(0);
        com.google.android.libraries.navigation.internal.mp.w wVarH = com.google.android.libraries.navigation.internal.mk.ah.H(8388629);
        com.google.android.libraries.navigation.internal.mp.y yVarB2 = com.google.android.libraries.navigation.internal.mk.bk.b(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.aw
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).aa();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mp.w wVarAd = com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(0));
        com.google.android.libraries.navigation.internal.mp.w wVarS8 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAb = com.google.android.libraries.navigation.internal.mk.ah.ab(Float.valueOf(1.0f));
        com.google.android.libraries.navigation.internal.mp.w wVarAn3 = com.google.android.libraries.navigation.internal.mk.ah.an(1);
        com.google.android.libraries.navigation.internal.mp.w wVarAe6 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS9 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mu.a aVar2 = f23930g;
        com.google.android.libraries.navigation.internal.mp.w wVarX = com.google.android.libraries.navigation.internal.mk.ah.X(aVar2);
        com.google.android.libraries.navigation.internal.mp.w wVarAM = com.google.android.libraries.navigation.internal.mk.ah.aM(Integer.valueOf(R.string.choose_file_hint));
        com.google.android.libraries.navigation.internal.mp.w wVarK2 = com.google.android.libraries.navigation.internal.y.e.k();
        com.google.android.libraries.navigation.internal.mp.w wVarAQ = com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.i(22));
        com.google.android.libraries.navigation.internal.mp.w wVarAh = com.google.android.libraries.navigation.internal.mk.ah.ah(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        com.google.android.libraries.navigation.internal.mp.e eVar4 = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarAe5, wVarS7, wVarAn2, wVarH, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, yVarB2, wVarAd, wVarS8, wVarAb, wVarAn3, new com.google.android.libraries.navigation.internal.mp.e(TextView.class, wVarAe6, wVarS9, wVarX, wVarAM, wVarK2, wVarAQ, wVarAh, com.google.android.libraries.navigation.internal.mk.ah.A(truncateAt), com.google.android.libraries.navigation.internal.mk.ah.L(bool), com.google.android.libraries.navigation.internal.mk.ah.aL(5), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ae
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).x();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.bk.a(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ar
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).A();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.X(aVar2), com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(4)), com.google.android.libraries.navigation.internal.y.e.b(), com.google.android.libraries.navigation.internal.y.e.j(), com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.i(14)), com.google.android.libraries.navigation.internal.mk.ah.ah(1), com.google.android.libraries.navigation.internal.mk.ah.A(truncateAt), com.google.android.libraries.navigation.internal.mk.ah.L(bool), com.google.android.libraries.navigation.internal.mk.ah.aL(5), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ar
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).A();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }))), com.google.android.libraries.navigation.internal.mk.ah.b(new a(), new dd() { // from class: com.google.android.libraries.navigation.internal.ei.an
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).o();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new dd() { // from class: com.google.android.libraries.navigation.internal.ei.at
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.uq.b bVar = (com.google.android.libraries.navigation.internal.uq.b) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar3 = bb.f23925a;
                if (bVar.aa() != null) {
                    bVar.ad();
                }
                bVar.af();
                return Boolean.FALSE;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.b(new b(), new dd() { // from class: com.google.android.libraries.navigation.internal.ei.au
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).p();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new dd() { // from class: com.google.android.libraries.navigation.internal.ei.av
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.uq.b bVar = (com.google.android.libraries.navigation.internal.uq.b) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar3 = bb.f23925a;
                if (bVar.aa() != null) {
                    bVar.ad();
                }
                bVar.af();
                return Boolean.TRUE;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]));
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr = {com.google.android.libraries.navigation.internal.mk.bk.b(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.aw
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).aa();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0])};
        com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(8);
        com.google.android.libraries.navigation.internal.mp.g gVarA = GmmRecyclerView.a(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ap
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.uq.b bVar = (com.google.android.libraries.navigation.internal.uq.b) csVar;
                com.google.android.libraries.navigation.internal.mu.a aVar3 = bb.f23925a;
                em emVar = new em();
                Iterator<com.google.android.libraries.navigation.internal.ua.c> it = bVar.ab().iterator();
                while (it.hasNext()) {
                    emVar.h(com.google.android.libraries.navigation.internal.mk.ah.a(new bb.c(), it.next()));
                }
                int iG = bVar.g();
                int i7 = iG + iG;
                if (i7 > bVar.ab().size()) {
                    int size = i7 - bVar.ab().size();
                    for (int i8 = 0; i8 < size; i8++) {
                        emVar.h(com.google.android.libraries.navigation.internal.mk.ah.a(new bb.d(), bVar.ab().get(0)));
                    }
                }
                return emVar.g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.Z(aVarG), com.google.android.libraries.navigation.internal.mk.ah.U(aVarG)}), com.google.android.libraries.navigation.internal.mk.ah.f(f23932i), com.google.android.libraries.navigation.internal.mr.g.c(new com.google.android.libraries.navigation.internal.mr.f(2)), com.google.android.libraries.navigation.internal.mk.ah.am(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.aq
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).Y();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.t(bool));
        gVarA.e(mVarArr);
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAe, wVarS, wVarS2, eVar, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAc, wVarS3, wVarP, eVar2, wVarY, wVarV, wVarT, eVar3, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarI, yVarB, wVarAe3, wVarS5, wVarAi, kVarA2, wVarB, wVarN, wVarZ, mVarD, mVarH, wVarD, wVarV3, wVarT3, wVarK, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarAe4, wVarS6, wVarAn, wVarZ2, eVar4, gVarA), com.google.android.libraries.navigation.internal.mk.ah.b(new n(), new dd() { // from class: com.google.android.libraries.navigation.internal.ei.aw
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).aa();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new dd() { // from class: com.google.android.libraries.navigation.internal.ei.af
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.a aVar3 = bb.f23925a;
                ((com.google.android.libraries.navigation.internal.uq.b) csVar).ad();
                return Boolean.FALSE;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.b(new ad(), new dd() { // from class: com.google.android.libraries.navigation.internal.ei.aw
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).aa();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ag
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.mu.a aVar3 = bb.f23925a;
                ((com.google.android.libraries.navigation.internal.uq.b) csVar).ad();
                return Boolean.TRUE;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]))), com.google.android.libraries.navigation.internal.mk.ah.am(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.aq
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).Y();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.h(new dd() { // from class: com.google.android.libraries.navigation.internal.ei.ah
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.uq.b) csVar).i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f23928d;
    }
}
