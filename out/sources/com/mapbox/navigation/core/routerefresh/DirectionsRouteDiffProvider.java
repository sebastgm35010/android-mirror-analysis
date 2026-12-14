package com.mapbox.navigation.core.routerefresh;

import com.google.gson.JsonElement;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.LegAnnotation;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.navigation.base.route.NavigationRoute;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u000e\u0010\u0013\u001a\u0004\u0018\u00010\u0014*\u00020\rH\u0002¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/DirectionsRouteDiffProvider;", "", "()V", "buildRouteDiffs", "", "", "oldRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "newRoute", "currentLegIndex", "", "getUpdatedAnnotations", "oldLegAnnotation", "Lcom/mapbox/api/directions/v5/models/LegAnnotation;", "newLegAnnotation", "getUpdatedData", "oldRouteLeg", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "newRouteLeg", "stateOfCharge", "Lcom/google/gson/JsonElement;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DirectionsRouteDiffProvider {
    private final List<String> getUpdatedAnnotations(LegAnnotation oldLegAnnotation, LegAnnotation newLegAnnotation) {
        ArrayList arrayList = new ArrayList();
        if (!Intrinsics.e(oldLegAnnotation == null ? null : oldLegAnnotation.distance(), newLegAnnotation == null ? null : newLegAnnotation.distance())) {
            arrayList.add("distance");
        }
        if (!Intrinsics.e(oldLegAnnotation == null ? null : oldLegAnnotation.duration(), newLegAnnotation == null ? null : newLegAnnotation.duration())) {
            arrayList.add("duration");
        }
        if (!Intrinsics.e(oldLegAnnotation == null ? null : oldLegAnnotation.speed(), newLegAnnotation == null ? null : newLegAnnotation.speed())) {
            arrayList.add(DirectionsCriteria.ANNOTATION_SPEED);
        }
        if (!Intrinsics.e(oldLegAnnotation == null ? null : oldLegAnnotation.maxspeed(), newLegAnnotation == null ? null : newLegAnnotation.maxspeed())) {
            arrayList.add("maxSpeed");
        }
        if (!Intrinsics.e(oldLegAnnotation == null ? null : oldLegAnnotation.congestion(), newLegAnnotation == null ? null : newLegAnnotation.congestion())) {
            arrayList.add("congestion");
        }
        if (!Intrinsics.e(oldLegAnnotation == null ? null : oldLegAnnotation.congestionNumeric(), newLegAnnotation == null ? null : newLegAnnotation.congestionNumeric())) {
            arrayList.add("congestionNumeric");
        }
        if (!Intrinsics.e(oldLegAnnotation == null ? null : stateOfCharge(oldLegAnnotation), newLegAnnotation == null ? null : stateOfCharge(newLegAnnotation))) {
            arrayList.add("state_of_charge");
        }
        if (!Intrinsics.e(oldLegAnnotation == null ? null : oldLegAnnotation.currentSpeed(), newLegAnnotation == null ? null : newLegAnnotation.currentSpeed())) {
            arrayList.add(DirectionsCriteria.ANNOTATION_CURRENT_SPEED);
        }
        if (!Intrinsics.e(oldLegAnnotation == null ? null : oldLegAnnotation.freeflowSpeed(), newLegAnnotation != null ? newLegAnnotation.freeflowSpeed() : null)) {
            arrayList.add(DirectionsCriteria.ANNOTATION_FREEFLOW_SPEED);
        }
        return arrayList;
    }

    private final List<String> getUpdatedData(RouteLeg oldRouteLeg, RouteLeg newRouteLeg) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getUpdatedAnnotations(oldRouteLeg.annotation(), newRouteLeg.annotation()));
        if (!Intrinsics.e(oldRouteLeg.incidents(), newRouteLeg.incidents())) {
            arrayList.add("incidents");
        }
        if (!Intrinsics.e(oldRouteLeg.closures(), newRouteLeg.closures())) {
            arrayList.add("closures");
        }
        return arrayList;
    }

    private final JsonElement stateOfCharge(LegAnnotation legAnnotation) {
        return legAnnotation.getUnrecognizedProperty("state_of_charge");
    }

    @NotNull
    public final List<String> buildRouteDiffs(@NotNull NavigationRoute oldRoute, @NotNull NavigationRoute newRoute, int currentLegIndex) {
        int iMin;
        int i7;
        Intrinsics.j(oldRoute, "oldRoute");
        Intrinsics.j(newRoute, "newRoute");
        ArrayList arrayList = new ArrayList();
        List<RouteLeg> listLegs = oldRoute.getDirectionsRoute().legs();
        List<RouteLeg> listLegs2 = newRoute.getDirectionsRoute().legs();
        if (listLegs != null && listLegs2 != null && (i7 = currentLegIndex) < (iMin = Math.min(listLegs.size(), listLegs2.size()))) {
            while (true) {
                int i8 = i7 + 1;
                RouteLeg oldLeg = listLegs.get(i7);
                RouteLeg newLeg = listLegs2.get(i7);
                Intrinsics.i(oldLeg, "oldLeg");
                Intrinsics.i(newLeg, "newLeg");
                List<String> updatedData = getUpdatedData(oldLeg, newLeg);
                if (!updatedData.isEmpty()) {
                    arrayList.add("Updated " + CollectionsKt___CollectionsKt.p0(updatedData, null, null, null, 0, null, null, 63, null) + " at route " + newRoute.getId() + " leg " + i7);
                }
                if (i8 >= iMin) {
                    break;
                }
                i7 = i8;
            }
        }
        if (!Intrinsics.e(oldRoute.getWaypoints(), newRoute.getWaypoints())) {
            arrayList.add(Intrinsics.s("Updated waypoints at route ", newRoute.getId()));
        }
        return arrayList;
    }
}
