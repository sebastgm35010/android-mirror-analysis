package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public enum cg implements ag {
    OVERLAY_LABELS,
    MY_MAPS_LABELS,
    AR_MAPS_LABELS,
    NAVIGATION_ADS,
    STARS,
    TRAFFIC_INCIDENTS,
    SEARCH_RESULT_MEASLES,
    SEARCH_RESULT_ICONS,
    ADS,
    CLIENT_INJECTED_AREAS_ABOVE_LABELS,
    BIKESHARING_VEHICLE,
    TRANSIT_VEHICLE,
    DEBUG_TILE_BOUNDS,
    CALLOUT_LABEL,
    DEBUG_LABELS,
    CLIENT_INJECTED_AREAS_ABOVE_LABELS_AND_CALLOUTS,
    BLUE_DOT_CALLOUT,
    VISUAL_EXPLORE_CLUSTER,
    FRIEND_ACCURACY_CIRCLE,
    FRIEND,
    FRIEND_CLUSTER,
    SDK_INFO_WINDOW,
    PLACEMARK_LABELS,
    PLACEMARK,
    CALLOUT_LABEL_OVER_PLACEMARKS;


    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f4760z = cf.f4733b + cf.values().length;

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int a() {
        return f4760z + ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final int b() {
        return ordinal();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ag
    public final dv c() {
        return dv.NON_PORTED_CLIENT_INJECTED_PASS;
    }
}
