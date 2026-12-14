package com.mapbox.common.location;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class LocationServiceNative implements LocationService {
    protected long peer;

    private static class LocationServicePeerCleaner implements Runnable {
        private long peer;

        public LocationServicePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            LocationServiceNative.cleanNativePeer(this.peer);
        }
    }

    public LocationServiceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new LocationServicePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.location.LocationService
    public native void cancelGetCurrentLocation(int i7);

    @Override // com.mapbox.common.location.LocationService
    @NonNull
    public native AccuracyAuthorization getAccuracyAuthorization();

    @Override // com.mapbox.common.location.LocationService
    public native int getCurrentLocation(@Nullable Value value, @NonNull GetLocationCallback getLocationCallback);

    @Override // com.mapbox.common.location.LocationService
    @NonNull
    public native Expected<LocationError, Location> getLastLocation();

    @Override // com.mapbox.common.location.LocationService
    @NonNull
    public native Expected<LocationError, LiveTrackingClient> getLiveTrackingClient(@Nullable String str, @Nullable Value value);

    @Override // com.mapbox.common.location.LocationService
    @Nullable
    public native Value getLiveTrackingClientCapabilities(@Nullable String str);

    @Override // com.mapbox.common.location.LocationService
    @Nullable
    public native Value getLiveTrackingClientSettings(@Nullable String str);

    @Override // com.mapbox.common.location.LocationService
    @NonNull
    public native List<String> getLiveTrackingClients();

    @Override // com.mapbox.common.location.LocationService
    @NonNull
    public native PermissionStatus getPermissionStatus();

    @Override // com.mapbox.common.location.LocationService
    public native boolean isAvailable();

    @Override // com.mapbox.common.location.LocationService
    public native void registerObserver(@NonNull LocationServiceObserver locationServiceObserver);

    @Override // com.mapbox.common.location.LocationService
    public native void unregisterObserver(@NonNull LocationServiceObserver locationServiceObserver);
}
