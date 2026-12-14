package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public enum cb implements ag {
    BUILDING;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4719b = cj.f4782j + cj.values().length;

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int a() {
        return f4719b + ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int b() {
        return ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final dv c() {
        return dv.BUILDING_PASS;
    }
}
