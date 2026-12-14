package com.google.android.libraries.navigation.internal.qn;

import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.nu.m;
import com.google.android.libraries.navigation.internal.nu.n;
import com.google.android.libraries.navigation.internal.ny.f;
import com.google.android.libraries.navigation.internal.qs.l;
import com.google.android.libraries.navigation.internal.qs.p;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class c implements com.google.android.libraries.navigation.internal.ny.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f33776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f33777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n f33778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f33779d = new b(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.ace.b f33780e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33781f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l f33782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p f33783h;

    public c(d dVar, f fVar, n nVar, p pVar, l lVar) {
        this.f33776a = dVar;
        this.f33777b = fVar;
        this.f33778c = nVar;
        this.f33783h = pVar;
        this.f33782g = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.e
    public final f a() {
        return this.f33777b;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.e
    public final synchronized void b() {
        if (this.f33778c == null) {
            this.f33776a.f33787d.x();
        } else if (this.f33781f) {
            this.f33781f = false;
            this.f33776a.f33789f.set(true);
            this.f33778c.m();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ny.e
    public final void c() {
        n nVar = this.f33778c;
        if (nVar != null) {
            nVar.l();
        }
        d dVar = this.f33776a;
        boolean z6 = dVar.f33788e;
        dVar.f33785b.remove(this.f33777b);
        this.f33776a.f33790g.set(true);
        p pVar = this.f33783h;
        if (pVar != null) {
            pVar.close();
        }
        l lVar = this.f33782g;
        if (lVar != null) {
            lVar.close();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ny.e
    public final synchronized void e(r rVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        boolean z6 = this.f33776a.f33788e;
        m mVar = new m(z.z(rVar), bVar);
        this.f33776a.f33789f.set(true);
        n nVar = this.f33778c;
        ar.q(nVar);
        nVar.ap(mVar);
        synchronized (this) {
            try {
                if (!this.f33781f) {
                    this.f33781f = true;
                    this.f33778c.q();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
