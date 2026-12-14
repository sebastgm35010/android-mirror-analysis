package com.mapbox.navigation.ui.maps.internal.route.line;

import com.mapbox.navigation.ui.maps.route.line.api.RoutesRenderedResult;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/route/line/RoutesRenderedResultFactory;", "", "()V", "routesRenderedResult", "Lcom/mapbox/navigation/ui/maps/route/line/api/RoutesRenderedResult;", "successfullyRenderedRouteIds", "", "", "renderingCancelledRouteIds", "successfullyClearedRouteIds", "clearingCancelledRouteIds", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutesRenderedResultFactory {

    @NotNull
    public static final RoutesRenderedResultFactory INSTANCE = new RoutesRenderedResultFactory();

    private RoutesRenderedResultFactory() {
    }

    @NotNull
    public final RoutesRenderedResult routesRenderedResult(@NotNull Set<String> successfullyRenderedRouteIds, @NotNull Set<String> renderingCancelledRouteIds, @NotNull Set<String> successfullyClearedRouteIds, @NotNull Set<String> clearingCancelledRouteIds) {
        Intrinsics.j(successfullyRenderedRouteIds, "successfullyRenderedRouteIds");
        Intrinsics.j(renderingCancelledRouteIds, "renderingCancelledRouteIds");
        Intrinsics.j(successfullyClearedRouteIds, "successfullyClearedRouteIds");
        Intrinsics.j(clearingCancelledRouteIds, "clearingCancelledRouteIds");
        return new RoutesRenderedResult(successfullyRenderedRouteIds, renderingCancelledRouteIds, successfullyClearedRouteIds, clearingCancelledRouteIds);
    }
}
