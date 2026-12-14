package com.carbit.map.sdk.location;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.android.core.location.LocationEngineCallback;
import com.mapbox.android.core.location.LocationEngineProvider;
import com.mapbox.android.core.location.LocationEngineRequest;
import com.mapbox.android.core.location.LocationEngineResult;
import com.mapbox.android.core.permissions.PermissionsManager;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationConsumer;
import com.mapbox.maps.plugin.locationcomponent.LocationProvider;
import com.mapbox.search.result.SearchAddress;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "不使用了")
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 *2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001*B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0014\u0010\u001f\u001a\u00020\u001c2\n\u0010 \u001a\u00060!j\u0002`\"H\u0016J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0003H\u0016J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\rH\u0007J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\rH\u0017J\b\u0010(\u001a\u00020\u001cH\u0003J\u0010\u0010)\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\rH\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/carbit/map/sdk/location/MapboxLocationProvider;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "Lcom/mapbox/android/core/location/LocationEngineCallback;", "Lcom/mapbox/android/core/location/LocationEngineResult;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "contextWeekRef", "Ljava/lang/ref/WeakReference;", "handler", "Landroid/os/Handler;", "locationConsumers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationConsumer;", "getLocationConsumers", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "locationEngineRequest", "Lcom/mapbox/android/core/location/LocationEngineRequest;", "kotlin.jvm.PlatformType", "onceLocationConsumers", "getOnceLocationConsumers", "runnable", "Ljava/lang/Runnable;", "updateDelay", "", "notifyLocationUpdates", "", EasyDriveProp.LOC, "Landroid/location/Location;", "onFailure", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onSuccess", "result", "onceLocationConsumer", "locationConsumer", "registerLocationConsumer", "requestLocationUpdates", "unRegisterLocationConsumer", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxLocationProvider implements LocationProvider, LocationEngineCallback<LocationEngineResult> {

    @Deprecated
    @NotNull
    private static final String Call_BACK_LOCK = "call_back_local";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final long INIT_UPDATE_DELAY = 100;

    @Deprecated
    private static final long MAX_UPDATE_DELAY = 5000;

    @Deprecated
    @NotNull
    private static final String TAG = "MapboxLocationProvider";

    @NotNull
    private final WeakReference<Context> contextWeekRef;

    @Nullable
    private Handler handler;

    @NotNull
    private final CopyOnWriteArrayList<LocationConsumer> locationConsumers;

    @NotNull
    private final LocationEngine locationEngine;
    private final LocationEngineRequest locationEngineRequest;

    @NotNull
    private final CopyOnWriteArrayList<LocationConsumer> onceLocationConsumers;
    private Runnable runnable;
    private long updateDelay;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/carbit/map/sdk/location/MapboxLocationProvider$Companion;", "", "()V", "Call_BACK_LOCK", "", "INIT_UPDATE_DELAY", "", "MAX_UPDATE_DELAY", "TAG", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public MapboxLocationProvider(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.contextWeekRef = new WeakReference<>(context);
        LocationEngine bestLocationEngine = LocationEngineProvider.getBestLocationEngine(context);
        Intrinsics.i(bestLocationEngine, "getBestLocationEngine(context)");
        this.locationEngine = bestLocationEngine;
        this.locationEngineRequest = new LocationEngineRequest.Builder(1000L).setFastestInterval(1000L).setPriority(0).build();
        this.locationConsumers = new CopyOnWriteArrayList<>();
        this.onceLocationConsumers = new CopyOnWriteArrayList<>();
        this.updateDelay = INIT_UPDATE_DELAY;
    }

    private final void notifyLocationUpdates(Location location) {
        Runnable runnable;
        L.e(TAG, location.getLongitude() + SearchAddress.SEPARATOR + location.getLatitude());
        Iterator<T> it = this.locationConsumers.iterator();
        while (true) {
            runnable = null;
            if (!it.hasNext()) {
                break;
            }
            LocationConsumer consumer = (LocationConsumer) it.next();
            Intrinsics.i(consumer, "consumer");
            Point pointFromLngLat = Point.fromLngLat(location.getLongitude(), location.getLatitude());
            Intrinsics.i(pointFromLngLat, "fromLngLat(location.longitude, location.latitude)");
            LocationConsumer.DefaultImpls.onLocationUpdated$default(consumer, new Point[]{pointFromLngLat}, null, 2, null);
            LocationConsumer.DefaultImpls.onBearingUpdated$default(consumer, new double[]{location.getBearing()}, null, 2, null);
        }
        synchronized (Call_BACK_LOCK) {
            try {
                for (LocationConsumer consumer2 : getOnceLocationConsumers()) {
                    Intrinsics.i(consumer2, "consumer");
                    Point pointFromLngLat2 = Point.fromLngLat(location.getLongitude(), location.getLatitude());
                    Intrinsics.i(pointFromLngLat2, "fromLngLat(location.longitude, location.latitude)");
                    LocationConsumer.DefaultImpls.onLocationUpdated$default(consumer2, new Point[]{pointFromLngLat2}, null, 2, null);
                    LocationConsumer.DefaultImpls.onBearingUpdated$default(consumer2, new double[]{location.getBearing()}, null, 2, null);
                    getOnceLocationConsumers().remove(consumer2);
                }
                getOnceLocationConsumers().clear();
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.locationConsumers.isEmpty() && this.onceLocationConsumers.isEmpty()) {
            this.locationEngine.removeLocationUpdates(this);
            Handler handler = this.handler;
            if (handler == null) {
                return;
            }
            Runnable runnable2 = this.runnable;
            if (runnable2 == null) {
                Intrinsics.B("runnable");
            } else {
                runnable = runnable2;
            }
            handler.removeCallbacks(runnable);
        }
    }

    @SuppressLint({"MissingPermission"})
    private final void requestLocationUpdates() {
        if (PermissionsManager.areLocationPermissionsGranted(this.contextWeekRef.get())) {
            this.locationEngine.requestLocationUpdates(this.locationEngineRequest, this, Looper.getMainLooper());
            return;
        }
        if (this.handler == null) {
            this.handler = new Handler();
            this.runnable = new Runnable() { // from class: com.carbit.map.sdk.location.d
                @Override // java.lang.Runnable
                public final void run() {
                    MapboxLocationProvider.m1380requestLocationUpdates$lambda0(this.f1937b);
                }
            };
        }
        long j7 = this.updateDelay;
        long j8 = 2;
        if (j7 * j8 < 5000) {
            this.updateDelay = j7 * j8;
        } else {
            this.updateDelay = 5000L;
        }
        Handler handler = this.handler;
        if (handler != null) {
            Runnable runnable = this.runnable;
            if (runnable == null) {
                Intrinsics.B("runnable");
                runnable = null;
            }
            handler.postDelayed(runnable, this.updateDelay);
        }
        L.w(TAG, "Missing location permission, location component will not take effect before location permission is granted.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestLocationUpdates$lambda-0, reason: not valid java name */
    public static final void m1380requestLocationUpdates$lambda0(MapboxLocationProvider this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.requestLocationUpdates();
    }

    @NotNull
    public final CopyOnWriteArrayList<LocationConsumer> getLocationConsumers() {
        return this.locationConsumers;
    }

    @NotNull
    public final CopyOnWriteArrayList<LocationConsumer> getOnceLocationConsumers() {
        return this.onceLocationConsumers;
    }

    @Override // com.mapbox.android.core.location.LocationEngineCallback
    public void onFailure(@NotNull Exception exception) {
        Intrinsics.j(exception, "exception");
        L.e(TAG, Intrinsics.s("Failed to obtain location update: ", exception));
    }

    @SuppressLint({"MissingPermission"})
    public final void onceLocationConsumer(@NotNull LocationConsumer locationConsumer) {
        Intrinsics.j(locationConsumer, "locationConsumer");
        if (this.onceLocationConsumers.isEmpty()) {
            requestLocationUpdates();
        }
        synchronized (Call_BACK_LOCK) {
            getOnceLocationConsumers().add(locationConsumer);
        }
        if (PermissionsManager.areLocationPermissionsGranted(this.contextWeekRef.get())) {
            this.locationEngine.getLastLocation(this);
        } else {
            L.w(TAG, "Missing location permission, location component will not take effect before location permission is granted.");
        }
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationProvider
    @SuppressLint({"MissingPermission"})
    public void registerLocationConsumer(@NotNull LocationConsumer locationConsumer) {
        Intrinsics.j(locationConsumer, "locationConsumer");
        if (this.locationConsumers.isEmpty()) {
            requestLocationUpdates();
        }
        this.locationConsumers.add(locationConsumer);
        if (PermissionsManager.areLocationPermissionsGranted(this.contextWeekRef.get())) {
            this.locationEngine.getLastLocation(this);
        } else {
            L.w(TAG, "Missing location permission, location component will not take effect before location permission is granted.");
        }
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationProvider
    public void unRegisterLocationConsumer(@NotNull LocationConsumer locationConsumer) {
        Intrinsics.j(locationConsumer, "locationConsumer");
        this.locationConsumers.remove(locationConsumer);
        if (this.locationConsumers.isEmpty()) {
            this.locationEngine.removeLocationUpdates(this);
            Handler handler = this.handler;
            if (handler == null) {
                return;
            }
            Runnable runnable = this.runnable;
            if (runnable == null) {
                Intrinsics.B("runnable");
                runnable = null;
            }
            handler.removeCallbacks(runnable);
        }
    }

    @Override // com.mapbox.android.core.location.LocationEngineCallback
    public void onSuccess(@NotNull LocationEngineResult result) {
        Intrinsics.j(result, "result");
        Location lastLocation = result.getLastLocation();
        if (lastLocation == null) {
            return;
        }
        notifyLocationUpdates(lastLocation);
    }
}
