package com.mapbox.navigation.core.internal.utils;

import com.mapbox.navigation.base.formatter.DistanceFormatterOptions;
import com.mapbox.navigation.base.internal.trip.notification.TripNotificationInterceptorOwner;
import com.mapbox.navigation.base.internal.utils.RouteParsingManager;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.utils.internal.ThreadController;
import com.mapbox.navigator.RouterInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/internal/utils/ModuleParams;", "", "()V", "NavigationRouter", "NavigationTripNotification", "Lcom/mapbox/navigation/core/internal/utils/ModuleParams$NavigationRouter;", "Lcom/mapbox/navigation/core/internal/utils/ModuleParams$NavigationTripNotification;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ModuleParams {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/core/internal/utils/ModuleParams$NavigationRouter;", "Lcom/mapbox/navigation/core/internal/utils/ModuleParams;", "accessToken", "", "nativeRouter", "Lcom/mapbox/navigator/RouterInterface;", "threadController", "Lcom/mapbox/navigation/utils/internal/ThreadController;", "routeParsingManager", "Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;", "(Ljava/lang/String;Lcom/mapbox/navigator/RouterInterface;Lcom/mapbox/navigation/utils/internal/ThreadController;Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;)V", "getAccessToken", "()Ljava/lang/String;", "getNativeRouter", "()Lcom/mapbox/navigator/RouterInterface;", "getRouteParsingManager", "()Lcom/mapbox/navigation/base/internal/utils/RouteParsingManager;", "getThreadController", "()Lcom/mapbox/navigation/utils/internal/ThreadController;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class NavigationRouter extends ModuleParams {

        @NotNull
        private final String accessToken;

        @NotNull
        private final RouterInterface nativeRouter;

        @NotNull
        private final RouteParsingManager routeParsingManager;

        @NotNull
        private final ThreadController threadController;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigationRouter(@NotNull String accessToken, @NotNull RouterInterface nativeRouter, @NotNull ThreadController threadController, @NotNull RouteParsingManager routeParsingManager) {
            super(null);
            Intrinsics.j(accessToken, "accessToken");
            Intrinsics.j(nativeRouter, "nativeRouter");
            Intrinsics.j(threadController, "threadController");
            Intrinsics.j(routeParsingManager, "routeParsingManager");
            this.accessToken = accessToken;
            this.nativeRouter = nativeRouter;
            this.threadController = threadController;
            this.routeParsingManager = routeParsingManager;
        }

        @NotNull
        public final String getAccessToken() {
            return this.accessToken;
        }

        @NotNull
        public final RouterInterface getNativeRouter() {
            return this.nativeRouter;
        }

        @NotNull
        public final RouteParsingManager getRouteParsingManager() {
            return this.routeParsingManager;
        }

        @NotNull
        public final ThreadController getThreadController() {
            return this.threadController;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/internal/utils/ModuleParams$NavigationTripNotification;", "Lcom/mapbox/navigation/core/internal/utils/ModuleParams;", "navigationOptions", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "tripNotificationInterceptorOwner", "Lcom/mapbox/navigation/base/internal/trip/notification/TripNotificationInterceptorOwner;", "distanceFormatterOptions", "Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "(Lcom/mapbox/navigation/base/options/NavigationOptions;Lcom/mapbox/navigation/base/internal/trip/notification/TripNotificationInterceptorOwner;Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;)V", "getDistanceFormatterOptions", "()Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "getNavigationOptions", "()Lcom/mapbox/navigation/base/options/NavigationOptions;", "getTripNotificationInterceptorOwner", "()Lcom/mapbox/navigation/base/internal/trip/notification/TripNotificationInterceptorOwner;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class NavigationTripNotification extends ModuleParams {

        @NotNull
        private final DistanceFormatterOptions distanceFormatterOptions;

        @NotNull
        private final NavigationOptions navigationOptions;

        @NotNull
        private final TripNotificationInterceptorOwner tripNotificationInterceptorOwner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigationTripNotification(@NotNull NavigationOptions navigationOptions, @NotNull TripNotificationInterceptorOwner tripNotificationInterceptorOwner, @NotNull DistanceFormatterOptions distanceFormatterOptions) {
            super(null);
            Intrinsics.j(navigationOptions, "navigationOptions");
            Intrinsics.j(tripNotificationInterceptorOwner, "tripNotificationInterceptorOwner");
            Intrinsics.j(distanceFormatterOptions, "distanceFormatterOptions");
            this.navigationOptions = navigationOptions;
            this.tripNotificationInterceptorOwner = tripNotificationInterceptorOwner;
            this.distanceFormatterOptions = distanceFormatterOptions;
        }

        @NotNull
        public final DistanceFormatterOptions getDistanceFormatterOptions() {
            return this.distanceFormatterOptions;
        }

        @NotNull
        public final NavigationOptions getNavigationOptions() {
            return this.navigationOptions;
        }

        @NotNull
        public final TripNotificationInterceptorOwner getTripNotificationInterceptorOwner() {
            return this.tripNotificationInterceptorOwner;
        }
    }

    public /* synthetic */ ModuleParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ModuleParams() {
    }
}
