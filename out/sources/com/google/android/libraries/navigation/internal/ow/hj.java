package com.google.android.libraries.navigation.internal.ow;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class hj {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f30876c = new a(com.google.android.libraries.geo.mapcore.internal.vector.gl.n.f4401b, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qh.h f30879d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f30883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.bl f30884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final gn f30885j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicInteger f30880e = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f30877a = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f30881f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30882g = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ze.bj f30878b = null;

    class a implements com.google.android.libraries.navigation.internal.qi.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.google.android.libraries.navigation.internal.ye.j f30886a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ow.hj$a");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.google.android.libraries.geo.mapcore.internal.vector.gl.n f30890e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final gn f30893h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f30887b = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private com.google.android.libraries.geo.mapcore.renderer.eh f30891f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f30892g = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicInteger f30888c = new AtomicInteger(1);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f30889d = false;

        public a(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar, gn gnVar) {
            this.f30890e = nVar;
            this.f30893h = gnVar;
        }

        @Override // com.google.android.libraries.navigation.internal.qi.g
        public final void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
            final Bitmap bitmapC;
            gn gnVar;
            if (!kVar.o() || (bitmapC = kVar.c()) == null || (gnVar = this.f30893h) == null) {
                return;
            }
            gnVar.c(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.hi
                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList arrayList;
                    hj.a aVar = this.f30874a;
                    Bitmap bitmap = bitmapC;
                    synchronized (aVar) {
                        aVar.f(new com.google.android.libraries.geo.mapcore.renderer.i(bitmap));
                        arrayList = new ArrayList(aVar.f30887b.size());
                        arrayList.addAll(aVar.f30887b);
                        aVar.f30887b.clear();
                    }
                    int size = arrayList.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((hh) arrayList.get(i7)).a();
                    }
                }
            });
            this.f30893h.b();
        }

        final synchronized com.google.android.libraries.geo.mapcore.renderer.eh b() {
            return this.f30891f;
        }

        final void c(com.google.android.libraries.navigation.internal.qh.h hVar, hh hhVar) {
            boolean z6;
            synchronized (this) {
                try {
                    int i7 = this.f30892g;
                    int i8 = i7 - 1;
                    if (i7 == 0) {
                        throw null;
                    }
                    z6 = true;
                    if (i8 != 0) {
                        if (i8 == 1) {
                            this.f30887b.add(hhVar);
                        } else if (i8 != 2) {
                        }
                        z6 = false;
                    } else {
                        com.google.android.libraries.navigation.internal.qi.k kVarB = hVar.b(this.f30890e.b(), "", this);
                        if (kVarB.o()) {
                            Bitmap bitmapC = kVarB.c();
                            if (bitmapC != null) {
                                f(new com.google.android.libraries.geo.mapcore.renderer.i(bitmapC));
                            }
                        } else {
                            this.f30892g = 2;
                            this.f30887b.add(hhVar);
                        }
                        z6 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z6) {
                hhVar.a();
            }
        }

        public final void d() {
            if (this.f30889d) {
                ((com.google.android.libraries.navigation.internal.ye.h) f30886a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 861)).p("Attempted to add a reference to a destroyed TextureNode");
            }
            this.f30888c.incrementAndGet();
        }

        final synchronized void e(com.google.android.libraries.navigation.internal.qh.h hVar, String str) {
            com.google.android.libraries.navigation.internal.qi.k kVarB = hVar.b(str, "", null);
            if (!kVarB.o() || kVarB.c() == null) {
                this.f30891f = null;
                this.f30892g = 1;
            }
        }

        final synchronized void f(com.google.android.libraries.geo.mapcore.renderer.h hVar) {
            this.f30892g = 3;
            com.google.android.libraries.geo.mapcore.renderer.ed edVarB = hVar.b();
            com.google.android.libraries.geo.mapcore.renderer.eh ehVar = new com.google.android.libraries.geo.mapcore.renderer.eh(this.f30890e.b(), 2, this.f30890e.a().f4405c ? 4 : 1);
            this.f30891f = ehVar;
            int i7 = ((com.google.android.libraries.geo.mapcore.renderer.g) edVarB).f5082a;
            int i8 = ((com.google.android.libraries.geo.mapcore.renderer.g) edVarB).f5083b;
            ehVar.d(new com.google.android.libraries.geo.mapcore.renderer.cp(hVar, i7, i8, i7, i8, this.f30890e.a().f4405c));
        }
    }

    public hj(gn gnVar, com.google.android.libraries.navigation.internal.qh.h hVar, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.ze.bl blVar) {
        this.f30885j = gnVar;
        this.f30879d = hVar;
        this.f30883h = bVar;
        this.f30884i = blVar;
    }

    private final synchronized a j(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar) {
        a aVar = (a) this.f30881f.get(nVar);
        if (aVar != null) {
            return aVar;
        }
        return f30876c;
    }

    final synchronized com.google.android.libraries.geo.mapcore.internal.vector.gl.n a(com.google.android.libraries.geo.mapcore.internal.vector.gl.o oVar, com.google.android.libraries.geo.mapcore.renderer.h hVar) {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.a aVar;
        aVar = new com.google.android.libraries.geo.mapcore.internal.vector.gl.a("ClientProvidedTexture_" + this.f30880e.getAndIncrement(), oVar);
        a aVar2 = new a(aVar, this.f30885j);
        aVar2.f(hVar);
        this.f30881f.put(aVar, aVar2);
        f();
        return aVar;
    }

    final synchronized com.google.android.libraries.geo.mapcore.internal.vector.gl.n b(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar, com.google.android.libraries.geo.mapcore.renderer.h hVar) {
        a aVarJ = j(nVar);
        if (aVarJ != f30876c) {
            aVarJ.d();
            return nVar;
        }
        com.google.android.libraries.geo.mapcore.internal.vector.gl.a aVar = new com.google.android.libraries.geo.mapcore.internal.vector.gl.a("ClientProvidedTexture_" + this.f30880e.getAndIncrement(), nVar.a());
        a aVar2 = new a(nVar, this.f30885j);
        aVar2.f(hVar);
        this.f30881f.put(nVar, aVar2);
        f();
        return aVar;
    }

    final synchronized com.google.android.libraries.geo.mapcore.renderer.eh c(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar) {
        return j(nVar).b();
    }

    final synchronized void d(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar) {
        if (j(nVar) == f30876c) {
            a aVar = new a(nVar, this.f30885j);
            this.f30881f.put(nVar, aVar);
            f();
            com.google.android.libraries.navigation.internal.qh.h hVar = this.f30879d;
            final gn gnVar = this.f30885j;
            Objects.requireNonNull(gnVar);
            aVar.c(hVar, new hh() { // from class: com.google.android.libraries.navigation.internal.ow.hf
                @Override // com.google.android.libraries.navigation.internal.ow.hh
                public final void a() {
                    gnVar.b();
                }
            });
        }
    }

    final synchronized void e(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar, hh hhVar) {
        try {
            a aVarJ = j(nVar);
            if (aVarJ == f30876c) {
                a aVar = new a(nVar, this.f30885j);
                this.f30881f.put(nVar, aVar);
                f();
                aVarJ = aVar;
            } else {
                aVarJ.d();
            }
            aVarJ.c(this.f30879d, hhVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    final void f() {
        com.google.android.libraries.navigation.internal.ze.bl blVar;
        if (!this.f30877a.compareAndSet(false, true) || (blVar = this.f30884i) == null) {
            return;
        }
        this.f30878b = blVar.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.hg
            @Override // java.lang.Runnable
            public final void run() {
                hj hjVar = this.f30873a;
                hjVar.g();
                hjVar.f30877a.set(false);
            }
        }, 1L, TimeUnit.MINUTES);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g() {
        com.google.android.libraries.navigation.internal.yc.er erVarO;
        com.google.android.libraries.geo.mapcore.renderer.cp cpVar;
        synchronized (this) {
            erVarO = com.google.android.libraries.navigation.internal.yc.er.o(this.f30881f.values());
        }
        int size = erVarO.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            a aVar = (a) erVarO.get(i8);
            if (aVar != null && !aVar.f30889d) {
                synchronized (aVar) {
                    try {
                        com.google.android.libraries.geo.mapcore.renderer.eh ehVarB = aVar.b();
                        if (ehVarB != null && (cpVar = ehVarB.f5034b) != null) {
                            i7 += cpVar.f4801f * cpVar.f4802g * 4;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (i7 > this.f30882g) {
            this.f30882g = i7;
            this.f30883h.e(com.google.android.libraries.navigation.internal.kd.q.ax, i7);
        }
    }

    final synchronized void h(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar) {
        a aVarJ = j(nVar);
        if (aVarJ != f30876c) {
            aVarJ.e(this.f30879d, nVar.b());
        }
    }

    final synchronized boolean i(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar) {
        try {
            a aVarJ = j(nVar);
            if (aVarJ == f30876c) {
                return true;
            }
            if (aVarJ.f30889d) {
                ((com.google.android.libraries.navigation.internal.ye.h) a.f30886a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 863)).p("Attempted to release to a destroyed TextureNode");
            }
            if (aVarJ.f30888c.decrementAndGet() != 0) {
                return false;
            }
            aVarJ.f30889d = true;
            this.f30881f.remove(nVar);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
