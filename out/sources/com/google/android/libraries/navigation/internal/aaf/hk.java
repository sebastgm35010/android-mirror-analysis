package com.google.android.libraries.navigation.internal.aaf;

import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.maps.StreetViewPanoramaOptions;

/* JADX INFO: loaded from: classes4.dex */
public final class hk extends com.google.android.libraries.navigation.internal.lq.cm {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final hj f6901g = new Object() { // from class: com.google.android.libraries.navigation.internal.aaf.hj
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private hf f6902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StreetViewPanoramaOptions f6903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final be f6904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f6905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6907f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final hj f6908h;

    public hk(StreetViewPanoramaOptions streetViewPanoramaOptions, be beVar, m mVar) {
        hj hjVar = f6901g;
        int i7 = Build.VERSION.SDK_INT;
        this.f6903b = streetViewPanoramaOptions == null ? new StreetViewPanoramaOptions() : streetViewPanoramaOptions;
        this.f6904c = beVar;
        this.f6905d = mVar;
        this.f6908h = hjVar;
        this.f6906e = i7;
        this.f6907f = false;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cn
    public final com.google.android.libraries.navigation.internal.lg.l a() {
        return new com.google.android.libraries.navigation.internal.lg.n(this.f6902a.w());
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cn
    public final void b(com.google.android.libraries.navigation.internal.lq.cd cdVar) {
        hf hfVar = this.f6902a;
        if (hfVar != null) {
            hfVar.x(cdVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cn
    public final void c(Bundle bundle) {
        this.f6904c.p();
        hf hfVarG = hf.G(this.f6903b, this.f6904c, this.f6905d);
        this.f6902a = hfVarG;
        hfVarG.z(bundle);
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cn
    public final void d() {
        this.f6902a.A();
        this.f6904c.o();
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cn
    public final void e() {
        if (this.f6907f) {
            return;
        }
        this.f6902a.B();
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cn
    public final void f() {
        if (this.f6907f) {
            return;
        }
        this.f6902a.C();
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cn
    public final void g(Bundle bundle) {
        this.f6902a.D(bundle);
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cn
    public final void h() {
        if (this.f6906e > 23) {
            this.f6907f = true;
            this.f6902a.C();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cn
    public final void i() {
        if (this.f6907f) {
            this.f6907f = false;
            this.f6902a.B();
        }
    }
}
