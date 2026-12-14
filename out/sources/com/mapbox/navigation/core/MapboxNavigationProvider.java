package com.mapbox.navigation.core;

import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.core.telemetry.TelemetryWrapper;
import com.mapbox.navigation.utils.internal.ThreadController;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "Use MapboxNavigationApp to attach MapboxNavigation to lifecycles.")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J)\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fJ\b\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0011\u001a\u00020\u0004H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/core/MapboxNavigationProvider;", "", "()V", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "create", "navigationOptions", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "threadController", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "telemetryWrapper", "Lcom/mapbox/navigation/core/telemetry/TelemetryWrapper;", "create$libnavigation_core_release", "destroy", "", "isCreated", "", "retrieve", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxNavigationProvider {

    @NotNull
    public static final MapboxNavigationProvider INSTANCE = new MapboxNavigationProvider();

    @Nullable
    private static volatile MapboxNavigation mapboxNavigation;

    private MapboxNavigationProvider() {
    }

    @Deprecated(message = "Set the navigation options with MapboxNavigationApp.setup")
    @JvmStatic
    @NotNull
    public static final MapboxNavigation create(@NotNull NavigationOptions navigationOptions) {
        Intrinsics.j(navigationOptions, "navigationOptions");
        MapboxNavigation mapboxNavigation2 = mapboxNavigation;
        if (mapboxNavigation2 != null) {
            mapboxNavigation2.onDestroy();
        }
        mapboxNavigation = new MapboxNavigation(navigationOptions);
        MapboxNavigation mapboxNavigation3 = mapboxNavigation;
        Intrinsics.g(mapboxNavigation3);
        return mapboxNavigation3;
    }

    public static /* synthetic */ MapboxNavigation create$libnavigation_core_release$default(MapboxNavigationProvider mapboxNavigationProvider, NavigationOptions navigationOptions, ThreadController threadController, TelemetryWrapper telemetryWrapper, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            threadController = new ThreadController();
        }
        if ((i7 & 4) != 0) {
            telemetryWrapper = new TelemetryWrapper();
        }
        return mapboxNavigationProvider.create$libnavigation_core_release(navigationOptions, threadController, telemetryWrapper);
    }

    @Deprecated(message = "MapboxNavigationApp will determine when to destroy MapboxNavigation instances")
    @JvmStatic
    public static final void destroy() {
        MapboxNavigation mapboxNavigation2 = mapboxNavigation;
        if (mapboxNavigation2 != null) {
            mapboxNavigation2.onDestroy();
        }
        mapboxNavigation = null;
    }

    @JvmStatic
    public static final boolean isCreated() {
        MapboxNavigation mapboxNavigation2 = mapboxNavigation;
        return (mapboxNavigation2 == null || mapboxNavigation2.getIsDestroyed()) ? false : true;
    }

    @Deprecated(message = "Get the MapboxNavigation instance through MapboxNavigationObserver or MapboxNavigationApp.current")
    @JvmStatic
    @NotNull
    public static final MapboxNavigation retrieve() {
        if (!isCreated()) {
            throw new RuntimeException("Need to create MapboxNavigation before using it.");
        }
        MapboxNavigation mapboxNavigation2 = mapboxNavigation;
        Intrinsics.g(mapboxNavigation2);
        return mapboxNavigation2;
    }

    @VisibleForTesting
    @NotNull
    public final MapboxNavigation create$libnavigation_core_release(@NotNull NavigationOptions navigationOptions, @NotNull ThreadController threadController, @NotNull TelemetryWrapper telemetryWrapper) {
        Intrinsics.j(navigationOptions, "navigationOptions");
        Intrinsics.j(threadController, "threadController");
        Intrinsics.j(telemetryWrapper, "telemetryWrapper");
        MapboxNavigation mapboxNavigation2 = mapboxNavigation;
        if (mapboxNavigation2 != null) {
            mapboxNavigation2.onDestroy();
        }
        mapboxNavigation = new MapboxNavigation(navigationOptions, threadController, telemetryWrapper);
        MapboxNavigation mapboxNavigation3 = mapboxNavigation;
        Intrinsics.g(mapboxNavigation3);
        return mapboxNavigation3;
    }
}
