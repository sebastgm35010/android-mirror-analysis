package com.mapbox.navigation.base.internal.factory;

import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import com.mapbox.navigation.base.trip.model.RouteStepProgress;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J_\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/base/internal/factory/RouteStepProgressFactory;", "", "()V", "buildRouteStepProgressObject", "Lcom/mapbox/navigation/base/trip/model/RouteStepProgress;", "stepIndex", "", "intersectionIndex", "instructionIndex", "step", "Lcom/mapbox/api/directions/v5/models/LegStep;", "stepPoints", "", "Lcom/mapbox/geojson/Point;", "distanceRemaining", "", "distanceTraveled", "fractionTraveled", "durationRemaining", "", "(IILjava/lang/Integer;Lcom/mapbox/api/directions/v5/models/LegStep;Ljava/util/List;FFFD)Lcom/mapbox/navigation/base/trip/model/RouteStepProgress;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteStepProgressFactory {

    @NotNull
    public static final RouteStepProgressFactory INSTANCE = new RouteStepProgressFactory();

    private RouteStepProgressFactory() {
    }

    @NotNull
    public final RouteStepProgress buildRouteStepProgressObject(int stepIndex, int intersectionIndex, @Nullable Integer instructionIndex, @Nullable LegStep step, @Nullable List<Point> stepPoints, float distanceRemaining, float distanceTraveled, float fractionTraveled, double durationRemaining) {
        return new RouteStepProgress(stepIndex, intersectionIndex, instructionIndex, step, stepPoints, distanceRemaining, distanceTraveled, fractionTraveled, durationRemaining);
    }
}
