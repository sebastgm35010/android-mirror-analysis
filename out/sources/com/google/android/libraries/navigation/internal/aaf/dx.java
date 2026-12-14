package com.google.android.libraries.navigation.internal.aaf;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class dx extends com.google.android.libraries.navigation.internal.lq.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private cr f6550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GoogleMapOptions f6551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f6552c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final be f6553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dw f6554e;

    @VisibleForTesting
    public dx(dw dwVar, be beVar) {
        this.f6554e = dwVar;
        this.f6553d = beVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void a(com.google.android.libraries.navigation.internal.lq.bb bbVar) {
        try {
            cr crVar = this.f6550a;
            if (crVar == null) {
                this.f6552c.add(bbVar);
                return;
            }
            try {
                crVar.x(bbVar);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void b() {
        try {
            cr crVar = this.f6550a;
            if (crVar != null) {
                crVar.aF();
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void c(Bundle bundle) {
        try {
            if (this.f6551b == null) {
                this.f6551b = (GoogleMapOptions) com.google.android.libraries.navigation.internal.lq.cq.c(bundle, "MapOptions");
            }
            if (this.f6551b == null) {
                this.f6551b = new GoogleMapOptions();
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void d() {
        try {
            cr crVar = this.f6550a;
            if (crVar != null) {
                crVar.aH();
                this.f6550a = null;
            }
            this.f6551b = null;
            this.f6553d.o();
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void e() {
        try {
            if (this.f6550a.bc()) {
                this.f6550a.aH();
                this.f6550a = null;
                this.f6553d.o();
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void f() {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.d.h()) {
                com.google.android.libraries.navigation.internal.aad.t.b(this.f6550a != null, "Map is not ready to invoke map.onPause()");
            }
            this.f6550a.aI();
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void g() {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.d.h()) {
                com.google.android.libraries.navigation.internal.aad.t.b(this.f6550a != null, "Map is not ready to invoke map.onPause()");
            }
            this.f6550a.aJ();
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void h() {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.d.h()) {
                com.google.android.libraries.navigation.internal.aad.t.b(this.f6550a != null, "Map is not ready to invoke map.onResume()");
            }
            this.f6550a.aK();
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void i(Bundle bundle) {
        try {
            GoogleMapOptions googleMapOptions = this.f6551b;
            if (googleMapOptions != null) {
                com.google.android.libraries.navigation.internal.lq.cq.f(bundle, "MapOptions", googleMapOptions);
            }
            cr crVar = this.f6550a;
            if (crVar != null) {
                crVar.aL(bundle);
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void j() {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.d.h()) {
                com.google.android.libraries.navigation.internal.aad.t.b(this.f6550a != null, "Map is not ready to invoke map.onStart()");
            }
            this.f6550a.aM();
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void k() {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.d.h()) {
                com.google.android.libraries.navigation.internal.aad.t.b(this.f6550a != null, "Map is not ready to invoke map.onStop()");
            }
            this.f6550a.aN();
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final com.google.android.libraries.navigation.internal.lg.l l(com.google.android.libraries.navigation.internal.lg.l lVar, Bundle bundle) {
        View viewAv;
        try {
            cr crVar = this.f6550a;
            if (crVar == null) {
                cr crVarA = this.f6554e.a(this.f6551b);
                this.f6550a = crVarA;
                crVarA.aG(bundle);
                viewAv = this.f6550a.av();
                Iterator it = this.f6552c.iterator();
                while (it.hasNext()) {
                    try {
                        this.f6550a.x((com.google.android.libraries.navigation.internal.lq.bb) it.next());
                    } catch (RemoteException e7) {
                        throw new RuntimeRemoteException(e7);
                    }
                }
                this.f6552c.clear();
            } else {
                viewAv = crVar.av();
                ViewGroup viewGroup = (ViewGroup) viewAv.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewAv);
                }
            }
            return new com.google.android.libraries.navigation.internal.lg.n(viewAv);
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

    @Override // com.google.android.libraries.navigation.internal.lq.q
    public final void m(GoogleMapOptions googleMapOptions) {
        try {
            this.f6551b = googleMapOptions;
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
