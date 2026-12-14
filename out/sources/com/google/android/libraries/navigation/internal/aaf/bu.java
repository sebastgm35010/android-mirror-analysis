package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.location.Location;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class bu implements bt, com.google.android.libraries.navigation.internal.dy.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Location f6367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.i f6368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dy.p f6369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dx.l f6370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ec.e f6371e = new com.google.android.libraries.navigation.internal.ec.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ac f6372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.my.a f6373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.t f6374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6375i;

    public bu(Context context, ac acVar, float f7, com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.navigation.internal.ir.e eVar) {
        this.f6370d = new com.google.android.libraries.navigation.internal.dx.p(aVar, false, null);
        this.f6368b = new com.google.android.libraries.navigation.internal.oj.i(new com.google.android.libraries.navigation.internal.oj.m(context.getResources().getDisplayMetrics(), f7));
        this.f6369c = new com.google.android.libraries.navigation.internal.dy.p(aVar, tVar, eVar, this, Optional.empty());
        this.f6373g = aVar;
        this.f6374h = tVar;
        this.f6372f = acVar;
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final float a() {
        if (this.f6367a == null) {
            return 0.0f;
        }
        this.f6370d.b(this.f6371e);
        return this.f6371e.f23679b;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bt
    public final com.google.android.libraries.navigation.internal.ol.d b(long j7, com.google.android.libraries.navigation.internal.ol.a aVar) {
        if (this.f6367a == null) {
            return aVar.a();
        }
        this.f6370d.i(this.f6374h);
        this.f6370d.k(this.f6373g.a());
        this.f6375i = this.f6368b.a(j7, aVar);
        return aVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final void c(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final void d() {
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final void e() {
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final boolean f(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f6370d.b(this.f6371e);
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = this.f6371e.f23678a;
        if (zVar2 == null) {
            return false;
        }
        zVar.U(zVar2);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final int g() {
        return 3;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bt
    public final int i() {
        return this.f6375i;
    }

    @Override // com.google.android.libraries.navigation.internal.dy.o
    public final com.google.android.libraries.navigation.internal.pu.a j() {
        return com.google.android.libraries.navigation.internal.pu.a.TRACKING;
    }
}
