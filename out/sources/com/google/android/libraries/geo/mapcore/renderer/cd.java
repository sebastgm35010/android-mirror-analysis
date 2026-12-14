package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public enum cd implements ag {
    INDOOR_GROUND,
    INDOOR,
    INDOOR_LINES;


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f4727d = cl.f4789b + cl.values().length;

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int a() {
        return f4727d + ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int b() {
        return ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final dv c() {
        return dv.INDOOR_PASS;
    }
}
