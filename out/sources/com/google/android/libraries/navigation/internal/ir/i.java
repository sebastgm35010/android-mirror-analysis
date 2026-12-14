package com.google.android.libraries.navigation.internal.ir;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.io.ai;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ea;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fy;
import com.google.android.libraries.navigation.internal.yc.md;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public class i implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f26718a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ir.i");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f26723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f26724g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final md f26719b = new ea();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f26720c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReadWriteLock f26721d = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ThreadLocal f26725h = new f();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ThreadLocal f26726i = new g();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f26727j = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f26722e = new m(this);

    public i(ai aiVar, an anVar) {
        this.f26723f = new o(aiVar, this);
        this.f26724g = (b) anVar.f();
    }

    static final void h(com.google.android.libraries.navigation.internal.it.a aVar, l lVar) {
        if (lVar.f26735d) {
            return;
        }
        lVar.b(aVar);
    }

    private final void i() {
        if (((Boolean) this.f26726i.get()).booleanValue()) {
            return;
        }
        this.f26726i.set(Boolean.TRUE);
        try {
            Queue queue = (Queue) this.f26725h.get();
            while (true) {
                h hVar = (h) queue.poll();
                if (hVar == null) {
                    this.f26726i.remove();
                    return;
                }
                h(hVar.f26716a, hVar.f26717b);
            }
        } catch (Throwable th) {
            this.f26726i.remove();
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ir.e
    public final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        if (this.f26727j && aVar.ag() && !aVar.a()) {
            return;
        }
        b(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.e
    public final void b(com.google.android.libraries.navigation.internal.it.a aVar) {
        c cVar;
        if (this.f26724g != null && aVar.ag()) {
            this.f26724g.c(aVar);
        }
        Class<?> cls = aVar.getClass();
        Map map = d.f26715a;
        synchronized (map) {
            try {
                cVar = (c) map.get(cls);
                if (cVar == null) {
                    Set<Class> setH = new com.google.android.libraries.navigation.internal.zb.n(new com.google.android.libraries.navigation.internal.zb.h(cls)).h();
                    fs fsVar = new fs();
                    for (Class cls2 : setH) {
                        if (cls2.isAnnotationPresent(com.google.android.libraries.navigation.internal.is.a.class)) {
                            fsVar.c(cls2);
                        }
                    }
                    c cVar2 = new c(setH, fsVar.i());
                    d.f26715a.put(cls, cVar2);
                    cVar = cVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f26721d.readLock().lock();
        try {
            if (!cVar.f26714b.isEmpty()) {
                this.f26722e.b(aVar, cVar.f26714b);
            }
            for (Class cls3 : cVar.f26713a) {
                if (this.f26719b.s(cls3)) {
                    Iterator it = this.f26719b.c(cls3).iterator();
                    while (it.hasNext()) {
                        g(aVar, (l) it.next());
                    }
                }
            }
            this.f26721d.readLock().unlock();
            i();
        } catch (Throwable th2) {
            this.f26721d.readLock().unlock();
            throw th2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ir.e
    public final void c(Object obj, fy fyVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarD;
        Class<?> cls = obj.getClass();
        if (Trace.isEnabled()) {
            String name = cls.getName();
            String[] strArr = com.google.android.libraries.navigation.internal.nk.e.f29327a;
            int length = 0;
            for (int i7 = 0; i7 < 4; i7++) {
                String str = strArr[i7];
                if (!name.startsWith(str, length)) {
                    break;
                }
                length += str.length();
            }
            dVarD = com.google.android.libraries.navigation.internal.nk.e.d("GmmEventBusImpl.register ".concat(String.valueOf(name.substring(length))));
        } else {
            dVarD = null;
        }
        try {
            er erVarO = er.o(fyVar.f());
            this.f26721d.writeLock().lock();
            try {
                if (this.f26720c.containsKey(obj)) {
                    ((com.google.android.libraries.navigation.internal.ye.h) f26718a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(711)).s("Tried to register %s twice.", obj);
                    this.f26721d.writeLock().unlock();
                } else {
                    this.f26720c.put(obj, erVarO);
                    this.f26719b.B(fyVar);
                    this.f26722e.a(fyVar);
                    this.f26721d.writeLock().unlock();
                    i();
                }
                if (dVarD != null) {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                this.f26721d.writeLock().unlock();
                throw th;
            }
        } catch (Throwable th2) {
            if (dVarD != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ir.e
    public final synchronized void d() {
        this.f26727j = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ir.e
    public final void e(Object obj) {
        this.f26721d.writeLock().lock();
        try {
            er erVar = (er) this.f26720c.remove(obj);
            if (erVar == null) {
                ((com.google.android.libraries.navigation.internal.ye.h) f26718a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(712)).s("Can't find handler to unregister. Was %s registered?", obj);
                this.f26721d.writeLock().unlock();
                return;
            }
            nk it = erVar.iterator();
            while (it.hasNext()) {
                l lVar = (l) it.next();
                ar.k(this.f26719b.C(lVar.f26734c, lVar));
                ar.k(!lVar.f26735d);
                lVar.f26735d = true;
            }
            this.f26721d.writeLock().unlock();
            i();
        } catch (Throwable th) {
            this.f26721d.writeLock().unlock();
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ir.e
    public final synchronized void f() {
        if (this.f26727j) {
            return;
        }
        this.f26727j = true;
    }

    final void g(com.google.android.libraries.navigation.internal.it.a aVar, l lVar) {
        ap apVar = lVar.f26732a;
        if (ap.i(apVar) && !apVar.j()) {
            ((Queue) this.f26725h.get()).offer(new h(aVar, lVar));
        } else {
            o oVar = this.f26723f;
            oVar.f26741a.a(apVar).execute(new n(oVar, aVar, lVar));
        }
    }
}
