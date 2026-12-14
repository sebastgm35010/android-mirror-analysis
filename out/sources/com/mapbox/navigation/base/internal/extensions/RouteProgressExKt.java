package com.mapbox.navigation.base.internal.extensions;

import com.mapbox.navigation.base.internal.trip.model.RouteIndices;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004¨\u0006\u0005"}, d2 = {"internalAlternativeRouteIndices", "", "", "Lcom/mapbox/navigation/base/internal/trip/model/RouteIndices;", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RouteProgressExKt {
    @NotNull
    public static final Map<String, RouteIndices> internalAlternativeRouteIndices(@NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "<this>");
        return routeProgress.getAlternativeRoutesIndices$libnavigation_base_release();
    }
}
