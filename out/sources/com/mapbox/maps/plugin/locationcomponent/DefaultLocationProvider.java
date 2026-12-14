package com.mapbox.maps.plugin.locationcomponent;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.android.core.location.LocationEngineCallback;
import com.mapbox.android.core.location.LocationEngineProvider;
import com.mapbox.android.core.location.LocationEngineRequest;
import com.mapbox.android.core.location.LocationEngineResult;
import com.mapbox.android.core.permissions.PermissionsManager;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.plugin.PuckBearingSource;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 02\u00020\u0001:\u000201B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020\u0016H\u0017J\u000e\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\b\u0010,\u001a\u00020#H\u0003J\u0010\u0010-\u001a\u00020#2\u0006\u0010*\u001a\u00020\u0016H\u0016J\u000e\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u000bR\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u00020\u000f8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n \t*\u0004\u0018\u00010\u001d0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/DefaultLocationProvider;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "locationCompassEngine", "Lcom/mapbox/maps/plugin/locationcomponent/LocationCompassEngine;", "(Landroid/content/Context;Lcom/mapbox/maps/plugin/locationcomponent/LocationCompassEngine;)V", "applicationContext", "kotlin.jvm.PlatformType", "currentPuckBearingSource", "Lcom/mapbox/maps/plugin/PuckBearingSource;", "handler", "Landroid/os/Handler;", "locationCompassListener", "Lcom/mapbox/maps/plugin/locationcomponent/LocationCompassEngine$CompassListener;", "getLocationCompassListener$plugin_locationcomponent_publicRelease$annotations", "()V", "getLocationCompassListener$plugin_locationcomponent_publicRelease", "()Lcom/mapbox/maps/plugin/locationcomponent/LocationCompassEngine$CompassListener;", "locationConsumers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationConsumer;", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "locationEngineCallback", "Lcom/mapbox/android/core/location/LocationEngineCallback;", "Lcom/mapbox/android/core/location/LocationEngineResult;", "locationEngineRequest", "Lcom/mapbox/android/core/location/LocationEngineRequest;", "runnable", "Ljava/lang/Runnable;", "updateDelay", "", "addOnCompassCalibrationListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/plugin/locationcomponent/LocationCompassCalibrationListener;", "notifyLocationUpdates", EasyDriveProp.LOC, "Landroid/location/Location;", "registerLocationConsumer", "locationConsumer", "removeCompassCalibrationListener", "requestLocationUpdates", "unRegisterLocationConsumer", "updatePuckBearingSource", "source", "Companion", "CurrentLocationEngineCallback", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DefaultLocationProvider implements LocationProvider {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final long INIT_UPDATE_DELAY = 100;

    @Deprecated
    private static final long MAX_UPDATE_DELAY = 5000;

    @Deprecated
    @NotNull
    private static final String TAG = "MapboxLocationProvider";
    private final Context applicationContext;

    @NotNull
    private PuckBearingSource currentPuckBearingSource;

    @Nullable
    private Handler handler;

    @NotNull
    private final LocationCompassEngine locationCompassEngine;

    @NotNull
    private final LocationCompassEngine.CompassListener locationCompassListener;

    @NotNull
    private final CopyOnWriteArraySet<LocationConsumer> locationConsumers;

    @NotNull
    private final LocationEngine locationEngine;

    @NotNull
    private final LocationEngineCallback<LocationEngineResult> locationEngineCallback;
    private final LocationEngineRequest locationEngineRequest;
    private Runnable runnable;
    private long updateDelay;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/DefaultLocationProvider$Companion;", "", "()V", "INIT_UPDATE_DELAY", "", "MAX_UPDATE_DELAY", "TAG", "", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\fH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/DefaultLocationProvider$CurrentLocationEngineCallback;", "Lcom/mapbox/android/core/location/LocationEngineCallback;", "Lcom/mapbox/android/core/location/LocationEngineResult;", "locationProvider", "Lcom/mapbox/maps/plugin/locationcomponent/DefaultLocationProvider;", "(Lcom/mapbox/maps/plugin/locationcomponent/DefaultLocationProvider;)V", "locationProviderWeakReference", "Ljava/lang/ref/WeakReference;", "onFailure", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onSuccess", "result", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class CurrentLocationEngineCallback implements LocationEngineCallback<LocationEngineResult> {

        @NotNull
        private final WeakReference<DefaultLocationProvider> locationProviderWeakReference;

        public CurrentLocationEngineCallback(@NotNull DefaultLocationProvider locationProvider) {
            Intrinsics.j(locationProvider, "locationProvider");
            this.locationProviderWeakReference = new WeakReference<>(locationProvider);
        }

        @Override // com.mapbox.android.core.location.LocationEngineCallback
        public void onFailure(@NotNull Exception exception) {
            Intrinsics.j(exception, "exception");
            MapboxLogger.logE(DefaultLocationProvider.TAG, Intrinsics.s("Failed to obtain location update: ", exception));
        }

        @Override // com.mapbox.android.core.location.LocationEngineCallback
        public void onSuccess(@NotNull LocationEngineResult result) {
            DefaultLocationProvider defaultLocationProvider;
            Intrinsics.j(result, "result");
            Location lastLocation = result.getLastLocation();
            if (lastLocation == null || (defaultLocationProvider = this.locationProviderWeakReference.get()) == null) {
                return;
            }
            defaultLocationProvider.notifyLocationUpdates(lastLocation);
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PuckBearingSource.values().length];
            iArr[PuckBearingSource.HEADING.ordinal()] = 1;
            iArr[PuckBearingSource.COURSE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @VisibleForTesting(otherwise = 2)
    public DefaultLocationProvider(@NotNull Context context, @NotNull LocationCompassEngine locationCompassEngine) {
        Intrinsics.j(context, "context");
        Intrinsics.j(locationCompassEngine, "locationCompassEngine");
        this.locationCompassEngine = locationCompassEngine;
        Context applicationContext = context.getApplicationContext();
        this.applicationContext = applicationContext;
        LocationEngine bestLocationEngine = LocationEngineProvider.getBestLocationEngine(applicationContext);
        Intrinsics.i(bestLocationEngine, "getBestLocationEngine(applicationContext)");
        this.locationEngine = bestLocationEngine;
        this.locationEngineRequest = new LocationEngineRequest.Builder(1000L).setFastestInterval(1000L).setPriority(0).build();
        this.locationConsumers = new CopyOnWriteArraySet<>();
        this.currentPuckBearingSource = PuckBearingSource.COURSE;
        this.updateDelay = INIT_UPDATE_DELAY;
        this.locationEngineCallback = new CurrentLocationEngineCallback(this);
        this.locationCompassListener = new LocationCompassEngine.CompassListener() { // from class: com.mapbox.maps.plugin.locationcomponent.b
            @Override // com.mapbox.maps.plugin.locationcomponent.LocationCompassEngine.CompassListener
            public final void onCompassChanged(float f7) {
                DefaultLocationProvider.m1920locationCompassListener$lambda1(this.f45122a, f7);
            }
        };
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getLocationCompassListener$plugin_locationcomponent_publicRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: locationCompassListener$lambda-1, reason: not valid java name */
    public static final void m1920locationCompassListener$lambda1(DefaultLocationProvider this$0, float f7) {
        Intrinsics.j(this$0, "this$0");
        for (LocationConsumer consumer : this$0.locationConsumers) {
            Intrinsics.i(consumer, "consumer");
            LocationConsumer.DefaultImpls.onBearingUpdated$default(consumer, new double[]{f7}, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyLocationUpdates(Location location) {
        Point locationPoint = location.hasAltitude() ? Point.fromLngLat(location.getLongitude(), location.getLatitude(), location.getAltitude()) : Point.fromLngLat(location.getLongitude(), location.getLatitude());
        for (LocationConsumer consumer : this.locationConsumers) {
            Intrinsics.i(consumer, "consumer");
            Intrinsics.i(locationPoint, "locationPoint");
            LocationConsumer.DefaultImpls.onLocationUpdated$default(consumer, new Point[]{locationPoint}, null, 2, null);
            if (this.currentPuckBearingSource == PuckBearingSource.COURSE) {
                LocationConsumer.DefaultImpls.onBearingUpdated$default(consumer, new double[]{location.getBearing()}, null, 2, null);
            }
            if (consumer instanceof LocationConsumer2) {
                LocationConsumer2.DefaultImpls.onAccuracyRadiusUpdated$default((LocationConsumer2) consumer, new double[]{location.getAccuracy()}, null, 2, null);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private final void requestLocationUpdates() {
        if (PermissionsManager.areLocationPermissionsGranted(this.applicationContext)) {
            this.locationEngine.requestLocationUpdates(this.locationEngineRequest, this.locationEngineCallback, Looper.getMainLooper());
            return;
        }
        if (this.handler == null) {
            this.handler = new Handler();
            this.runnable = new Runnable() { // from class: com.mapbox.maps.plugin.locationcomponent.a
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultLocationProvider.m1921requestLocationUpdates$lambda2(this.f45120b);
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
        MapboxLogger.logW(TAG, "Missing location permission, location component will not take effect before location permission is granted.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestLocationUpdates$lambda-2, reason: not valid java name */
    public static final void m1921requestLocationUpdates$lambda2(DefaultLocationProvider this$0) {
        Intrinsics.j(this$0, "this$0");
        this$0.requestLocationUpdates();
    }

    public final void addOnCompassCalibrationListener(@NotNull LocationCompassCalibrationListener listener) {
        Intrinsics.j(listener, "listener");
        this.locationCompassEngine.addCalibrationListener(listener);
    }

    @NotNull
    /* JADX INFO: renamed from: getLocationCompassListener$plugin_locationcomponent_publicRelease, reason: from getter */
    public final LocationCompassEngine.CompassListener getLocationCompassListener() {
        return this.locationCompassListener;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationProvider
    @SuppressLint({"MissingPermission"})
    public void registerLocationConsumer(@NotNull LocationConsumer locationConsumer) {
        Object objB;
        Intrinsics.j(locationConsumer, "locationConsumer");
        if (this.locationConsumers.isEmpty()) {
            requestLocationUpdates();
            if (this.currentPuckBearingSource == PuckBearingSource.HEADING) {
                this.locationCompassEngine.addCompassListener$plugin_locationcomponent_publicRelease(this.locationCompassListener);
            }
        }
        this.locationConsumers.add(locationConsumer);
        if (!PermissionsManager.areLocationPermissionsGranted(this.applicationContext)) {
            MapboxLogger.logW(TAG, "Missing location permission, location component will not take effect before location permission is granted.");
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            this.locationEngine.getLastLocation(this.locationEngineCallback);
            objB = Result.b(Unit.f48771a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thD = Result.d(objB);
        if (thD != null) {
            MapboxLogger.logW(TAG, Intrinsics.s("Failed to get last location: ", thD));
        }
    }

    public final void removeCompassCalibrationListener(@NotNull LocationCompassCalibrationListener listener) {
        Intrinsics.j(listener, "listener");
        this.locationCompassEngine.removeCalibrationListener(listener);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationProvider
    public void unRegisterLocationConsumer(@NotNull LocationConsumer locationConsumer) {
        Intrinsics.j(locationConsumer, "locationConsumer");
        this.locationConsumers.remove(locationConsumer);
        if (this.locationConsumers.isEmpty()) {
            this.locationEngine.removeLocationUpdates(this.locationEngineCallback);
            Handler handler = this.handler;
            if (handler != null) {
                Runnable runnable = this.runnable;
                if (runnable == null) {
                    Intrinsics.B("runnable");
                    runnable = null;
                }
                handler.removeCallbacks(runnable);
            }
            if (this.currentPuckBearingSource == PuckBearingSource.HEADING) {
                this.locationCompassEngine.removeCompassListener$plugin_locationcomponent_publicRelease(this.locationCompassListener);
            }
        }
    }

    public final void updatePuckBearingSource(@NotNull PuckBearingSource source) {
        Intrinsics.j(source, "source");
        if (source == this.currentPuckBearingSource) {
            return;
        }
        this.currentPuckBearingSource = source;
        if (this.locationConsumers.isEmpty()) {
            return;
        }
        int i7 = WhenMappings.$EnumSwitchMapping$0[this.currentPuckBearingSource.ordinal()];
        if (i7 == 1) {
            this.locationCompassEngine.addCompassListener$plugin_locationcomponent_publicRelease(this.locationCompassListener);
        } else {
            if (i7 != 2) {
                return;
            }
            this.locationCompassEngine.removeCompassListener$plugin_locationcomponent_publicRelease(this.locationCompassListener);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DefaultLocationProvider(@NotNull Context context) {
        Intrinsics.j(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.i(applicationContext, "context.applicationContext");
        this(context, new LocationCompassEngine(applicationContext));
    }
}
