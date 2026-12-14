package com.mapbox.navigation.core.routerefresh;

import com.mapbox.navigation.core.RoutesInvalidatedParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RoutesRefreshAttemptProcessor;", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefreshAttemptListener;", "observersManager", "Lcom/mapbox/navigation/core/routerefresh/RefreshObserversManager;", "(Lcom/mapbox/navigation/core/routerefresh/RefreshObserversManager;)V", "invalidatedRouteIds", "", "", "onRoutesRefreshAttemptFinished", "", "result", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefresherResult;", "processInvalidatedRoutes", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutesRefreshAttemptProcessor implements RoutesRefreshAttemptListener {

    @NotNull
    private final Set<String> invalidatedRouteIds;

    @NotNull
    private final RefreshObserversManager observersManager;

    public RoutesRefreshAttemptProcessor(@NotNull RefreshObserversManager observersManager) {
        Intrinsics.j(observersManager, "observersManager");
        this.observersManager = observersManager;
        this.invalidatedRouteIds = new LinkedHashSet();
    }

    private final void processInvalidatedRoutes(RoutesRefresherResult result) {
        ArrayList arrayList = new ArrayList();
        if (result.getPrimaryRouteRefresherResult().getStatus() == RouteRefresherStatus.INVALIDATED && this.invalidatedRouteIds.add(result.getPrimaryRouteRefresherResult().getRoute().getId())) {
            arrayList.add(result.getPrimaryRouteRefresherResult().getRoute());
        }
        Iterator<T> it = result.getAlternativesRouteRefresherResults().iterator();
        while (it.hasNext()) {
            RouteRefresherResult routeRefresherResult = (RouteRefresherResult) it.next();
            if (routeRefresherResult.getStatus() == RouteRefresherStatus.INVALIDATED && this.invalidatedRouteIds.add(routeRefresherResult.getRoute().getId())) {
                arrayList.add(routeRefresherResult.getRoute());
            }
        }
        if (!arrayList.isEmpty()) {
            this.observersManager.onRoutesInvalidated(new RoutesInvalidatedParams(arrayList));
        }
    }

    @Override // com.mapbox.navigation.core.routerefresh.RoutesRefreshAttemptListener
    public void onRoutesRefreshAttemptFinished(@NotNull RoutesRefresherResult result) {
        Intrinsics.j(result, "result");
        processInvalidatedRoutes(result);
    }
}
