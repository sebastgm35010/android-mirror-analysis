package com.mapbox.navigation.core.reroute;

import androidx.annotation.UiThread;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0002\u0010\u0011J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteController;", "", "state", "Lcom/mapbox/navigation/core/reroute/RerouteState;", "getState", "()Lcom/mapbox/navigation/core/reroute/RerouteState;", "interrupt", "", "registerRerouteStateObserver", "", "rerouteStateObserver", "Lcom/mapbox/navigation/core/reroute/RerouteController$RerouteStateObserver;", FeedbackEvent.REROUTE, "routesCallback", "Lcom/mapbox/navigation/core/reroute/RerouteController$RoutesCallback;", "unregisterRerouteStateObserver", "RerouteStateObserver", "RoutesCallback", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public interface RerouteController {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteController$RerouteStateObserver;", "", "onRerouteStateChanged", "", "rerouteState", "Lcom/mapbox/navigation/core/reroute/RerouteState;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface RerouteStateObserver {
        void onRerouteStateChanged(@NotNull RerouteState rerouteState);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteController$RoutesCallback;", "", "onNewRoutes", "", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @UiThread
    public interface RoutesCallback {
        void onNewRoutes(@NotNull List<? extends DirectionsRoute> routes);
    }

    @NotNull
    RerouteState getState();

    void interrupt();

    boolean registerRerouteStateObserver(@NotNull RerouteStateObserver rerouteStateObserver);

    void reroute(@NotNull RoutesCallback routesCallback);

    boolean unregisterRerouteStateObserver(@NotNull RerouteStateObserver rerouteStateObserver);
}
