package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f32882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final af f32883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f32885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ace.b f32887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final er f32888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e f32890i;

    public l(r rVar, af afVar, int i7, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar, er erVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
        this.f32885d = zVar2;
        this.f32886e = false;
        this.f32882a = rVar;
        this.f32883b = afVar;
        this.f32884c = i7;
        this.f32890i = null;
        if (zVar != null) {
            zVar2.U(zVar);
            this.f32886e = true;
        }
        this.f32887f = bVar;
        this.f32888g = erVar;
        this.f32889h = false;
    }
}
