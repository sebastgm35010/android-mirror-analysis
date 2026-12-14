package com.mapbox.navigation.ui.maps.route.arrow.api;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteStepProgress;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils;
import com.mapbox.navigation.ui.maps.route.arrow.model.ArrowAddedValue;
import com.mapbox.navigation.ui.maps.route.arrow.model.ArrowVisibilityChangeValue;
import com.mapbox.navigation.ui.maps.route.arrow.model.ClearArrowsValue;
import com.mapbox.navigation.ui.maps.route.arrow.model.InvalidPointError;
import com.mapbox.navigation.ui.maps.route.arrow.model.ManeuverArrow;
import com.mapbox.navigation.ui.maps.route.arrow.model.RemoveArrowValue;
import com.mapbox.navigation.ui.maps.route.arrow.model.UpdateManeuverArrowValue;
import com.mapbox.turf.TurfMeasurement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000b\u001a\u00020\u0005J\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015J\u001a\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0015H\u0002J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\u001a\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0015H\u0002J\"\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u00152\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\nJ\u000e\u0010!\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020\u001fJ \u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/arrow/api/MapboxRouteArrowApi;", "", "()V", "arrows", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/ManeuverArrow;", "maneuverPoints", "addArrow", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/InvalidPointError;", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/ArrowAddedValue;", "arrow", "addUpcomingManeuverArrow", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/UpdateManeuverArrowValue;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "clearArrows", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/ClearArrowsValue;", "getArrowHeadFeatureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "getArrows", "", "getHideArrowModifications", "Lkotlin/Pair;", "", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "getManeuverArrow", "getShaftFeatureCollection", "getShowArrowModifications", "getVisibilityChanges", "hideManeuverArrow", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/ArrowVisibilityChangeValue;", "redraw", "removeArrow", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/RemoveArrowValue;", "showManeuverArrow", "wrap", "", EasyDriveProp.VALUE, "min", "max", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxRouteArrowApi {

    @NotNull
    private ManeuverArrow maneuverPoints = new ManeuverArrow(f.k());

    @NotNull
    private final CopyOnWriteArrayList<ManeuverArrow> arrows = new CopyOnWriteArrayList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addUpcomingManeuverArrow$lambda-0, reason: not valid java name */
    public static final UpdateManeuverArrowValue m2149addUpcomingManeuverArrow$lambda0(List visibilityChanges, ArrowAddedValue value) {
        Intrinsics.j(visibilityChanges, "$visibilityChanges");
        Intrinsics.j(value, "value");
        List<Feature> listFeatures = value.getArrowShaftFeatureCollection().features();
        Feature feature = listFeatures == null ? null : (Feature) CollectionsKt___CollectionsKt.i0(listFeatures);
        List<Feature> listFeatures2 = value.getArrowHeadFeatureCollection().features();
        return new UpdateManeuverArrowValue(visibilityChanges, feature, listFeatures2 != null ? (Feature) CollectionsKt___CollectionsKt.i0(listFeatures2) : null);
    }

    private final FeatureCollection getArrowHeadFeatureCollection() {
        CopyOnWriteArrayList<ManeuverArrow> copyOnWriteArrayList = this.arrows;
        ArrayList arrayList = new ArrayList(g.v(copyOnWriteArrayList, 10));
        for (ManeuverArrow maneuverArrow : copyOnWriteArrayList) {
            double dBearing = TurfMeasurement.bearing(maneuverArrow.getPoints().get(maneuverArrow.getPoints().size() - 2), maneuverArrow.getPoints().get(maneuverArrow.getPoints().size() - 1));
            Feature featureFromGeometry = Feature.fromGeometry(maneuverArrow.getPoints().get(maneuverArrow.getPoints().size() - 1));
            featureFromGeometry.addNumberProperty(RouteLayerConstants.ARROW_BEARING, Double.valueOf(wrap(dBearing, 0.0d, 360.0d)));
            arrayList.add(featureFromGeometry);
        }
        FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(arrayList);
        Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(arrowHeadFeatures)");
        return featureCollectionFromFeatures;
    }

    private final List<Pair<String, Visibility>> getHideArrowModifications() {
        Visibility visibility = Visibility.NONE;
        return f.n(new Pair(RouteLayerConstants.ARROW_SHAFT_LINE_LAYER_ID, visibility), new Pair(RouteLayerConstants.ARROW_SHAFT_CASING_LINE_LAYER_ID, visibility), new Pair(RouteLayerConstants.ARROW_HEAD_CASING_LAYER_ID, visibility), new Pair(RouteLayerConstants.ARROW_HEAD_LAYER_ID, visibility));
    }

    private final ManeuverArrow getManeuverArrow(RouteProgress routeProgress) {
        return new ManeuverArrow(RouteArrowUtils.INSTANCE.obtainArrowPointsFrom(routeProgress));
    }

    private final FeatureCollection getShaftFeatureCollection() {
        CopyOnWriteArrayList<ManeuverArrow> copyOnWriteArrayList = this.arrows;
        ArrayList arrayList = new ArrayList(g.v(copyOnWriteArrayList, 10));
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(LineString.fromLngLats(((ManeuverArrow) it.next()).getPoints()));
        }
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Feature.fromGeometry((LineString) it2.next()));
        }
        FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(arrayList2);
        Intrinsics.i(featureCollectionFromFeatures, "fromFeatures(shaftFeatures)");
        return featureCollectionFromFeatures;
    }

    private final List<Pair<String, Visibility>> getShowArrowModifications() {
        Visibility visibility = Visibility.VISIBLE;
        return f.n(new Pair(RouteLayerConstants.ARROW_SHAFT_LINE_LAYER_ID, visibility), new Pair(RouteLayerConstants.ARROW_SHAFT_CASING_LINE_LAYER_ID, visibility), new Pair(RouteLayerConstants.ARROW_HEAD_CASING_LAYER_ID, visibility), new Pair(RouteLayerConstants.ARROW_HEAD_LAYER_ID, visibility));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    private final List<Pair<String, Visibility>> getVisibilityChanges(RouteProgress routeProgress) {
        boolean z6;
        boolean z7 = true;
        if (routeProgress.getUpcomingStepPoints() != null) {
            List<Point> upcomingStepPoints = routeProgress.getUpcomingStepPoints();
            Intrinsics.g(upcomingStepPoints);
            if (upcomingStepPoints.size() < 2) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = true;
        }
        if (routeProgress.getCurrentLegProgress() != null) {
            RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
            Intrinsics.g(currentLegProgress);
            if (currentLegProgress.getCurrentStepProgress() != null) {
                RouteLegProgress currentLegProgress2 = routeProgress.getCurrentLegProgress();
                Intrinsics.g(currentLegProgress2);
                RouteStepProgress currentStepProgress = currentLegProgress2.getCurrentStepProgress();
                Intrinsics.g(currentStepProgress);
                if (currentStepProgress.getStepPoints() != null) {
                    RouteLegProgress currentLegProgress3 = routeProgress.getCurrentLegProgress();
                    Intrinsics.g(currentLegProgress3);
                    RouteStepProgress currentStepProgress2 = currentLegProgress3.getCurrentStepProgress();
                    Intrinsics.g(currentStepProgress2);
                    List<Point> stepPoints = currentStepProgress2.getStepPoints();
                    Intrinsics.g(stepPoints);
                    if (stepPoints.size() >= 2) {
                        z7 = false;
                    }
                }
            }
        }
        return (z6 || z7) ? getHideArrowModifications() : getShowArrowModifications();
    }

    private final double wrap(double value, double min, double max) {
        double d7 = max - min;
        return ((((value - min) % d7) + d7) % d7) + min;
    }

    @NotNull
    public final Expected<InvalidPointError, ArrowAddedValue> addArrow(@NotNull ManeuverArrow arrow) {
        Intrinsics.j(arrow, "arrow");
        if (arrow.getPoints().size() < 2) {
            Expected<InvalidPointError, ArrowAddedValue> expectedCreateError = ExpectedFactory.createError(new InvalidPointError("An arrow must have at least 2 points.", null));
            Intrinsics.i(expectedCreateError, "createError(\n           …          )\n            )");
            return expectedCreateError;
        }
        this.arrows.add(arrow);
        Expected<InvalidPointError, ArrowAddedValue> expectedCreateValue = ExpectedFactory.createValue(new ArrowAddedValue(getShaftFeatureCollection(), getArrowHeadFeatureCollection()));
        Intrinsics.i(expectedCreateValue, "createValue(\n           …)\n            )\n        )");
        return expectedCreateValue;
    }

    @NotNull
    public final Expected<InvalidPointError, UpdateManeuverArrowValue> addUpcomingManeuverArrow(@NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        final List<Pair<String, Visibility>> visibilityChanges = getVisibilityChanges(routeProgress);
        removeArrow(this.maneuverPoints);
        ManeuverArrow maneuverArrow = getManeuverArrow(routeProgress);
        this.maneuverPoints = maneuverArrow;
        Expected expectedMapValue = addArrow(maneuverArrow).mapValue(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.arrow.api.a
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteArrowApi.m2149addUpcomingManeuverArrow$lambda0(visibilityChanges, (ArrowAddedValue) obj);
            }
        });
        Intrinsics.i(expectedMapValue, "addArrow(maneuverPoints)…)\n            )\n        }");
        return expectedMapValue;
    }

    @NotNull
    public final ClearArrowsValue clearArrows() {
        this.arrows.clear();
        this.maneuverPoints = new ManeuverArrow(f.k());
        return new ClearArrowsValue(getShaftFeatureCollection(), getArrowHeadFeatureCollection());
    }

    @NotNull
    public final List<ManeuverArrow> getArrows() {
        return CollectionsKt___CollectionsKt.S0(this.arrows);
    }

    @NotNull
    public final ArrowVisibilityChangeValue hideManeuverArrow() {
        return new ArrowVisibilityChangeValue(getHideArrowModifications());
    }

    @NotNull
    public final ArrowAddedValue redraw() {
        return new ArrowAddedValue(getShaftFeatureCollection(), getArrowHeadFeatureCollection());
    }

    @NotNull
    public final RemoveArrowValue removeArrow(@NotNull ManeuverArrow arrow) {
        Intrinsics.j(arrow, "arrow");
        this.arrows.remove(arrow);
        return new RemoveArrowValue(getShaftFeatureCollection(), getArrowHeadFeatureCollection());
    }

    @NotNull
    public final ArrowVisibilityChangeValue showManeuverArrow() {
        return new ArrowVisibilityChangeValue(getShowArrowModifications());
    }
}
