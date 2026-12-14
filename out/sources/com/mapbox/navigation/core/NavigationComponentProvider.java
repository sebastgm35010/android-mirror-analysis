package com.mapbox.navigation.core;

import android.content.Context;
import com.mapbox.navigation.base.internal.NavigationRouterV2;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.base.options.RerouteOptions;
import com.mapbox.navigation.base.trip.notification.TripNotification;
import com.mapbox.navigation.core.accounts.BillingController;
import com.mapbox.navigation.core.arrival.ArrivalProgressObserver;
import com.mapbox.navigation.core.directions.session.DirectionsSession;
import com.mapbox.navigation.core.directions.session.MapboxDirectionsSession;
import com.mapbox.navigation.core.ev.EVDynamicDataHolder;
import com.mapbox.navigation.core.preview.NativeRoutesDataParser;
import com.mapbox.navigation.core.preview.RoutesPreviewController;
import com.mapbox.navigation.core.reroute.InternalRerouteController;
import com.mapbox.navigation.core.reroute.MapboxRerouteController;
import com.mapbox.navigation.core.routeoptions.RouteOptionsUpdater;
import com.mapbox.navigation.core.trip.service.MapboxTripService;
import com.mapbox.navigation.core.trip.service.TripService;
import com.mapbox.navigation.core.trip.session.MapboxTripSession;
import com.mapbox.navigation.core.trip.session.NavigationSession;
import com.mapbox.navigation.core.trip.session.TripSession;
import com.mapbox.navigation.core.trip.session.TripSessionLocationEngine;
import com.mapbox.navigation.core.trip.session.eh.EHorizonSubscriptionManagerImpl;
import com.mapbox.navigation.navigator.internal.MapboxNativeNavigator;
import com.mapbox.navigation.navigator.internal.MapboxNativeNavigatorImpl;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigator.CacheHandle;
import com.mapbox.navigator.ConfigHandle;
import com.mapbox.navigator.HistoryRecorderHandle;
import com.mapbox.navigator.RouterInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bQ\u0010RJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J-\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J/\u0010/\u001a\u00020.2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020$2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020,2\u0006\u0010+\u001a\u00020$¢\u0006\u0004\b1\u00102J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\u0002072\u0006\u00106\u001a\u000203¢\u0006\u0004\b8\u00109J\u0015\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b=\u0010>J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\r\u0010C\u001a\u00020B¢\u0006\u0004\bC\u0010DJ\r\u0010F\u001a\u00020E¢\u0006\u0004\bF\u0010GJ=\u0010O\u001a\u00020N2\u0006\u0010H\u001a\u00020\u00042\u0006\u0010+\u001a\u00020$2\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020K2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010M\u001a\u00020B¢\u0006\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/mapbox/navigation/core/NavigationComponentProvider;", "", "Lcom/mapbox/navigation/base/internal/NavigationRouterV2;", "router", "Lcom/mapbox/navigation/core/directions/session/DirectionsSession;", "createDirectionsSession", "(Lcom/mapbox/navigation/base/internal/NavigationRouterV2;)Lcom/mapbox/navigation/core/directions/session/DirectionsSession;", "Lcom/mapbox/navigator/CacheHandle;", "cacheHandle", "Lcom/mapbox/navigator/ConfigHandle;", "config", "Lcom/mapbox/navigator/HistoryRecorderHandle;", "historyRecorderComposite", "", "accessToken", "Lcom/mapbox/navigator/RouterInterface;", "Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "createNativeNavigator", "(Lcom/mapbox/navigator/CacheHandle;Lcom/mapbox/navigator/ConfigHandle;Lcom/mapbox/navigator/HistoryRecorderHandle;Ljava/lang/String;Lcom/mapbox/navigator/RouterInterface;)Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;", "Landroid/content/Context;", "applicationContext", "Lcom/mapbox/navigation/base/trip/notification/TripNotification;", "tripNotification", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "threadController", "Lcom/mapbox/navigation/core/trip/service/TripService;", "createTripService", "(Landroid/content/Context;Lcom/mapbox/navigation/base/trip/notification/TripNotification;Lcom/mapbox/navigation/utils/internal/ThreadController;)Lcom/mapbox/navigation/core/trip/service/TripService;", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "navigationOptions", "Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine;", "createTripSessionLocationEngine", "(Lcom/mapbox/navigation/base/options/NavigationOptions;)Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine;", "tripService", "tripSessionLocationEngine", "navigator", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "createTripSession", "(Lcom/mapbox/navigation/core/trip/service/TripService;Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine;Lcom/mapbox/navigation/navigator/internal/MapboxNativeNavigator;Lcom/mapbox/navigation/utils/internal/ThreadController;)Lcom/mapbox/navigation/core/trip/session/TripSession;", "Lcom/mapbox/navigation/core/trip/session/NavigationSession;", "createNavigationSession", "()Lcom/mapbox/navigation/core/trip/session/NavigationSession;", "navigationSession", "tripSession", "Lcom/mapbox/navigation/core/arrival/ArrivalProgressObserver;", "arrivalProgressObserver", "Lcom/mapbox/navigation/core/accounts/BillingController;", "createBillingController", "(Ljava/lang/String;Lcom/mapbox/navigation/core/trip/session/NavigationSession;Lcom/mapbox/navigation/core/trip/session/TripSession;Lcom/mapbox/navigation/core/arrival/ArrivalProgressObserver;)Lcom/mapbox/navigation/core/accounts/BillingController;", "createArrivalProgressObserver", "(Lcom/mapbox/navigation/core/trip/session/TripSession;)Lcom/mapbox/navigation/core/arrival/ArrivalProgressObserver;", "Lcom/mapbox/navigation/core/HistoryRecordingStateHandler;", "createHistoryRecordingStateHandler", "()Lcom/mapbox/navigation/core/HistoryRecordingStateHandler;", "historyRecordingStateHandler", "Lcom/mapbox/navigation/core/DeveloperMetadataAggregator;", "createDeveloperMetadataAggregator", "(Lcom/mapbox/navigation/core/HistoryRecordingStateHandler;)Lcom/mapbox/navigation/core/DeveloperMetadataAggregator;", "Lkotlinx/coroutines/n0;", "scope", "Lcom/mapbox/navigation/core/preview/RoutesPreviewController;", "createRoutesPreviewController", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/navigation/core/preview/RoutesPreviewController;", "Lcom/mapbox/navigation/core/RoutesProgressDataProvider;", "createRouteRefreshRequestDataProvider", "()Lcom/mapbox/navigation/core/RoutesProgressDataProvider;", "Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;", "createEVDynamicDataHolder", "()Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;", "Lcom/mapbox/navigation/core/RoutesCacheClearer;", "createRoutesCacheClearer", "()Lcom/mapbox/navigation/core/RoutesCacheClearer;", "directionsSession", "Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater;", "routeOptionsProvider", "Lcom/mapbox/navigation/base/options/RerouteOptions;", "rerouteOptions", "evDynamicDataHolder", "Lcom/mapbox/navigation/core/reroute/InternalRerouteController;", "createRerouteController", "(Lcom/mapbox/navigation/core/directions/session/DirectionsSession;Lcom/mapbox/navigation/core/trip/session/TripSession;Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater;Lcom/mapbox/navigation/base/options/RerouteOptions;Lcom/mapbox/navigation/utils/internal/ThreadController;Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;)Lcom/mapbox/navigation/core/reroute/InternalRerouteController;", "<init>", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class NavigationComponentProvider {

    @NotNull
    public static final NavigationComponentProvider INSTANCE = new NavigationComponentProvider();

    private NavigationComponentProvider() {
    }

    @NotNull
    public final ArrivalProgressObserver createArrivalProgressObserver(@NotNull TripSession tripSession) {
        Intrinsics.j(tripSession, "tripSession");
        return new ArrivalProgressObserver(tripSession);
    }

    @NotNull
    public final BillingController createBillingController(@Nullable String accessToken, @NotNull NavigationSession navigationSession, @NotNull TripSession tripSession, @NotNull ArrivalProgressObserver arrivalProgressObserver) {
        Intrinsics.j(navigationSession, "navigationSession");
        Intrinsics.j(tripSession, "tripSession");
        Intrinsics.j(arrivalProgressObserver, "arrivalProgressObserver");
        return new BillingController(navigationSession, arrivalProgressObserver, String.valueOf(accessToken), tripSession);
    }

    @NotNull
    public final DeveloperMetadataAggregator createDeveloperMetadataAggregator(@NotNull HistoryRecordingStateHandler historyRecordingStateHandler) {
        Intrinsics.j(historyRecordingStateHandler, "historyRecordingStateHandler");
        DeveloperMetadataAggregator developerMetadataAggregator = new DeveloperMetadataAggregator(historyRecordingStateHandler.getCurrentState().getSessionId());
        historyRecordingStateHandler.registerCopilotSessionObserver(developerMetadataAggregator);
        return developerMetadataAggregator;
    }

    @NotNull
    public final DirectionsSession createDirectionsSession(@NotNull NavigationRouterV2 router) {
        Intrinsics.j(router, "router");
        return new MapboxDirectionsSession(router);
    }

    @NotNull
    public final EVDynamicDataHolder createEVDynamicDataHolder() {
        return new EVDynamicDataHolder();
    }

    @NotNull
    public final HistoryRecordingStateHandler createHistoryRecordingStateHandler() {
        return new HistoryRecordingStateHandler();
    }

    @NotNull
    public final MapboxNativeNavigator createNativeNavigator(@NotNull CacheHandle cacheHandle, @NotNull ConfigHandle config, @Nullable HistoryRecorderHandle historyRecorderComposite, @NotNull String accessToken, @Nullable RouterInterface router) {
        Intrinsics.j(cacheHandle, "cacheHandle");
        Intrinsics.j(config, "config");
        Intrinsics.j(accessToken, "accessToken");
        return new MapboxNativeNavigatorImpl(cacheHandle, config, historyRecorderComposite, accessToken, router);
    }

    @NotNull
    public final NavigationSession createNavigationSession() {
        return new NavigationSession();
    }

    @NotNull
    public final InternalRerouteController createRerouteController(@NotNull DirectionsSession directionsSession, @NotNull TripSession tripSession, @NotNull RouteOptionsUpdater routeOptionsProvider, @NotNull RerouteOptions rerouteOptions, @NotNull ThreadController threadController, @NotNull EVDynamicDataHolder evDynamicDataHolder) {
        Intrinsics.j(directionsSession, "directionsSession");
        Intrinsics.j(tripSession, "tripSession");
        Intrinsics.j(routeOptionsProvider, "routeOptionsProvider");
        Intrinsics.j(rerouteOptions, "rerouteOptions");
        Intrinsics.j(threadController, "threadController");
        Intrinsics.j(evDynamicDataHolder, "evDynamicDataHolder");
        return new MapboxRerouteController(directionsSession, tripSession, routeOptionsProvider, rerouteOptions, threadController, evDynamicDataHolder);
    }

    @NotNull
    public final RoutesProgressDataProvider createRouteRefreshRequestDataProvider() {
        return new RoutesProgressDataProvider();
    }

    @NotNull
    public final RoutesCacheClearer createRoutesCacheClearer() {
        return new RoutesCacheClearer();
    }

    @NotNull
    public final RoutesPreviewController createRoutesPreviewController(@NotNull n0 scope) {
        Intrinsics.j(scope, "scope");
        return new RoutesPreviewController(new NativeRoutesDataParser(), scope);
    }

    @NotNull
    public final TripService createTripService(@NotNull Context applicationContext, @NotNull TripNotification tripNotification, @NotNull ThreadController threadController) {
        Intrinsics.j(applicationContext, "applicationContext");
        Intrinsics.j(tripNotification, "tripNotification");
        Intrinsics.j(threadController, "threadController");
        return new MapboxTripService(applicationContext, tripNotification, threadController);
    }

    @NotNull
    public final TripSession createTripSession(@NotNull TripService tripService, @NotNull TripSessionLocationEngine tripSessionLocationEngine, @NotNull MapboxNativeNavigator navigator, @NotNull ThreadController threadController) {
        Intrinsics.j(tripService, "tripService");
        Intrinsics.j(tripSessionLocationEngine, "tripSessionLocationEngine");
        Intrinsics.j(navigator, "navigator");
        Intrinsics.j(threadController, "threadController");
        return new MapboxTripSession(tripService, tripSessionLocationEngine, navigator, threadController, new EHorizonSubscriptionManagerImpl(navigator, threadController));
    }

    @NotNull
    public final TripSessionLocationEngine createTripSessionLocationEngine(@NotNull NavigationOptions navigationOptions) {
        Intrinsics.j(navigationOptions, "navigationOptions");
        return new TripSessionLocationEngine(navigationOptions, null, 2, null);
    }
}
