package com.google.android.libraries.geo.mapcore.renderer;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.afc.fo;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.gy;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public final class ay implements an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gy f4571a = gy.n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gy f4572b = gy.n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final fo f4573c = new fo();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4574d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4575e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4576f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ReentrantLock f4577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Condition f4578h;

    public ay() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f4577g = reentrantLock;
        this.f4578h = reentrantLock.newCondition();
    }

    private final void g() {
        int size = this.f4571a.size();
        String[] strArr = com.google.android.libraries.navigation.internal.nk.e.f29327a;
        Trace.setCounter("EntitySetBuffer-pendingAdds", size);
        Trace.setCounter("EntitySetBuffer-pendingRemoves", this.f4572b.size());
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.an
    public final dj a() {
        this.f4577g.lock();
        try {
            dj djVarF = null;
            if (!e()) {
                if (this.f4572b.isEmpty()) {
                    this.f4577g.lock();
                    try {
                        ak akVar = (ak) go.c(this.f4571a, null);
                        if (akVar == null) {
                            this.f4577g.unlock();
                        } else {
                            com.google.android.libraries.navigation.internal.nu.ar arVar = (com.google.android.libraries.navigation.internal.nu.ar) this.f4573c.get(akVar);
                            if (this.f4571a.d(akVar, 1) == 1) {
                                this.f4573c.remove(akVar);
                            }
                            g();
                            di diVar = new di(akVar, arVar);
                            this.f4577g.unlock();
                            djVarF = diVar;
                        }
                    } finally {
                        this.f4577g.unlock();
                    }
                } else {
                    djVarF = f();
                }
            }
            return djVarF;
        } catch (Throwable th) {
            this.f4577g.unlock();
            throw th;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.an
    public final void b(ak akVar, com.google.android.libraries.navigation.internal.nu.ar arVar) {
        this.f4577g.lock();
        try {
            this.f4571a.add(akVar);
            this.f4574d++;
            if (arVar != null) {
                this.f4573c.put(akVar, arVar);
            }
            g();
            this.f4578h.signal();
        } finally {
            this.f4577g.unlock();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.an
    public final void c() {
        while (true) {
            dj djVarF = f();
            if (djVarF == null) {
                return;
            } else {
                djVarF.b();
            }
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.an
    public final synchronized void d(ak akVar) {
        this.f4577g.lock();
        try {
            this.f4575e++;
            int iD = this.f4571a.d(akVar, 1);
            if (iD == 0) {
                this.f4572b.add(akVar);
                g();
                this.f4578h.signal();
            } else {
                this.f4576f++;
                if (iD == 1) {
                    this.f4573c.remove(akVar);
                }
                g();
            }
            this.f4577g.unlock();
        } catch (Throwable th) {
            this.f4577g.unlock();
            throw th;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.an
    public final boolean e() {
        this.f4577g.lock();
        try {
            boolean z6 = false;
            if (this.f4571a.isEmpty() && this.f4572b.isEmpty()) {
                z6 = true;
            }
            return z6;
        } finally {
            this.f4577g.unlock();
        }
    }

    final dj f() {
        this.f4577g.lock();
        try {
            dk dkVar = null;
            ak akVar = (ak) go.c(this.f4572b, null);
            if (akVar != null) {
                this.f4572b.remove(akVar);
                g();
                dkVar = new dk(akVar);
            }
            return dkVar;
        } finally {
            this.f4577g.unlock();
        }
    }
}
