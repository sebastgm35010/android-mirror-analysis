package com.google.android.libraries.navigation.internal.tu;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.android.apps.gmm.base.views.squeezedlabel.SqueezedLabelView;
import com.google.android.libraries.navigation.internal.mk.ad;
import com.google.android.libraries.navigation.internal.mk.ah;
import com.google.android.libraries.navigation.internal.mk.aq;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.bz;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.da;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mp.g;
import com.google.android.libraries.navigation.internal.mp.m;
import com.google.android.libraries.navigation.internal.mu.bg;
import com.google.android.libraries.navigation.internal.mu.j;

/* JADX INFO: loaded from: classes4.dex */
public class f extends bt<com.google.android.libraries.navigation.internal.ur.b> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f36894a = com.google.android.libraries.navigation.internal.wo.b.d("NavFooterView");

    @SafeVarargs
    private static g d(m... mVarArr) {
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(SqueezedLabelView.class, ah.ae(-2), ah.S(-2), ah.aT(new bg(ad.f28714e)), ah.aO(com.google.android.libraries.navigation.internal.y.b.e()));
        eVar.e(mVarArr);
        return eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final g a() {
        return new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, ah.ae(-1), ah.S(-2), new com.google.android.libraries.navigation.internal.mp.e(RelativeLayout.class, ah.Q(da.b(new by() { // from class: com.google.android.libraries.navigation.internal.tu.c
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return !aq.c(context) ? j.k(com.google.android.libraries.navigation.internal.ef.b.f23740b) : j.k(com.google.android.libraries.navigation.internal.ef.b.f23741c);
            }
        })), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, ah.S(-2), ah.ae(-2), ah.aa(bz.h(), bz.p()), ah.X(com.google.android.libraries.navigation.internal.mu.a.g(20)), ah.G(da.b(new by() { // from class: com.google.android.libraries.navigation.internal.mk.ap
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                return Boolean.valueOf(aq.c(context));
            }
        })), ah.an(1), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, ah.S(-2), ah.ae(-2), d(ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.tu.a
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ur.b) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), SqueezedLabelView.b(com.google.android.libraries.navigation.internal.mu.a.i(26)))), d(ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.tu.b
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ur.b) csVar).h();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), SqueezedLabelView.b(com.google.android.libraries.navigation.internal.mu.a.i(18)))), new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, ah.S(-2), ah.ae(-2), ah.aa(bz.o()), ah.X(com.google.android.libraries.navigation.internal.mu.a.g(0)), ah.G(da.b(aq.a())), d(ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.tu.e
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ur.b) csVar).f();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), SqueezedLabelView.b(com.google.android.libraries.navigation.internal.mu.a.i(24)))), ah.x(new dd() { // from class: com.google.android.libraries.navigation.internal.tu.d
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.ur.b) csVar).b();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), ah.q(new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), com.google.android.libraries.navigation.internal.y.a.a())), ah.ae(-1), ah.s(Boolean.TRUE)));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f36894a;
    }
}
