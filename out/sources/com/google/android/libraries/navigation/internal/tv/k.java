package com.google.android.libraries.navigation.internal.tv;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.apps.gmm.base.views.viewpager.ArrowViewPager;
import com.google.android.libraries.geo.navcore.ui.header.views.SwipeableHeaderView;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cx;
import com.google.android.libraries.navigation.internal.mk.da;
import com.google.android.libraries.navigation.internal.mk.dd;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends bt<com.google.android.libraries.navigation.internal.tr.b> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f36921b = com.google.android.libraries.navigation.internal.wo.b.d("QuantumNavigationHeaderLayout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dd f36920a = da.b(new by() { // from class: com.google.android.libraries.navigation.internal.tv.g
        @Override // com.google.android.libraries.navigation.internal.mk.by
        public final Object a(cs csVar, Context context) {
            dd ddVar = k.f36920a;
            return Boolean.valueOf(bg.i(context));
        }
    });

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        com.google.android.libraries.navigation.internal.mp.w wVarK = com.google.android.libraries.navigation.internal.mk.ah.K(0);
        com.google.android.libraries.navigation.internal.mp.w wVarAe = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarS = com.google.android.libraries.navigation.internal.mk.ah.S(-2);
        Boolean bool = Boolean.FALSE;
        com.google.android.libraries.navigation.internal.mp.w wVarT = com.google.android.libraries.navigation.internal.mk.ah.t(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarU = com.google.android.libraries.navigation.internal.mk.ah.u(bool);
        com.google.android.libraries.navigation.internal.mp.w wVarI = com.google.android.libraries.navigation.internal.mk.ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.d.f23781n));
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr = {com.google.android.libraries.navigation.internal.mk.ah.M(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.e
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                dd ddVar = k.f36920a;
                return ((com.google.android.libraries.navigation.internal.tr.b) csVar).d();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        })};
        com.google.android.libraries.navigation.internal.mp.w wVarI2 = com.google.android.libraries.navigation.internal.mk.ah.I(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.d.A));
        com.google.android.libraries.navigation.internal.mp.w wVarQ = com.google.android.libraries.navigation.internal.mk.ah.Q(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.d
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((Boolean) k.f36920a.a((com.google.android.libraries.navigation.internal.tr.b) csVar)).booleanValue() ? new com.google.android.libraries.navigation.internal.mu.o(bg.f36895a, com.google.android.libraries.navigation.internal.mu.a.g(51)) : new com.google.android.libraries.navigation.internal.mu.o(bg.f36896b, com.google.android.libraries.navigation.internal.mu.a.g(3));
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        });
        com.google.android.libraries.navigation.internal.mp.w wVarAe2 = com.google.android.libraries.navigation.internal.mk.ah.ae(-1);
        com.google.android.libraries.navigation.internal.mp.w wVarK2 = com.google.android.libraries.navigation.internal.mk.ah.K(2);
        bg bgVar = new bg();
        com.google.android.libraries.navigation.internal.ah.c cVar = com.google.android.libraries.navigation.internal.ah.c.ARROW_PAGER_ADAPTER;
        cx cxVar = ArrowViewPager.f2364a;
        com.google.android.libraries.navigation.internal.mp.e eVar = new com.google.android.libraries.navigation.internal.mp.e(SwipeableHeaderView.class, wVarI2, wVarQ, wVarAe2, wVarK2, ch.f(cVar, bgVar, cxVar), new com.google.android.libraries.navigation.internal.mp.ac(com.google.android.libraries.navigation.internal.ah.c.ARROW_PAGER_ITEMS, new dd() { // from class: com.google.android.libraries.navigation.internal.tv.h
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.b) csVar).g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, cxVar), new com.google.android.libraries.navigation.internal.mp.ac(com.google.android.libraries.navigation.internal.ah.c.ARROW_PAGER_CURRENT_ITEM, new dd() { // from class: com.google.android.libraries.navigation.internal.tv.i
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.b) csVar).c();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, cxVar), ch.f(com.google.android.libraries.navigation.internal.ah.c.ARROWS_VISIBLE, bool, cxVar), new com.google.android.libraries.navigation.internal.mp.ac(com.google.android.libraries.navigation.internal.ah.c.ON_PAGE_SELECTED_LISTENER, new dd() { // from class: com.google.android.libraries.navigation.internal.tv.j
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.b) csVar).b();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, cxVar), ch.b(com.google.android.libraries.navigation.internal.mk.aq.a(), SwipeableHeaderView.h(400L), SwipeableHeaderView.h(200L)));
        eVar.e(mVarArr);
        com.google.android.libraries.navigation.internal.mp.e eVar2 = new com.google.android.libraries.navigation.internal.mp.e(LinearLayout.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.ae(-2), com.google.android.libraries.navigation.internal.mk.ah.an(1), com.google.android.libraries.navigation.internal.mk.ah.F(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.a
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                dd ddVar = k.f36920a;
                return Boolean.valueOf(!((com.google.android.libraries.navigation.internal.tr.b) csVar).d().booleanValue());
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), new com.google.android.libraries.navigation.internal.mp.e(TextView.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.Q(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.f
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((Boolean) k.f36920a.a((com.google.android.libraries.navigation.internal.tr.b) csVar)).booleanValue() ? bg.f36895a : bg.f36897c;
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.H(17), com.google.android.libraries.navigation.internal.mk.ah.s(Boolean.TRUE), com.google.android.libraries.navigation.internal.mk.ah.p(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.b
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                dd ddVar = k.f36920a;
                return ((com.google.android.libraries.navigation.internal.tr.b) csVar).e().booleanValue() ? com.google.android.libraries.navigation.internal.y.a.j() : com.google.android.libraries.navigation.internal.y.a.i();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aJ(new dd() { // from class: com.google.android.libraries.navigation.internal.tv.c
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                return ((com.google.android.libraries.navigation.internal.tr.b) csVar).f();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }), com.google.android.libraries.navigation.internal.mk.ah.aQ(com.google.android.libraries.navigation.internal.mu.a.i(27)), com.google.android.libraries.navigation.internal.mk.ah.aO(com.google.android.libraries.navigation.internal.y.a.r()), com.google.android.libraries.navigation.internal.mk.ah.aT(new com.google.android.libraries.navigation.internal.mu.bg(com.google.android.libraries.navigation.internal.mk.ad.f28710a))), new com.google.android.libraries.navigation.internal.mp.e(View.class, com.google.android.libraries.navigation.internal.mk.ah.ae(-1), com.google.android.libraries.navigation.internal.mk.ah.R(com.google.android.libraries.navigation.internal.mu.a.g(3)), com.google.android.libraries.navigation.internal.mk.ah.o(Integer.valueOf(com.google.android.libraries.navigation.internal.ef.c.f23765x))));
        eVar2.e(new com.google.android.libraries.navigation.internal.mp.m[0]);
        return new com.google.android.libraries.navigation.internal.mp.e(FrameLayout.class, wVarK, wVarAe, wVarS, wVarT, wVarU, wVarI, eVar, eVar2);
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f36921b;
    }
}
