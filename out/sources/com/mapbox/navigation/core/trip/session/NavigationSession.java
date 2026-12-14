package com.mapbox.navigation.core.trip.session;

import com.mapbox.navigation.core.directions.session.RoutesObserver;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0015\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u001dJ\r\u0010\u001e\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u001fJ\u0015\u0010 \u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0013H\u0000¢\u0006\u0002\b!J\b\u0010\"\u001a\u00020\u0015H\u0002R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\n\u0010\bR$\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/NavigationSession;", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "Lcom/mapbox/navigation/core/trip/session/TripSessionStateObserver;", "()V", EasyDriveProp.VALUE, "", "hasRoutes", "setHasRoutes", "(Z)V", "isDriving", "setDriving", "Lcom/mapbox/navigation/core/trip/session/NavigationSessionState;", "state", "getState$libnavigation_core_release", "()Lcom/mapbox/navigation/core/trip/session/NavigationSessionState;", "setState$libnavigation_core_release", "(Lcom/mapbox/navigation/core/trip/session/NavigationSessionState;)V", "stateObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/trip/session/NavigationSessionStateObserver;", "onRoutesChanged", "", "result", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "onSessionStateChanged", "tripSessionState", "Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "registerNavigationSessionStateObserver", "navigationSessionStateObserver", "registerNavigationSessionStateObserver$libnavigation_core_release", "unregisterAllNavigationSessionStateObservers", "unregisterAllNavigationSessionStateObservers$libnavigation_core_release", "unregisterNavigationSessionStateObserver", "unregisterNavigationSessionStateObserver$libnavigation_core_release", "updateState", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationSession implements RoutesObserver, TripSessionStateObserver {
    private boolean hasRoutes;
    private boolean isDriving;

    @NotNull
    private final CopyOnWriteArraySet<NavigationSessionStateObserver> stateObservers = new CopyOnWriteArraySet<>();

    @NotNull
    private NavigationSessionState state = NavigationSessionState.Idle.INSTANCE;

    private final void setDriving(boolean z6) {
        if (this.isDriving != z6) {
            this.isDriving = z6;
            updateState();
        }
    }

    private final void setHasRoutes(boolean z6) {
        if (this.hasRoutes != z6) {
            this.hasRoutes = z6;
            updateState();
        }
    }

    private final void updateState() {
        setState$libnavigation_core_release(NavigationSessionUtils.INSTANCE.getNewNavigationSessionState(this.isDriving, this.hasRoutes));
    }

    @NotNull
    /* JADX INFO: renamed from: getState$libnavigation_core_release, reason: from getter */
    public final NavigationSessionState getState() {
        return this.state;
    }

    @Override // com.mapbox.navigation.core.directions.session.RoutesObserver
    public void onRoutesChanged(@NotNull RoutesUpdatedResult result) {
        Intrinsics.j(result, "result");
        setHasRoutes(!result.getNavigationRoutes().isEmpty());
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSessionStateObserver
    public void onSessionStateChanged(@NotNull TripSessionState tripSessionState) {
        Intrinsics.j(tripSessionState, "tripSessionState");
        setDriving(NavigationSessionUtils.INSTANCE.isDriving(tripSessionState));
    }

    public final void registerNavigationSessionStateObserver$libnavigation_core_release(@NotNull NavigationSessionStateObserver navigationSessionStateObserver) {
        Intrinsics.j(navigationSessionStateObserver, "navigationSessionStateObserver");
        this.stateObservers.add(navigationSessionStateObserver);
        navigationSessionStateObserver.onNavigationSessionStateChanged(this.state);
    }

    public final void setState$libnavigation_core_release(@NotNull NavigationSessionState value) {
        Intrinsics.j(value, "value");
        if (Intrinsics.e(this.state, value)) {
            return;
        }
        this.state = value;
        Iterator<T> it = this.stateObservers.iterator();
        while (it.hasNext()) {
            ((NavigationSessionStateObserver) it.next()).onNavigationSessionStateChanged(value);
        }
    }

    public final void unregisterAllNavigationSessionStateObservers$libnavigation_core_release() {
        this.stateObservers.clear();
    }

    public final void unregisterNavigationSessionStateObserver$libnavigation_core_release(@NotNull NavigationSessionStateObserver navigationSessionStateObserver) {
        Intrinsics.j(navigationSessionStateObserver, "navigationSessionStateObserver");
        this.stateObservers.remove(navigationSessionStateObserver);
    }
}
