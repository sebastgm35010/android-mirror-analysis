package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public enum cc implements ag {
    CLIENT_INJECTED_DRAW_ORDER;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4722b = ca.f4716b + ca.values().length;

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int a() {
        return f4722b + ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int b() {
        return ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final dv c() {
        return dv.CLIENT_INJECTED_PASS;
    }
}
