package com.google.android.libraries.navigation.internal.ry;

import com.google.android.libraries.geo.navcore.guidance.impl.w;
import com.google.android.libraries.navigation.internal.au.k;
import com.google.android.libraries.navigation.internal.bs.ar;
import com.google.android.libraries.navigation.internal.di.o;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.rw.i;
import com.google.android.libraries.navigation.internal.rw.p;
import com.google.android.libraries.navigation.internal.sa.as;
import com.google.android.libraries.navigation.internal.sa.aw;
import com.google.android.libraries.navigation.internal.sa.n;
import com.google.android.libraries.navigation.internal.sn.e;
import com.google.android.libraries.navigation.internal.sn.f;
import com.google.android.libraries.navigation.internal.yc.fv;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f34836a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final as f34837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f34838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final aw f34839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f34840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f34841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n f34842g;

    public b(com.google.android.libraries.navigation.internal.ir.e eVar, w wVar, n nVar, as asVar, k kVar, aw awVar) {
        this.f34840e = eVar;
        this.f34841f = wVar;
        this.f34842g = nVar;
        this.f34837b = asVar;
        this.f34838c = kVar;
        this.f34839d = awVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        fv fvVar = new fv();
        ap apVar = ap.NAVIGATION_INTERNAL;
        fvVar.b(com.google.android.libraries.navigation.internal.dd.d.class, new d(0, com.google.android.libraries.navigation.internal.dd.d.class, this, apVar));
        fvVar.b(p.class, new d(1, p.class, this, apVar));
        fvVar.b(i.class, new d(2, i.class, this, apVar));
        this.f34840e.c(this, fvVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        this.f34840e.e(this);
    }

    @Override // com.google.android.libraries.navigation.internal.ry.a
    public final void c(o oVar) {
        ap.NAVIGATION_INTERNAL.f();
        e eVar = this.f34836a;
        eVar.f35849a = oVar;
        eVar.a(oVar);
        f();
    }

    @Override // com.google.android.libraries.navigation.internal.ry.a
    public final void d(com.google.android.libraries.navigation.internal.rz.d dVar) {
        this.f34842g.c();
        this.f34836a.f35857e = dVar.a();
        this.f34836a.f35851c = true;
        f();
        this.f34840e.a(new com.google.android.libraries.navigation.internal.rv.a(dVar));
    }

    @Override // com.google.android.libraries.navigation.internal.ry.a
    public final ar e() {
        return ar.f20925a;
    }

    public final void f() {
        this.f34841f.b(new f(this.f34836a));
    }
}
