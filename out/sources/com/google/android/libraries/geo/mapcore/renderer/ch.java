package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public enum ch implements ag {
    NAV_POLYLINE;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4762b = cb.f4719b + cb.values().length;

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int a() {
        return f4762b + ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int b() {
        return ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final dv c() {
        return dv.OCCLUDED_ROUTES_PASS;
    }
}
