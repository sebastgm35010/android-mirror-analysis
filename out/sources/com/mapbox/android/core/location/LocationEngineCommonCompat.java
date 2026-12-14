package com.mapbox.android.core.location;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.os.Looper;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\u001e\u0010\u0013\u001a\u00020\u00142\u0014\u0010\u0015\u001a\u0010\u0012\b\u0012\u00060\tj\u0002`\n0\bj\u0002`\u000bH\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001e\u0010\u0018\u001a\u00020\u00142\u0014\u0010\u0015\u001a\u0010\u0012\b\u0012\u00060\tj\u0002`\n0\bj\u0002`\u000bH\u0016J\u001e\u0010\u001b\u001a\u00020\u00142\n\u0010\u001c\u001a\u00060\u001dj\u0002`\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J4\u0010\u001b\u001a\u00020\u00142\n\u0010\u001c\u001a\u00060\u001dj\u0002`\u001e2\u0014\u0010\u0015\u001a\u0010\u0012\b\u0012\u00060\tj\u0002`\n0\bj\u0002`\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\"H\u0016RR\u0010\u0006\u001aF\u0012\u0012\u0012\u0010\u0012\b\u0012\u00060\tj\u0002`\n0\bj\u0002`\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0007j\"\u0012\u0012\u0012\u0010\u0012\b\u0012\u00060\tj\u0002`\n0\bj\u0002`\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mapbox/android/core/location/LocationEngineCommonCompat;", "Lcom/mapbox/android/core/location/LocationEngine;", "Lcom/mapbox/android/core/location/MMELocationEngine;", "compatEngine", "Lcom/mapbox/common/location/compat/LocationEngine;", "(Lcom/mapbox/common/location/compat/LocationEngine;)V", "callbacks", "Ljava/util/HashMap;", "Lcom/mapbox/android/core/location/LocationEngineCallback;", "Lcom/mapbox/android/core/location/LocationEngineResult;", "Lcom/mapbox/android/core/location/MMELocationEngineResult;", "Lcom/mapbox/android/core/location/MMELocationEngineCallback;", "Lcom/mapbox/common/location/compat/LocationEngineCallback;", "Lcom/mapbox/common/location/compat/LocationEngineResult;", "Lkotlin/collections/HashMap;", "equals", "", "other", "", "getLastLocation", "", "callback", "hashCode", "", "removeLocationUpdates", BaseGmsClient.KEY_PENDING_INTENT, "Landroid/app/PendingIntent;", "requestLocationUpdates", "request", "Lcom/mapbox/android/core/location/LocationEngineRequest;", "Lcom/mapbox/android/core/location/MMELocationEngineRequest;", "looper", "Landroid/os/Looper;", "toString", "", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"MissingPermission"})
public final class LocationEngineCommonCompat implements LocationEngine {

    @NotNull
    private final HashMap<LocationEngineCallback<LocationEngineResult>, com.mapbox.common.location.compat.LocationEngineCallback<com.mapbox.common.location.compat.LocationEngineResult>> callbacks;

    @NotNull
    private final com.mapbox.common.location.compat.LocationEngine compatEngine;

    public LocationEngineCommonCompat(@NotNull com.mapbox.common.location.compat.LocationEngine compatEngine) {
        Intrinsics.j(compatEngine, "compatEngine");
        this.compatEngine = compatEngine;
        this.callbacks = new HashMap<>();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(LocationEngineCommonCompat.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.android.core.location.LocationEngineCommonCompat");
        }
        LocationEngineCommonCompat locationEngineCommonCompat = (LocationEngineCommonCompat) other;
        return Intrinsics.e(this.compatEngine, locationEngineCommonCompat.compatEngine) && Intrinsics.e(this.callbacks, locationEngineCommonCompat.callbacks);
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void getLastLocation(@NotNull LocationEngineCallback<LocationEngineResult> callback) {
        Intrinsics.j(callback, "callback");
        this.compatEngine.getLastLocation(LocationEngineCommonCompatKt.toCommonCompat((LocationEngineCallback<LocationEngineResult>) callback));
    }

    public int hashCode() {
        return (this.compatEngine.hashCode() * 31) + this.callbacks.hashCode();
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void removeLocationUpdates(@NotNull LocationEngineCallback<LocationEngineResult> callback) {
        Intrinsics.j(callback, "callback");
        com.mapbox.common.location.compat.LocationEngineCallback<com.mapbox.common.location.compat.LocationEngineResult> locationEngineCallbackRemove = this.callbacks.remove(callback);
        if (locationEngineCallbackRemove == null) {
            return;
        }
        this.compatEngine.removeLocationUpdates(locationEngineCallbackRemove);
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void requestLocationUpdates(@NotNull LocationEngineRequest request, @NotNull LocationEngineCallback<LocationEngineResult> callback, @Nullable Looper looper) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        HashMap<LocationEngineCallback<LocationEngineResult>, com.mapbox.common.location.compat.LocationEngineCallback<com.mapbox.common.location.compat.LocationEngineResult>> map = this.callbacks;
        com.mapbox.common.location.compat.LocationEngineCallback<com.mapbox.common.location.compat.LocationEngineResult> commonCompat = map.get(callback);
        if (commonCompat == null) {
            commonCompat = LocationEngineCommonCompatKt.toCommonCompat((LocationEngineCallback<LocationEngineResult>) callback);
            map.put(callback, commonCompat);
        }
        this.compatEngine.requestLocationUpdates(LocationEngineCommonCompatKt.toCommonCompat(request), commonCompat, looper);
    }

    @NotNull
    public String toString() {
        return "LocationEngineCommonCompat(compatEngine=" + this.compatEngine + ", callbacks=" + this.callbacks + ')';
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void removeLocationUpdates(@Nullable PendingIntent pendingIntent) {
        this.compatEngine.removeLocationUpdates(pendingIntent);
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void requestLocationUpdates(@NotNull LocationEngineRequest request, @Nullable PendingIntent pendingIntent) {
        Intrinsics.j(request, "request");
        this.compatEngine.requestLocationUpdates(LocationEngineCommonCompatKt.toCommonCompat(request), pendingIntent);
    }
}
