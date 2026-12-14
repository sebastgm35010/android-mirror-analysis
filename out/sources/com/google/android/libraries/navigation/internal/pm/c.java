package com.google.android.libraries.navigation.internal.pm;

import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.oj.x;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class c extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f32115a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f32116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f32117n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f32118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ol.d f32119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f32120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ol.d f32121r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final t f32122s;

    public c(com.google.android.libraries.navigation.internal.my.a aVar, t tVar) {
        super(aVar);
        this.f32120q = 0L;
        this.f32122s = tVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final int a(long j7) {
        if (this.f32119p == null) {
            com.google.android.libraries.navigation.internal.ol.d dVar = this.f32121r;
            ar.q(dVar);
            if (this.f32115a) {
                this.f32119p = com.google.android.libraries.navigation.internal.oj.j.k(this.f32122s, dVar, this.f32116m, this.f32117n, this.f32118o);
            } else {
                com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a(dVar);
                aVar.f30041c = this.f32116m;
                this.f32119p = aVar.a();
            }
            super.m(dVar, this.f32119p);
            super.p(this.f32120q);
        }
        return super.a(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final int b() {
        return this.f32115a ? com.google.android.libraries.navigation.internal.ol.d.f30054c | com.google.android.libraries.navigation.internal.ol.d.f30055d : com.google.android.libraries.navigation.internal.ol.d.f30055d;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final boolean k(com.google.android.libraries.navigation.internal.ok.b bVar) {
        return ((bVar instanceof d) && ((d) bVar).D()) ? false : true;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x, com.google.android.libraries.navigation.internal.ok.b
    public final void l(int i7) {
        this.f30025d = this.f30024c.a();
    }

    @Override // com.google.android.libraries.navigation.internal.oj.x
    public final boolean m(com.google.android.libraries.navigation.internal.ol.d dVar, com.google.android.libraries.navigation.internal.ol.d dVar2) {
        this.f32121r = dVar;
        return true;
    }
}
