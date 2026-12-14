package com.mapbox.navigation.core.routerefresh;

import com.mapbox.navigation.core.RoutesInvalidatedObserver;
import com.mapbox.navigation.core.RoutesInvalidatedParams;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RefreshObserversManager;", "", "()V", "invalidatedObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/RoutesInvalidatedObserver;", "refreshObservers", "Lcom/mapbox/navigation/core/routerefresh/RouteRefreshObserver;", "onRoutesInvalidated", "", "params", "Lcom/mapbox/navigation/core/RoutesInvalidatedParams;", "onRoutesRefreshed", "result", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefresherResult;", "registerInvalidatedObserver", "observer", "registerRefreshObserver", "unregisterAllObservers", "unregisterInvalidatedObserver", "unregisterRefreshObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RefreshObserversManager {

    @NotNull
    private final CopyOnWriteArraySet<RouteRefreshObserver> refreshObservers = new CopyOnWriteArraySet<>();

    @NotNull
    private final CopyOnWriteArraySet<RoutesInvalidatedObserver> invalidatedObservers = new CopyOnWriteArraySet<>();

    public final void onRoutesInvalidated(@NotNull RoutesInvalidatedParams params) {
        Intrinsics.j(params, "params");
        Iterator<T> it = this.invalidatedObservers.iterator();
        while (it.hasNext()) {
            ((RoutesInvalidatedObserver) it.next()).onRoutesInvalidated(params);
        }
    }

    public final void onRoutesRefreshed(@NotNull RoutesRefresherResult result) {
        Intrinsics.j(result, "result");
        Iterator<T> it = this.refreshObservers.iterator();
        while (it.hasNext()) {
            ((RouteRefreshObserver) it.next()).onRoutesRefreshed(result);
        }
    }

    public final void registerInvalidatedObserver(@NotNull RoutesInvalidatedObserver observer) {
        Intrinsics.j(observer, "observer");
        this.invalidatedObservers.add(observer);
    }

    public final void registerRefreshObserver(@NotNull RouteRefreshObserver observer) {
        Intrinsics.j(observer, "observer");
        this.refreshObservers.add(observer);
    }

    public final void unregisterAllObservers() {
        this.refreshObservers.clear();
        this.invalidatedObservers.clear();
    }

    public final void unregisterInvalidatedObserver(@NotNull RoutesInvalidatedObserver observer) {
        Intrinsics.j(observer, "observer");
        this.invalidatedObservers.remove(observer);
    }

    public final void unregisterRefreshObserver(@NotNull RouteRefreshObserver observer) {
        Intrinsics.j(observer, "observer");
        this.refreshObservers.remove(observer);
    }
}
