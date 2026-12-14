package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements com.google.android.libraries.navigation.internal.nu.u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final gn f30388f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.nu.ap f30385c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30386d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f30383a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f30384b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f30387e = new ArrayList();

    public b(gn gnVar) {
        this.f30388f = gnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public synchronized void k() {
        this.f30385c = null;
        this.f30386d = false;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void n(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f30384b) {
                    return;
                }
                x(runnable);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public synchronized void o(com.google.android.libraries.navigation.internal.nu.ap apVar) {
        this.f30385c = apVar;
        this.f30386d = false;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public synchronized void p() {
        this.f30385c = null;
        this.f30386d = true;
    }

    protected final synchronized void s() {
        this.f30387e.clear();
    }

    protected final void t(Runnable runnable) {
        com.google.android.libraries.navigation.internal.ya.ar.q(this.f30388f);
        if (com.google.android.libraries.geo.mapcore.renderer.dx.c()) {
            runnable.run();
        } else {
            this.f30388f.c(runnable);
            this.f30388f.b();
        }
    }

    public final void u() {
        com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
        synchronized (this) {
            try {
                this.f30383a = true;
                if (this.f30384b) {
                    return;
                }
                emVar.j(this.f30387e);
                this.f30387e.clear();
                final com.google.android.libraries.navigation.internal.yc.er erVarG = emVar.g();
                Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = 0;
                        while (true) {
                            com.google.android.libraries.navigation.internal.yc.er erVar = erVarG;
                            if (i7 >= ((lr) erVar).f40144c) {
                                return;
                            }
                            ((Runnable) erVar.get(i7)).run();
                            i7++;
                        }
                    }
                };
                if (this.f30388f != null) {
                    t(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean v() {
        return this.f30386d;
    }

    protected final synchronized boolean w() {
        return this.f30385c != null || this.f30386d;
    }

    protected final boolean x(Runnable runnable) {
        boolean z6;
        synchronized (this) {
            try {
                z6 = this.f30383a;
                if (!z6) {
                    this.f30387e.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z6) {
            return false;
        }
        runnable.run();
        return true;
    }

    protected abstract void y(int i7);

    protected final void z(int i7, com.google.android.libraries.navigation.internal.nu.u uVar) {
        com.google.android.libraries.navigation.internal.nu.ap apVar;
        synchronized (this) {
            apVar = this.f30385c;
        }
        if (apVar != null) {
            if (i7 - 1 != 0) {
                apVar.C(uVar);
            } else {
                apVar.D(uVar);
            }
        }
    }
}
