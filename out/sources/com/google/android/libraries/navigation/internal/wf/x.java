package com.google.android.libraries.navigation.internal.wf;

import android.content.res.Resources;
import java.util.Optional;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.th.m implements w {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f38641w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.b f38642x;

    public x(com.google.android.libraries.navigation.internal.tj.b bVar, com.google.android.libraries.navigation.internal.ti.f fVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.jp.h hVar, com.google.android.libraries.navigation.internal.my.a aVar, Resources resources, com.google.android.libraries.navigation.internal.no.i iVar, Optional optional, com.google.android.libraries.navigation.internal.q.a aVar2, com.google.android.libraries.navigation.internal.to.t tVar, com.google.android.libraries.navigation.internal.dz.c cVar, Executor executor, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.tl.d dVar2, com.google.android.libraries.navigation.internal.oj.b bVar2) {
        super(bVar, fVar, dVar, hVar, aVar, resources, iVar, optional, aVar2, tVar, cVar, executor, sVar, dVar2, dVar.b().f25036a.aU, com.google.android.libraries.navigation.internal.ti.t.f36644a);
        this.f38642x = bVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.th.m
    protected final void C() {
    }

    @Override // com.google.android.libraries.navigation.internal.th.m
    protected final boolean E(com.google.android.libraries.geo.mapcore.api.model.r rVar, boolean z6) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.w
    public final void a(boolean z6) {
        this.f38641w = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.th.m, com.google.android.libraries.navigation.internal.th.e
    protected final com.google.android.libraries.navigation.internal.ti.n l(boolean z6) {
        if (!this.f38641w) {
            return com.google.android.libraries.navigation.internal.ti.n.f36635b;
        }
        super.l(z6);
        return com.google.android.libraries.navigation.internal.ti.n.f36635b;
    }

    @Override // com.google.android.libraries.navigation.internal.th.e
    protected final void u(com.google.android.libraries.navigation.internal.acv.al alVar) {
        if (this.f38641w) {
            super.u(alVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.th.e
    protected final void w(com.google.android.libraries.navigation.internal.oj.c cVar) {
        cVar.a(this.f38642x);
    }
}
