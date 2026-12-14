package com.google.android.libraries.navigation.internal.ub;

import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.ax;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.ac;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f37304h = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ub.l");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bn f37305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public al f37308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37309e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37310f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nd.b f37311g = new com.google.android.libraries.navigation.internal.nd.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.f f37312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j f37313j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Executor f37314k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f37315l;

    public l(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rc.f fVar, Executor executor) {
        ar.q(eVar);
        this.f37315l = eVar;
        this.f37312i = fVar;
        this.f37314k = executor;
        this.f37313j = new j(this);
    }

    public static int a(int i7, bm.a aVar) {
        return (i7 > 0 && aVar != bm.a.KILOMETERS) ? Math.round(i7 * 0.62137f) : i7;
    }

    public final synchronized void b(k kVar) {
        com.google.android.libraries.navigation.internal.nd.b bVar = this.f37311g;
        int iA = bVar.a();
        bVar.b(kVar, ac.INSTANCE);
        if (iA <= 0) {
            com.google.android.libraries.navigation.internal.ir.e eVar = this.f37315l;
            fv fvVar = new fv();
            fvVar.b(com.google.android.libraries.navigation.internal.di.p.class, new m(com.google.android.libraries.navigation.internal.di.p.class, this, ap.UI_THREAD));
            eVar.c(this, fvVar.a());
            this.f37312i.c(this.f37313j, this.f37314k);
        }
    }

    public final synchronized void c(k kVar) {
        com.google.android.libraries.navigation.internal.nd.b bVar = this.f37311g;
        int iA = bVar.a();
        bVar.e(kVar);
        int iA2 = this.f37311g.a();
        if (iA <= 0 || iA2 != 0) {
            return;
        }
        this.f37315l.e(this);
        this.f37312i.d(this.f37313j);
        this.f37307c = -1;
        this.f37305a = null;
        this.f37306b = -1;
    }

    public final void d(final bm.a aVar) {
        this.f37307c = -1;
        this.f37311g.d(new ax() { // from class: com.google.android.libraries.navigation.internal.ub.g
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                ((k) obj).f(-1, aVar);
            }
        });
    }

    public final void e() {
        this.f37311g.d(new c());
    }

    public final void f(final boolean z6) {
        this.f37311g.d(new ax() { // from class: com.google.android.libraries.navigation.internal.ub.h
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                ((k) obj).e(z6 ? 3 : 2);
            }
        });
    }
}
