package com.mapbox.navigation.base.internal.factory;

import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import com.mapbox.navigation.base.route.LegWaypoint;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteStepProgress;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J^\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/base/internal/factory/RouteLegProgressFactory;", "", "()V", "buildRouteLegProgressObject", "Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "legIndex", "", "routeLeg", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "distanceTraveled", "", "distanceRemaining", "durationRemaining", "", "fractionTraveled", "currentStepProgress", "Lcom/mapbox/navigation/base/trip/model/RouteStepProgress;", "upcomingStep", "Lcom/mapbox/api/directions/v5/models/LegStep;", "geometryIndex", "legDestination", "Lcom/mapbox/navigation/base/route/LegWaypoint;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteLegProgressFactory {

    @NotNull
    public static final RouteLegProgressFactory INSTANCE = new RouteLegProgressFactory();

    private RouteLegProgressFactory() {
    }

    @NotNull
    public final RouteLegProgress buildRouteLegProgressObject(int legIndex, @Nullable RouteLeg routeLeg, float distanceTraveled, float distanceRemaining, double durationRemaining, float fractionTraveled, @Nullable RouteStepProgress currentStepProgress, @Nullable LegStep upcomingStep, int geometryIndex, @Nullable LegWaypoint legDestination) {
        return new RouteLegProgress(legIndex, routeLeg, distanceTraveled, distanceRemaining, durationRemaining, fractionTraveled, currentStepProgress, upcomingStep, geometryIndex, legDestination);
    }
}
