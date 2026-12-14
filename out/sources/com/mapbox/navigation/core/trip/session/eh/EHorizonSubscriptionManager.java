package com.mapbox.navigation.core.trip.session.eh;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/eh/EHorizonSubscriptionManager;", "", "registerObserver", "", "observer", "Lcom/mapbox/navigation/core/trip/session/eh/EHorizonObserver;", "reset", "unregisterAllObservers", "unregisterObserver", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface EHorizonSubscriptionManager {
    void registerObserver(@NotNull EHorizonObserver observer);

    void reset();

    void unregisterAllObservers();

    void unregisterObserver(@NotNull EHorizonObserver observer);
}
