package com.mapbox.navigation.core.reroute;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.RouteOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"MAX_DANGEROUS_MANEUVERS_RADIUS", "", "applyAvoidManeuvers", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "avoidManeuverSeconds", "", DirectionsCriteria.ANNOTATION_SPEED, "", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapboxRerouteControllerKt {
    private static final double MAX_DANGEROUS_MANEUVERS_RADIUS = 1000.0d;

    @NotNull
    public static final RouteOptions applyAvoidManeuvers(@NotNull RouteOptions routeOptions, int i7, float f7) {
        Intrinsics.j(routeOptions, "<this>");
        RouteOptions.Builder builder = routeOptions.toBuilder();
        Intrinsics.i(builder, "toBuilder()");
        if (Intrinsics.e(routeOptions.profile(), "driving") || Intrinsics.e(routeOptions.profile(), DirectionsCriteria.PROFILE_DRIVING_TRAFFIC)) {
            Double dValueOf = Double.valueOf(f7 * i7);
            if (dValueOf.doubleValue() < 1.0d) {
                dValueOf = null;
            }
            builder.avoidManeuverRadius(dValueOf != null ? Double.valueOf(kotlin.ranges.d.h(dValueOf.doubleValue(), 1000.0d)) : null);
        }
        RouteOptions routeOptionsBuild = builder.build();
        Intrinsics.i(routeOptionsBuild, "builder.build()");
        return routeOptionsBuild;
    }
}
