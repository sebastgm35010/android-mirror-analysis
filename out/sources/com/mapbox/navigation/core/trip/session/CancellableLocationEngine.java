package com.mapbox.navigation.core.trip.session;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.android.core.location.LocationEngineCallback;
import com.mapbox.android.core.location.LocationEngineRequest;
import com.mapbox.android.core.location.LocationEngineResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0016\u0010\u000b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0017J\u0019\u0010\f\u001a\u00020\t2\u000e\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eH\u0096\u0001J!\u0010\f\u001a\u00020\t2\u0016\b\u0001\u0010\r\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00070\u00070\u0006H\u0096\u0001J#\u0010\u0010\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eH\u0097\u0001J7\u0010\u0010\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\u00112\u0016\b\u0001\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00070\u00070\u00062\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0097\u0001R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/CancellableLocationEngine;", "Lcom/mapbox/android/core/location/LocationEngine;", "originalEngine", "(Lcom/mapbox/android/core/location/LocationEngine;)V", "lastLocationCallbacks", "", "Lcom/mapbox/android/core/location/LocationEngineCallback;", "Lcom/mapbox/android/core/location/LocationEngineResult;", "cancelLastLocationTask", "", "callback", "getLastLocation", "removeLocationUpdates", "p0", "Landroid/app/PendingIntent;", "kotlin.jvm.PlatformType", "requestLocationUpdates", "Lcom/mapbox/android/core/location/LocationEngineRequest;", "p1", "p2", "Landroid/os/Looper;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CancellableLocationEngine implements LocationEngine {

    @NotNull
    private final List<LocationEngineCallback<LocationEngineResult>> lastLocationCallbacks;

    @NotNull
    private final LocationEngine originalEngine;

    public CancellableLocationEngine(@NotNull LocationEngine originalEngine) {
        Intrinsics.j(originalEngine, "originalEngine");
        this.originalEngine = originalEngine;
        this.lastLocationCallbacks = new ArrayList();
    }

    public final void cancelLastLocationTask(@NotNull LocationEngineCallback<LocationEngineResult> callback) {
        Intrinsics.j(callback, "callback");
        this.lastLocationCallbacks.remove(callback);
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    @SuppressLint({"MissingPermission"})
    public void getLastLocation(@NotNull final LocationEngineCallback<LocationEngineResult> callback) {
        Intrinsics.j(callback, "callback");
        this.lastLocationCallbacks.add(callback);
        this.originalEngine.getLastLocation(new LocationEngineCallback<LocationEngineResult>() { // from class: com.mapbox.navigation.core.trip.session.CancellableLocationEngine.getLastLocation.1
            @Override // com.mapbox.android.core.location.LocationEngineCallback
            public void onFailure(@NotNull Exception exception) {
                Intrinsics.j(exception, "exception");
                if (CancellableLocationEngine.this.lastLocationCallbacks.remove(callback)) {
                    callback.onFailure(exception);
                }
            }

            @Override // com.mapbox.android.core.location.LocationEngineCallback
            public void onSuccess(@Nullable LocationEngineResult result) {
                if (CancellableLocationEngine.this.lastLocationCallbacks.remove(callback)) {
                    callback.onSuccess(result);
                }
            }
        });
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void removeLocationUpdates(PendingIntent p6) {
        this.originalEngine.removeLocationUpdates(p6);
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public void requestLocationUpdates(@NonNull @NotNull LocationEngineRequest p6, PendingIntent p7) {
        Intrinsics.j(p6, "p0");
        this.originalEngine.requestLocationUpdates(p6, p7);
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void removeLocationUpdates(@NonNull @NotNull LocationEngineCallback<LocationEngineResult> p6) {
        Intrinsics.j(p6, "p0");
        this.originalEngine.removeLocationUpdates(p6);
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public void requestLocationUpdates(@NonNull @NotNull LocationEngineRequest p6, @NonNull @NotNull LocationEngineCallback<LocationEngineResult> p7, @androidx.annotation.Nullable @Nullable Looper p8) {
        Intrinsics.j(p6, "p0");
        Intrinsics.j(p7, "p1");
        this.originalEngine.requestLocationUpdates(p6, p7, p8);
    }
}
