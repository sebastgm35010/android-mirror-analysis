package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public enum cm implements ag {
    TRANSIT;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4792b = cd.f4727d + cd.values().length;

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int a() {
        return f4792b + ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int b() {
        return ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final dv c() {
        return dv.TRANSIT_PASS;
    }
}
