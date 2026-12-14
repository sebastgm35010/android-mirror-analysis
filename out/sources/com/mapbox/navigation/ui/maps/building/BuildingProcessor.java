package com.mapbox.navigation.ui.maps.building;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.geojson.Point;
import com.mapbox.maps.QueriedFeature;
import com.mapbox.maps.QueryFeaturesCallback;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.navigation.base.internal.extensions.WaypointExKt;
import com.mapbox.navigation.base.internal.route.Waypoint;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.ui.maps.building.model.BuildingError;
import com.mapbox.navigation.ui.maps.building.model.BuildingValue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0019\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/BuildingProcessor;", "", "()V", "BUILDING_EXTRUSION_LAYER_ID", "", "BUILDING_LAYER_ID", "getBuildingLocation", "Lcom/mapbox/geojson/Point;", "legWaypointIndex", "", "progress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "queryBuilding", "Lcom/mapbox/navigation/ui/maps/building/BuildingResult$QueriedBuildings;", "action", "Lcom/mapbox/navigation/ui/maps/building/BuildingAction$QueryBuilding;", "(Lcom/mapbox/navigation/ui/maps/building/BuildingAction$QueryBuilding;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryBuildingOnFinalDestination", "Lcom/mapbox/navigation/ui/maps/building/BuildingResult$GetDestination;", "Lcom/mapbox/navigation/ui/maps/building/BuildingAction$QueryBuildingOnFinalDestination;", "queryBuildingOnWaypoint", "Lcom/mapbox/navigation/ui/maps/building/BuildingAction$QueryBuildingOnWaypoint;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BuildingProcessor {

    @NotNull
    private static final String BUILDING_EXTRUSION_LAYER_ID = "building-extrusion";

    @NotNull
    private static final String BUILDING_LAYER_ID = "building";

    @NotNull
    public static final BuildingProcessor INSTANCE = new BuildingProcessor();

    private BuildingProcessor() {
    }

    private final Point getBuildingLocation(int legWaypointIndex, RouteProgress progress) {
        List<Waypoint> listInternalWaypoints = RouterExKt.internalWaypoints(progress.getNavigationRoute());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listInternalWaypoints) {
            if (WaypointExKt.isLegWaypoint((Waypoint) obj)) {
                arrayList.add(obj);
            }
        }
        Waypoint waypoint = (Waypoint) CollectionsKt___CollectionsKt.j0(arrayList, legWaypointIndex);
        if (waypoint == null) {
            return null;
        }
        if (waypoint.getTarget() != null) {
            return waypoint.getTarget();
        }
        if (!WaypointExKt.isRequestedWaypoint(waypoint)) {
            return waypoint.getLocation();
        }
        List listM0 = CollectionsKt___CollectionsKt.M0(arrayList, legWaypointIndex + 1);
        int i7 = 0;
        if (!(listM0 instanceof Collection) || !listM0.isEmpty()) {
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                if ((!WaypointExKt.isRequestedWaypoint((Waypoint) it.next())) && (i7 = i7 + 1) < 0) {
                    f.t();
                }
            }
        }
        List<Point> listCoordinatesList = progress.getNavigationRoute().getRouteOptions().coordinatesList();
        Intrinsics.i(listCoordinatesList, "progress.navigationRoute…Options.coordinatesList()");
        return (Point) CollectionsKt___CollectionsKt.j0(listCoordinatesList, legWaypointIndex - i7);
    }

    @Nullable
    public final Object queryBuilding(@NotNull BuildingAction.QueryBuilding queryBuilding, @NotNull Continuation<? super BuildingResult.QueriedBuildings> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.b(continuation));
        queryBuilding.getMapboxMap().queryRenderedFeatures(queryBuilding.getMapboxMap().pixelForCoordinate(queryBuilding.getPoint()), new RenderedQueryOptions(f.n("building", BUILDING_EXTRUSION_LAYER_ID), null), new QueryFeaturesCallback() { // from class: com.mapbox.navigation.ui.maps.building.BuildingProcessor$queryBuilding$2$1
            @Override // com.mapbox.maps.QueryFeaturesCallback
            public final void run(@NotNull Expected<String, List<QueriedFeature>> expected) {
                Intrinsics.j(expected, "expected");
                final Continuation<BuildingResult.QueriedBuildings> continuation2 = safeContinuation;
                Expected.Transformer<String, R> transformer = new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.building.BuildingProcessor$queryBuilding$2$1.1
                    @Override // com.mapbox.bindgen.Expected.Transformer
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull String error) {
                        Intrinsics.j(error, "error");
                        Continuation<BuildingResult.QueriedBuildings> continuation3 = continuation2;
                        Expected expectedCreateError = ExpectedFactory.createError(new BuildingError(error));
                        Intrinsics.i(expectedCreateError, "createError(BuildingError(error))");
                        continuation3.resumeWith(Result.b(new BuildingResult.QueriedBuildings(expectedCreateError)));
                    }
                };
                final Continuation<BuildingResult.QueriedBuildings> continuation3 = safeContinuation;
                expected.fold(transformer, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.building.BuildingProcessor$queryBuilding$2$1.2
                    @Override // com.mapbox.bindgen.Expected.Transformer
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((List<QueriedFeature>) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull List<QueriedFeature> value) {
                        Intrinsics.j(value, "value");
                        Continuation<BuildingResult.QueriedBuildings> continuation4 = continuation3;
                        Expected expectedCreateValue = ExpectedFactory.createValue(new BuildingValue(value));
                        Intrinsics.i(expectedCreateValue, "createValue(BuildingValue(value))");
                        continuation4.resumeWith(Result.b(new BuildingResult.QueriedBuildings(expectedCreateValue)));
                    }
                });
            }
        });
        Object objA = safeContinuation.a();
        if (objA == a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objA;
    }

    @NotNull
    public final BuildingResult.GetDestination queryBuildingOnFinalDestination(@NotNull BuildingAction.QueryBuildingOnFinalDestination action) {
        int iNextIndex;
        Intrinsics.j(action, "action");
        List<Waypoint> listInternalWaypoints = RouterExKt.internalWaypoints(action.getProgress().getNavigationRoute());
        ListIterator<Waypoint> listIterator = listInternalWaypoints.listIterator(listInternalWaypoints.size());
        while (listIterator.hasPrevious()) {
            if (WaypointExKt.isLegWaypoint(listIterator.previous())) {
                iNextIndex = listIterator.nextIndex();
                return new BuildingResult.GetDestination(getBuildingLocation(iNextIndex, action.getProgress()));
            }
        }
        iNextIndex = -1;
        return new BuildingResult.GetDestination(getBuildingLocation(iNextIndex, action.getProgress()));
    }

    @NotNull
    public final BuildingResult.GetDestination queryBuildingOnWaypoint(@NotNull BuildingAction.QueryBuildingOnWaypoint action) {
        Intrinsics.j(action, "action");
        RouteLegProgress currentLegProgress = action.getProgress().getCurrentLegProgress();
        Integer numValueOf = currentLegProgress == null ? null : Integer.valueOf(currentLegProgress.getLegIndex());
        Intrinsics.g(numValueOf);
        return new BuildingResult.GetDestination(getBuildingLocation(numValueOf.intValue() + 1, action.getProgress()));
    }
}
