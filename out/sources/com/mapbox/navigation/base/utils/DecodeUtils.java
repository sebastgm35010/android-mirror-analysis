package com.mapbox.navigation.base.utils;

import android.util.LruCache;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.common.LoggingLevel;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.utils.PolylineUtils;
import com.mapbox.navigation.base.internal.utils.DirectionsRouteEx;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.k;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001(B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\r\u0010\u0014\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u0015J\u001b\u0010\u0016\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\fH\u0001¢\u0006\u0002\b\u0018J\u0016\u0010\u0019\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\fH\u0002J\f\u0010\u001b\u001a\u00020\u001c*\u00020\u0012H\u0007J\u0012\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\f*\u00020\u0012H\u0007J\f\u0010\u001e\u001a\u00020\u000b*\u00020\u0012H\u0002JB\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\f* \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\b2\b\u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\f\u0010\u0013\u001a\u00020\u000b*\u00020\u0012H\u0002J\f\u0010!\u001a\u00020\n*\u00020\u0012H\u0002J\u0014\u0010\"\u001a\u00020\u001c*\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0007J\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\f*\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0007J\u0018\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\f0\f*\u00020\u0012H\u0007J\u001e\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\f0\f*\u00020\u0012H\u0007R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0007\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\bX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u000e\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mapbox/navigation/base/utils/DecodeUtils;", "", "()V", "cachedRoutes", "Ljava/util/ArrayList;", "Lcom/mapbox/navigation/base/utils/DecodeUtils$CachedRouteInfo;", "Lkotlin/collections/ArrayList;", "completeGeometryDecodeCache", "Landroid/util/LruCache;", "Lkotlin/Pair;", "", "", "", "Lcom/mapbox/geojson/Point;", "stepsGeometryDecodeCache", "cacheRoute", "", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "precision", "clearCacheInternal", "clearCacheInternal$libnavigation_base_release", "clearCacheInternalExceptFor", MapExtensionsKt.ROUTES_SOURCE, "clearCacheInternalExceptFor$libnavigation_base_release", "removeAllRoutesExcept", "routesToKeep", "completeGeometryToLineString", "Lcom/mapbox/geojson/LineString;", "completeGeometryToPoints", "countSteps", "getOrDecode", "geometry", "routeIdForLogs", "stepGeometryToLineString", "legStep", "Lcom/mapbox/api/directions/v5/models/LegStep;", "stepGeometryToPoints", "stepsGeometryToLineString", "stepsGeometryToPoints", "CachedRouteInfo", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DecodeUtils {

    @NotNull
    public static final DecodeUtils INSTANCE = new DecodeUtils();

    @NotNull
    private static final LruCache<Pair<String, Integer>, List<Point>> completeGeometryDecodeCache = new LruCache<>(3);

    @NotNull
    private static final LruCache<Pair<String, Integer>, List<Point>> stepsGeometryDecodeCache = new LruCache<>(1);

    @NotNull
    private static final ArrayList<CachedRouteInfo> cachedRoutes = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/base/utils/DecodeUtils$CachedRouteInfo;", "", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "precision", "", "stepCount", "(Lcom/mapbox/api/directions/v5/models/DirectionsRoute;II)V", "getPrecision", "()I", "getRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getStepCount", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class CachedRouteInfo {
        private final int precision;

        @NotNull
        private final DirectionsRoute route;
        private final int stepCount;

        public CachedRouteInfo(@NotNull DirectionsRoute route, int i7, int i8) {
            Intrinsics.j(route, "route");
            this.route = route;
            this.precision = i7;
            this.stepCount = i8;
        }

        public final int getPrecision() {
            return this.precision;
        }

        @NotNull
        public final DirectionsRoute getRoute() {
            return this.route;
        }

        public final int getStepCount() {
            return this.stepCount;
        }
    }

    private DecodeUtils() {
    }

    private final void cacheRoute(final DirectionsRoute route, final int precision) {
        int iCountSteps = countSteps(route);
        LruCache<Pair<String, Integer>, List<Point>> lruCache = stepsGeometryDecodeCache;
        synchronized (lruCache) {
            try {
                ArrayList<CachedRouteInfo> arrayList = cachedRoutes;
                k.H(arrayList, new Function1<CachedRouteInfo, Boolean>() { // from class: com.mapbox.navigation.base.utils.DecodeUtils$cacheRoute$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final Boolean invoke(@NotNull DecodeUtils.CachedRouteInfo it) {
                        Intrinsics.j(it, "it");
                        return Boolean.valueOf(DirectionsRouteEx.isSameRoute(it.getRoute(), route) && it.getPrecision() == precision);
                    }
                });
                if (arrayList.size() > 2) {
                    k.I(arrayList);
                }
                arrayList.add(new CachedRouteInfo(route, precision, iCountSteps));
                Iterator<T> it = arrayList.iterator();
                int stepCount = 0;
                while (it.hasNext()) {
                    stepCount += ((CachedRouteInfo) it.next()).getStepCount();
                }
                lruCache.resize(d.f(stepCount, 1));
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @JvmStatic
    public static final void clearCacheInternal$libnavigation_base_release() {
        LruCache<Pair<String, Integer>, List<Point>> lruCache = stepsGeometryDecodeCache;
        synchronized (lruCache) {
            cachedRoutes.clear();
            lruCache.evictAll();
            lruCache.resize(1);
            Unit unit = Unit.f48771a;
        }
        completeGeometryDecodeCache.evictAll();
    }

    @JvmStatic
    public static final void clearCacheInternalExceptFor$libnavigation_base_release(@NotNull List<? extends DirectionsRoute> routes) {
        Intrinsics.j(routes, "routes");
        INSTANCE.removeAllRoutesExcept(routes);
    }

    @JvmStatic
    @NotNull
    public static final LineString completeGeometryToLineString(@NotNull DirectionsRoute directionsRoute) {
        Intrinsics.j(directionsRoute, "<this>");
        LineString lineStringFromLngLats = LineString.fromLngLats(completeGeometryToPoints(directionsRoute));
        Intrinsics.i(lineStringFromLngLats, "fromLngLats(completeGeometryToPoints())");
        return lineStringFromLngLats;
    }

    @JvmStatic
    @NotNull
    public static final List<Point> completeGeometryToPoints(@NotNull DirectionsRoute directionsRoute) {
        Intrinsics.j(directionsRoute, "<this>");
        DecodeUtils decodeUtils = INSTANCE;
        return decodeUtils.getOrDecode(completeGeometryDecodeCache, directionsRoute.geometry(), decodeUtils.precision(directionsRoute));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    private final int countSteps(DirectionsRoute directionsRoute) {
        int i7;
        List<RouteLeg> listLegs = directionsRoute.legs();
        if (listLegs == null) {
            return 0;
        }
        Iterator<T> it = listLegs.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            List<LegStep> listSteps = ((RouteLeg) it.next()).steps();
            if (listSteps == null) {
                i7 = 0;
            } else {
                List<LegStep> list = listSteps;
                if ((list instanceof Collection) && list.isEmpty()) {
                    i7 = 0;
                } else {
                    Iterator<T> it2 = list.iterator();
                    i7 = 0;
                    while (it2.hasNext()) {
                        if (((LegStep) it2.next()).geometry() != null && (i7 = i7 + 1) < 0) {
                            f.t();
                        }
                    }
                }
            }
            i8 += i7;
        }
        return i8;
    }

    private final List<Point> getOrDecode(LruCache<Pair<String, Integer>, List<Point>> lruCache, String str, int i7) {
        List<Point> listDecode;
        if (str == null) {
            return f.k();
        }
        synchronized (lruCache) {
            Pair<String, Integer> pairA = TuplesKt.a(str, Integer.valueOf(i7));
            listDecode = lruCache.get(pairA);
            if (listDecode == null) {
                listDecode = PolylineUtils.decode(str, i7);
                lruCache.put(pairA, listDecode);
                Intrinsics.i(listDecode, "decode(geometry, precision).also { put(key, it) }");
            }
        }
        return listDecode;
    }

    private final int precision(DirectionsRoute directionsRoute) {
        RouteOptions routeOptions = directionsRoute.routeOptions();
        return Intrinsics.e(routeOptions == null ? null : routeOptions.geometries(), DirectionsCriteria.GEOMETRY_POLYLINE) ? 5 : 6;
    }

    private final void removeAllRoutesExcept(List<? extends DirectionsRoute> routesToKeep) {
        synchronized (stepsGeometryDecodeCache) {
            try {
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                    LoggerProviderKt.logD("Looking for routes to remove among cached: " + CollectionsKt___CollectionsKt.p0(cachedRoutes, ",", null, null, 0, null, new Function1<CachedRouteInfo, CharSequence>() { // from class: com.mapbox.navigation.base.utils.DecodeUtils$removeAllRoutesExcept$1$1$1
                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final CharSequence invoke(@NotNull DecodeUtils.CachedRouteInfo it) {
                            Intrinsics.j(it, "it");
                            return DecodeUtils.INSTANCE.routeIdForLogs(it.getRoute());
                        }
                    }, 30, null) + ", while " + CollectionsKt___CollectionsKt.p0(routesToKeep, ",", null, null, 0, null, new Function1<DirectionsRoute, CharSequence>() { // from class: com.mapbox.navigation.base.utils.DecodeUtils$removeAllRoutesExcept$1$1$2
                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final CharSequence invoke(@NotNull DirectionsRoute it) {
                            Intrinsics.j(it, "it");
                            return DecodeUtils.INSTANCE.routeIdForLogs(it);
                        }
                    }, 30, null) + " should be kept", "DecodeUtils");
                }
                ArrayList<CachedRouteInfo> arrayList = cachedRoutes;
                ArrayList<CachedRouteInfo> arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    CachedRouteInfo cachedRouteInfo = (CachedRouteInfo) obj;
                    List<? extends DirectionsRoute> list = routesToKeep;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (!DirectionsRouteEx.isSameRoute(cachedRouteInfo.getRoute(), (DirectionsRoute) it.next()));
                    }
                    arrayList2.add(obj);
                }
                for (CachedRouteInfo cachedRouteInfo2 : arrayList2) {
                    if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                        LoggerProviderKt.logD(Intrinsics.s("Cleaning steps geometry caches for route: ", INSTANCE.routeIdForLogs(cachedRouteInfo2.getRoute())), "DecodeUtils");
                    }
                    DirectionsRoute route = cachedRouteInfo2.getRoute();
                    List<RouteLeg> listLegs = cachedRouteInfo2.getRoute().legs();
                    if (listLegs != null) {
                        Iterator<T> it2 = listLegs.iterator();
                        while (it2.hasNext()) {
                            List<LegStep> listSteps = ((RouteLeg) it2.next()).steps();
                            if (listSteps != null) {
                                Iterator<T> it3 = listSteps.iterator();
                                while (it3.hasNext()) {
                                    String strGeometry = ((LegStep) it3.next()).geometry();
                                    if (strGeometry != null) {
                                        stepsGeometryDecodeCache.remove(TuplesKt.a(strGeometry, Integer.valueOf(INSTANCE.precision(route))));
                                    }
                                }
                            }
                        }
                    }
                    cachedRoutes.remove(cachedRouteInfo2);
                }
                LruCache<Pair<String, Integer>, List<Point>> lruCache = stepsGeometryDecodeCache;
                Iterator<T> it4 = cachedRoutes.iterator();
                int stepCount = 0;
                while (it4.hasNext()) {
                    stepCount += ((CachedRouteInfo) it4.next()).getStepCount();
                }
                lruCache.resize(d.f(stepCount, 1));
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String routeIdForLogs(DirectionsRoute directionsRoute) {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) directionsRoute.requestUuid());
        sb.append('#');
        sb.append((Object) directionsRoute.routeIndex());
        return sb.toString();
    }

    @JvmStatic
    @NotNull
    public static final LineString stepGeometryToLineString(@NotNull DirectionsRoute directionsRoute, @NotNull LegStep legStep) {
        Intrinsics.j(directionsRoute, "<this>");
        Intrinsics.j(legStep, "legStep");
        LineString lineStringFromLngLats = LineString.fromLngLats(stepGeometryToPoints(directionsRoute, legStep));
        Intrinsics.i(lineStringFromLngLats, "fromLngLats(stepGeometryToPoints(legStep))");
        return lineStringFromLngLats;
    }

    @JvmStatic
    @NotNull
    public static final List<Point> stepGeometryToPoints(@NotNull DirectionsRoute directionsRoute, @NotNull LegStep legStep) {
        Intrinsics.j(directionsRoute, "<this>");
        Intrinsics.j(legStep, "legStep");
        DecodeUtils decodeUtils = INSTANCE;
        int iPrecision = decodeUtils.precision(directionsRoute);
        decodeUtils.cacheRoute(directionsRoute, iPrecision);
        return decodeUtils.getOrDecode(stepsGeometryDecodeCache, legStep.geometry(), iPrecision);
    }

    @JvmStatic
    @NotNull
    public static final List<List<LineString>> stepsGeometryToLineString(@NotNull DirectionsRoute directionsRoute) {
        List<LineString> arrayList;
        Intrinsics.j(directionsRoute, "<this>");
        DecodeUtils decodeUtils = INSTANCE;
        int iPrecision = decodeUtils.precision(directionsRoute);
        decodeUtils.cacheRoute(directionsRoute, iPrecision);
        List<RouteLeg> listLegs = directionsRoute.legs();
        ArrayList arrayList2 = null;
        if (listLegs != null) {
            List<RouteLeg> list = listLegs;
            ArrayList arrayList3 = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<LegStep> listSteps = ((RouteLeg) it.next()).steps();
                if (listSteps == null) {
                    arrayList = null;
                } else {
                    List<LegStep> list2 = listSteps;
                    arrayList = new ArrayList<>(g.v(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(LineString.fromLngLats(INSTANCE.getOrDecode(stepsGeometryDecodeCache, ((LegStep) it2.next()).geometry(), iPrecision)));
                    }
                }
                if (arrayList == null) {
                    arrayList = f.k();
                }
                arrayList3.add(arrayList);
            }
            arrayList2 = arrayList3;
        }
        return arrayList2 != null ? arrayList2 : f.k();
    }

    @JvmStatic
    @NotNull
    public static final List<List<List<Point>>> stepsGeometryToPoints(@NotNull DirectionsRoute directionsRoute) {
        List<List<Point>> arrayList;
        Intrinsics.j(directionsRoute, "<this>");
        DecodeUtils decodeUtils = INSTANCE;
        int iPrecision = decodeUtils.precision(directionsRoute);
        decodeUtils.cacheRoute(directionsRoute, iPrecision);
        List<RouteLeg> listLegs = directionsRoute.legs();
        ArrayList arrayList2 = null;
        if (listLegs != null) {
            List<RouteLeg> list = listLegs;
            ArrayList arrayList3 = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<LegStep> listSteps = ((RouteLeg) it.next()).steps();
                if (listSteps == null) {
                    arrayList = null;
                } else {
                    List<LegStep> list2 = listSteps;
                    arrayList = new ArrayList<>(g.v(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(INSTANCE.getOrDecode(stepsGeometryDecodeCache, ((LegStep) it2.next()).geometry(), iPrecision));
                    }
                }
                if (arrayList == null) {
                    arrayList = f.k();
                }
                arrayList3.add(arrayList);
            }
            arrayList2 = arrayList3;
        }
        return arrayList2 != null ? arrayList2 : f.k();
    }
}
