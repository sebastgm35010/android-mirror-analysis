package com.google.android.libraries.navigation.internal.kb;

import com.google.android.libraries.navigation.internal.kd.aa;
import com.google.android.libraries.navigation.internal.kd.s;
import com.google.android.libraries.navigation.internal.kd.t;
import com.google.android.libraries.navigation.internal.kd.x;
import com.google.android.libraries.navigation.internal.kd.y;
import com.google.android.libraries.navigation.internal.kd.z;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.jy;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.android.libraries.navigation.internal.kc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f27309a = jy.h(x.class);

    public e() {
        for (x xVar : x.values()) {
            this.f27309a.put(xVar, new n());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kc.a
    public final synchronized Object a(aa aaVar) {
        n nVar;
        nVar = (n) this.f27309a.get(aaVar.f27322c);
        ar.q(nVar);
        return aaVar.a(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.kc.a
    public final /* synthetic */ void b(s sVar, boolean z6) {
        ((h) a(sVar)).a(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.kc.b
    public final d c() {
        return new d();
    }

    @Override // com.google.android.libraries.navigation.internal.kc.a
    public final /* synthetic */ void d(t tVar) {
        ((i) a(tVar)).b(1L);
    }

    @Override // com.google.android.libraries.navigation.internal.kc.a
    public final /* synthetic */ void e(y yVar, int i7) {
        ((j) a(yVar)).c(i7, 1L);
    }

    @Override // com.google.android.libraries.navigation.internal.kc.a
    public final /* synthetic */ void f(z zVar, long j7) {
        ((k) a(zVar)).b(j7, 1L);
    }

    @Override // com.google.android.libraries.navigation.internal.kc.a
    public final /* synthetic */ void g() {
    }

    @Override // com.google.android.libraries.navigation.internal.kc.a
    public final void h() {
    }

    @Override // com.google.android.libraries.navigation.internal.kc.a
    public final void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.kc.c
    public final void j() {
    }

    @Override // com.google.android.libraries.navigation.internal.kc.b
    public final void k() {
    }

    @Override // com.google.android.libraries.navigation.internal.kc.a
    public final void l() {
    }
}
