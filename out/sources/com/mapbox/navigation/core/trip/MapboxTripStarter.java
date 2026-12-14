package com.mapbox.navigation.core.trip;

import android.annotation.SuppressLint;
import android.content.Context;
import com.mapbox.android.core.permissions.PermissionsManager;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.TripSessionResetCallback;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationApp;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import com.mapbox.navigation.core.replay.history.ReplayHistorySession;
import com.mapbox.navigation.core.replay.history.ReplayHistorySessionOptions;
import com.mapbox.navigation.core.replay.route.ReplayRouteSession;
import com.mapbox.navigation.core.replay.route.ReplayRouteSessionOptions;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.k0;
import kotlinx.coroutines.flow.v;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0013\b\u0000\u0012\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b5\u00106J\u001b\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/mapbox/navigation/core/trip/MapboxTripStarter;", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "Lkotlinx/coroutines/flow/e;", "observeStateFlow", "(Lcom/mapbox/navigation/core/MapboxNavigation;)Lkotlinx/coroutines/flow/e;", "", "granted", "", "onMapMatchingEnabled", "(Lcom/mapbox/navigation/core/MapboxNavigation;Z)V", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSessionOptions;", "options", "onReplayRouteEnabled", "(Lcom/mapbox/navigation/core/MapboxNavigation;Lcom/mapbox/navigation/core/replay/route/ReplayRouteSessionOptions;)V", "Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions;", "onReplayHistoryEnabled", "(Lcom/mapbox/navigation/core/MapboxNavigation;Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions;)V", "onTripDisabled", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "onAttached", "onDetached", "refreshLocationPermissions", "()Lcom/mapbox/navigation/core/trip/MapboxTripStarter;", "enableMapMatching", "getReplayRouteSessionOptions", "()Lcom/mapbox/navigation/core/replay/route/ReplayRouteSessionOptions;", "enableReplayRoute", "(Lcom/mapbox/navigation/core/replay/route/ReplayRouteSessionOptions;)Lcom/mapbox/navigation/core/trip/MapboxTripStarter;", "getReplayHistorySessionOptions", "()Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions;", "enableReplayHistory", "(Lcom/mapbox/navigation/core/replay/history/ReplayHistorySessionOptions;)Lcom/mapbox/navigation/core/trip/MapboxTripStarter;", "Lcom/mapbox/navigation/core/trip/MapboxTripStarterServices;", "services", "Lcom/mapbox/navigation/core/trip/MapboxTripStarterServices;", "Lkotlinx/coroutines/flow/v;", "Lcom/mapbox/navigation/core/trip/MapboxTripStarterType;", "tripType", "Lkotlinx/coroutines/flow/v;", "replayRouteSessionOptions", "isLocationPermissionGranted", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSession;", "replayRouteSession", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSession;", "Lcom/mapbox/navigation/core/replay/history/ReplayHistorySession;", "replayHistorySession", "Lcom/mapbox/navigation/core/replay/history/ReplayHistorySession;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "Lkotlinx/coroutines/n0;", "coroutineScope", "Lkotlinx/coroutines/n0;", "<init>", "(Lcom/mapbox/navigation/core/trip/MapboxTripStarterServices;)V", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
@ExperimentalPreviewMapboxNavigationAPI
public final class MapboxTripStarter implements MapboxNavigationObserver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LOG_CATEGORY = "MapboxTripStarter";
    private n0 coroutineScope;

    @NotNull
    private final v isLocationPermissionGranted;

    @Nullable
    private MapboxNavigation mapboxNavigation;

    @NotNull
    private final ReplayHistorySession replayHistorySession;

    @Nullable
    private ReplayRouteSession replayRouteSession;

    @NotNull
    private final v replayRouteSessionOptions;

    @NotNull
    private final MapboxTripStarterServices services;

    @NotNull
    private final v tripType;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/core/trip/MapboxTripStarter$Companion;", "", "()V", "LOG_CATEGORY", "", "create", "Lcom/mapbox/navigation/core/trip/MapboxTripStarter;", "getRegisteredInstance", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MapboxTripStarter create() {
            return new MapboxTripStarter(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MapboxTripStarter getRegisteredInstance() {
            MapboxTripStarter mapboxTripStarter = (MapboxTripStarter) CollectionsKt___CollectionsKt.i0(MapboxNavigationApp.getObservers(Reflection.b(MapboxTripStarter.class)));
            if (mapboxTripStarter != null) {
                return mapboxTripStarter;
            }
            MapboxTripStarter mapboxTripStarter2 = new MapboxTripStarter(null, 1, 0 == true ? 1 : 0);
            MapboxNavigationApp.registerObserver(mapboxTripStarter2);
            return mapboxTripStarter2;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MapboxTripStarter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @JvmStatic
    @NotNull
    public static final MapboxTripStarter create() {
        return INSTANCE.create();
    }

    public static /* synthetic */ MapboxTripStarter enableReplayHistory$default(MapboxTripStarter mapboxTripStarter, ReplayHistorySessionOptions replayHistorySessionOptions, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            replayHistorySessionOptions = null;
        }
        return mapboxTripStarter.enableReplayHistory(replayHistorySessionOptions);
    }

    public static /* synthetic */ MapboxTripStarter enableReplayRoute$default(MapboxTripStarter mapboxTripStarter, ReplayRouteSessionOptions replayRouteSessionOptions, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            replayRouteSessionOptions = null;
        }
        return mapboxTripStarter.enableReplayRoute(replayRouteSessionOptions);
    }

    @JvmStatic
    @NotNull
    public static final MapboxTripStarter getRegisteredInstance() {
        return INSTANCE.getRegisteredInstance();
    }

    private final e observeStateFlow(MapboxNavigation mapboxNavigation) {
        return g.C(this.tripType, new MapboxTripStarter$observeStateFlow$$inlined$flatMapLatest$1(null, this, mapboxNavigation));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final void onMapMatchingEnabled(MapboxNavigation mapboxNavigation, boolean granted) {
        if (!granted) {
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
                LoggerProviderKt.logI("startTripSession was not called. Accept location permissions and call mapboxTripStarter.refreshLocationPermissions()", LOG_CATEGORY);
            }
            onTripDisabled(mapboxNavigation);
            return;
        }
        ReplayRouteSession replayRouteSession = this.replayRouteSession;
        if (replayRouteSession != null) {
            replayRouteSession.onDetached(mapboxNavigation);
        }
        this.replayRouteSession = null;
        this.replayHistorySession.onDetached(mapboxNavigation);
        MapboxNavigation.startTripSession$default(mapboxNavigation, false, 1, null);
        mapboxNavigation.resetTripSession(new TripSessionResetCallback() { // from class: com.mapbox.navigation.core.trip.a
            @Override // com.mapbox.navigation.core.TripSessionResetCallback
            public final void onTripSessionReset() {
                MapboxTripStarter.m2045onMapMatchingEnabled$lambda8();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMapMatchingEnabled$lambda-8, reason: not valid java name */
    public static final void m2045onMapMatchingEnabled$lambda8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onReplayHistoryEnabled(MapboxNavigation mapboxNavigation, ReplayHistorySessionOptions options) {
        ReplayRouteSession replayRouteSession = this.replayRouteSession;
        if (replayRouteSession != null) {
            replayRouteSession.onDetached(mapboxNavigation);
        }
        this.replayRouteSession = null;
        this.replayHistorySession.setOptions(options);
        this.replayHistorySession.onAttached(mapboxNavigation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onReplayRouteEnabled(MapboxNavigation mapboxNavigation, ReplayRouteSessionOptions options) {
        this.replayHistorySession.onDetached(mapboxNavigation);
        ReplayRouteSession replayRouteSession = this.replayRouteSession;
        if (replayRouteSession != null) {
            replayRouteSession.onDetached(mapboxNavigation);
        }
        ReplayRouteSession replayRouteSession2 = this.services.getReplayRouteSession();
        replayRouteSession2.setOptions(options);
        replayRouteSession2.onAttached(mapboxNavigation);
        Unit unit = Unit.f48771a;
        this.replayRouteSession = replayRouteSession2;
    }

    private final void onTripDisabled(MapboxNavigation mapboxNavigation) {
        ReplayRouteSession replayRouteSession = this.replayRouteSession;
        if (replayRouteSession != null) {
            replayRouteSession.onDetached(mapboxNavigation);
        }
        this.replayRouteSession = null;
        this.replayHistorySession.onDetached(mapboxNavigation);
        mapboxNavigation.stopTripSession();
    }

    @NotNull
    public final MapboxTripStarter enableMapMatching() {
        if (!((Boolean) this.isLocationPermissionGranted.getValue()).booleanValue()) {
            refreshLocationPermissions();
        }
        this.tripType.setValue(MapboxTripStarterType.MapMatching.INSTANCE);
        return this;
    }

    @NotNull
    public final MapboxTripStarter enableReplayHistory(@Nullable ReplayHistorySessionOptions options) {
        if (options != null) {
            this.replayHistorySession.setOptions(options);
        }
        this.tripType.setValue(MapboxTripStarterType.ReplayHistory.INSTANCE);
        return this;
    }

    @NotNull
    public final MapboxTripStarter enableReplayRoute(@Nullable ReplayRouteSessionOptions options) {
        if (options != null) {
            this.replayRouteSessionOptions.setValue(options);
        }
        this.tripType.setValue(MapboxTripStarterType.ReplayRoute.INSTANCE);
        return this;
    }

    @NotNull
    public final ReplayHistorySessionOptions getReplayHistorySessionOptions() {
        return (ReplayHistorySessionOptions) this.replayHistorySession.getOptions().getValue();
    }

    @NotNull
    public final ReplayRouteSessionOptions getReplayRouteSessionOptions() {
        return (ReplayRouteSessionOptions) this.replayRouteSessionOptions.getValue();
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        this.mapboxNavigation = mapboxNavigation;
        n0 n0Var = null;
        this.coroutineScope = o0.a(x2.b(null, 1, null).plus(d1.c().p()));
        this.isLocationPermissionGranted.setValue(Boolean.valueOf(PermissionsManager.areLocationPermissionsGranted(mapboxNavigation.getNavigationOptions().getApplicationContext())));
        e eVarObserveStateFlow = observeStateFlow(mapboxNavigation);
        n0 n0Var2 = this.coroutineScope;
        if (n0Var2 == null) {
            Intrinsics.B("coroutineScope");
        } else {
            n0Var = n0Var2;
        }
        g.w(eVarObserveStateFlow, n0Var);
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        n0 n0Var = this.coroutineScope;
        if (n0Var == null) {
            Intrinsics.B("coroutineScope");
            n0Var = null;
        }
        o0.d(n0Var, null, 1, null);
        onTripDisabled(mapboxNavigation);
        this.mapboxNavigation = null;
    }

    @NotNull
    public final MapboxTripStarter refreshLocationPermissions() {
        NavigationOptions navigationOptions;
        Context applicationContext;
        MapboxNavigation mapboxNavigation = this.mapboxNavigation;
        if (mapboxNavigation != null && (navigationOptions = mapboxNavigation.getNavigationOptions()) != null && (applicationContext = navigationOptions.getApplicationContext()) != null) {
            this.isLocationPermissionGranted.setValue(Boolean.valueOf(PermissionsManager.areLocationPermissionsGranted(applicationContext)));
        }
        return this;
    }

    public MapboxTripStarter(@NotNull MapboxTripStarterServices services) {
        Intrinsics.j(services, "services");
        this.services = services;
        this.tripType = k0.a(MapboxTripStarterType.MapMatching.INSTANCE);
        this.replayRouteSessionOptions = k0.a(new ReplayRouteSessionOptions.Builder().build());
        this.isLocationPermissionGranted = k0.a(Boolean.FALSE);
        this.replayHistorySession = services.getReplayHistorySession();
    }

    public /* synthetic */ MapboxTripStarter(MapboxTripStarterServices mapboxTripStarterServices, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new MapboxTripStarterServices() : mapboxTripStarterServices);
    }
}
