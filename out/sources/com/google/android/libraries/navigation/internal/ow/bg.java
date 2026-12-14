package com.google.android.libraries.navigation.internal.ow;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class bg {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final gn f30409e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f30406b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f30407c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f30408d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f30405a = false;

    public bg(gn gnVar) {
        this.f30409e = gnVar;
    }

    public final synchronized void a(Runnable runnable) {
        try {
            Iterator it = this.f30408d.iterator();
            while (it.hasNext()) {
                ((bf) it.next()).b();
            }
            if (runnable != null) {
                this.f30409e.c(runnable);
                this.f30409e.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            Iterator it = this.f30408d.iterator();
            while (it.hasNext()) {
                ((bf) it.next()).b();
            }
            Iterator it2 = this.f30407c.iterator();
            while (it2.hasNext()) {
                this.f30409e.c((Runnable) it2.next());
            }
            this.f30409e.b();
            this.f30407c.clear();
            this.f30406b.set(false);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(bf bfVar) {
        this.f30408d.remove(bfVar);
    }

    public final synchronized void d(final Runnable runnable) {
        try {
            for (bf bfVar : this.f30408d) {
                com.google.android.libraries.navigation.internal.nu.u uVar = bfVar.f30401a;
                com.google.android.libraries.navigation.internal.nu.u uVar2 = bfVar.f30402b;
                if (uVar != uVar2) {
                    if (uVar2 != null && uVar2 != bfVar.f30403c) {
                        uVar2.l();
                    }
                    bfVar.f30402b = bfVar.f30401a;
                }
            }
            if (this.f30405a) {
                if (runnable != null) {
                    this.f30407c.add(runnable);
                }
                if (this.f30406b.compareAndSet(false, true)) {
                    this.f30409e.c(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.bd
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f30398a.b();
                        }
                    });
                    this.f30409e.b();
                    return;
                }
                return;
            }
            Runnable runnable2 = new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.be
                @Override // java.lang.Runnable
                public final void run() {
                    this.f30399a.a(runnable);
                }
            };
            if (com.google.android.libraries.geo.mapcore.renderer.dx.c()) {
                runnable2.run();
            } else {
                this.f30409e.c(runnable2);
                this.f30409e.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final bf e() {
        bf bfVar = new bf(this);
        synchronized (this) {
            this.f30408d.add(bfVar);
        }
        return bfVar;
    }

    public bg(gn gnVar, byte[] bArr) {
        this.f30409e = gnVar;
    }
}
