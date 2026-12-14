package com.mapbox.navigation.core.reroute;

import androidx.annotation.UiThread;
import com.mapbox.navigation.core.telemetry.events.FeedbackEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/reroute/InternalRerouteController;", "Lcom/mapbox/navigation/core/reroute/NavigationRerouteController;", FeedbackEvent.REROUTE, "", "callback", "Lcom/mapbox/navigation/core/reroute/InternalRerouteController$RoutesCallback;", "RoutesCallback", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public interface InternalRerouteController extends NavigationRerouteController {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/core/reroute/InternalRerouteController$RoutesCallback;", "", "onNewRoutes", "", "rerouteResult", "Lcom/mapbox/navigation/core/reroute/RerouteResult;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @UiThread
    public interface RoutesCallback {
        void onNewRoutes(@NotNull RerouteResult rerouteResult);
    }

    void reroute(@NotNull RoutesCallback callback);
}
