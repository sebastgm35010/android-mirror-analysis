package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface RouteRefreshControllerInterface {
    void addObserver(@NonNull RouteRefreshObserver routeRefreshObserver);

    void removeAllObservers();

    void removeObserver(@NonNull RouteRefreshObserver routeRefreshObserver);
}
