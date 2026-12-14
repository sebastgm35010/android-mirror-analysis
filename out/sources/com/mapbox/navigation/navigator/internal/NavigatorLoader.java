package com.mapbox.navigation.navigator.internal;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.navigation.base.options.DeviceProfile;
import com.mapbox.navigation.base.options.DeviceType;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigator.CacheFactory;
import com.mapbox.navigator.CacheHandle;
import com.mapbox.navigator.ConfigFactory;
import com.mapbox.navigator.ConfigHandle;
import com.mapbox.navigator.GraphAccessor;
import com.mapbox.navigator.HistoryRecorderHandle;
import com.mapbox.navigator.Navigator;
import com.mapbox.navigator.NavigatorConfig;
import com.mapbox.navigator.ProfileApplication;
import com.mapbox.navigator.ProfilePlatform;
import com.mapbox.navigator.RoadObjectMatcher;
import com.mapbox.navigator.RouteAlternativesControllerInterface;
import com.mapbox.navigator.RouterFactory;
import com.mapbox.navigator.RouterInterface;
import com.mapbox.navigator.RouterType;
import com.mapbox.navigator.SettingsProfile;
import com.mapbox.navigator.TilesConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\"#B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0016\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\"\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\tJ \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J1\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0002\b\u001fJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¨\u0006$"}, d2 = {"Lcom/mapbox/navigation/navigator/internal/NavigatorLoader;", "", "()V", "buildCompositeHistoryRecorder", "Lcom/mapbox/navigator/HistoryRecorderHandle;", "historyRecorder", "copilotHistoryRecorder", "buildHistoryRecorder", "historyDir", "", "config", "Lcom/mapbox/navigator/ConfigHandle;", "createCacheHandle", "Lcom/mapbox/navigator/CacheHandle;", "tilesConfig", "Lcom/mapbox/navigator/TilesConfig;", "createConfig", "deviceProfile", "Lcom/mapbox/navigation/base/options/DeviceProfile;", "navigatorConfig", "Lcom/mapbox/navigator/NavigatorConfig;", "createHistoryRecorderHandles", "Lcom/mapbox/navigation/navigator/internal/NavigatorLoader$HistoryRecorderHandles;", "copilotHistoryDir", "createNativeRouterInterface", "Lcom/mapbox/navigator/RouterInterface;", "cacheHandle", "createNavigator", "Lcom/mapbox/navigation/navigator/internal/NavigatorLoader$NativeComponents;", "historyRecorderComposite", "router", "createNavigator$libnavigator_release", "settingsProfile", "Lcom/mapbox/navigator/SettingsProfile;", "HistoryRecorderHandles", "NativeComponents", "libnavigator_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigatorLoader {

    @NotNull
    public static final NavigatorLoader INSTANCE = new NavigatorLoader();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/navigator/internal/NavigatorLoader$HistoryRecorderHandles;", "", DirectionsCriteria.PAYMENT_METHOD_GENERAL, "Lcom/mapbox/navigator/HistoryRecorderHandle;", "copilot", "composite", "(Lcom/mapbox/navigator/HistoryRecorderHandle;Lcom/mapbox/navigator/HistoryRecorderHandle;Lcom/mapbox/navigator/HistoryRecorderHandle;)V", "getComposite", "()Lcom/mapbox/navigator/HistoryRecorderHandle;", "getCopilot", "getGeneral", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigator_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class HistoryRecorderHandles {

        @Nullable
        private final HistoryRecorderHandle composite;

        @Nullable
        private final HistoryRecorderHandle copilot;

        @Nullable
        private final HistoryRecorderHandle general;

        public HistoryRecorderHandles(@Nullable HistoryRecorderHandle historyRecorderHandle, @Nullable HistoryRecorderHandle historyRecorderHandle2, @Nullable HistoryRecorderHandle historyRecorderHandle3) {
            this.general = historyRecorderHandle;
            this.copilot = historyRecorderHandle2;
            this.composite = historyRecorderHandle3;
        }

        public static /* synthetic */ HistoryRecorderHandles copy$default(HistoryRecorderHandles historyRecorderHandles, HistoryRecorderHandle historyRecorderHandle, HistoryRecorderHandle historyRecorderHandle2, HistoryRecorderHandle historyRecorderHandle3, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                historyRecorderHandle = historyRecorderHandles.general;
            }
            if ((i7 & 2) != 0) {
                historyRecorderHandle2 = historyRecorderHandles.copilot;
            }
            if ((i7 & 4) != 0) {
                historyRecorderHandle3 = historyRecorderHandles.composite;
            }
            return historyRecorderHandles.copy(historyRecorderHandle, historyRecorderHandle2, historyRecorderHandle3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final HistoryRecorderHandle getGeneral() {
            return this.general;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final HistoryRecorderHandle getCopilot() {
            return this.copilot;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final HistoryRecorderHandle getComposite() {
            return this.composite;
        }

        @NotNull
        public final HistoryRecorderHandles copy(@Nullable HistoryRecorderHandle general, @Nullable HistoryRecorderHandle copilot, @Nullable HistoryRecorderHandle composite) {
            return new HistoryRecorderHandles(general, copilot, composite);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HistoryRecorderHandles)) {
                return false;
            }
            HistoryRecorderHandles historyRecorderHandles = (HistoryRecorderHandles) other;
            return Intrinsics.e(this.general, historyRecorderHandles.general) && Intrinsics.e(this.copilot, historyRecorderHandles.copilot) && Intrinsics.e(this.composite, historyRecorderHandles.composite);
        }

        @Nullable
        public final HistoryRecorderHandle getComposite() {
            return this.composite;
        }

        @Nullable
        public final HistoryRecorderHandle getCopilot() {
            return this.copilot;
        }

        @Nullable
        public final HistoryRecorderHandle getGeneral() {
            return this.general;
        }

        public int hashCode() {
            HistoryRecorderHandle historyRecorderHandle = this.general;
            int iHashCode = (historyRecorderHandle == null ? 0 : historyRecorderHandle.hashCode()) * 31;
            HistoryRecorderHandle historyRecorderHandle2 = this.copilot;
            int iHashCode2 = (iHashCode + (historyRecorderHandle2 == null ? 0 : historyRecorderHandle2.hashCode())) * 31;
            HistoryRecorderHandle historyRecorderHandle3 = this.composite;
            return iHashCode2 + (historyRecorderHandle3 != null ? historyRecorderHandle3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HistoryRecorderHandles(general=" + this.general + ", copilot=" + this.copilot + ", composite=" + this.composite + ')';
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/mapbox/navigation/navigator/internal/NavigatorLoader$NativeComponents;", "", "navigator", "Lcom/mapbox/navigator/Navigator;", "graphAccessor", "Lcom/mapbox/navigator/GraphAccessor;", "cache", "Lcom/mapbox/navigator/CacheHandle;", "roadObjectMatcher", "Lcom/mapbox/navigator/RoadObjectMatcher;", "routeAlternativesController", "Lcom/mapbox/navigator/RouteAlternativesControllerInterface;", "(Lcom/mapbox/navigator/Navigator;Lcom/mapbox/navigator/GraphAccessor;Lcom/mapbox/navigator/CacheHandle;Lcom/mapbox/navigator/RoadObjectMatcher;Lcom/mapbox/navigator/RouteAlternativesControllerInterface;)V", "getCache", "()Lcom/mapbox/navigator/CacheHandle;", "getGraphAccessor", "()Lcom/mapbox/navigator/GraphAccessor;", "getNavigator", "()Lcom/mapbox/navigator/Navigator;", "getRoadObjectMatcher", "()Lcom/mapbox/navigator/RoadObjectMatcher;", "getRouteAlternativesController", "()Lcom/mapbox/navigator/RouteAlternativesControllerInterface;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigator_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class NativeComponents {

        @NotNull
        private final CacheHandle cache;

        @NotNull
        private final GraphAccessor graphAccessor;

        @NotNull
        private final Navigator navigator;

        @NotNull
        private final RoadObjectMatcher roadObjectMatcher;

        @NotNull
        private final RouteAlternativesControllerInterface routeAlternativesController;

        public NativeComponents(@NotNull Navigator navigator, @NotNull GraphAccessor graphAccessor, @NotNull CacheHandle cache, @NotNull RoadObjectMatcher roadObjectMatcher, @NotNull RouteAlternativesControllerInterface routeAlternativesController) {
            Intrinsics.j(navigator, "navigator");
            Intrinsics.j(graphAccessor, "graphAccessor");
            Intrinsics.j(cache, "cache");
            Intrinsics.j(roadObjectMatcher, "roadObjectMatcher");
            Intrinsics.j(routeAlternativesController, "routeAlternativesController");
            this.navigator = navigator;
            this.graphAccessor = graphAccessor;
            this.cache = cache;
            this.roadObjectMatcher = roadObjectMatcher;
            this.routeAlternativesController = routeAlternativesController;
        }

        public static /* synthetic */ NativeComponents copy$default(NativeComponents nativeComponents, Navigator navigator, GraphAccessor graphAccessor, CacheHandle cacheHandle, RoadObjectMatcher roadObjectMatcher, RouteAlternativesControllerInterface routeAlternativesControllerInterface, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                navigator = nativeComponents.navigator;
            }
            if ((i7 & 2) != 0) {
                graphAccessor = nativeComponents.graphAccessor;
            }
            GraphAccessor graphAccessor2 = graphAccessor;
            if ((i7 & 4) != 0) {
                cacheHandle = nativeComponents.cache;
            }
            CacheHandle cacheHandle2 = cacheHandle;
            if ((i7 & 8) != 0) {
                roadObjectMatcher = nativeComponents.roadObjectMatcher;
            }
            RoadObjectMatcher roadObjectMatcher2 = roadObjectMatcher;
            if ((i7 & 16) != 0) {
                routeAlternativesControllerInterface = nativeComponents.routeAlternativesController;
            }
            return nativeComponents.copy(navigator, graphAccessor2, cacheHandle2, roadObjectMatcher2, routeAlternativesControllerInterface);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Navigator getNavigator() {
            return this.navigator;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GraphAccessor getGraphAccessor() {
            return this.graphAccessor;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CacheHandle getCache() {
            return this.cache;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final RoadObjectMatcher getRoadObjectMatcher() {
            return this.roadObjectMatcher;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final RouteAlternativesControllerInterface getRouteAlternativesController() {
            return this.routeAlternativesController;
        }

        @NotNull
        public final NativeComponents copy(@NotNull Navigator navigator, @NotNull GraphAccessor graphAccessor, @NotNull CacheHandle cache, @NotNull RoadObjectMatcher roadObjectMatcher, @NotNull RouteAlternativesControllerInterface routeAlternativesController) {
            Intrinsics.j(navigator, "navigator");
            Intrinsics.j(graphAccessor, "graphAccessor");
            Intrinsics.j(cache, "cache");
            Intrinsics.j(roadObjectMatcher, "roadObjectMatcher");
            Intrinsics.j(routeAlternativesController, "routeAlternativesController");
            return new NativeComponents(navigator, graphAccessor, cache, roadObjectMatcher, routeAlternativesController);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NativeComponents)) {
                return false;
            }
            NativeComponents nativeComponents = (NativeComponents) other;
            return Intrinsics.e(this.navigator, nativeComponents.navigator) && Intrinsics.e(this.graphAccessor, nativeComponents.graphAccessor) && Intrinsics.e(this.cache, nativeComponents.cache) && Intrinsics.e(this.roadObjectMatcher, nativeComponents.roadObjectMatcher) && Intrinsics.e(this.routeAlternativesController, nativeComponents.routeAlternativesController);
        }

        @NotNull
        public final CacheHandle getCache() {
            return this.cache;
        }

        @NotNull
        public final GraphAccessor getGraphAccessor() {
            return this.graphAccessor;
        }

        @NotNull
        public final Navigator getNavigator() {
            return this.navigator;
        }

        @NotNull
        public final RoadObjectMatcher getRoadObjectMatcher() {
            return this.roadObjectMatcher;
        }

        @NotNull
        public final RouteAlternativesControllerInterface getRouteAlternativesController() {
            return this.routeAlternativesController;
        }

        public int hashCode() {
            return (((((((this.navigator.hashCode() * 31) + this.graphAccessor.hashCode()) * 31) + this.cache.hashCode()) * 31) + this.roadObjectMatcher.hashCode()) * 31) + this.routeAlternativesController.hashCode();
        }

        @NotNull
        public String toString() {
            return "NativeComponents(navigator=" + this.navigator + ", graphAccessor=" + this.graphAccessor + ", cache=" + this.cache + ", roadObjectMatcher=" + this.roadObjectMatcher + ", routeAlternativesController=" + this.routeAlternativesController + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceType.values().length];
            iArr[DeviceType.HANDHELD.ordinal()] = 1;
            iArr[DeviceType.AUTOMOBILE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private NavigatorLoader() {
    }

    private final HistoryRecorderHandle buildCompositeHistoryRecorder(HistoryRecorderHandle historyRecorder, HistoryRecorderHandle copilotHistoryRecorder) {
        List listP = f.p(historyRecorder, copilotHistoryRecorder);
        if (!(!listP.isEmpty())) {
            return null;
        }
        HistoryRecorderHandle historyRecorderHandleBuildCompositeRecorder = HistoryRecorderHandle.buildCompositeRecorder(listP);
        if (historyRecorderHandleBuildCompositeRecorder != null) {
            return historyRecorderHandleBuildCompositeRecorder;
        }
        LoggerProviderKt.logE("Could not create composite history recorder to write events", "NavigatorLoader");
        return historyRecorderHandleBuildCompositeRecorder;
    }

    private final HistoryRecorderHandle buildHistoryRecorder(String historyDir, ConfigHandle config) {
        if (historyDir == null) {
            return null;
        }
        HistoryRecorderHandle historyRecorderHandleBuild = HistoryRecorderHandle.build(historyDir, config);
        if (historyRecorderHandleBuild != null) {
            return historyRecorderHandleBuild;
        }
        LoggerProviderKt.logE("Could not create directory directory to write events", "NavigatorLoader");
        return historyRecorderHandleBuild;
    }

    private final SettingsProfile settingsProfile(DeviceProfile deviceProfile) {
        int i7 = WhenMappings.$EnumSwitchMapping$0[deviceProfile.getDeviceType().ordinal()];
        if (i7 == 1) {
            return new SettingsProfile(ProfileApplication.MOBILE, ProfilePlatform.ANDROID);
        }
        if (i7 == 2) {
            return new SettingsProfile(ProfileApplication.AUTO, ProfilePlatform.ANDROID);
        }
        throw new NotImplementedError("Unknown device profile");
    }

    @NotNull
    public final CacheHandle createCacheHandle(@NotNull ConfigHandle config, @NotNull TilesConfig tilesConfig, @Nullable HistoryRecorderHandle historyRecorder) {
        Intrinsics.j(config, "config");
        Intrinsics.j(tilesConfig, "tilesConfig");
        CacheHandle cacheHandleBuild = CacheFactory.build(tilesConfig, config, historyRecorder);
        Intrinsics.i(cacheHandleBuild, "build(tilesConfig, config, historyRecorder)");
        return cacheHandleBuild;
    }

    @NotNull
    public final ConfigHandle createConfig(@NotNull DeviceProfile deviceProfile, @NotNull NavigatorConfig navigatorConfig) {
        Intrinsics.j(deviceProfile, "deviceProfile");
        Intrinsics.j(navigatorConfig, "navigatorConfig");
        ConfigHandle configHandleBuild = ConfigFactory.build(settingsProfile(deviceProfile), navigatorConfig, deviceProfile.getCustomConfig());
        Intrinsics.i(configHandleBuild, "build(\n            setti…e.customConfig,\n        )");
        return configHandleBuild;
    }

    @NotNull
    public final HistoryRecorderHandles createHistoryRecorderHandles(@NotNull ConfigHandle config, @Nullable String historyDir, @Nullable String copilotHistoryDir) {
        Intrinsics.j(config, "config");
        HistoryRecorderHandle historyRecorderHandleBuildHistoryRecorder = buildHistoryRecorder(historyDir, config);
        HistoryRecorderHandle historyRecorderHandleBuildHistoryRecorder2 = buildHistoryRecorder(copilotHistoryDir, config);
        return new HistoryRecorderHandles(historyRecorderHandleBuildHistoryRecorder, historyRecorderHandleBuildHistoryRecorder2, buildCompositeHistoryRecorder(historyRecorderHandleBuildHistoryRecorder, historyRecorderHandleBuildHistoryRecorder2));
    }

    @NotNull
    public final RouterInterface createNativeRouterInterface(@NotNull CacheHandle cacheHandle, @NotNull ConfigHandle config, @Nullable HistoryRecorderHandle historyRecorder) {
        Intrinsics.j(cacheHandle, "cacheHandle");
        Intrinsics.j(config, "config");
        RouterInterface routerInterfaceBuild = RouterFactory.build(RouterType.HYBRID, cacheHandle, config, historyRecorder);
        Intrinsics.i(routerInterfaceBuild, "build(\n            Route…istoryRecorder,\n        )");
        return routerInterfaceBuild;
    }

    @NotNull
    public final NativeComponents createNavigator$libnavigator_release(@NotNull CacheHandle cacheHandle, @NotNull ConfigHandle config, @Nullable HistoryRecorderHandle historyRecorderComposite, @Nullable RouterInterface router) {
        Intrinsics.j(cacheHandle, "cacheHandle");
        Intrinsics.j(config, "config");
        Navigator navigator = new Navigator(config, cacheHandle, historyRecorderComposite, router);
        GraphAccessor graphAccessor = new GraphAccessor(cacheHandle);
        RoadObjectMatcher roadObjectMatcher = new RoadObjectMatcher(cacheHandle);
        RouteAlternativesControllerInterface routeAlternativesController = navigator.getRouteAlternativesController();
        Intrinsics.i(routeAlternativesController, "navigator.routeAlternativesController");
        return new NativeComponents(navigator, graphAccessor, cacheHandle, roadObjectMatcher, routeAlternativesController);
    }
}
