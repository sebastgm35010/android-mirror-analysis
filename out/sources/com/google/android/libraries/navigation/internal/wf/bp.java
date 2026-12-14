package com.google.android.libraries.navigation.internal.wf;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.libraries.geo.mapcore.internal.ui.CompassButtonView;
import com.google.android.libraries.navigation.CustomControlPosition;
import com.google.android.libraries.navigation.NavigationView;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class bp implements com.google.android.libraries.navigation.internal.tg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mk.ax f38325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NavigationView f38326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rk.j f38327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f38328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f38329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f38330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewGroup f38331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewGroup f38332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CompassButtonView f38333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f38334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dq f38335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ua.d f38336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.sx.d f38337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.mk.cq f38338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.mk.cq f38339p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.mk.cq f38340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mk.at f38341r = new com.google.android.libraries.navigation.internal.mk.at();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jc.i f38342s;

    public bp(Context context, com.google.android.libraries.navigation.internal.mk.ax axVar, NavigationView navigationView, com.google.android.libraries.navigation.internal.rk.j jVar, com.google.android.libraries.navigation.internal.jc.i iVar) {
        this.f38324a = context;
        this.f38325b = axVar;
        this.f38326c = navigationView;
        this.f38327d = jVar;
        this.f38342s = iVar;
    }

    private final boolean i() {
        return this.f38324a.getResources().getConfiguration().orientation == 2;
    }

    @Override // com.google.android.libraries.navigation.internal.q.a
    public final Point a() {
        com.google.android.libraries.navigation.internal.oj.t tVarB = this.f38327d.b();
        return tVarB == null ? new Point(1, 1) : new Point(tVarB.q(), tVarB.p());
    }

    @Override // com.google.android.libraries.navigation.internal.tg.a
    public final void b() {
        if (this.f38337n == null) {
            return;
        }
        this.f38335l.V(false);
        h(null);
    }

    @Override // com.google.android.libraries.navigation.internal.tg.a
    public final void c() {
        com.google.android.libraries.navigation.internal.mk.cy.a(this.f38335l);
    }

    @Override // com.google.android.libraries.navigation.internal.tg.a
    public final boolean d() {
        return this.f38335l.B().booleanValue();
    }

    public final Rect e() {
        int iIntValue;
        int iIntValue2;
        com.google.android.libraries.navigation.internal.oj.t tVarB = this.f38327d.b();
        if (tVarB == null) {
            return new Rect(0, 0, 1, 1);
        }
        int dimensionPixelOffset = this.f38324a.getResources().getDimensionPixelOffset(com.google.android.libraries.navigation.internal.f.c.f24228d);
        int iQ = tVarB.q();
        int iP = tVarB.p();
        if (com.google.android.libraries.navigation.internal.ka.c.b(this.f38338o.a())) {
            iIntValue = this.f38335l.w().intValue();
            iIntValue2 = this.f38335l.x().intValue();
        } else {
            iIntValue = this.f38335l.x().intValue();
            iIntValue2 = this.f38335l.w().intValue();
        }
        Rect rect = new Rect(iIntValue, this.f38335l.y().intValue(), iQ - iIntValue2, iP - this.f38335l.v().intValue());
        if (this.f38328e.isShown()) {
            rect.top = Math.max(rect.top, this.f38328e.getBottom());
            if (i()) {
                if (com.google.android.libraries.navigation.internal.ka.c.b(this.f38338o.a())) {
                    rect.right = Math.min(rect.right, iQ - this.f38328e.getMeasuredWidth());
                } else {
                    rect.left = Math.max(rect.left, this.f38328e.getMeasuredWidth());
                }
            }
        }
        if (!i() && this.f38329f.isShown() && this.f38329f.getTop() != 0) {
            rect.bottom = Math.min(rect.bottom, this.f38329f.getTop());
        }
        if (!i() && this.f38330g.isShown() && this.f38330g.getTop() != 0) {
            rect.bottom = Math.min(rect.bottom, this.f38330g.getTop());
        }
        if (this.f38339p != null && this.f38331h.getTop() != 0) {
            rect.bottom = Math.min(rect.bottom, this.f38331h.getTop());
        }
        rect.inset(dimensionPixelOffset, dimensionPixelOffset);
        return rect;
    }

    public final void f(dq dqVar) {
        this.f38335l = dqVar;
        if (this.f38328e != null && dqVar.f() != null) {
            this.f38328e.post(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wf.bi
                @Override // java.lang.Runnable
                public final void run() {
                    bp bpVar = this.f38312a;
                    bpVar.f38335l.f().m(bpVar.f38328e.getMeasuredHeight());
                }
            });
        }
        this.f38338o.c(this.f38335l);
        this.f38341r.a(this.f38335l);
    }

    public final void g(View view, final CustomControlPosition customControlPosition) {
        com.google.android.libraries.navigation.internal.mk.cc ccVar;
        if (view != null && view.getParent() != null) {
            com.google.android.libraries.navigation.internal.hp.m.b("Error: Custom control already has a parent view.");
            return;
        }
        CustomControlPosition customControlPosition2 = CustomControlPosition.BOTTOM_START_BELOW;
        int iOrdinal = customControlPosition.ordinal();
        final int i7 = 1;
        if (iOrdinal == 0) {
            ccVar = di.f38358k;
        } else if (iOrdinal == 1) {
            ccVar = di.f38359l;
        } else if (iOrdinal != 2) {
            ccVar = iOrdinal != 3 ? null : di.f38360m;
        } else {
            if (i()) {
                return;
            }
            ccVar = di.f38362o;
            i7 = -1;
        }
        this.f38325b.d();
        final ViewGroup viewGroup = (ViewGroup) com.google.android.libraries.navigation.internal.mk.be.a(this.f38338o.a(), ccVar);
        if (viewGroup == null) {
            return;
        }
        if (view == null) {
            if (customControlPosition == CustomControlPosition.FOOTER) {
                com.google.android.libraries.navigation.internal.ya.ar.q(this.f38335l);
                this.f38335l.K(0);
            }
            viewGroup.animate().setInterpolator(com.google.android.libraries.navigation.internal.j.a.f26773a).setDuration(330L).translationY(i7 * (viewGroup.getMeasuredHeight() + this.f38328e.getMeasuredHeight())).setListener(new bn(this, viewGroup, customControlPosition)).start();
            return;
        }
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        if (customControlPosition == CustomControlPosition.SECONDARY_HEADER) {
            com.google.android.libraries.navigation.internal.ya.ar.q(this.f38335l);
            this.f38335l.D(Boolean.TRUE);
        }
        if (viewGroup.getVisibility() != 0) {
            return;
        }
        viewGroup.setVisibility(4);
        viewGroup.post(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wf.bj
            @Override // java.lang.Runnable
            public final void run() {
                CustomControlPosition customControlPosition3 = customControlPosition;
                ViewGroup viewGroup2 = viewGroup;
                if (customControlPosition3 == CustomControlPosition.FOOTER) {
                    this.f38313a.f38335l.K(viewGroup2.getMeasuredHeight());
                }
                viewGroup2.setTranslationY(i7 * viewGroup2.getMeasuredHeight());
                viewGroup2.animate().setStartDelay(500L).setInterpolator(com.google.android.libraries.navigation.internal.j.a.f26773a).setDuration(330L).translationY(0.0f).setListener(new bm(viewGroup2)).start();
            }
        });
    }

    public final void h(com.google.android.libraries.navigation.internal.sx.d dVar) {
        com.google.android.libraries.navigation.internal.mk.cq cqVar = this.f38340q;
        if (cqVar != null) {
            cqVar.e();
            this.f38340q = null;
            this.f38332i.removeAllViews();
        }
        if (dVar != null) {
            com.google.android.libraries.navigation.internal.mk.cq cqVarC = this.f38325b.l().c(new com.google.android.libraries.navigation.internal.ja.g(com.google.android.libraries.navigation.internal.adz.m.f15961o), this.f38332i);
            this.f38340q = cqVarC;
            bl blVar = new bl(this, ((com.google.android.libraries.navigation.internal.sx.b) dVar).f36216a);
            com.google.android.libraries.navigation.internal.jc.i iVar = this.f38342s;
            Context context = this.f38324a;
            com.google.android.libraries.navigation.internal.hw.c cVar = (com.google.android.libraries.navigation.internal.hw.c) iVar.f26818a.a();
            cVar.getClass();
            com.google.android.libraries.navigation.internal.aei.a aVar = (com.google.android.libraries.navigation.internal.aei.a) iVar.f26819b.a();
            aVar.getClass();
            com.google.android.libraries.navigation.internal.aei.a aVar2 = (com.google.android.libraries.navigation.internal.aei.a) iVar.f26820c.a();
            aVar2.getClass();
            com.google.android.libraries.navigation.internal.aei.a aVar3 = (com.google.android.libraries.navigation.internal.aei.a) iVar.f26821d.a();
            aVar3.getClass();
            ((com.google.android.libraries.navigation.internal.jp.n) iVar.f26822e.a()).getClass();
            com.google.android.libraries.navigation.internal.jp.h hVar = (com.google.android.libraries.navigation.internal.jp.h) iVar.f26823f.a();
            hVar.getClass();
            com.google.android.libraries.navigation.internal.qh.h hVar2 = (com.google.android.libraries.navigation.internal.qh.h) iVar.f26824g.a();
            hVar2.getClass();
            com.google.android.libraries.navigation.internal.he.b bVar = (com.google.android.libraries.navigation.internal.he.b) iVar.f26825h.a();
            bVar.getClass();
            com.google.android.libraries.navigation.internal.he.f fVar = (com.google.android.libraries.navigation.internal.he.f) iVar.f26826i.a();
            fVar.getClass();
            com.google.android.libraries.navigation.internal.mk.at atVar = (com.google.android.libraries.navigation.internal.mk.at) iVar.f26827j.a();
            atVar.getClass();
            Executor executor = (Executor) iVar.f26828k.a();
            executor.getClass();
            com.google.android.libraries.navigation.internal.gk.d dVar2 = (com.google.android.libraries.navigation.internal.gk.d) iVar.f26829l.a();
            dVar2.getClass();
            com.google.android.libraries.navigation.internal.ek.a aVar4 = (com.google.android.libraries.navigation.internal.ek.a) iVar.f26830m.a();
            com.google.android.libraries.navigation.internal.jh.a aVar5 = (com.google.android.libraries.navigation.internal.jh.a) iVar.f26831n.a();
            com.google.android.libraries.navigation.internal.ek.b bVar2 = (com.google.android.libraries.navigation.internal.ek.b) iVar.f26832o.a();
            context.getClass();
            cqVarC.c(new com.google.android.libraries.navigation.internal.jc.h(cVar, aVar, aVar2, aVar3, hVar, hVar2, bVar, fVar, atVar, executor, dVar2, aVar4, aVar5, bVar2, blVar, context, dVar));
        }
        this.f38337n = dVar;
    }
}
