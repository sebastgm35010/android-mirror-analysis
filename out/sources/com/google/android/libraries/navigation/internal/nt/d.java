package com.google.android.libraries.navigation.internal.nt;

import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.nu.m;
import com.google.android.libraries.navigation.internal.nu.n;
import com.google.android.libraries.navigation.internal.ow.ab;
import com.google.android.libraries.navigation.internal.pf.ag;
import com.google.android.libraries.navigation.internal.pf.ah;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.android.libraries.navigation.internal.ny.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f29458a;

    public d(n nVar) {
        this.f29458a = nVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.e
    public final com.google.android.libraries.navigation.internal.ny.f a() {
        return ((ab) this.f29458a).f30302d;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.e
    public final void b() {
        this.f29458a.m();
    }

    @Override // com.google.android.libraries.navigation.internal.ny.e
    public final void c() {
        this.f29458a.l();
    }

    public final void d(com.google.android.libraries.navigation.internal.nu.l lVar) {
        ag agVar = ((ab) this.f29458a).f30301c;
        synchronized (agVar.f31320b) {
            try {
                ah ahVar = agVar.f31319a;
                if (ahVar != null) {
                    ahVar.l(lVar);
                } else {
                    agVar.f31323e = lVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ny.e
    public final void e(r rVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        this.f29458a.ap(new m(z.z(rVar), bVar));
        this.f29458a.q();
    }
}
