package com.google.android.libraries.navigation.internal.aaf;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class er extends com.google.android.libraries.navigation.internal.lq.r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final eq f6618e = new eq();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private cr f6619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GoogleMapOptions f6620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final be f6621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f6622d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final eq f6623f;

    public er(GoogleMapOptions googleMapOptions, be beVar, m mVar) {
        eq eqVar = f6618e;
        this.f6620b = googleMapOptions == null ? new GoogleMapOptions() : googleMapOptions;
        this.f6621c = beVar;
        com.google.android.libraries.navigation.internal.aad.s.k(mVar, "environment");
        this.f6622d = mVar;
        com.google.android.libraries.navigation.internal.aad.s.k(eqVar, "googleMapFactory");
        this.f6623f = eqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.s
    public final com.google.android.libraries.navigation.internal.lg.l a() {
        try {
            return new com.google.android.libraries.navigation.internal.lg.n(this.f6619a.av());
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.s
    public final void b(com.google.android.libraries.navigation.internal.lq.bb bbVar) {
        try {
            cr crVar = this.f6619a;
            if (crVar != null) {
                try {
                    crVar.x(bbVar);
                } catch (RemoteException e7) {
                    throw new RuntimeRemoteException(e7);
                }
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.s
    public final void c(Bundle bundle) {
        try {
            com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().C();
            cr crVarA = eq.a(this.f6620b, this.f6621c.p(), this.f6621c, this.f6622d);
            this.f6619a = crVarA;
            crVarA.aG(bundle);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.s
    public final void d() {
        try {
            this.f6619a.aH();
            this.f6619a = null;
            this.f6621c.o();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.s
    public final void e() {
        try {
            cr crVar = this.f6619a;
            if (crVar == null) {
                com.google.android.libraries.navigation.internal.aad.p.f("MapView", 4);
            } else {
                crVar.aI();
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.s
    public final void f() {
        try {
            this.f6619a.aJ();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.s
    public final void g() {
        try {
            this.f6619a.aK();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.s
    public final void h(Bundle bundle) {
        try {
            this.f6619a.aL(bundle);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.s
    public final void i() {
        try {
            this.f6619a.aM();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.s
    public final void j() {
        try {
            this.f6619a.aN();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }
}
