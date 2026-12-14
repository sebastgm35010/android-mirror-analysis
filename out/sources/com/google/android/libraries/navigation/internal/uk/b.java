package com.google.android.libraries.navigation.internal.uk;

import com.google.android.libraries.navigation.internal.acr.w;
import com.google.android.libraries.navigation.internal.acr.y;
import com.google.android.libraries.navigation.internal.gs.o;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ys.l;
import com.google.android.libraries.navigation.internal.ys.p;
import com.google.android.libraries.navigation.internal.ys.s;
import com.google.android.libraries.navigation.internal.ys.t;
import com.google.android.libraries.navigation.internal.ys.u;
import com.google.android.libraries.navigation.internal.ys.v;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class b implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y f37546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f37547b;

    public b(c cVar, y yVar) {
        this.f37546a = yVar;
        this.f37547b = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, o oVar) {
        int i7 = c.f37548b;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        l lVar;
        this.f37547b.h(w.f14697b, this.f37546a);
        com.google.android.libraries.navigation.internal.ju.e eVar = new com.google.android.libraries.navigation.internal.ju.e();
        p pVar = p.Cd;
        Objects.requireNonNull(pVar);
        eVar.f26966a = pVar;
        com.google.android.libraries.navigation.internal.ju.a aVar = new com.google.android.libraries.navigation.internal.ju.a();
        aVar.f26940c = (byte) 1;
        l lVar2 = l.BT;
        Objects.requireNonNull(lVar2);
        aVar.f26938a = lVar2;
        s sVar = (s) t.f40878a.q();
        u uVar = (u) v.f40883a.q();
        if (!uVar.f15117b.G()) {
            uVar.x();
        }
        y yVar = this.f37546a;
        v vVar = (v) uVar.f15117b;
        vVar.f40886c = yVar.f14728x;
        vVar.f40885b |= 1;
        if (!sVar.f15117b.G()) {
            sVar.x();
        }
        t tVar = (t) sVar.f15117b;
        v vVar2 = (v) uVar.v();
        vVar2.getClass();
        tVar.f40882d = vVar2;
        tVar.f40881c |= 8192;
        t tVar2 = (t) sVar.v();
        aVar.f26939b = tVar2;
        if (aVar.f26940c != 1 || (lVar = aVar.f26938a) == null) {
            throw new IllegalStateException();
        }
        c cVar = this.f37547b;
        eVar.b().h(new com.google.android.libraries.navigation.internal.ju.b(lVar, tVar2));
        com.google.android.libraries.navigation.internal.ju.t tVarA = eVar.a();
        ar.l(!((com.google.android.libraries.navigation.internal.ju.f) tVarA).f26969a.isEmpty(), "Must have at least one data element.");
        cVar.f37551a.j(tVarA);
    }
}
