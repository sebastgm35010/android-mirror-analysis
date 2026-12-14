package com.mapbox.navigation.copilot;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.copilot.internal.PushStatusObserver;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationApp;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000bJ\u0006\u0010\u0013\u001a\u00020\u000bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/copilot/MapboxCopilot;", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "()V", "copilot", "Lcom/mapbox/navigation/copilot/MapboxCopilotImpl;", "pushStatusObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/copilot/internal/PushStatusObserver;", "getPushStatusObservers$libnavigation_copilot_release", "()Ljava/util/concurrent/CopyOnWriteArraySet;", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onDetached", "push", "historyEvent", "Lcom/mapbox/navigation/copilot/HistoryEvent;", TtmlNode.START, "stop", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class MapboxCopilot implements MapboxNavigationObserver {

    @Nullable
    private static MapboxCopilotImpl copilot;

    @NotNull
    public static final MapboxCopilot INSTANCE = new MapboxCopilot();

    @NotNull
    private static final CopyOnWriteArraySet<PushStatusObserver> pushStatusObservers = new CopyOnWriteArraySet<>();

    private MapboxCopilot() {
    }

    @NotNull
    public final CopyOnWriteArraySet<PushStatusObserver> getPushStatusObservers$libnavigation_copilot_release() {
        return pushStatusObservers;
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        if (copilot != null) {
            return;
        }
        MapboxCopilotImpl mapboxCopilotImpl = new MapboxCopilotImpl(mapboxNavigation);
        mapboxCopilotImpl.start();
        copilot = mapboxCopilotImpl;
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        MapboxCopilotImpl mapboxCopilotImpl = copilot;
        if (mapboxCopilotImpl != null) {
            mapboxCopilotImpl.stop();
        }
        copilot = null;
    }

    public final void push(@NotNull HistoryEvent historyEvent) {
        Intrinsics.j(historyEvent, "historyEvent");
        MapboxCopilotImpl mapboxCopilotImpl = copilot;
        if (mapboxCopilotImpl == null) {
            return;
        }
        mapboxCopilotImpl.push(historyEvent);
    }

    public final void start() {
        MapboxNavigationApp.registerObserver(this);
    }

    public final void stop() {
        MapboxNavigationApp.unregisterObserver(this);
    }
}
