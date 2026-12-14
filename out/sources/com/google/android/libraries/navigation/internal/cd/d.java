package com.google.android.libraries.navigation.internal.cd;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import com.google.android.apps.gmm.base.views.bestfit.BestFitLayout;
import com.google.android.libraries.navigation.internal.f.h;
import com.google.android.libraries.navigation.internal.mk.aa;
import com.google.android.libraries.navigation.internal.mk.ah;
import com.google.android.libraries.navigation.internal.mk.bs;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.cg;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.da;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mp.e;
import com.google.android.libraries.navigation.internal.mp.g;
import com.google.android.libraries.navigation.internal.mp.k;
import com.google.android.libraries.navigation.internal.mp.m;
import com.google.android.libraries.navigation.internal.mp.r;
import com.google.android.libraries.navigation.internal.mp.w;

/* JADX INFO: loaded from: classes4.dex */
public class d extends bt<com.google.android.libraries.navigation.internal.cg.b> {

    public class a extends bt<com.google.android.libraries.navigation.internal.cg.c> {
        @Override // com.google.android.libraries.navigation.internal.mk.bt
        protected final g a() {
            return new e(LinearLayout.class, ah.an(1), new e(TextView.class, ah.aO(com.google.android.libraries.navigation.internal.y.b.g()), com.google.android.libraries.navigation.internal.y.e.i(), ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.cd.b
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.cg.c) csVar).c();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            })), new e(TextView.class, ah.ax(com.google.android.libraries.navigation.internal.mu.a.g(28)), ah.aO(com.google.android.libraries.navigation.internal.y.b.h()), com.google.android.libraries.navigation.internal.y.e.c(), ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.cd.c
                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final Object a(cs csVar) {
                    return ((com.google.android.libraries.navigation.internal.cg.c) csVar).b();
                }

                @Override // com.google.android.libraries.navigation.internal.mk.dd
                public final /* synthetic */ boolean b() {
                    return false;
                }
            })));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final g a() {
        w wVarAn = ah.an(1);
        w wVarQ = ah.q(com.google.android.libraries.navigation.internal.y.b.a());
        w wVarR = ah.R(com.google.android.libraries.navigation.internal.mu.a.g(0));
        w wVarAb = ah.ab(Float.valueOf(1.0f));
        com.google.android.libraries.navigation.internal.mu.a aVarG = com.google.android.libraries.navigation.internal.mu.a.g(24);
        e eVar = new e(ScrollView.class, wVarR, wVarAb, ah.ao(aVarG, aVarG, aVarG, aVarG), new e(LinearLayout.class, ah.an(1), ah.af(e())));
        w wVarS = ah.S(-2);
        w wVarAi = ah.ai(com.google.android.libraries.navigation.internal.mu.a.g(30));
        w wVarAb2 = ah.ab(Float.valueOf(0.0f));
        w wVarV = ah.V(com.google.android.libraries.navigation.internal.mu.a.g(16));
        w wVarU = ah.U(com.google.android.libraries.navigation.internal.mu.a.g(20));
        final dd ddVarA = da.a(null);
        dd ddVarA2 = da.a(null);
        dd ddVarA3 = da.a(null);
        final int i7 = h.E;
        final dd ddVarB = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.mk.de
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return context.getText(i7);
            }
        });
        aa aaVar = new aa(new dd() { // from class: com.google.android.libraries.navigation.internal.cd.a
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.cg.b) csVar).a();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        dd ddVarA4 = da.a(null);
        m[] mVarArr = {ah.P(8388629)};
        Boolean bool = Boolean.TRUE;
        dd ddVarA5 = da.a(bool);
        w wVarAk = ah.ak(ddVarA2);
        dd ddVarA6 = da.a(bool);
        w wVarAk2 = ah.ak(aaVar);
        g gVarA = com.google.android.libraries.navigation.internal.z.d.a(ddVarA, ddVarA3, new cg(ddVarB), wVarAk, ah.B(ddVarA5));
        g gVarB = com.google.android.libraries.navigation.internal.z.d.b(ddVarB, ddVarA4, new cg(ddVarA), wVarAk2, ah.B(ddVarA6));
        g gVarB2 = com.google.android.libraries.navigation.internal.z.d.b(ddVarB, ddVarA4, new cg(ddVarA), wVarAk2, new r(new cg(ddVarA), ah.U(com.google.android.libraries.navigation.internal.mu.a.g(0)), ah.U(com.google.android.libraries.navigation.internal.mu.a.g(-4))));
        dd ddVar = new dd() { // from class: com.google.android.libraries.navigation.internal.z.a
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                boolean z6 = false;
                if (new cg(ddVarB).a(csVar).booleanValue() && !new cg(ddVarA).a(csVar).booleanValue()) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        dd ddVar2 = new dd() { // from class: com.google.android.libraries.navigation.internal.z.b
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                boolean z6 = false;
                if (new cg(ddVarA).a(csVar).booleanValue() && !new cg(ddVarB).a(csVar).booleanValue()) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        dd ddVar3 = new dd() { // from class: com.google.android.libraries.navigation.internal.z.c
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                boolean z6 = false;
                if (!new cg(ddVarB).a(csVar).booleanValue() && !new cg(ddVarA).a(csVar).booleanValue()) {
                    z6 = true;
                }
                return Boolean.valueOf(z6);
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        };
        g gVarC = com.google.android.libraries.navigation.internal.z.d.c(gVarA, ah.G(ddVar));
        g gVarC2 = com.google.android.libraries.navigation.internal.z.d.c(gVarB, ah.G(ddVar2));
        w wVarG = ah.G(ddVar3);
        e eVar2 = new e(LinearLayout.class, ah.an(0), com.google.android.libraries.navigation.internal.z.d.d(), gVarA, new e(Space.class, ah.G(ddVar3), ah.ad(com.google.android.libraries.navigation.internal.mu.a.g(8))), gVarB);
        w wVarAn2 = ah.an(1);
        k kVarD = com.google.android.libraries.navigation.internal.z.d.d();
        gVarB2.e(new r(ddVar3, ah.U(com.google.android.libraries.navigation.internal.mu.a.g(-4)), ah.U(com.google.android.libraries.navigation.internal.mu.a.g(0))));
        e eVar3 = new e(FrameLayout.class, gVarC, gVarC2, new e(BestFitLayout.class, wVarG, eVar2, new e(LinearLayout.class, wVarAn2, kVarD, gVarB2, gVarA)));
        eVar3.e(mVarArr);
        return new e(LinearLayout.class, wVarAn, wVarQ, eVar, new e(FrameLayout.class, wVarS, wVarAi, wVarAb2, wVarV, wVarU, eVar3));
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final /* bridge */ /* synthetic */ void m(int i7, cs csVar, bs bsVar) {
        bsVar.c(new a(), ((com.google.android.libraries.navigation.internal.cg.b) csVar).b());
    }
}
