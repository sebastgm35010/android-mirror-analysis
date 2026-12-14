package com.mapbox.navigation.core;

import androidx.annotation.UiThread;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.internal.HistoryRecordingSessionState;
import com.mapbox.navigation.core.internal.HistoryRecordingStateChangeObserver;
import com.mapbox.navigation.core.trip.session.NavigationSessionUtils;
import com.mapbox.navigation.core.trip.session.TripSessionState;
import com.mapbox.navigation.core.trip.session.TripSessionStateObserver;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u0007J\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000bJ\u0014\u0010\u0017\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\u0006\u0010\u001d\u001a\u00020\u0010J\u0006\u0010\u001e\u001a\u00020\u0010J\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010 \u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u000bJ\u0010\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0002J\u0010\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0002J\"\u0010$\u001a\u00020\u00102\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100&H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/mapbox/navigation/core/HistoryRecordingStateHandler;", "Lcom/mapbox/navigation/core/trip/session/TripSessionStateObserver;", "()V", "copilotSessionObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/core/CopilotSessionObserver;", "currentState", "Lcom/mapbox/navigation/core/internal/HistoryRecordingSessionState;", "hasRoutes", "", "historyRecordingStateChangeObservers", "Lcom/mapbox/navigation/core/internal/HistoryRecordingStateChangeObserver;", "isDriving", "savedHasRoutes", "currentCopilotSession", "lastSetRoutesFailed", "", "onSessionStateChanged", "tripSessionState", "Lcom/mapbox/navigation/core/trip/session/TripSessionState;", "registerCopilotSessionObserver", "observer", "registerStateChangeObserver", "setRoutes", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "shouldNotifyOnStart", "state", "unregisterAllCopilotSessionObservers", "unregisterAllStateChangeObservers", "unregisterCopilotSessionObserver", "unregisterStateChangeObserver", "updateHasRoutes", "newValue", "updateIsDriving", "updateStateAndNotifyObservers", "finishRecordingBlock", "Lkotlin/Function2;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class HistoryRecordingStateHandler implements TripSessionStateObserver {
    private boolean hasRoutes;
    private boolean isDriving;
    private boolean savedHasRoutes;

    @NotNull
    private HistoryRecordingSessionState currentState = HistoryRecordingSessionState.Idle.INSTANCE;

    @NotNull
    private final CopyOnWriteArraySet<HistoryRecordingStateChangeObserver> historyRecordingStateChangeObservers = new CopyOnWriteArraySet<>();

    @NotNull
    private final CopyOnWriteArraySet<CopilotSessionObserver> copilotSessionObservers = new CopyOnWriteArraySet<>();

    private final boolean shouldNotifyOnStart(HistoryRecordingSessionState state) {
        return !(state instanceof HistoryRecordingSessionState.Idle);
    }

    private final boolean updateHasRoutes(boolean newValue) {
        if (this.hasRoutes == newValue) {
            return false;
        }
        this.hasRoutes = newValue;
        return true;
    }

    private final boolean updateIsDriving(boolean newValue) {
        if (this.isDriving == newValue) {
            return false;
        }
        this.isDriving = newValue;
        return true;
    }

    private final void updateStateAndNotifyObservers(Function2<? super HistoryRecordingStateChangeObserver, ? super HistoryRecordingSessionState, Unit> finishRecordingBlock) {
        HistoryRecordingSessionState newHistoryRecordingSessionState = NavigationSessionUtils.INSTANCE.getNewHistoryRecordingSessionState(this.isDriving, this.hasRoutes);
        if (Intrinsics.e(Reflection.b(newHistoryRecordingSessionState.getClass()), Reflection.b(this.currentState.getClass()))) {
            return;
        }
        HistoryRecordingSessionState historyRecordingSessionState = this.currentState;
        this.currentState = newHistoryRecordingSessionState;
        if (!(historyRecordingSessionState instanceof HistoryRecordingSessionState.Idle)) {
            for (HistoryRecordingStateChangeObserver it : this.historyRecordingStateChangeObservers) {
                Intrinsics.i(it, "it");
                finishRecordingBlock.invoke(it, historyRecordingSessionState);
            }
        }
        if (shouldNotifyOnStart(newHistoryRecordingSessionState)) {
            Iterator<T> it2 = this.historyRecordingStateChangeObservers.iterator();
            while (it2.hasNext()) {
                ((HistoryRecordingStateChangeObserver) it2.next()).onShouldStartRecording(newHistoryRecordingSessionState);
            }
        }
        Iterator<T> it3 = this.copilotSessionObservers.iterator();
        while (it3.hasNext()) {
            ((CopilotSessionObserver) it3.next()).onCopilotSessionChanged(newHistoryRecordingSessionState);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: currentCopilotSession, reason: from getter */
    public final HistoryRecordingSessionState getCurrentState() {
        return this.currentState;
    }

    public final void lastSetRoutesFailed() {
        if (updateHasRoutes(this.savedHasRoutes)) {
            updateStateAndNotifyObservers(new Function2<HistoryRecordingStateChangeObserver, HistoryRecordingSessionState, Unit>() { // from class: com.mapbox.navigation.core.HistoryRecordingStateHandler.lastSetRoutesFailed.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((HistoryRecordingStateChangeObserver) obj, (HistoryRecordingSessionState) obj2);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull HistoryRecordingStateChangeObserver observer, @NotNull HistoryRecordingSessionState state) {
                    Intrinsics.j(observer, "observer");
                    Intrinsics.j(state, "state");
                    observer.onShouldCancelRecording(state);
                }
            });
        }
    }

    @Override // com.mapbox.navigation.core.trip.session.TripSessionStateObserver
    public void onSessionStateChanged(@NotNull TripSessionState tripSessionState) {
        Intrinsics.j(tripSessionState, "tripSessionState");
        if (updateIsDriving(NavigationSessionUtils.INSTANCE.isDriving(tripSessionState))) {
            updateStateAndNotifyObservers(new Function2<HistoryRecordingStateChangeObserver, HistoryRecordingSessionState, Unit>() { // from class: com.mapbox.navigation.core.HistoryRecordingStateHandler.onSessionStateChanged.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((HistoryRecordingStateChangeObserver) obj, (HistoryRecordingSessionState) obj2);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull HistoryRecordingStateChangeObserver observer, @NotNull HistoryRecordingSessionState state) {
                    Intrinsics.j(observer, "observer");
                    Intrinsics.j(state, "state");
                    observer.onShouldStopRecording(state);
                }
            });
        }
    }

    public final void registerCopilotSessionObserver(@NotNull CopilotSessionObserver observer) {
        Intrinsics.j(observer, "observer");
        this.copilotSessionObservers.add(observer);
        observer.onCopilotSessionChanged(this.currentState);
    }

    public final void registerStateChangeObserver(@NotNull HistoryRecordingStateChangeObserver observer) {
        Intrinsics.j(observer, "observer");
        this.historyRecordingStateChangeObservers.add(observer);
        if (shouldNotifyOnStart(this.currentState)) {
            observer.onShouldStartRecording(this.currentState);
        }
    }

    public final void setRoutes(@NotNull List<NavigationRoute> routes) {
        Intrinsics.j(routes, "routes");
        this.savedHasRoutes = this.hasRoutes;
        if (updateHasRoutes(!routes.isEmpty())) {
            updateStateAndNotifyObservers(new Function2<HistoryRecordingStateChangeObserver, HistoryRecordingSessionState, Unit>() { // from class: com.mapbox.navigation.core.HistoryRecordingStateHandler.setRoutes.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((HistoryRecordingStateChangeObserver) obj, (HistoryRecordingSessionState) obj2);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull HistoryRecordingStateChangeObserver observer, @NotNull HistoryRecordingSessionState state) {
                    Intrinsics.j(observer, "observer");
                    Intrinsics.j(state, "state");
                    observer.onShouldStopRecording(state);
                }
            });
        }
    }

    public final void unregisterAllCopilotSessionObservers() {
        this.copilotSessionObservers.clear();
    }

    public final void unregisterAllStateChangeObservers() {
        this.historyRecordingStateChangeObservers.clear();
    }

    public final void unregisterCopilotSessionObserver(@NotNull CopilotSessionObserver observer) {
        Intrinsics.j(observer, "observer");
        this.copilotSessionObservers.remove(observer);
    }

    public final void unregisterStateChangeObserver(@NotNull HistoryRecordingStateChangeObserver observer) {
        Intrinsics.j(observer, "observer");
        this.historyRecordingStateChangeObservers.remove(observer);
    }
}
