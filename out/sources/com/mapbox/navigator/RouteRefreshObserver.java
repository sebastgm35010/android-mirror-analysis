package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface RouteRefreshObserver {
    void onRouteRefreshAnnotationsUpdated(@NonNull String str, @NonNull String str2, int i7, int i8, int i9);

    void onRouteRefreshCancelled(@NonNull String str);

    void onRouteRefreshFailed(@NonNull String str, @NonNull RouteRefreshError routeRefreshError);
}
