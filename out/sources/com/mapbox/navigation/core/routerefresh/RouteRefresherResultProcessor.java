package com.mapbox.navigation.core.routerefresh;

import com.mapbox.navigation.utils.internal.Time;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefresherResultProcessor;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefresherListener;", "stateHolder", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;", "observersManager", "Lcom/mapbox/navigation/core/routerefresh/RefreshObserversManager;", "expiringDataRemover", "Lcom/mapbox/navigation/core/routerefresh/ExpiringDataRemover;", "timeProvider", "Lcom/mapbox/navigation/utils/internal/Time;", "staleDataTimeoutMillis", "", "(Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;Lcom/mapbox/navigation/core/routerefresh/RefreshObserversManager;Lcom/mapbox/navigation/core/routerefresh/ExpiringDataRemover;Lcom/mapbox/navigation/utils/internal/Time;J)V", "lastRefreshTimeMillis", "onRoutesRefreshed", "", "result", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefresherResult;", "reset", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteRefresherResultProcessor implements RouteRefresherListener {

    @NotNull
    private final ExpiringDataRemover expiringDataRemover;
    private long lastRefreshTimeMillis;

    @NotNull
    private final RefreshObserversManager observersManager;
    private final long staleDataTimeoutMillis;

    @NotNull
    private final RouteRefreshStateHolder stateHolder;

    @NotNull
    private final Time timeProvider;

    public RouteRefresherResultProcessor(@NotNull RouteRefreshStateHolder stateHolder, @NotNull RefreshObserversManager observersManager, @NotNull ExpiringDataRemover expiringDataRemover, @NotNull Time timeProvider, long j7) {
        Intrinsics.j(stateHolder, "stateHolder");
        Intrinsics.j(observersManager, "observersManager");
        Intrinsics.j(expiringDataRemover, "expiringDataRemover");
        Intrinsics.j(timeProvider, "timeProvider");
        this.stateHolder = stateHolder;
        this.observersManager = observersManager;
        this.expiringDataRemover = expiringDataRemover;
        this.timeProvider = timeProvider;
        this.staleDataTimeoutMillis = j7;
    }

    @Override // com.mapbox.navigation.core.routerefresh.RouteRefresherListener
    public void onRoutesRefreshed(@NotNull RoutesRefresherResult result) {
        Intrinsics.j(result, "result");
        long jMillis = this.timeProvider.millis();
        if (result.anySuccess()) {
            this.lastRefreshTimeMillis = jMillis;
            this.observersManager.onRoutesRefreshed(result);
        } else if (jMillis >= this.lastRefreshTimeMillis + this.staleDataTimeoutMillis) {
            this.lastRefreshTimeMillis = jMillis;
            RoutesRefresherResult routesRefresherResultRemoveExpiringDataFromRoutesProgressData = this.expiringDataRemover.removeExpiringDataFromRoutesProgressData(result);
            this.stateHolder.onClearedExpired();
            if (Intrinsics.e(result, routesRefresherResultRemoveExpiringDataFromRoutesProgressData)) {
                return;
            }
            this.observersManager.onRoutesRefreshed(routesRefresherResultRemoveExpiringDataFromRoutesProgressData);
        }
    }

    public final void reset() {
        this.lastRefreshTimeMillis = this.timeProvider.millis();
    }
}
