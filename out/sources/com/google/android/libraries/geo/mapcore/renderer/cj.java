package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public enum cj implements ag {
    POLYLINE_DEACTIVATED(180001),
    POLYLINE_DEACTIVATED_WITH_STAMPS(180001),
    POLYLINE_DIMMED(180002),
    POLYLINE(180010),
    POLYLINE_OVERLAY,
    POLYLINE_MEASLES,
    STEP_ARROW_OVERLAY(180012),
    DISTANCE_TOOL_POLYLINE,
    DISTANCE_TOOL_MEASLE;


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f4782j = cc.f4722b + cc.values().length;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4784k;

    cj() {
        this(180010);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int a() {
        return f4782j + ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int b() {
        return ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final dv c() {
        return dv.POLYLINE_PASS;
    }

    cj(int i7) {
        this.f4784k = i7;
    }
}
