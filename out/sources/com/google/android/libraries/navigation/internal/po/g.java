package com.google.android.libraries.navigation.internal.po;

import com.google.android.libraries.navigation.internal.ps.bw;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.v;
import com.google.android.libraries.navigation.internal.ps.w;

/* JADX INFO: loaded from: classes4.dex */
final class g implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bx f32240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.pq.f f32241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bw f32242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f32243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ j f32244e;

    public g(j jVar, bx bxVar, com.google.android.libraries.navigation.internal.pq.f fVar, bw bwVar, boolean z6) {
        this.f32240a = bxVar;
        this.f32241b = fVar;
        this.f32242c = bwVar;
        this.f32243d = z6;
        this.f32244e = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.w
    public final void ab(v vVar) {
        if (vVar == null) {
            this.f32244e.m(this.f32240a, this.f32243d);
            return;
        }
        j jVar = this.f32244e;
        jVar.f32262h.execute(new i(jVar, jVar.f32265k.f4556l, jVar.f32258d, this.f32240a, this.f32241b, vVar, this.f32242c, this.f32243d));
    }
}
