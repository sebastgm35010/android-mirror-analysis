package com.google.android.libraries.navigation.internal.aaf;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.StreetViewPanoramaOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class hb extends com.google.android.libraries.navigation.internal.lq.ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f6866a = "hb";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private hf f6867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StreetViewPanoramaOptions f6868c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final be f6870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6871f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ha f6873h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f6869d = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6872g = false;

    @VisibleForTesting
    public hb(ha haVar, be beVar, int i7) {
        this.f6873h = haVar;
        this.f6870e = beVar;
        this.f6871f = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final void a(com.google.android.libraries.navigation.internal.lq.cd cdVar) {
        try {
            hf hfVar = this.f6867b;
            if (hfVar != null) {
                hfVar.x(cdVar);
            } else {
                this.f6869d.add(cdVar);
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

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final void b(Bundle bundle) {
        try {
            if (this.f6868c == null) {
                this.f6868c = (StreetViewPanoramaOptions) com.google.android.libraries.navigation.internal.lq.cq.c(bundle, "StreetViewPanoramaOptions");
            }
            if (this.f6868c == null) {
                this.f6868c = new StreetViewPanoramaOptions();
            }
            com.google.android.libraries.navigation.internal.aad.p.f(f6866a, 3);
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

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final void c() {
        try {
            hf hfVar = this.f6867b;
            if (hfVar != null) {
                hfVar.A();
                this.f6867b = null;
            }
            this.f6868c = null;
            this.f6870e.o();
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

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final void d() {
        try {
            hf hfVar = this.f6867b;
            try {
                if (hfVar.f6885g) {
                    hfVar.A();
                    this.f6867b = null;
                    this.f6870e.o();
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
        } catch (Throwable th2) {
            bi.a(th2);
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            if (!(th2 instanceof Error)) {
                throw new RuntimeException(th2);
            }
            throw ((Error) th2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final void e() {
        try {
            if (this.f6872g) {
                return;
            }
            this.f6867b.B();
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

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final void f() {
        try {
            if (this.f6872g) {
                return;
            }
            this.f6867b.C();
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

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final void g(Bundle bundle) {
        try {
            StreetViewPanoramaOptions streetViewPanoramaOptions = this.f6868c;
            if (streetViewPanoramaOptions != null) {
                com.google.android.libraries.navigation.internal.lq.cq.f(bundle, "StreetViewPanoramaOptions", streetViewPanoramaOptions);
            }
            hf hfVar = this.f6867b;
            if (hfVar != null) {
                hfVar.D(bundle);
            }
            com.google.android.libraries.navigation.internal.aad.p.f(f6866a, 3);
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

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final void h() {
        try {
            if (this.f6871f > 23) {
                this.f6872g = true;
                this.f6867b.C();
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

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final void i() {
        try {
            if (this.f6872g) {
                this.f6872g = false;
                this.f6867b.B();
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

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final com.google.android.libraries.navigation.internal.lg.l j(com.google.android.libraries.navigation.internal.lg.l lVar, Bundle bundle) {
        View viewW;
        try {
            hf hfVar = this.f6867b;
            if (hfVar == null) {
                hf hfVarA = this.f6873h.a(this.f6868c);
                this.f6867b = hfVarA;
                hfVarA.z(bundle);
                viewW = this.f6867b.w();
                Iterator it = this.f6869d.iterator();
                while (it.hasNext()) {
                    this.f6867b.x((com.google.android.libraries.navigation.internal.lq.cd) it.next());
                }
                this.f6869d.clear();
            } else {
                viewW = hfVar.w();
                ViewGroup viewGroup = (ViewGroup) viewW.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewW);
                }
            }
            return new com.google.android.libraries.navigation.internal.lg.n(viewW);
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

    @Override // com.google.android.libraries.navigation.internal.lq.cl
    public final void k() {
        try {
            this.f6868c = null;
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
