package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.DataRef;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class RouteInterfaceNative implements RouteInterface {
    protected long peer;

    private static class RouteInterfacePeerCleaner implements Runnable {
        private long peer;

        public RouteInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouteInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public RouteInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RouteInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RouteInterface
    @Nullable
    public native Long getExpirationTimeMs();

    @Override // com.mapbox.navigator.RouteInterface
    @Nullable
    public native Date getLastRefreshTimestamp();

    @Override // com.mapbox.navigator.RouteInterface
    @NonNull
    public native String getRequestUri();

    @Override // com.mapbox.navigator.RouteInterface
    @NonNull
    public native DataRef getResponseJsonRef();

    @Override // com.mapbox.navigator.RouteInterface
    @NonNull
    public native String getResponseUuid();

    @Override // com.mapbox.navigator.RouteInterface
    @NonNull
    public native String getRouteId();

    @Override // com.mapbox.navigator.RouteInterface
    public native int getRouteIndex();

    @Override // com.mapbox.navigator.RouteInterface
    @NonNull
    public native RouteInfo getRouteInfo();

    @Override // com.mapbox.navigator.RouteInterface
    @NonNull
    public native RouterOrigin getRouterOrigin();

    @Override // com.mapbox.navigator.RouteInterface
    @NonNull
    public native List<Waypoint> getWaypoints();
}
