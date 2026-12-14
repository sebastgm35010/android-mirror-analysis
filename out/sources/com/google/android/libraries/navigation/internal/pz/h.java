package com.google.android.libraries.navigation.internal.pz;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.google.android.libraries.geo.mapcore.renderer.am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33124a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.renderer.ag f33125d;

    public h(com.google.android.libraries.geo.mapcore.renderer.ag agVar, int i7) {
        this(agVar, com.google.android.libraries.geo.mapcore.renderer.af.f4511a, i7);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final int h() {
        return this.f33124a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.am, com.google.android.libraries.geo.mapcore.renderer.ak
    public final com.google.android.libraries.geo.mapcore.renderer.ag i() {
        return this.f33125d;
    }

    public h(com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.geo.mapcore.renderer.af afVar, int i7) {
        super(agVar.c(), afVar);
        this.f33124a = i7;
        this.f33125d = agVar;
    }
}
