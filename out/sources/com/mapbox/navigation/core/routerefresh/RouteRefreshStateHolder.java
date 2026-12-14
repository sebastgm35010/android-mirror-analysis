package com.mapbox.navigation.core.routerefresh;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u000e\u001a\u00020\t2\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\tH\u0016J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\tJ\u0006\u0010\u0014\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateHolder;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshProgressObserver;", "()V", "observers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStatesObserver;", "state", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshStateResult;", "onCancel", "", "onClearedExpired", "onFailure", CrashHianalyticsData.MESSAGE, "", "onNewState", "onStarted", "onSuccess", "registerRouteRefreshStateObserver", "observer", "reset", "unregisterAllRouteRefreshStateObservers", "unregisterRouteRefreshStateObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class RouteRefreshStateHolder implements RouteRefreshProgressObserver {

    @NotNull
    private final CopyOnWriteArraySet<RouteRefreshStatesObserver> observers = new CopyOnWriteArraySet<>();

    @Nullable
    private RouteRefreshStateResult state;

    private final void onNewState(@RouteRefreshExtra.RouteRefreshState String state, String message) {
        RouteRefreshStateResult routeRefreshStateResult = this.state;
        if (Intrinsics.e(routeRefreshStateResult == null ? null : routeRefreshStateResult.getState(), state)) {
            return;
        }
        RouteRefreshStateResult routeRefreshStateResult2 = state != null ? new RouteRefreshStateResult(state, message) : null;
        this.state = routeRefreshStateResult2;
        if (routeRefreshStateResult2 != null) {
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                ((RouteRefreshStatesObserver) it.next()).onNewState(routeRefreshStateResult2);
            }
        }
    }

    static /* synthetic */ void onNewState$default(RouteRefreshStateHolder routeRefreshStateHolder, String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        routeRefreshStateHolder.onNewState(str, str2);
    }

    @Override // com.mapbox.navigation.core.routerefresh.RouteRefreshProgressObserver
    public void onCancel() {
        RouteRefreshStateResult routeRefreshStateResult = this.state;
        if (Intrinsics.e(routeRefreshStateResult == null ? null : routeRefreshStateResult.getState(), RouteRefreshExtra.REFRESH_STATE_STARTED)) {
            onNewState$default(this, RouteRefreshExtra.REFRESH_STATE_CANCELED, null, 2, null);
        }
    }

    @Override // com.mapbox.navigation.core.routerefresh.RouteRefreshProgressObserver
    public void onClearedExpired() {
        onNewState$default(this, RouteRefreshExtra.REFRESH_STATE_CLEARED_EXPIRED, null, 2, null);
    }

    @Override // com.mapbox.navigation.core.routerefresh.RouteRefreshProgressObserver
    public void onFailure(@Nullable String message) {
        onNewState(RouteRefreshExtra.REFRESH_STATE_FINISHED_FAILED, message);
    }

    @Override // com.mapbox.navigation.core.routerefresh.RouteRefreshProgressObserver
    public void onStarted() {
        onNewState$default(this, RouteRefreshExtra.REFRESH_STATE_STARTED, null, 2, null);
    }

    @Override // com.mapbox.navigation.core.routerefresh.RouteRefreshProgressObserver
    public void onSuccess() {
        onNewState$default(this, RouteRefreshExtra.REFRESH_STATE_FINISHED_SUCCESS, null, 2, null);
    }

    public final void registerRouteRefreshStateObserver(@NotNull RouteRefreshStatesObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.add(observer);
        RouteRefreshStateResult routeRefreshStateResult = this.state;
        if (routeRefreshStateResult == null) {
            return;
        }
        observer.onNewState(routeRefreshStateResult);
    }

    public final void reset() {
        onNewState$default(this, null, null, 2, null);
    }

    public final void unregisterAllRouteRefreshStateObservers() {
        this.observers.clear();
    }

    public final void unregisterRouteRefreshStateObserver(@NotNull RouteRefreshStatesObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.remove(observer);
    }
}
