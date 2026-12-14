package com.google.android.libraries.navigation.internal.ea;

import com.google.android.libraries.geo.mapcore.renderer.cg;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes4.dex */
public class k implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f23554a = cg.CLIENT_INJECTED_AREAS_ABOVE_LABELS_AND_CALLOUTS.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final br f23555b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f23558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.a f23559f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23556c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23560g = false;

    public k(com.google.android.libraries.navigation.internal.nu.a aVar, String str, int i7, br brVar) {
        this.f23559f = aVar;
        this.f23558e = str;
        this.f23557d = i7;
        this.f23555b = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ea.d
    public final void a() {
        if (this.f23556c) {
            this.f23559f.d((com.google.android.libraries.navigation.internal.nu.g) this.f23555b.a());
            this.f23559f.c((com.google.android.libraries.navigation.internal.nu.g) this.f23555b.a());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ea.d
    public final void b(boolean z6) {
        if (z6 == this.f23560g) {
            return;
        }
        this.f23560g = z6;
        this.f23556c = true;
        if (z6) {
            this.f23559f.e((com.google.android.libraries.navigation.internal.nu.g) this.f23555b.a());
        } else {
            this.f23559f.d((com.google.android.libraries.navigation.internal.nu.g) this.f23555b.a());
        }
    }

    public final void c(com.google.android.libraries.geo.mapcore.api.model.z zVar, Float f7, Float f8, Float f9) {
        this.f23556c = true;
        com.google.android.libraries.navigation.internal.nu.i iVarC = ((com.google.android.libraries.navigation.internal.nu.j) this.f23555b.a()).c();
        if (zVar != null) {
            iVarC.b(zVar);
            iVarC.c(iVarC.f29518d, zVar);
        }
        if (f7 != null) {
            iVarC.d(f7.floatValue(), com.google.android.libraries.navigation.internal.nu.h.PIXEL);
        }
        if (f8 != null) {
            iVarC.c(-f8.floatValue(), iVarC.f29515a);
        }
        ((com.google.android.libraries.navigation.internal.nu.j) this.f23555b.a()).d(iVarC);
        if (f9 != null) {
            ((com.google.android.libraries.navigation.internal.nu.j) this.f23555b.a()).a(f9.floatValue());
        }
    }

    public final void d(com.google.android.libraries.navigation.internal.oq.v vVar, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.ir.e eVar) {
        this.f23556c = true;
        ((com.google.android.libraries.navigation.internal.nu.j) this.f23555b.a()).o(new j(this, vVar, eVar, sVar));
    }
}
