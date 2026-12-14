package com.google.android.libraries.navigation.internal.ty;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.apps.gmm.base.views.squeezedlabel.SqueezedLabelView;
import com.google.android.libraries.navigation.internal.mk.cg;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.da;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: loaded from: classes4.dex */
public final class by extends n<com.google.android.libraries.navigation.internal.ua.d> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f37012i = com.google.android.libraries.navigation.internal.wo.b.d("DefaultPromptLayout");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final dd f37010g = da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.ty.bg
        @Override // com.google.android.libraries.navigation.internal.mk.by
        public final Object a(cs csVar, Context context) {
            com.google.android.libraries.navigation.internal.ua.d dVar = (com.google.android.libraries.navigation.internal.ua.d) csVar;
            boolean z6 = false;
            if (com.google.android.libraries.navigation.internal.mk.aq.b(context) && dVar.u().booleanValue()) {
                z6 = true;
            }
            return Boolean.valueOf(z6);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final dd f37011h = da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.ty.bp
        @Override // com.google.android.libraries.navigation.internal.mk.by
        public final Object a(cs csVar, Context context) {
            com.google.android.libraries.navigation.internal.ua.d dVar = (com.google.android.libraries.navigation.internal.ua.d) csVar;
            boolean z6 = false;
            if (com.google.android.libraries.navigation.internal.mk.aq.b(context) && !dVar.u().booleanValue()) {
                z6 = true;
            }
            return Boolean.valueOf(z6);
        }
    });

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAc = com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bj
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).E();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarS2 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.k kVarA = ch.a(f37010g, new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(8)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(8))}), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.av(com.google.android.libraries.navigation.internal.mu.a.g(0)), com.google.android.libraries.navigation.internal.mk.ah.at(com.google.android.libraries.navigation.internal.mu.a.g(0))}));
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.aH(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.c.f23764w)));
        eVar.f(com.google.android.libraries.navigation.internal.mk.ah.F(da.b(new com.google.android.libraries.navigation.internal.mk.by() { // from class: com.google.android.libraries.navigation.internal.ty.bk
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                boolean z6 = true;
                if (!((Boolean) by.f37010g.a((com.google.android.libraries.navigation.internal.ua.d) csVar)).booleanValue() && !com.google.android.libraries.navigation.internal.aj.e.d(context)) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        })));
        Boolean bool = Boolean.FALSE;
        com.google.android.libraries.navigation.internal.mp.w wVarV = com.google.android.libraries.navigation.internal.mk.ah.v(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarAe2 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS3 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarV2 = com.google.android.libraries.navigation.internal.mk.ah.v(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT2 = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarZ = com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(5));
        com.google.android.libraries.navigation.internal.mp.w wVarAl = com.google.android.libraries.navigation.internal.mk.ah.al(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bl
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ua.d dVar = (com.google.android.libraries.navigation.internal.ua.d) csVar;
                return ((Boolean) n.f37018c.a(dVar)).booleanValue() ? dVar.n().f() : n.f37019d;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        Boolean bool2 = Boolean.TRUE;
        com.google.android.libraries.navigation.internal.mp.w wVarS4 = com.google.android.libraries.navigation.internal.mk.ah.s(bool2);
        com.google.android.libraries.navigation.internal.mp.e eVar2 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, com.google.android.libraries.navigation.internal.mk.bk.a(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bm
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).n();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.v(bool), com.google.android.libraries.navigation.internal.mk.ah.t(bool), com.google.android.libraries.navigation.internal.mk.ah.c(new ad(), new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bn
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                dd ddVar = by.f37010g;
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).n().j();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]));
        com.google.android.libraries.navigation.internal.mp.w wVarR = com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(137));
        com.google.android.libraries.navigation.internal.mp.w wVarN = com.google.android.libraries.navigation.internal.mk.ah.n(n.i(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.y.a.a())));
        com.google.android.libraries.navigation.internal.mu.ap apVar = com.google.android.libraries.navigation.internal.ui.a.f37466a;
        com.google.android.libraries.navigation.internal.mp.e eVar3 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarR, wVarN, com.google.android.libraries.navigation.internal.mk.ah.z(apVar), n.d(), n.h(), com.google.android.libraries.navigation.internal.mk.ah.s(bool2), com.google.android.libraries.navigation.internal.mk.ah.v(bool), com.google.android.libraries.navigation.internal.mk.ah.t(bool), new com.google.android.libraries.navigation.internal.mp.e(ProgressBar.class, com.google.android.libraries.navigation.internal.mk.ah.P(17), com.google.android.libraries.navigation.internal.ac.c.a()));
        eVar3.e(com.google.android.libraries.navigation.internal.mk.bk.b(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bo
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).t();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, new com.google.android.libraries.navigation.internal.mp.m[0]));
        com.google.android.libraries.navigation.internal.mp.w wVarI = com.google.android.libraries.navigation.internal.mk.ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.d.f23782o));
        com.google.android.libraries.navigation.internal.mp.w wVarAe3 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS5 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarF = com.google.android.libraries.navigation.internal.mk.ah.F(n.f37017b);
        com.google.android.libraries.navigation.internal.mp.w wVarD = ch.d(com.google.android.libraries.navigation.internal.mk.e.ORIENTATION, new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bq
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(!((Boolean) by.f37011h.a((com.google.android.libraries.navigation.internal.ua.d) csVar)).booleanValue() ? 1 : 0);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAu = com.google.android.libraries.navigation.internal.mk.ah.au(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.br
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).D();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAs = com.google.android.libraries.navigation.internal.mk.ah.as(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bs
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).C();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAq = com.google.android.libraries.navigation.internal.mk.ah.aq(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bt
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).B();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarB = com.google.android.libraries.navigation.internal.ah.b.b(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bu
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).j();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAi = com.google.android.libraries.navigation.internal.mk.ah.ai(com.google.android.libraries.navigation.internal.mu.j.k(com.google.android.libraries.navigation.internal.ef.b.f23739a));
        com.google.android.libraries.navigation.internal.mp.w wVarN2 = com.google.android.libraries.navigation.internal.mk.ah.n(n.i(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.y.a.a())));
        com.google.android.libraries.navigation.internal.mp.w wVarZ2 = com.google.android.libraries.navigation.internal.mk.ah.z(apVar);
        com.google.android.libraries.navigation.internal.mp.m mVarD = n.d();
        com.google.android.libraries.navigation.internal.mp.m mVarH = n.h();
        com.google.android.libraries.navigation.internal.mp.w wVarD2 = com.google.android.libraries.navigation.internal.mk.ah.D(bool2);
        com.google.android.libraries.navigation.internal.mp.w wVarV3 = com.google.android.libraries.navigation.internal.mk.ah.v(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarT3 = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarI2 = com.google.android.libraries.navigation.internal.mk.ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.d.f23784q));
        com.google.android.libraries.navigation.internal.mp.w wVarS6 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarP = com.google.android.libraries.navigation.internal.mk.ah.P(16);
        com.google.android.libraries.navigation.internal.mp.w wVarZ3 = com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(8));
        com.google.android.libraries.navigation.internal.mp.w wVarU = com.google.android.libraries.navigation.internal.mk.ah.U(com.google.android.libraries.navigation.internal.mu.a.g(8));
        com.google.android.libraries.navigation.internal.mp.k kVarA2 = ch.a(f37011h, new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(0)), com.google.android.libraries.navigation.internal.mk.ah.ab(Float.valueOf(1.0f))}), new com.google.android.libraries.navigation.internal.mp.k(new com.google.android.libraries.navigation.internal.mp.m[]{com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.ab(Float.valueOf(0.0f))}));
        com.google.android.libraries.navigation.internal.mp.w wVarX = com.google.android.libraries.navigation.internal.mk.ah.x(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bv
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                ((com.google.android.libraries.navigation.internal.ua.d) csVar).F();
                return null;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.e eVar4 = new com.google.android.libraries.navigation.internal.mp.e(ImageView.class, com.google.android.libraries.navigation.internal.mk.bk.a(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.i
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).k();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.j
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                int i7 = n.f37020f;
                ((com.google.android.libraries.navigation.internal.ua.d) csVar).w().booleanValue();
                return n.f37016a;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.Q(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.k
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                int i7 = n.f37020f;
                ((com.google.android.libraries.navigation.internal.ua.d) csVar).w().booleanValue();
                return n.f37016a;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.X(com.google.android.libraries.navigation.internal.y.c.e()), com.google.android.libraries.navigation.internal.mk.ah.aF(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.i
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).k();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        eVar4.e(com.google.android.libraries.navigation.internal.mk.ah.P(Integer.valueOf(BadgeDrawable.TOP_START)));
        com.google.android.libraries.navigation.internal.mp.w wVarS7 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarV4 = com.google.android.libraries.navigation.internal.mk.ah.V(com.google.android.libraries.navigation.internal.y.c.e());
        com.google.android.libraries.navigation.internal.mp.w wVarAn = com.google.android.libraries.navigation.internal.mk.ah.an(1);
        com.google.android.libraries.navigation.internal.mp.w wVarS8 = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        com.google.android.libraries.navigation.internal.mp.w wVarAM = com.google.android.libraries.navigation.internal.mk.ah.aM(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.i.f23877f));
        com.google.android.libraries.navigation.internal.mp.w wVarAO = com.google.android.libraries.navigation.internal.mk.ah.aO(com.google.android.libraries.navigation.internal.y.b.g());
        com.google.android.libraries.navigation.internal.mp.w wVarAh = com.google.android.libraries.navigation.internal.mk.ah.ah(4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        com.google.android.libraries.navigation.internal.mp.e eVar5 = new com.google.android.libraries.navigation.internal.mp.e(TextView.class, wVarS8, wVarAM, wVarAO, wVarAh, com.google.android.libraries.navigation.internal.mk.ah.A(truncateAt), com.google.android.libraries.navigation.internal.mk.ah.L(bool), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.d
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).x();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aL(5));
        com.google.android.libraries.navigation.internal.mp.y yVarA = com.google.android.libraries.navigation.internal.mk.bk.a(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.g
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                ((com.google.android.libraries.navigation.internal.ua.d) csVar).z();
                return null;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mp.w wVarZ4 = com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(6));
        dd ddVar = new dd() { // from class: com.google.android.libraries.navigation.internal.ty.f
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).s();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        com.google.android.libraries.navigation.internal.mp.w wVarH = com.google.android.libraries.navigation.internal.y.e.h();
        int i7 = com.google.android.libraries.navigation.internal.ef.i.f23876e;
        com.google.android.libraries.navigation.internal.mp.e eVar6 = new com.google.android.libraries.navigation.internal.mp.e(TextView.class, yVarA, wVarZ4, new com.google.android.libraries.navigation.internal.mp.r(ddVar, wVarH, com.google.android.libraries.navigation.internal.mk.ah.aM(Integer.valueOf(i7))), com.google.android.libraries.navigation.internal.mk.ah.aO(com.google.android.libraries.navigation.internal.y.b.e()), com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.i(18)), com.google.android.libraries.navigation.internal.mk.ah.ah(1), com.google.android.libraries.navigation.internal.mk.ah.A(truncateAt), com.google.android.libraries.navigation.internal.mk.ah.L(bool), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.g
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                ((com.google.android.libraries.navigation.internal.ua.d) csVar).z();
                return null;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aL(5));
        com.google.android.libraries.navigation.internal.mp.y yVarA2 = com.google.android.libraries.navigation.internal.mk.bk.a(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.e
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).A();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]);
        com.google.android.libraries.navigation.internal.mp.w wVarZ5 = com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(6));
        com.google.android.libraries.navigation.internal.mp.r rVar = new com.google.android.libraries.navigation.internal.mp.r(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.f
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).s();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, com.google.android.libraries.navigation.internal.y.e.h(), com.google.android.libraries.navigation.internal.mk.ah.aM(Integer.valueOf(i7)));
        com.google.android.libraries.navigation.internal.mp.w wVarAO2 = com.google.android.libraries.navigation.internal.mk.ah.aO(com.google.android.libraries.navigation.internal.y.b.e());
        Float fValueOf = Float.valueOf(0.5f);
        int i8 = SqueezedLabelView.f2351b;
        com.google.android.libraries.navigation.internal.mp.e eVar7 = new com.google.android.libraries.navigation.internal.mp.e(TextView.class, yVarA2, wVarZ5, rVar, wVarAO2, ch.e(com.google.android.libraries.navigation.internal.ah.c.MIN_SCALE_X, fValueOf), SqueezedLabelView.b(com.google.android.libraries.navigation.internal.mu.a.i(18)), com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.i(18)), com.google.android.libraries.navigation.internal.mk.ah.ah(2), com.google.android.libraries.navigation.internal.mk.ah.A(truncateAt), com.google.android.libraries.navigation.internal.mk.ah.L(bool), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.e
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).A();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aL(5));
        eVar7.e(com.google.android.libraries.navigation.internal.mk.ah.F(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.a
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).r();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }));
        com.google.android.libraries.navigation.internal.mp.e eVar8 = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarS7, wVarV4, wVarAn, eVar5, eVar6, eVar7, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.an(1), com.google.android.libraries.navigation.internal.mk.bk.a(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.h
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).H();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.m[0]), com.google.android.libraries.navigation.internal.mk.ah.af(new com.google.android.libraries.navigation.internal.mk.br(this, 1))));
        eVar8.e(com.google.android.libraries.navigation.internal.mk.ah.W(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bw
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.ua.d dVar = (com.google.android.libraries.navigation.internal.ua.d) csVar;
                dd ddVar2 = by.f37010g;
                if (ch.g(dVar.k())) {
                    return com.google.android.libraries.navigation.internal.mu.a.g(16);
                }
                dVar.w().booleanValue();
                return com.google.android.libraries.navigation.internal.mu.a.g(64);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.Z(com.google.android.libraries.navigation.internal.mu.a.g(4)), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.ae(-1));
        com.google.android.libraries.navigation.internal.mp.e eVar9 = new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarI2, wVarS6, wVarP, wVarZ3, wVarU, kVarA2, wVarX, eVar4, eVar8);
        com.google.android.libraries.navigation.internal.mp.e eVar10 = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.t(bool), com.google.android.libraries.navigation.internal.mk.ah.an(0), com.google.android.libraries.navigation.internal.mk.ah.af(new com.google.android.libraries.navigation.internal.mk.br(this, 0)));
        eVar10.e(com.google.android.libraries.navigation.internal.mk.ah.ac(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bx
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return Integer.valueOf(true != ((Boolean) by.f37011h.a((com.google.android.libraries.navigation.internal.ua.d) csVar)).booleanValue() ? -1 : -2);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.Y(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bh
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((Boolean) by.f37011h.a((com.google.android.libraries.navigation.internal.ua.d) csVar)).booleanValue() ? com.google.android.libraries.navigation.internal.y.c.e() : com.google.android.libraries.navigation.internal.mu.a.g(8);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.U(com.google.android.libraries.navigation.internal.y.c.e()), com.google.android.libraries.navigation.internal.mk.ah.S(-2), com.google.android.libraries.navigation.internal.mk.ah.F(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.ty.bi
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ua.d) csVar).G();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), com.google.android.libraries.navigation.internal.mk.ah.P(16));
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAe, wVarS, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAc, wVarS2, kVarA, eVar, wVarV, wVarT, new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarAe2, wVarS3, wVarV2, wVarT2, wVarZ, wVarAl, wVarS4, eVar2, eVar3, new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, wVarI, wVarAe3, wVarS5, wVarF, wVarD, wVarAu, wVarAs, wVarAq, wVarB, wVarAi, wVarN2, wVarZ2, mVarD, mVarH, wVarD2, wVarV3, wVarT3, eVar9, eVar10))));
    }

    @Override // com.google.android.libraries.navigation.internal.ty.n, com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f37012i;
    }
}
