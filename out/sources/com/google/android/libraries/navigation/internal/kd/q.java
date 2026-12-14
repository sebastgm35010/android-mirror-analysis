package com.google.android.libraries.navigation.internal.kd;

import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public static final y A;
    public static final y B;
    public static final y C;
    public static final y D;
    public static final y E;
    public static final y F;
    public static final y G;
    public static final y H;
    public static final y I;
    public static final y J;
    public static final y K;
    public static final y L;
    public static final y M;
    public static final y N;
    public static final y O;
    public static final z P;
    public static final y Q;
    public static final z R;
    public static final y S;
    public static final z T;
    public static final y U;
    public static final z V;
    public static final y W;
    public static final z X;
    public static final y Y;
    public static final z Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ae f27548a;
    public static final s aA;
    public static final y aB;
    private static final ez aC;
    public static final y aa;
    public static final y ab;
    public static final y ac;
    public static final y ad;
    public static final y ae;
    public static final y af;
    public static final y ag;
    public static final y ah;
    public static final y ai;
    public static final y aj;
    public static final y ak;
    public static final y al;
    public static final y am;
    public static final z an;
    public static final t ao;
    public static final z ap;
    public static final t aq;
    public static final y ar;
    public static final y as;
    public static final y at;
    public static final y au;
    public static final y av;
    public static final z aw;
    public static final y ax;
    public static final z ay;
    public static final y az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ae f27549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f27550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ae f27551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v f27552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v f27553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ae f27554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f27555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t f27556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ae f27557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ae f27558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ae f27559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final z f27560m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final y f27561n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final z f27562o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final t f27563p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ae f27564q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ae f27565r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ad f27566s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ae f27567t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final y f27568u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final y f27569v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final y f27570w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final y f27571x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final y f27572y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final y f27573z;

    static {
        ev evVar = new ev();
        evVar.e(com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE, "Base");
        evVar.e(com.google.android.libraries.navigation.internal.acg.an.GMM_MY_MAPS, "MyMapsTileOverlay");
        evVar.e(com.google.android.libraries.navigation.internal.acg.an.GMM_SPOTLIGHT_PERSONALIZED_SMARTMAPS, "PersonalizedSmartmaps");
        evVar.e(com.google.android.libraries.navigation.internal.acg.an.GMM_SPOTLIGHT_PERSONALIZED_SMARTMAPS_PER_TILE, "PersonalizedSmartmapsPertile");
        aC = evVar.d();
        x xVar = x.MAP;
        f27548a = new ae("FrameTime", xVar, 4, 2025);
        f27549b = new ae("UserPerceivedFrameTimeTarget30Fps", xVar, 4, 2025);
        f27550c = new z("FrameRateRegulatorLag", xVar, 4, 2025);
        f27551d = new ae("LabelingTimeToComplete", xVar, 4, 2025);
        f27552e = new v("LabelsFrameTime", xVar);
        f27553f = new v("BuildingsFrameTime", xVar);
        f27554g = new ae("NetworkTileFetchingDisabledTime", xVar, 4, 2025);
        f27555h = new t("StyleTableEpochUrlsNotAvailable", xVar, 4, 2025);
        f27556i = new t("StyleTablesFetchedFromNetwork", xVar, 4, 2025);
        f27557j = new ae("InitialMapLoadExplicitGlobalStyleFetchResponseTime", xVar, 4, 2025);
        f27558k = new ae("AfterMapLoadExplicitGlobalStyleFetchResponseTime", xVar, 4, 2025);
        f27559l = new ae("InitialMapLoadCommonStyleFetchResponseTime", xVar, 4, 2025);
        f27560m = new z("ExplicitStyleTableFetchIncompleteTime", xVar, 4, 2025);
        f27561n = new y("StyleTableFetchStatus", xVar, 4, 2025);
        f27562o = new z("StyleTableNumStyleEntriesUsed", xVar, 4, 2025);
        new z("TextureAtlasTotalBytes", xVar, 4, 2025);
        f27563p = new t("TileParseFailureCount", xVar, 4, 2025);
        f27564q = new ae("TilePrepTime", xVar, 4, 2025);
        f27565r = new ae("TilePrepTimeBaseMap", xVar, 4, 2025);
        f27566s = new ad("ViewportMixedEpochsTime", xVar, 12, 2300, b.f27472b);
        f27567t = new ae("TileUnpackTime", xVar, 4, 2025);
        f27568u = new y("TilesNotFoundInMemoryCache", xVar, 4, 2025);
        f27569v = new y("TilesFoundInMemoryCache", xVar, 4, 2025);
        f27570w = new y("TilesFetchedFromMemoryCacheNoUpdateRequired", xVar, 4, 2025);
        f27571x = new y("TilesPrefetchedPerTileExpired", xVar, 4, 2025);
        f27572y = new y("TilesNotFoundInDiskCache", xVar, 4, 2025);
        f27573z = new y("TilesFetchedEmptyTilesFromCache", xVar, 4, 2025);
        A = new y("TilesFetchedFromDiskCacheNoUpdateRequired", xVar, 4, 2025);
        B = new y("BaseTilesFetchedFromDiskCacheNoUpdateRequired", xVar, 4, 2026);
        C = new y("TilesPrefetchedNotFoundInDiskCache", xVar, 4, 2025);
        D = new y("TilesFetchedFromMemoryCache", xVar, 4, 2025);
        E = new y("TilesPrefetchedFromMemoryCache", xVar, 4, 2025);
        F = new y("TilesExpiredFromMemoryCache", xVar, 4, 2025);
        G = new y("TilesFetchedFromDiskCache", xVar, 4, 2025);
        H = new y("TilesPrefetchedFromDiskCache", xVar, 4, 2025);
        I = new y("TilesFetchedFromCacheNeedUpdatePertile", xVar, 4, 2025);
        J = new y("TilesFetchedFromCacheNeedUpdateDataVersion", xVar, 4, 2025);
        K = new y("TilesFetchedFromCacheNeedUpdateExperimentIds", xVar, 4, 2025);
        L = new y("TilesFetchedFromServerCacheMiss", xVar, 4, 2025);
        M = new y("TilesFetchedFromServerAsUpdate", xVar, 4, 2025);
        N = new y("TilesFetchedFromPaint", xVar, 4, 2025);
        O = new y("BaseTilesFetchedFromPaint", xVar, 4, 2026);
        new z("TilesFetchedFromGmmServerSize", xVar, 4, 2025);
        P = new z("TilesFetchedFromPaintSize", xVar, 4, 2025);
        Q = new y("TilesFetchedFromPaintUnchanged", xVar, 4, 2025);
        new z("TilesFetchedFromGmmServerUnchangedSize", xVar, 4, 2025);
        R = new z("TilesFetchedFromPaintUnchangedSize", xVar, 4, 2025);
        S = new y("TilesFetchedFromPaintUnchangedEpochMatch", xVar, 4, 2025);
        com.google.android.libraries.navigation.internal.kq.x xVar2 = com.google.android.libraries.navigation.internal.kq.al.f27705a;
        T = new z("TilesFetchedFromPaintUnchangedEpochMatchSize", xVar, xVar2);
        U = new y("TilesFetchedFromPaintUnchangedSameDataHash", xVar, 4, 2025);
        V = new z("TilesFetchedFromPaintUnchangedSameDataHashSize", xVar, xVar2);
        W = new y("TilesFetchedFromPaintUnchangedSameDataHashEpochBypassed", xVar, 4, 2025);
        X = new z("TilesFetchedFromPaintUnchangedSameDataHashEpochBypassedSize", xVar, xVar2);
        Y = new y("TilesFetchedFromPaintUnchangedFromOffroad", xVar, 4, 2025);
        Z = new z("TilesFetchedFromPaintUnchangedFromOffroadSize", xVar, xVar2);
        aa = new y("TilesFetchedFromPaintUpgradedVersion", xVar, 4, 2025);
        ab = new y("TilesFetchedFromPaintStatusOkEmpty", xVar, 4, 2025);
        ac = new y("TilesFetchedFromPaintStatusNotFound", xVar, 4, 2025);
        ad = new y("TilesFetchedFromPaintStatusBadRequest", xVar, 4, 2025);
        ae = new y("TilesFetchedFromPaintStatusServerError", xVar, 4, 2025);
        af = new y("TilesPrefetched", xVar, 4, 2025);
        ag = new y("BaseTilesPrefetched", xVar, 4, 2026);
        ah = new y("TileNotInDiskCache", xVar, 4, 2025);
        ai = new y("TileUnpackingFailedIoError", xVar, 4, 2025);
        aj = new y("TileUnpackingFailedMissingStyleTables", xVar, 4, 2025);
        ak = new y("TileUnpackingFailedParseFailure", xVar, 4, 2025);
        al = new y("TileUnpackingFailedUnsupportedFormat", xVar, 4, 2025);
        am = new y("TileUnpackingStyleTableMismatch", xVar, 4, 2025);
        an = new z("MapsStartupMissingTilesFullViewport", xVar, 4, 2025);
        ao = new t("ClientAreasTextureNotAvailable", xVar, 4, 2025);
        ap = new z("MapsStartupMissingTilesAllLabelsPlaced", xVar, 4, 2025);
        aq = new t("MapsViewportEmptyAtExit", xVar, 4, 2025);
        ar = new y("PaintRequestNotBatchedSource", xVar, 5, 2026);
        as = new y("TileStoreBaseTileSource", xVar, 4, 2025);
        at = new y("RenderingFps", xVar, 4, 2025);
        au = new y("RenderingDroppedFpsRate", xVar, 4, 2025);
        av = new y("RenderingJankRate", xVar, 4, 2025);
        aw = new z("RenderedFrames", xVar, 4, 2025);
        ax = new y("MaxTypedTextureFootprintBytes", xVar, 4, 2025);
        ay = new z("DirectHttpResourceUrlFetchLatency", xVar, 4, 2025);
        az = new y("DirectHttpResourceUrlFetchStatus", xVar, 4, 2025);
        aA = new s("AccessibilityStartupState", xVar, 4, 2025);
        aB = new y("PendingLabelingLoggingOpsCount", xVar, 7, 2025);
    }

    public static y a(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return new y("NetworkStatus".concat(String.valueOf(b(anVar))), x.MAP);
    }

    public static String b(com.google.android.libraries.navigation.internal.acg.an anVar) {
        ez ezVar = aC;
        if (ezVar.containsKey(anVar)) {
            return (String) ezVar.get(anVar);
        }
        String strName = anVar.name();
        if (strName.startsWith("GMM_")) {
            strName = strName.substring(4);
        }
        com.google.android.libraries.navigation.internal.ya.g gVar = com.google.android.libraries.navigation.internal.ya.g.f39526e;
        com.google.android.libraries.navigation.internal.ya.g gVar2 = com.google.android.libraries.navigation.internal.ya.g.f39525d;
        com.google.android.libraries.navigation.internal.ya.ar.q(gVar2);
        com.google.android.libraries.navigation.internal.ya.ar.q(strName);
        return gVar2 == gVar ? strName : gVar.a(gVar2, strName);
    }
}
