package com.google.android.libraries.navigation.internal.kd;

import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ez f27574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ez f27575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ez f27576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ez f27577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ez f27578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ez f27579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ez f27580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ez f27581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ez f27582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ez f27583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ez f27584k;

    static {
        com.google.android.libraries.navigation.internal.ke.a aVar = com.google.android.libraries.navigation.internal.ke.a.PRIMARY_MAP;
        x xVar = x.MAP_STARTUP_PERFORMANCE;
        z zVar = new z("MapsStartupActivityCreationToFirstMapTileTime", xVar);
        com.google.android.libraries.navigation.internal.ke.a aVar2 = com.google.android.libraries.navigation.internal.ke.a.AUXILIARY_CLUSTER_MAP;
        f27574a = ez.l(aVar, zVar, aVar2, new z("AuxiliaryMapsStartupActivityCreationToFirstMapTileTime", xVar));
        f27575b = ez.l(aVar, new z("MapsStartupActivityCreationToLastMapTileTime", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToLastMapTileTime", xVar));
        ez.l(aVar, new z("MapsStartupActivityCreationToLastMapTileTimeEITDirections", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToLastMapTileTimeEITDirections", xVar));
        ez.l(aVar, new z("MapsStartupActivityCreationToLastMapTileTimeEITMain", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToLastMapTileTimeEITMain", xVar));
        ez.l(aVar, new z("MapsStartupActivityCreationToLastMapTileTimeEITNavigation", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToLastMapTileTimeEITNavigation", xVar));
        ez.l(aVar, new z("MapsStartupActivityCreationToLastMapTileTimeEITSearch", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToLastMapTileTimeEITSearch", xVar));
        f27576c = ez.l(aVar, new z("MapsStartupActivityCreationToBasemapTilesLoadedTime", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToBasemapTilesLoadedTime", xVar));
        f27577d = ez.l(aVar, new z("MapsStartupActivityCreationToBasemapLabelsLoadedTime", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToBasemapLabelsLoadedTime", xVar));
        f27578e = ez.l(aVar, new z("MapsStartupActivityCreationToAllLabelsPlacedTime", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToAllLabelsPlacedTime", xVar));
        ez.l(aVar, new z("MapsStartupActivityCreationToAllLabelsPlacedTimeEITDirections", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToAllLabelsPlacedTimeEITDirections", xVar));
        ez.l(aVar, new z("MapsStartupActivityCreationToAllLabelsPlacedTimeEITMain", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToAllLabelsPlacedTimeEITMain", xVar));
        ez.l(aVar, new z("MapsStartupActivityCreationToAllLabelsPlacedTimeEITNavigation", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToAllLabelsPlacedTimeEITNavigation", xVar));
        ez.l(aVar, new z("MapsStartupActivityCreationToAllLabelsPlacedTimeEITSearch", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToAllLabelsPlacedTimeEITSearch", xVar));
        f27579f = ez.l(aVar, new t("MapsStartupFirstViewportInterrupted", xVar), aVar2, new t("AuxiliaryMapsStartupFirstViewportInterrupted", xVar));
        f27580g = ez.l(aVar, new z("MapsStartupActivityCreationToFullViewport", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToFullViewport", xVar));
        f27581h = ez.l(aVar, new ad("MapsStartupCameraPositionToLocationFixTime", xVar), aVar2, new ad("AuxiliaryMapsStartupCameraPositionToLocationFixTime", xVar));
        f27582i = ez.l(aVar, new ad("MapsStartupStartTileFetchingToLocationFixTime", xVar), aVar2, new ad("AuxiliaryMapsStartupStartTileFetchingToLocationFixTime", xVar));
        f27583j = ez.l(aVar, new z("MapsStartupWithOobFragmentAllLabelsPlacedTime", xVar), aVar2, new z("AuxiliaryMapsStartupWithOobFragmentAllLabelsPlacedTime", xVar));
        f27584k = ez.l(aVar, new z("MapsStartupActivityCreationToInterruptionTime", xVar), aVar2, new z("AuxiliaryMapsStartupActivityCreationToInterruptionTime", xVar));
    }
}
