package com.google.android.libraries.geo.navcore.guidance.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.android.libraries.navigation.internal.rc.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.rc.m f5278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.rc.b f5279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ut.d f5280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f5281d;

    public e(Executor executor) {
        com.google.android.libraries.navigation.internal.rc.m mVar = com.google.android.libraries.navigation.internal.rc.m.OFF;
        this.f5278a = mVar;
        this.f5279b = com.google.android.libraries.navigation.internal.rc.b.b(mVar, null, null);
        this.f5280c = new com.google.android.libraries.navigation.internal.ut.d();
        this.f5281d = executor;
    }

    private final void g(final com.google.android.libraries.navigation.internal.rc.b bVar) {
        this.f5281d.execute(new Runnable() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.d
            @Override // java.lang.Runnable
            public final void run() {
                e eVar = this.f5276a;
                final com.google.android.libraries.navigation.internal.rc.b bVar2 = bVar;
                com.google.android.libraries.navigation.internal.rc.m mVar = eVar.f5278a;
                final com.google.android.libraries.navigation.internal.rc.m mVar2 = ((com.google.android.libraries.navigation.internal.rc.h) bVar2).f33975a;
                if (mVar2 != mVar) {
                    final com.google.android.libraries.navigation.internal.rc.m mVar3 = eVar.f5278a;
                    eVar.f5278a = mVar2;
                    eVar.f5280c.a(new com.google.android.libraries.navigation.internal.ya.ax() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.c
                        @Override // com.google.android.libraries.navigation.internal.ya.ax
                        public final void a(Object obj) {
                            com.google.android.libraries.navigation.internal.rc.e eVar2 = (com.google.android.libraries.navigation.internal.rc.e) obj;
                            if (eVar2 instanceof com.google.android.libraries.navigation.internal.rc.c) {
                                com.google.android.libraries.navigation.internal.rc.c cVar = (com.google.android.libraries.navigation.internal.rc.c) eVar2;
                                cVar.i(mVar3, mVar2);
                            }
                        }
                    });
                }
                if (eVar.f5279b.equals(bVar2)) {
                    return;
                }
                eVar.f5279b = bVar2;
                eVar.f5280c.a(new com.google.android.libraries.navigation.internal.ya.ax() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.b
                    @Override // com.google.android.libraries.navigation.internal.ya.ax
                    public final void a(Object obj) {
                        com.google.android.libraries.navigation.internal.rc.e eVar2 = (com.google.android.libraries.navigation.internal.rc.e) obj;
                        if (eVar2 instanceof com.google.android.libraries.navigation.internal.rc.d) {
                            ((com.google.android.libraries.navigation.internal.rc.d) eVar2).a(bVar2);
                        }
                    }
                });
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.rc.f
    public final com.google.android.libraries.navigation.internal.rc.b a() {
        return this.f5279b;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.f
    public final com.google.android.libraries.navigation.internal.rc.m b() {
        return this.f5278a;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.f
    public final void c(com.google.android.libraries.navigation.internal.rc.e eVar, Executor executor) {
        this.f5280c.c(eVar, executor);
    }

    @Override // com.google.android.libraries.navigation.internal.rc.f
    public final void d(com.google.android.libraries.navigation.internal.rc.e eVar) {
        this.f5280c.b(eVar);
    }

    @Override // com.google.android.libraries.navigation.internal.rc.f
    public final /* synthetic */ boolean e() {
        return this.f5278a != com.google.android.libraries.navigation.internal.rc.m.OFF;
    }

    public final void f(com.google.android.libraries.navigation.internal.rc.b bVar) {
        com.google.android.libraries.navigation.internal.rc.h hVar = (com.google.android.libraries.navigation.internal.rc.h) bVar;
        com.google.android.libraries.navigation.internal.sn.h hVar2 = hVar.f33976b;
        if (hVar2 != null) {
            g(com.google.android.libraries.navigation.internal.rc.b.b(com.google.android.libraries.navigation.internal.rc.m.GUIDING, hVar2, null));
            return;
        }
        com.google.android.libraries.navigation.internal.sn.f fVar = hVar.f33977c;
        if (fVar != null) {
            g(com.google.android.libraries.navigation.internal.rc.b.b(com.google.android.libraries.navigation.internal.rc.m.CRUISING, null, fVar));
        } else {
            g(com.google.android.libraries.navigation.internal.rc.b.b(com.google.android.libraries.navigation.internal.rc.m.OFF, null, null));
        }
    }
}
