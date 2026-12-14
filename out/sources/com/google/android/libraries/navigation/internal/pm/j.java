package com.google.android.libraries.navigation.internal.pm;

import android.view.View;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.mapcore.renderer.bg;
import com.google.android.libraries.navigation.internal.nu.y;
import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.ov.l;
import com.google.android.libraries.navigation.internal.ov.n;
import com.google.android.libraries.navigation.internal.ov.o;
import com.google.android.libraries.navigation.internal.ov.u;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.android.libraries.navigation.internal.og.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f32162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f32163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f32164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pu.a f32165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f32166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32167f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ov.j f32168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ov.k f32169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f32170i;

    public j(bg bgVar, t tVar, y yVar, com.google.android.libraries.navigation.internal.ov.j jVar, com.google.android.libraries.navigation.internal.ov.k kVar) {
        View viewA = bgVar.a();
        this.f32162a = viewA;
        this.f32170i = tVar;
        this.f32166e = yVar;
        this.f32168g = jVar;
        this.f32169h = kVar;
        n nVar = new n(jVar, bgVar.a());
        this.f32163b = nVar;
        viewA.setClickable(true);
        f fVar = new f(this, nVar);
        viewA.setOnTouchListener(new g(fVar));
        viewA.setOnHoverListener(new i(this, fVar));
    }

    private final z n(float f7, float f8) {
        z zVarJ = com.google.android.libraries.navigation.internal.oj.j.j(new t(this.f32170i), f7, f8, new float[8]);
        ar.q(zVarJ);
        return zVarJ;
    }

    @Override // com.google.android.libraries.navigation.internal.og.a
    public final u a() {
        return this.f32168g.y();
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final int b() {
        return this.f32162a.getHeight();
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final int c() {
        return this.f32162a.getWidth();
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final void d() {
        l lVar = this.f32164c;
        if (lVar != null) {
            lVar.g(o.FIRST_FINGER_DOWN, this.f32169h);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final void e() {
        l lVar = this.f32164c;
        if (lVar != null) {
            lVar.g(o.LAST_FINGER_UP, this.f32169h);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final void f(float f7, float f8) {
        l lVar = this.f32164c;
        if (lVar != null) {
            lVar.b(this.f32166e, com.google.android.libraries.geo.mapcore.api.model.h.a(n(f7, f8)), this.f32169h);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final void g(float f7, float f8) {
        l lVar = this.f32164c;
        if (lVar != null) {
            lVar.c(this.f32166e, com.google.android.libraries.geo.mapcore.api.model.h.a(n(f7, f8)), this.f32169h);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final void h() {
        l lVar = this.f32164c;
        if (lVar != null) {
            lVar.g(o.FINGER_ACTION_CANCEL, this.f32169h);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final void i(float f7, float f8) {
        l lVar = this.f32164c;
        if (lVar != null) {
            com.google.android.libraries.geo.mapcore.api.model.h.a(n(f7, f8));
            lVar.d(this.f32169h);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final void j(float f7, float f8) {
        l lVar = this.f32164c;
        if (lVar != null) {
            lVar.a(this.f32166e, com.google.android.libraries.geo.mapcore.api.model.h.a(n(f7, f8)), this.f32169h);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final void k() {
        l lVar = this.f32164c;
        if (lVar != null) {
            this.f32162a.getParent().requestDisallowInterceptTouchEvent(true);
            lVar.e(this.f32169h);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ov.i
    public final void l(float f7, float f8, float f9, boolean z6) {
        l lVar = this.f32164c;
        if (lVar != null) {
            lVar.h(f7, z6, this.f32169h);
        }
    }

    public final void m() {
        com.google.android.libraries.navigation.internal.pu.a aVar;
        if (this.f32167f || (aVar = this.f32165d) == null) {
            return;
        }
        this.f32168g.o(aVar);
    }
}
