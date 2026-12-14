package com.google.android.libraries.navigation.internal.qr;

import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.oc.k;
import com.google.android.libraries.navigation.internal.qs.u;
import com.google.android.libraries.navigation.internal.qs.w;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.google.android.libraries.navigation.internal.oc.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qp.c f33833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f33834b;

    public g(com.google.android.libraries.navigation.internal.qp.c cVar, u uVar) {
        this.f33833a = cVar;
        this.f33834b = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oc.g
    public final k a(ed edVar, com.google.android.libraries.navigation.internal.oc.f fVar) {
        return new i(edVar, fVar, null, this.f33833a);
    }

    @Override // com.google.android.libraries.navigation.internal.oc.g
    public final b b(final com.google.android.libraries.navigation.internal.oc.f fVar) {
        d dVar = new d() { // from class: com.google.android.libraries.navigation.internal.qr.e
            @Override // com.google.android.libraries.navigation.internal.qr.d
            public final Object a(ed edVar, com.google.android.libraries.navigation.internal.qs.d dVar2) {
                return new i(edVar, fVar, dVar2, this.f33829a.f33833a);
            }
        };
        return new b((dw) ed.f11866a.q(), new w(this.f33834b), dVar);
    }

    @Override // com.google.android.libraries.navigation.internal.oc.g
    public final b c(com.google.android.libraries.navigation.internal.nx.d dVar, final com.google.android.libraries.navigation.internal.oc.f fVar) {
        d dVar2 = new d() { // from class: com.google.android.libraries.navigation.internal.qr.f
            @Override // com.google.android.libraries.navigation.internal.qr.d
            public final Object a(ed edVar, com.google.android.libraries.navigation.internal.qs.d dVar3) {
                return new i(edVar, fVar, dVar3, this.f33831a.f33833a);
            }
        };
        w wVar = new w(this.f33834b);
        return new b(wVar.a(dVar).c(), wVar, dVar2);
    }
}
