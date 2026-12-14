package com.mapbox.navigation.core.trip.session.eh;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.internal.factory.EHorizonFactory;
import com.mapbox.navigation.base.internal.factory.RoadObjectFactory;
import com.mapbox.navigation.base.trip.model.eh.MatchableGeometry;
import com.mapbox.navigation.base.trip.model.eh.MatchableOpenLr;
import com.mapbox.navigation.base.trip.model.eh.MatchablePoint;
import com.mapbox.navigation.base.trip.model.eh.OpenLRStandard;
import com.mapbox.navigation.navigator.internal.MapboxNativeNavigator;
import com.mapbox.navigation.navigator.internal.NativeNavigatorRecreationObserver;
import com.mapbox.navigator.MatchingOptions;
import com.mapbox.navigator.PartialPolylineDistanceCalculationStrategy;
import com.mapbox.navigator.RoadObject;
import com.mapbox.navigator.RoadObjectMatcherError;
import com.mapbox.navigator.RoadObjectMatcherListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.e;
import kotlin.collections.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0006\u0010\u0010\u001a\u00020\fJ\u001e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0007J \u0010\u0015\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007J\"\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\b\b\u0001\u0010\u001c\u001a\u00020\u000fH\u0007J \u0010\u001d\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007J\u0018\u0010 \u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u0014H\u0007J \u0010\"\u001a\u00020\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007J\u001e\u0010%\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0007J \u0010'\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007J\u001e\u0010(\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0007J \u0010*\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007J$\u0010+\u001a\u00020\f2\u001a\u0010,\u001a\u0016\u0012\b\u0012\u00060.j\u0002`/\u0012\b\u0012\u000600j\u0002`10-H\u0002J\u000e\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/eh/RoadObjectMatcher;", "", "navigator", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "(Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;)V", "roadObjectMatcherListener", "com/mapbox/navigation/core/trip/session/eh/RoadObjectMatcher$roadObjectMatcherListener$1", "Lcom/mapbox/navigation/core/trip/session/eh/RoadObjectMatcher$roadObjectMatcherListener$1;", "roadObjectMatcherObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/trip/session/eh/RoadObjectMatcherObserver;", "cancel", "", "roadObjectIds", "", "", "cancelAll", "matchGantryObject", "roadObjectId", "gantry", "Lcom/mapbox/geojson/Point;", "matchGantryObjects", "matchableGeometries", "Lcom/mapbox/navigation/base/trip/model/eh/MatchableGeometry;", "useOnlyPreloadedTiles", "", "matchOpenLRObject", "openLRLocation", "openLRStandard", "matchOpenLRObjects", "matchableOpenLrs", "Lcom/mapbox/navigation/base/trip/model/eh/MatchableOpenLr;", "matchPointObject", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "matchPointObjects", "matchablePoints", "Lcom/mapbox/navigation/base/trip/model/eh/MatchablePoint;", "matchPolygonObject", TilequeryCriteria.TILEQUERY_GEOMETRY_POLYGON, "matchPolygonObjects", "matchPolylineObject", DirectionsCriteria.GEOMETRY_POLYLINE, "matchPolylineObjects", "notifyMatchingObservers", "result", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectMatcherError;", "Lcom/mapbox/navigation/core/trip/session/eh/SDKRoadObjectMatcherError;", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;", "Lcom/mapbox/navigation/core/trip/session/eh/SDKRoadObject;", "registerRoadObjectMatcherObserver", "roadObjectMatcherObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadObjectMatcher {

    @NotNull
    private final MapboxNativeNavigator navigator;

    @NotNull
    private final RoadObjectMatcher$roadObjectMatcherListener$1 roadObjectMatcherListener;

    @NotNull
    private final CopyOnWriteArraySet<RoadObjectMatcherObserver> roadObjectMatcherObservers;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.mapbox.navigation.core.trip.session.eh.RoadObjectMatcher$roadObjectMatcherListener$1] */
    public RoadObjectMatcher(@NotNull MapboxNativeNavigator navigator) {
        Intrinsics.j(navigator, "navigator");
        this.navigator = navigator;
        this.roadObjectMatcherObservers = new CopyOnWriteArraySet<>();
        navigator.setNativeNavigatorRecreationObserver(new NativeNavigatorRecreationObserver() { // from class: com.mapbox.navigation.core.trip.session.eh.b
            @Override // com.mapbox.navigation.navigator.internal.NativeNavigatorRecreationObserver
            public final void onNativeNavigatorRecreated() {
                RoadObjectMatcher.m2057_init_$lambda0(this.f45249a);
            }
        });
        this.roadObjectMatcherListener = new RoadObjectMatcherListener() { // from class: com.mapbox.navigation.core.trip.session.eh.RoadObjectMatcher$roadObjectMatcherListener$1
            @Override // com.mapbox.navigator.RoadObjectMatcherListener
            public void onMatchingCancelled(@NotNull String id) {
                Intrinsics.j(id, "id");
                Expected expectedCreateError = ExpectedFactory.createError(RoadObjectFactory.INSTANCE.buildRoadObjectMatchingError(new RoadObjectMatcherError("Matching cancelled", id)));
                Intrinsics.i(expectedCreateError, "createError(\n           …      )\n                )");
                this.this$0.notifyMatchingObservers(expectedCreateError);
            }

            @Override // com.mapbox.navigator.RoadObjectMatcherListener
            public void onRoadObjectMatched(@NotNull Expected<RoadObjectMatcherError, RoadObject> roadObject) {
                Expected expectedCreateError;
                Intrinsics.j(roadObject, "roadObject");
                if (roadObject.isValue()) {
                    RoadObjectFactory roadObjectFactory = RoadObjectFactory.INSTANCE;
                    RoadObject value = roadObject.getValue();
                    Intrinsics.g(value);
                    Intrinsics.i(value, "roadObject.value!!");
                    expectedCreateError = ExpectedFactory.createValue(roadObjectFactory.buildRoadObject(value));
                    Intrinsics.i(expectedCreateError, "{\n                    Ex…      )\n                }");
                } else {
                    RoadObjectFactory roadObjectFactory2 = RoadObjectFactory.INSTANCE;
                    RoadObjectMatcherError error = roadObject.getError();
                    Intrinsics.g(error);
                    Intrinsics.i(error, "roadObject.error!!");
                    expectedCreateError = ExpectedFactory.createError(roadObjectFactory2.buildRoadObjectMatchingError(error));
                    Intrinsics.i(expectedCreateError, "{\n                    Ex…      )\n                }");
                }
                this.this$0.notifyMatchingObservers(expectedCreateError);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m2057_init_$lambda0(RoadObjectMatcher this$0) {
        Intrinsics.j(this$0, "this$0");
        if (!this$0.roadObjectMatcherObservers.isEmpty()) {
            this$0.navigator.getRoadObjectMatcher().setListener(this$0.roadObjectMatcherListener);
        }
    }

    public static /* synthetic */ void matchGantryObjects$default(RoadObjectMatcher roadObjectMatcher, List list, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        roadObjectMatcher.matchGantryObjects(list, z6);
    }

    public static /* synthetic */ void matchOpenLRObjects$default(RoadObjectMatcher roadObjectMatcher, List list, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        roadObjectMatcher.matchOpenLRObjects(list, z6);
    }

    public static /* synthetic */ void matchPointObjects$default(RoadObjectMatcher roadObjectMatcher, List list, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        roadObjectMatcher.matchPointObjects(list, z6);
    }

    public static /* synthetic */ void matchPolygonObjects$default(RoadObjectMatcher roadObjectMatcher, List list, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        roadObjectMatcher.matchPolygonObjects(list, z6);
    }

    public static /* synthetic */ void matchPolylineObjects$default(RoadObjectMatcher roadObjectMatcher, List list, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        roadObjectMatcher.matchPolylineObjects(list, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyMatchingObservers(Expected<com.mapbox.navigation.base.trip.model.roadobject.RoadObjectMatcherError, com.mapbox.navigation.base.trip.model.roadobject.RoadObject> result) {
        Iterator<T> it = this.roadObjectMatcherObservers.iterator();
        while (it.hasNext()) {
            ((RoadObjectMatcherObserver) it.next()).onRoadObjectMatched(result);
        }
    }

    public final void cancel(@NotNull List<String> roadObjectIds) {
        Intrinsics.j(roadObjectIds, "roadObjectIds");
        this.navigator.getRoadObjectMatcher().cancel(roadObjectIds);
    }

    public final void cancelAll() {
        this.navigator.getRoadObjectMatcher().cancelAll();
    }

    @Deprecated(message = "Use matchGantryObjects() instead.", replaceWith = @ReplaceWith(expression = "matchGantryObject(listOf(MatchableGeometry(roadObjectId, gantry)))", imports = {"com.mapbox.navigation.base.trip.model.eh.MatchableGeometry"}))
    public final void matchGantryObject(@NotNull String roadObjectId, @NotNull List<Point> gantry) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(gantry, "gantry");
        this.navigator.getRoadObjectMatcher().matchGantries(e.e(EHorizonFactory.INSTANCE.buildNativeMatchableGeometry(new MatchableGeometry(roadObjectId, gantry))), new MatchingOptions(false, false, PartialPolylineDistanceCalculationStrategy.ONLY_MATCHED));
    }

    @JvmOverloads
    public final void matchGantryObjects(@NotNull List<MatchableGeometry> matchableGeometries) {
        Intrinsics.j(matchableGeometries, "matchableGeometries");
        matchGantryObjects$default(this, matchableGeometries, false, 2, null);
    }

    @Deprecated(message = "Use matchOpenLRObjects() instead", replaceWith = @ReplaceWith(expression = "matchOpenLRObjects(listOf(MatchableOpenLr(roadObjectId, openLRLocation, openLRStandard)))", imports = {"com.mapbox.navigation.base.trip.model.eh.MatchableOpenLr"}))
    public final void matchOpenLRObject(@NotNull String roadObjectId, @NotNull String openLRLocation, @OpenLRStandard.Type @NotNull String openLRStandard) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(openLRLocation, "openLRLocation");
        Intrinsics.j(openLRStandard, "openLRStandard");
        this.navigator.getRoadObjectMatcher().matchOpenLRs(e.e(EHorizonFactory.INSTANCE.buildNativeMatchableOpenLr(new MatchableOpenLr(roadObjectId, openLRLocation, openLRStandard))), new MatchingOptions(false, false, PartialPolylineDistanceCalculationStrategy.ONLY_MATCHED));
    }

    @JvmOverloads
    public final void matchOpenLRObjects(@NotNull List<MatchableOpenLr> matchableOpenLrs) {
        Intrinsics.j(matchableOpenLrs, "matchableOpenLrs");
        matchOpenLRObjects$default(this, matchableOpenLrs, false, 2, null);
    }

    @Deprecated(message = "Use matchPointObjects() instead.", replaceWith = @ReplaceWith(expression = "matchPointObject(listOf(MatchablePoint(roadObjectId, point)))", imports = {"com.mapbox.navigation.base.trip.model.eh.MatchablePoint"}))
    public final void matchPointObject(@NotNull String roadObjectId, @NotNull Point point) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(point, "point");
        this.navigator.getRoadObjectMatcher().matchPoints(e.e(EHorizonFactory.INSTANCE.buildNativeMatchablePoint(new MatchablePoint(roadObjectId, point, null, 4, null))), new MatchingOptions(false, false, PartialPolylineDistanceCalculationStrategy.ONLY_MATCHED));
    }

    @JvmOverloads
    public final void matchPointObjects(@NotNull List<MatchablePoint> matchablePoints) {
        Intrinsics.j(matchablePoints, "matchablePoints");
        matchPointObjects$default(this, matchablePoints, false, 2, null);
    }

    @Deprecated(message = "Use matchPolygonObjects() instead.", replaceWith = @ReplaceWith(expression = "matchPolygonObject(listOf(MatchableGeometry(roadObjectId, polygon)))", imports = {"com.mapbox.navigation.base.trip.model.eh.MatchableGeometry"}))
    public final void matchPolygonObject(@NotNull String roadObjectId, @NotNull List<Point> polygon) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(polygon, "polygon");
        this.navigator.getRoadObjectMatcher().matchPolygons(e.e(EHorizonFactory.INSTANCE.buildNativeMatchableGeometry(new MatchableGeometry(roadObjectId, polygon))), new MatchingOptions(false, false, PartialPolylineDistanceCalculationStrategy.ONLY_MATCHED));
    }

    @JvmOverloads
    public final void matchPolygonObjects(@NotNull List<MatchableGeometry> matchableGeometries) {
        Intrinsics.j(matchableGeometries, "matchableGeometries");
        matchPolygonObjects$default(this, matchableGeometries, false, 2, null);
    }

    @Deprecated(message = "Use matchPolylineObjects() instead.", replaceWith = @ReplaceWith(expression = "matchPolylineObject(listOf(MatchableGeometry(roadObjectId, polyline)))", imports = {"com.mapbox.navigation.base.trip.model.eh.MatchableGeometry"}))
    public final void matchPolylineObject(@NotNull String roadObjectId, @NotNull List<Point> polyline) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(polyline, "polyline");
        this.navigator.getRoadObjectMatcher().matchPolylines(e.e(EHorizonFactory.INSTANCE.buildNativeMatchableGeometry(new MatchableGeometry(roadObjectId, polyline))), new MatchingOptions(false, false, PartialPolylineDistanceCalculationStrategy.ONLY_MATCHED));
    }

    @JvmOverloads
    public final void matchPolylineObjects(@NotNull List<MatchableGeometry> matchableGeometries) {
        Intrinsics.j(matchableGeometries, "matchableGeometries");
        matchPolylineObjects$default(this, matchableGeometries, false, 2, null);
    }

    public final void registerRoadObjectMatcherObserver(@NotNull RoadObjectMatcherObserver roadObjectMatcherObserver) {
        Intrinsics.j(roadObjectMatcherObserver, "roadObjectMatcherObserver");
        if (this.roadObjectMatcherObservers.isEmpty()) {
            this.navigator.getRoadObjectMatcher().setListener(this.roadObjectMatcherListener);
        }
        this.roadObjectMatcherObservers.add(roadObjectMatcherObserver);
    }

    @JvmOverloads
    public final void matchGantryObjects(@NotNull List<MatchableGeometry> matchableGeometries, boolean useOnlyPreloadedTiles) {
        Intrinsics.j(matchableGeometries, "matchableGeometries");
        com.mapbox.navigator.RoadObjectMatcher roadObjectMatcher = this.navigator.getRoadObjectMatcher();
        List<MatchableGeometry> list = matchableGeometries;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(EHorizonFactory.INSTANCE.buildNativeMatchableGeometry((MatchableGeometry) it.next()));
        }
        roadObjectMatcher.matchGantries(arrayList, new MatchingOptions(useOnlyPreloadedTiles, false, PartialPolylineDistanceCalculationStrategy.ONLY_MATCHED));
    }

    @JvmOverloads
    public final void matchOpenLRObjects(@NotNull List<MatchableOpenLr> matchableOpenLrs, boolean useOnlyPreloadedTiles) {
        Intrinsics.j(matchableOpenLrs, "matchableOpenLrs");
        com.mapbox.navigator.RoadObjectMatcher roadObjectMatcher = this.navigator.getRoadObjectMatcher();
        List<MatchableOpenLr> list = matchableOpenLrs;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(EHorizonFactory.INSTANCE.buildNativeMatchableOpenLr((MatchableOpenLr) it.next()));
        }
        roadObjectMatcher.matchOpenLRs(arrayList, new MatchingOptions(useOnlyPreloadedTiles, false, PartialPolylineDistanceCalculationStrategy.ONLY_MATCHED));
    }

    @JvmOverloads
    public final void matchPointObjects(@NotNull List<MatchablePoint> matchablePoints, boolean useOnlyPreloadedTiles) {
        Intrinsics.j(matchablePoints, "matchablePoints");
        com.mapbox.navigator.RoadObjectMatcher roadObjectMatcher = this.navigator.getRoadObjectMatcher();
        List<MatchablePoint> list = matchablePoints;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(EHorizonFactory.INSTANCE.buildNativeMatchablePoint((MatchablePoint) it.next()));
        }
        roadObjectMatcher.matchPoints(arrayList, new MatchingOptions(useOnlyPreloadedTiles, false, PartialPolylineDistanceCalculationStrategy.ONLY_MATCHED));
    }

    @JvmOverloads
    public final void matchPolygonObjects(@NotNull List<MatchableGeometry> matchableGeometries, boolean useOnlyPreloadedTiles) {
        Intrinsics.j(matchableGeometries, "matchableGeometries");
        com.mapbox.navigator.RoadObjectMatcher roadObjectMatcher = this.navigator.getRoadObjectMatcher();
        List<MatchableGeometry> list = matchableGeometries;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(EHorizonFactory.INSTANCE.buildNativeMatchableGeometry((MatchableGeometry) it.next()));
        }
        roadObjectMatcher.matchPolygons(arrayList, new MatchingOptions(useOnlyPreloadedTiles, false, PartialPolylineDistanceCalculationStrategy.ONLY_MATCHED));
    }

    @JvmOverloads
    public final void matchPolylineObjects(@NotNull List<MatchableGeometry> matchableGeometries, boolean useOnlyPreloadedTiles) {
        Intrinsics.j(matchableGeometries, "matchableGeometries");
        com.mapbox.navigator.RoadObjectMatcher roadObjectMatcher = this.navigator.getRoadObjectMatcher();
        List<MatchableGeometry> list = matchableGeometries;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(EHorizonFactory.INSTANCE.buildNativeMatchableGeometry((MatchableGeometry) it.next()));
        }
        roadObjectMatcher.matchPolylines(arrayList, new MatchingOptions(useOnlyPreloadedTiles, false, PartialPolylineDistanceCalculationStrategy.ONLY_MATCHED));
    }
}
