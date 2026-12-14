package com.google.android.libraries.navigation.internal.wm;

import android.content.Context;
import android.view.View;
import com.google.android.libraries.navigation.internal.adz.i;
import com.google.android.libraries.navigation.internal.ef.h;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.ub.q;
import com.google.android.libraries.navigation.internal.wf.bh;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.u;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.google.android.libraries.navigation.internal.ak.a implements com.google.android.libraries.navigation.internal.wl.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final j f38713d = j.e("com.google.android.libraries.navigation.internal.wm.d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final at f38714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.em.b f38715c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f38716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f38717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f38718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f38719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AtomicBoolean f38720i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicReference f38721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t f38722k;

    public interface a {
    }

    public d(Context context, com.google.android.libraries.navigation.internal.ir.e eVar, at atVar, a aVar, com.google.android.libraries.navigation.internal.uk.e eVar2, com.google.android.libraries.navigation.internal.em.b bVar, Executor executor) {
        super(context, com.google.android.libraries.navigation.internal.ak.a.EnumC0109a.FIXED, com.google.android.libraries.navigation.internal.am.b.a.f20289b, com.google.android.libraries.navigation.internal.aj.e.b(com.google.android.libraries.navigation.internal.ef.c.f23761t, com.google.android.libraries.navigation.internal.ef.c.f23762u), context.getString(h.W), ab.c(i.f15883n), true, View.generateViewId(), context.getResources().getConfiguration().smallestScreenWidthDp <= 360 ? com.google.android.libraries.navigation.internal.ak.a.b.MEDIUM : com.google.android.libraries.navigation.internal.ak.a.b.FULL);
        this.f38719h = new AtomicBoolean(true);
        this.f38720i = new AtomicBoolean(false);
        this.f38721j = new AtomicReference(e.UNREGISTERED);
        this.f38722k = new c(this);
        this.f38716e = eVar;
        this.f38717f = aVar;
        this.f38720i = new AtomicBoolean(eVar2.f37568b);
        this.f38714b = atVar;
        this.f38715c = bVar;
        this.f38718g = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.ak.a
    public void n(boolean z6) {
        if (u() != z6) {
            super.n(z6);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.am.b
    public cs.a v(com.google.android.libraries.navigation.internal.jp.e eVar) {
        boolean z6 = this.f38720i.get();
        bh bhVar = ((u) this.f38717f).f42833a;
        com.google.android.libraries.navigation.internal.ir.e eVar2 = bhVar.f38309b;
        q qVar = bhVar.f38310c;
        int i7 = qVar.f37344z;
        int i8 = qVar.f37327i;
        eVar2.a(new com.google.android.libraries.navigation.internal.rx.b(com.google.android.libraries.navigation.internal.ya.a.f39427a, z6, new com.google.android.libraries.navigation.internal.rl.i(i8 == -1 ? null : Integer.valueOf(i8), qVar.f37325g, i7 == 3)));
        return cs.a.f28838a;
    }

    public void w(com.google.android.libraries.navigation.internal.ul.d dVar) {
        boolean zC = dVar.c();
        if (this.f38720i.compareAndSet(!zC, zC)) {
            boolean z6 = this.f38720i.get();
            if (this.f38719h.compareAndSet(z6, !z6)) {
                this.f38714b.a(this);
            }
        }
    }

    public void x() {
        try {
            if (com.google.android.libraries.navigation.internal.wm.a.a(this.f38721j, e.UNREGISTERED, e.REGISTERED)) {
                com.google.android.libraries.navigation.internal.ir.e eVar = this.f38716e;
                fv fvVar = new fv();
                fvVar.b(com.google.android.libraries.navigation.internal.ul.d.class, new f(com.google.android.libraries.navigation.internal.ul.d.class, this, ap.DANGEROUS_PUBLISHER_THREAD));
                eVar.c(this, fvVar.a());
                this.f38715c.a().g(this.f38722k, this.f38718g);
            }
        } catch (IllegalArgumentException | SecurityException e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f38713d.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1949)).p("Failed to register ReportIncidentFabViewModelImpl");
        }
        z();
    }

    public void y() {
        try {
            if (com.google.android.libraries.navigation.internal.wm.a.a(this.f38721j, e.REGISTERED, e.UNREGISTERED)) {
                this.f38716e.e(this);
                this.f38715c.a().h(this.f38722k);
            }
        } catch (IllegalArgumentException e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f38713d.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1950)).p("Failed to unregister ReportIncidentFabViewModelImpl");
        }
    }

    public final void z() {
        this.f38718g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wm.b
            @Override // java.lang.Runnable
            public final void run() {
                d dVar = this.f38711a;
                dVar.o(dVar.f38715c.c() ? com.google.android.libraries.navigation.internal.am.b.a.f20290c : com.google.android.libraries.navigation.internal.am.b.a.f20289b);
                dVar.f38714b.a(dVar);
            }
        });
    }
}
