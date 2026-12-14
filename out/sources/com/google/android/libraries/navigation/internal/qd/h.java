package com.google.android.libraries.navigation.internal.qd;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ps.bx f33543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.qe.i f33544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ k f33545c;

    public h(k kVar, com.google.android.libraries.navigation.internal.ps.bx bxVar, com.google.android.libraries.navigation.internal.qe.i iVar) {
        this.f33543a = bxVar;
        this.f33544b = iVar;
        this.f33545c = kVar;
    }

    public final void a() {
        g gVar = new g(this);
        k kVar = this.f33545c;
        kVar.j("ApiTileStore.onFailure", kVar.f33560i, gVar);
    }

    public final void b(byte[] bArr) {
        f fVar = new f(this, bArr);
        k kVar = this.f33545c;
        kVar.j("ApiTileStore.onSuccess", kVar.f33560i, fVar);
    }
}
