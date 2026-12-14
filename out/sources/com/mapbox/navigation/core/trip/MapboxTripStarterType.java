package com.mapbox.navigation.core.trip;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/trip/MapboxTripStarterType;", "", "()V", "MapMatching", "ReplayHistory", "ReplayRoute", "Lcom/mapbox/navigation/core/trip/MapboxTripStarterType$MapMatching;", "Lcom/mapbox/navigation/core/trip/MapboxTripStarterType$ReplayRoute;", "Lcom/mapbox/navigation/core/trip/MapboxTripStarterType$ReplayHistory;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class MapboxTripStarterType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/trip/MapboxTripStarterType$MapMatching;", "Lcom/mapbox/navigation/core/trip/MapboxTripStarterType;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MapMatching extends MapboxTripStarterType {

        @NotNull
        public static final MapMatching INSTANCE = new MapMatching();

        private MapMatching() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/trip/MapboxTripStarterType$ReplayHistory;", "Lcom/mapbox/navigation/core/trip/MapboxTripStarterType;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ReplayHistory extends MapboxTripStarterType {

        @NotNull
        public static final ReplayHistory INSTANCE = new ReplayHistory();

        private ReplayHistory() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/core/trip/MapboxTripStarterType$ReplayRoute;", "Lcom/mapbox/navigation/core/trip/MapboxTripStarterType;", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ReplayRoute extends MapboxTripStarterType {

        @NotNull
        public static final ReplayRoute INSTANCE = new ReplayRoute();

        private ReplayRoute() {
            super(null);
        }
    }

    public /* synthetic */ MapboxTripStarterType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MapboxTripStarterType() {
    }
}
