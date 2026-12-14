package com.mapbox.navigation.base.internal.factory;

import com.mapbox.navigation.base.internal.trip.model.RouteIndices;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/base/internal/factory/RouteIndicesFactory;", "", "()V", "buildRouteIndices", "Lcom/mapbox/navigation/base/internal/trip/model/RouteIndices;", "legIndex", "", "stepIndex", "routeGeometryIndex", "legGeometryIndex", "intersectionIndex", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteIndicesFactory {

    @NotNull
    public static final RouteIndicesFactory INSTANCE = new RouteIndicesFactory();

    private RouteIndicesFactory() {
    }

    @NotNull
    public final RouteIndices buildRouteIndices(int legIndex, int stepIndex, int routeGeometryIndex, int legGeometryIndex, int intersectionIndex) {
        return new RouteIndices(legIndex, stepIndex, routeGeometryIndex, legGeometryIndex, intersectionIndex);
    }
}
