package com.mapbox.navigation.core.routealternatives;

import com.mapbox.navigation.base.internal.utils.RouteParsingManager;
import com.mapbox.navigation.base.route.RouteRefreshOptions;
import com.mapbox.navigation.core.trip.session.TripSession;
import com.mapbox.navigation.navigator.internal.MapboxNativeNavigator;
import com.mapbox.navigation.utils.internal.ThreadController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesControllerProvider;", "", "()V", "create", "Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesController;", "options", "Lcom/mapbox/navigation/base/route/RouteAlternativesOptions;", "navigator", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "tripSession", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "threadController", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "routeParsingManager", "Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteAlternativesControllerProvider {

    @NotNull
    public static final RouteAlternativesControllerProvider INSTANCE = new RouteAlternativesControllerProvider();

    private RouteAlternativesControllerProvider() {
    }

    @NotNull
    public final RouteAlternativesController create(@NotNull RouteRefreshOptions options, @NotNull MapboxNativeNavigator navigator, @NotNull TripSession tripSession, @NotNull ThreadController threadController, @NotNull RouteParsingManager routeParsingManager) {
        Intrinsics.j(options, "options");
        Intrinsics.j(navigator, "navigator");
        Intrinsics.j(tripSession, "tripSession");
        Intrinsics.j(threadController, "threadController");
        Intrinsics.j(routeParsingManager, "routeParsingManager");
        return new RouteAlternativesController(options, navigator, tripSession, threadController, routeParsingManager);
    }
}
