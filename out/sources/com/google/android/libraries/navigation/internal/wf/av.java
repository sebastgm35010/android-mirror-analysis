package com.google.android.libraries.navigation.internal.wf;

import android.location.Location;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class av implements com.google.android.libraries.navigation.internal.aaf.fj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final as f38285a;

    public av(as asVar) {
        this.f38285a = asVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void a() {
        com.google.android.libraries.navigation.internal.mz.i.b();
        as asVar = this.f38285a;
        if (asVar.f38277w) {
            if (asVar.f38278x) {
                asVar.l();
            } else {
                asVar.j();
            }
            asVar.f38279y = false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void b() {
        this.f38285a.k();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void c(boolean z6) {
        this.f38285a.o(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void d() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void e(boolean z6) {
        as asVar = this.f38285a;
        if (asVar.f38280z == z6) {
            return;
        }
        com.google.android.libraries.navigation.internal.oq.s sVar = asVar.f38275u;
        if (z6) {
            sVar.a(asVar, asVar.f38276v);
        } else {
            sVar.k(asVar);
        }
        asVar.f38280z = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void f(boolean z6) {
        this.f38285a.n(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void g(@Nullable com.google.android.libraries.navigation.internal.aaf.fh fhVar) {
        this.f38285a.A = fhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final void h(Location location) {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fj
    public final boolean i() {
        return this.f38285a.f38277w;
    }
}
