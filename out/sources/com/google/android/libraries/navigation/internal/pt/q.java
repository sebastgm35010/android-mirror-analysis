package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public af f32906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f32907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ace.b f32909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.oj.t f32910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f32911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public er f32912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.qo.c f32913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ay f32914i;

    public q(af afVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar, com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.navigation.internal.qo.c cVar, n nVar, ay ayVar, er erVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
        this.f32907b = zVar2;
        this.f32908c = false;
        this.f32906a = afVar;
        if (zVar != null) {
            zVar2.U(zVar);
            this.f32908c = true;
        }
        this.f32909d = bVar;
        this.f32910e = tVar;
        this.f32913h = cVar;
        this.f32911f = nVar;
        this.f32914i = ayVar;
        this.f32912g = erVar;
    }

    public final com.google.android.libraries.geo.mapcore.api.model.z a() {
        if (this.f32908c) {
            return this.f32907b;
        }
        return null;
    }
}
