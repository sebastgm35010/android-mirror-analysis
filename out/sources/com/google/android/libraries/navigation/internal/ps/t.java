package com.google.android.libraries.navigation.internal.ps;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.dv.s f32772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.geo.mapcore.api.model.az f32773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acg.an f32774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bx f32775d;

    public t(com.google.android.libraries.navigation.internal.dv.s sVar, com.google.android.libraries.navigation.internal.acg.an anVar, bx bxVar, com.google.android.libraries.geo.mapcore.api.model.az azVar) {
        this.f32772a = sVar;
        this.f32773b = azVar;
        this.f32774c = anVar;
        this.f32775d = bxVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final int a() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized com.google.android.libraries.navigation.internal.dv.s b() {
        return this.f32772a;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized com.google.android.libraries.geo.mapcore.api.model.az c() {
        return this.f32773b;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final com.google.android.libraries.navigation.internal.acg.an d() {
        return this.f32774c;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized void e(com.google.android.libraries.navigation.internal.dv.s sVar) {
        this.f32772a = sVar;
    }

    public final synchronized boolean equals(Object obj) {
        com.google.android.libraries.navigation.internal.dv.s sVar;
        com.google.android.libraries.geo.mapcore.api.model.az azVar;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        synchronized (tVar) {
            sVar = tVar.f32772a;
            azVar = tVar.f32773b;
        }
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f32772a, sVar) && com.google.android.libraries.navigation.internal.ya.am.a(this.f32773b, azVar) && com.google.android.libraries.navigation.internal.ya.am.a(this.f32774c, tVar.f32774c) && com.google.android.libraries.navigation.internal.ya.am.a(this.f32775d, tVar.f32775d);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bw
    public final synchronized void f(com.google.android.libraries.geo.mapcore.api.model.az azVar) {
        this.f32773b = azVar;
    }

    public final synchronized int hashCode() {
        return Arrays.hashCode(new Object[]{this.f32772a, this.f32773b, this.f32774c, this.f32775d});
    }
}
