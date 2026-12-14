package com.mapbox.android.core.location;

import android.content.Intent;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.location.LocationResult;
import com.mapbox.common.location.LocationServiceUtilsKt;
import java.util.List;
import java.util.Objects;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
public final class LocationEngineResult {
    private static final String GOOGLE_PLAY_LOCATION_RESULT = "com.google.android.gms.location.LocationResult";

    @NonNull
    private final com.mapbox.common.location.compat.LocationEngineResult result;

    LocationEngineResult(@NonNull com.mapbox.common.location.compat.LocationEngineResult locationEngineResult) {
        this.result = locationEngineResult;
    }

    @NonNull
    public static LocationEngineResult create(@Nullable Location location) {
        return new LocationEngineResult(com.mapbox.common.location.compat.LocationEngineResult.create(location));
    }

    private static LocationEngineResult extractAndroidResult(Intent intent) {
        if (hasResult(intent)) {
            return create((Location) intent.getExtras().getParcelable(EasyDriveProp.LOC));
        }
        return null;
    }

    private static LocationEngineResult extractGooglePlayResult(Intent intent) {
        LocationResult locationResultExtractResult = LocationResult.extractResult(intent);
        if (locationResultExtractResult != null) {
            return create(locationResultExtractResult.getLocations());
        }
        return null;
    }

    @Nullable
    public static LocationEngineResult extractResult(Intent intent) {
        LocationEngineResult locationEngineResultExtractGooglePlayResult = LocationServiceUtilsKt.isOnClasspath(GOOGLE_PLAY_LOCATION_RESULT) ? extractGooglePlayResult(intent) : null;
        return locationEngineResultExtractGooglePlayResult == null ? extractAndroidResult(intent) : locationEngineResultExtractGooglePlayResult;
    }

    private static boolean hasResult(Intent intent) {
        return intent != null && intent.hasExtra(EasyDriveProp.LOC);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LocationEngineResult.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.result, ((LocationEngineResult) obj).result);
    }

    @Nullable
    public Location getLastLocation() {
        return this.result.getLastLocation();
    }

    public List<Location> getLocations() {
        return this.result.getLocations();
    }

    public int hashCode() {
        return Objects.hash(this.result);
    }

    @NonNull
    public String toString() {
        return this.result.toString();
    }

    @NonNull
    public static LocationEngineResult create(@Nullable List<Location> list) {
        return new LocationEngineResult(com.mapbox.common.location.compat.LocationEngineResult.create(list));
    }
}
