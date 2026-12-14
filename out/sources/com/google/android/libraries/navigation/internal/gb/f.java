package com.google.android.libraries.navigation.internal.gb;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.SystemClock;
import com.google.android.libraries.navigation.internal.yc.hu;
import com.google.android.libraries.navigation.internal.yc.ij;
import com.google.android.libraries.navigation.internal.ye.an;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class f implements p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24640g = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gb.f");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runtime f24641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wa.c f24642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.a f24643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f24646f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ConcurrentMap f24647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f24648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ComponentCallbacks2 f24649j;

    public f(Context context, com.google.android.libraries.navigation.internal.wa.c cVar, com.google.android.libraries.navigation.internal.kc.a aVar) {
        Runtime runtime = Runtime.getRuntime();
        hu huVar = new hu();
        huVar.g(ij.WEAK);
        this.f24647h = huVar.f();
        this.f24648i = new AtomicBoolean(false);
        this.f24644d = -1L;
        this.f24645e = false;
        c cVar2 = new c(this);
        this.f24649j = cVar2;
        this.f24646f = new d(this);
        this.f24641a = runtime;
        if (runtime.maxMemory() < 16777216) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(an.FULL)).F(464)).r("Device has lower than minimum required amount of RAM: %d", runtime.maxMemory());
        }
        this.f24642b = cVar;
        this.f24643c = aVar;
        context.registerComponentCallbacks(cVar2);
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final String a() {
        return null;
    }

    public final void b(e eVar) {
        h(eVar.f24639i);
    }

    public final void c(p pVar, com.google.android.libraries.navigation.internal.wo.b bVar) {
        this.f24647h.put(pVar, bVar);
    }

    public final void d(p pVar, String str) {
        c(pVar, com.google.android.libraries.navigation.internal.wo.b.d(str));
    }

    public final void e(p pVar) {
        this.f24647h.remove(pVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final void h(float f7) {
        if (f7 != 1.0f && this.f24648i.compareAndSet(false, true)) {
            for (p pVar : this.f24647h.keySet()) {
                synchronized (pVar) {
                    try {
                        pVar.h(f7);
                        com.google.android.libraries.navigation.internal.wo.b bVar = (com.google.android.libraries.navigation.internal.wo.b) this.f24647h.get(pVar);
                        if (bVar != null) {
                            com.google.android.libraries.navigation.internal.io.k.a("CacheManager_".concat(bVar.f38794a), pVar.a());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f24648i.set(false);
            this.f24644d = SystemClock.elapsedRealtime();
        }
    }
}
