package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface RouterInterface {
    void cancelAll();

    void cancelRouteRefreshRequest(long j7);

    void cancelRouteRequest(long j7);

    @Deprecated
    long getRoute(@NonNull String str, @NonNull GetRouteOptions getRouteOptions, @NonNull RouterCallback routerCallback);

    long getRoute(@NonNull String str, @NonNull GetRouteOptions getRouteOptions, @NonNull RouterDataRefCallback routerDataRefCallback);

    long getRouteRefresh(@NonNull RouteRefreshOptions routeRefreshOptions, @NonNull RouterRefreshCallback routerRefreshCallback);
}
