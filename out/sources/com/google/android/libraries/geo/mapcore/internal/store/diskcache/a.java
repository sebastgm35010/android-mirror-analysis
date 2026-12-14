package com.google.android.libraries.geo.mapcore.internal.store.diskcache;

import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.dv.s;
import com.google.android.libraries.navigation.internal.kd.q;
import com.google.android.libraries.navigation.internal.ps.bw;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.ps.t;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.qe.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final an f4214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f4215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.fh.b f4216c;

    public a(aw awVar, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.fh.b bVar2) {
        this.f4214a = awVar.f3671c;
        this.f4215b = bVar;
        this.f4216c = bVar2;
        ca caVar = ca.f32604g;
    }

    private final synchronized void c(bx bxVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final s a(bx bxVar) {
        c(bxVar);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final bw b(bx bxVar) {
        c(bxVar);
        if (!this.f4214a.equals(an.GMM_VECTOR_BASE)) {
            return null;
        }
        ((com.google.android.libraries.navigation.internal.kb.j) this.f4215b.a(q.ah)).b(this.f4214a.af);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void d() {
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void e(bx bxVar, bw bwVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void f(bx bxVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void g(s sVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final boolean h(bx bxVar) {
        c(bxVar);
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final boolean j(bw bwVar) {
        return bwVar instanceof t;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final /* synthetic */ boolean k() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final boolean l() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final byte[] m(bx bxVar) {
        c(bxVar);
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void n(bx bxVar, String str, String str2, int i7, int i8) {
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void o(s sVar, byte[] bArr, com.google.android.libraries.navigation.internal.mb.b bVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void t() {
    }
}
