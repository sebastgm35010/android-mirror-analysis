package com.google.android.libraries.navigation.internal.uf;

import android.content.Context;
import android.content.res.Resources;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.libraries.geo.navcore.ui.header.views.ManeuverImageView;
import com.google.android.libraries.navigation.internal.mk.ah;
import com.google.android.libraries.navigation.internal.mk.bs;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.cg;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.da;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends bt<com.google.android.libraries.navigation.internal.tr.a> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f37426a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f37427b = com.google.android.libraries.navigation.internal.wo.b.d("NavFirstStepLayout");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final dd f37428c = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.uf.q
        @Override // com.google.android.libraries.navigation.internal.mk.by
        public final Object a(cs csVar, Context context) {
            int i7 = z.f37426a;
            Resources resources = context.getResources();
            int i8 = com.google.android.libraries.navigation.internal.ef.h.al;
            CharSequence charSequenceB = ((com.google.android.libraries.navigation.internal.tr.a) csVar).B();
            ar.q(charSequenceB);
            return resources.getString(i8, charSequenceB);
        }
    });

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        return new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, ah.ae(-1), ah.S(-2), ah.an(0), ah.H(8388627), ah.ax(com.google.android.libraries.navigation.internal.mu.a.g(16)), ah.ar(com.google.android.libraries.navigation.internal.mu.a.g(16)), ah.n(com.google.android.libraries.navigation.internal.y.d.b()), ah.ak(com.google.android.libraries.navigation.internal.cj.d.a(new com.google.android.libraries.navigation.internal.cj.h() { // from class: com.google.android.libraries.navigation.internal.uf.r
            @Override // com.google.android.libraries.navigation.internal.cj.h
            public final void a(cs csVar, com.google.android.libraries.navigation.internal.jp.e eVar) {
                int i7 = z.f37426a;
                ar.q(((com.google.android.libraries.navigation.internal.tr.a) csVar).n());
            }
        })), ah.r(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.u
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                int i7 = z.f37426a;
                com.google.android.libraries.navigation.internal.uh.b bVarN = ((com.google.android.libraries.navigation.internal.tr.a) csVar).n();
                ar.q(bVarN);
                return bVarN.b();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, ah.S(-2), ah.ad(com.google.android.libraries.navigation.internal.y.c.d()), new com.google.android.libraries.navigation.internal.mp.e(ManeuverImageView.class, com.google.android.libraries.navigation.internal.ac.c.b(), ah.X(com.google.android.libraries.navigation.internal.y.c.e()), ManeuverImageView.a(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.v
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).d();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), ch.f(com.google.android.libraries.geo.navcore.ui.header.views.b.MANEUVER_COLOR, com.google.android.libraries.navigation.internal.aj.e.a(com.google.android.libraries.navigation.internal.f.b.f24217s, com.google.android.libraries.navigation.internal.f.b.f24206h), com.google.android.libraries.geo.navcore.ui.header.views.a.f5453a), ah.G(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.w
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).p();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }))), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, ah.ae(-1), ah.V(com.google.android.libraries.navigation.internal.y.c.e()), ah.an(1), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, ah.G(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.x
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).o();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), ah.ae(-2), ah.aJ(f37428c), ah.aL(5), new com.google.android.libraries.navigation.internal.mp.r(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.n
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).r();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, com.google.android.libraries.navigation.internal.y.e.l(), ah.aM(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.i.f23874c))), ah.aN(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.y
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return com.google.android.libraries.navigation.internal.y.b.g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, ah.ae(-2), ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.o
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).H();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), ah.aL(5), ah.aM(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.i.f23877f)), ah.aN(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.p
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return com.google.android.libraries.navigation.internal.y.b.g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, ah.ae(-2), ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.t
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).F();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), ah.aL(5), new com.google.android.libraries.navigation.internal.mp.r(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.n
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).r();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, com.google.android.libraries.navigation.internal.y.e.c(), ah.aM(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.i.f23873b))), ah.aN(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.s
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return com.google.android.libraries.navigation.internal.y.b.e();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), ah.F(new cg(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.t
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.a) csVar).F();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }))), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, ah.S(-2), ah.an(1), ah.af(e()))));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f37427b;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final /* bridge */ /* synthetic */ void m(int i7, cs csVar, bs bsVar) {
        com.google.android.libraries.navigation.internal.bk.c cVar = new com.google.android.libraries.navigation.internal.bk.c(false);
        com.google.android.libraries.navigation.internal.uh.b bVarN = ((com.google.android.libraries.navigation.internal.tr.a) csVar).n();
        ar.q(bVarN);
        bsVar.c(cVar, bVarN.l());
    }
}
