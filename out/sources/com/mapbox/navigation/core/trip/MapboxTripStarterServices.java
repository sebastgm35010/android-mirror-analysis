package com.mapbox.navigation.core.trip;

import androidx.annotation.VisibleForTesting;
import com.mapbox.navigation.core.replay.history.ReplayHistorySession;
import com.mapbox.navigation.core.replay.route.ReplayRouteSession;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/trip/MapboxTripStarterServices;", "", "()V", "getReplayHistorySession", "Lcom/mapbox/navigation/core/replay/history/ReplayHistorySession;", "getReplayRouteSession", "Lcom/mapbox/navigation/core/replay/route/ReplayRouteSession;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@VisibleForTesting
public final class MapboxTripStarterServices {
    @NotNull
    public final ReplayHistorySession getReplayHistorySession() {
        return new ReplayHistorySession();
    }

    @NotNull
    public final ReplayRouteSession getReplayRouteSession() {
        return new ReplayRouteSession();
    }
}
