package com.google.android.libraries.navigation.internal.wi;

import com.google.android.libraries.navigation.internal.adn.i;
import com.google.android.libraries.navigation.internal.gs.o;
import com.google.android.libraries.navigation.internal.hi.n;
import com.google.android.libraries.navigation.internal.hi.s;
import com.google.android.libraries.navigation.internal.hi.y;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f38689a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f38691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f38692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f38693e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aem.b f38697i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f38694f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f38695g = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f38690b = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gs.e f38696h = new g(this);

    public h(com.google.android.libraries.navigation.internal.aem.b bVar, Executor executor, Executor executor2, com.google.android.libraries.navigation.internal.hi.d dVar) {
        this.f38697i = bVar;
        this.f38692d = executor;
        this.f38693e = executor2;
        this.f38689a = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wi.d
    public final b a() {
        synchronized (this) {
            try {
                b bVar = this.f38691c;
                if (bVar != null) {
                    return bVar;
                }
                com.google.android.libraries.navigation.internal.hi.d dVar = this.f38689a;
                n nVar = y.be;
                a aVar = null;
                if (dVar.v(nVar)) {
                    n nVar2 = y.bd;
                    if (dVar.v(nVar2)) {
                        s sVar = y.bf;
                        if (dVar.v(sVar)) {
                            aVar = new a(dVar.x(nVar, false), dVar.x(nVar2, false), dVar.b(sVar, 0L));
                        }
                    }
                }
                return aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.wi.d
    public final void b(c cVar) {
        c(cVar, this.f38693e);
    }

    @Override // com.google.android.libraries.navigation.internal.wi.d
    public final void c(c cVar, Executor executor) {
        synchronized (this) {
            if (cVar != null) {
                try {
                    this.f38694f.put(cVar, executor);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f38695g) {
                return;
            }
            b bVar = this.f38691c;
            if (bVar != null) {
                e(bVar);
            } else {
                this.f38695g = true;
                this.f38697i.a(i.f15420a, this.f38696h, this.f38692d);
            }
        }
    }

    public final void d(final o oVar) {
        synchronized (this) {
            try {
                for (final c cVar : this.f38694f.keySet()) {
                    ((Executor) this.f38694f.get(cVar)).execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wi.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            cVar.b();
                        }
                    });
                }
                this.f38694f.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(final b bVar) {
        synchronized (this) {
            try {
                for (final c cVar : this.f38694f.keySet()) {
                    ((Executor) this.f38694f.get(cVar)).execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wi.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            cVar.a(bVar);
                        }
                    });
                }
                this.f38694f.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
