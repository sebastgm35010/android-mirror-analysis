package com.mapbox.common.location.compat;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import androidx.core.location.LocationCompat;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.tasks.Task;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.Logger;
import com.mapbox.common.location.GoogleLiveTrackingClient;
import com.mapbox.common.location.IncompatibleGooglePlayServicesLocationVersion;
import com.mapbox.common.location.LiveTrackingClient;
import com.mapbox.common.location.LiveTrackingClientAccuracyCategory;
import com.mapbox.common.location.LocationClientStartStopCallback;
import com.mapbox.common.location.LocationError;
import com.mapbox.common.location.LocationErrorCode;
import com.mapbox.common.location.LocationService;
import com.mapbox.common.location.LocationServiceFactory;
import com.mapbox.common.location.ProxyGoogleFusedLocationProviderClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u000e\b\u0000\u0018\u0000 %2\u00020\u0001:\u0004%&'(B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0016\u0010\u001a\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u001a\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J(\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001d\u0010\"\u001a\u00020\u0015*\u00020\f2\u000e\b\u0004\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150$H\u0082\bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mapbox/common/location/compat/LocationEngineImpl;", "Lcom/mapbox/common/location/compat/LocationEngine;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "liveTrackingClient", "Lcom/mapbox/common/location/LiveTrackingClient;", "liveTrackingConsumers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lkotlin/Pair;", "Lcom/mapbox/common/location/compat/LocationEngineCallback;", "Lcom/mapbox/common/location/compat/LocationEngineResult;", "Landroid/os/Handler;", "liveTrackingObserver", "com/mapbox/common/location/compat/LocationEngineImpl$liveTrackingObserver$1", "Lcom/mapbox/common/location/compat/LocationEngineImpl$liveTrackingObserver$1;", "locationClient", "Lcom/mapbox/common/location/compat/LocationEngineImpl$LocationClient;", "locationService", "Lcom/mapbox/common/location/LocationService;", "getLastLocation", "", "callback", "notifyConsumersError", "error", "Lcom/mapbox/common/location/LocationError;", "removeLocationUpdates", BaseGmsClient.KEY_PENDING_INTENT, "Landroid/app/PendingIntent;", "requestLocationUpdates", "request", "Lcom/mapbox/common/location/compat/LocationEngineRequest;", "looper", "Landroid/os/Looper;", "postOrCall", V6FeatureType.BLOCK, "Lkotlin/Function0;", "Companion", "GoogleFusedLocationClient", "LocationClient", "SystemLocationClient", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationEngineImpl implements LocationEngine {

    @NotNull
    public static final String TAG = "LocationEngineCompat";

    @Nullable
    private LiveTrackingClient liveTrackingClient;

    @NotNull
    private final CopyOnWriteArraySet<Pair<LocationEngineCallback<LocationEngineResult>, Handler>> liveTrackingConsumers;

    @NotNull
    private final LocationEngineImpl$liveTrackingObserver$1 liveTrackingObserver;

    @NotNull
    private final LocationClient locationClient;

    @NotNull
    private LocationService locationService;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0017J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/common/location/compat/LocationEngineImpl$GoogleFusedLocationClient;", "Lcom/mapbox/common/location/compat/LocationEngineImpl$LocationClient;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "fusedLocationProviderClient", "Lcom/mapbox/common/location/ProxyGoogleFusedLocationProviderClient;", "getLastLocation", "", "callback", "Lcom/mapbox/common/location/compat/LocationEngineCallback;", "Lcom/mapbox/common/location/compat/LocationEngineResult;", "removeLocationUpdates", BaseGmsClient.KEY_PENDING_INTENT, "Landroid/app/PendingIntent;", "requestLocationUpdates", "request", "Lcom/mapbox/common/location/compat/LocationEngineRequest;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class GoogleFusedLocationClient implements LocationClient {

        @NotNull
        private final ProxyGoogleFusedLocationProviderClient fusedLocationProviderClient;

        public GoogleFusedLocationClient(@NotNull Context context) {
            Intrinsics.j(context, "context");
            this.fusedLocationProviderClient = new ProxyGoogleFusedLocationProviderClient(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: getLastLocation$lambda-0, reason: not valid java name */
        public static final void m1805getLastLocation$lambda0(LocationEngineCallback callback) {
            Intrinsics.j(callback, "$callback");
            callback.onFailure(new Exception("Last location from Google Play Services Location failed"));
        }

        @Override // com.mapbox.common.location.compat.LocationEngineImpl.LocationClient
        @SuppressLint({"MissingPermission"})
        public void getLastLocation(@NotNull final LocationEngineCallback<LocationEngineResult> callback) {
            Intrinsics.j(callback, "callback");
            Task<Location> lastLocation = this.fusedLocationProviderClient.getLastLocation();
            LocationEngineImpl$GoogleFusedLocationClient$getLastLocation$listener$1 locationEngineImpl$GoogleFusedLocationClient$getLastLocation$listener$1 = new LocationEngineImpl$GoogleFusedLocationClient$getLastLocation$listener$1(callback);
            if (lastLocation == null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mapbox.common.location.compat.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        LocationEngineImpl.GoogleFusedLocationClient.m1805getLastLocation$lambda0(callback);
                    }
                });
                return;
            }
            lastLocation.addOnSuccessListener(locationEngineImpl$GoogleFusedLocationClient$getLastLocation$listener$1);
            lastLocation.addOnFailureListener(locationEngineImpl$GoogleFusedLocationClient$getLastLocation$listener$1);
            lastLocation.addOnCanceledListener(locationEngineImpl$GoogleFusedLocationClient$getLastLocation$listener$1);
        }

        @Override // com.mapbox.common.location.compat.LocationEngineImpl.LocationClient
        public void removeLocationUpdates(@NotNull PendingIntent pendingIntent) {
            Intrinsics.j(pendingIntent, "pendingIntent");
            this.fusedLocationProviderClient.removeLocationUpdates(pendingIntent);
        }

        @Override // com.mapbox.common.location.compat.LocationEngineImpl.LocationClient
        public void requestLocationUpdates(@NotNull LocationEngineRequest request, @NotNull PendingIntent pendingIntent) {
            Intrinsics.j(request, "request");
            Intrinsics.j(pendingIntent, "pendingIntent");
            this.fusedLocationProviderClient.requestLocationUpdates(LocationEngineRequestKt.toGoogleLocationRequest(request), pendingIntent);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bb\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH'¨\u0006\r"}, d2 = {"Lcom/mapbox/common/location/compat/LocationEngineImpl$LocationClient;", "", "getLastLocation", "", "callback", "Lcom/mapbox/common/location/compat/LocationEngineCallback;", "Lcom/mapbox/common/location/compat/LocationEngineResult;", "removeLocationUpdates", BaseGmsClient.KEY_PENDING_INTENT, "Landroid/app/PendingIntent;", "requestLocationUpdates", "request", "Lcom/mapbox/common/location/compat/LocationEngineRequest;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private interface LocationClient {
        @SuppressLint({"MissingPermission"})
        void getLastLocation(@NotNull LocationEngineCallback<LocationEngineResult> callback);

        void removeLocationUpdates(@NotNull PendingIntent pendingIntent);

        @SuppressLint({"MissingPermission"})
        void requestLocationUpdates(@NotNull LocationEngineRequest request, @NotNull PendingIntent pendingIntent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0017J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mapbox/common/location/compat/LocationEngineImpl$SystemLocationClient;", "Lcom/mapbox/common/location/compat/LocationEngineImpl$LocationClient;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "locationManager", "Landroid/location/LocationManager;", "getLastLocation", "", "callback", "Lcom/mapbox/common/location/compat/LocationEngineCallback;", "Lcom/mapbox/common/location/compat/LocationEngineResult;", "getProvider", "", "criteria", "Landroid/location/Criteria;", "removeLocationUpdates", BaseGmsClient.KEY_PENDING_INTENT, "Landroid/app/PendingIntent;", "requestLocationUpdates", "request", "Lcom/mapbox/common/location/compat/LocationEngineRequest;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class SystemLocationClient implements LocationClient {

        @NotNull
        private final LocationManager locationManager;

        public SystemLocationClient(@NotNull Context context) {
            Intrinsics.j(context, "context");
            Object systemService = context.getSystemService(EasyDriveProp.LOC);
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.location.LocationManager");
            }
            this.locationManager = (LocationManager) systemService;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: getLastLocation$lambda-2, reason: not valid java name */
        public static final void m1806getLastLocation$lambda2(LocationEngineCallback callback, Location location) {
            Intrinsics.j(callback, "$callback");
            callback.onSuccess(LocationEngineResult.INSTANCE.create(location));
        }

        private final String getProvider(Criteria criteria) {
            if (criteria == null) {
                return LiveTrackingClientAccuracyCategory.PASSIVE;
            }
            String bestProvider = this.locationManager.getBestProvider(criteria, true);
            if (bestProvider != null) {
                return bestProvider;
            }
            Logger.w(LocationEngineImpl.TAG, "Provider not found for criteria [" + criteria + "]. Using PASSIVE_PROVIDER");
            return LiveTrackingClientAccuracyCategory.PASSIVE;
        }

        @Override // com.mapbox.common.location.compat.LocationEngineImpl.LocationClient
        @SuppressLint({"MissingPermission"})
        public void getLastLocation(@NotNull final LocationEngineCallback<LocationEngineResult> callback) {
            Object obj;
            Intrinsics.j(callback, "callback");
            List<String> allProviders = this.locationManager.getAllProviders();
            Intrinsics.i(allProviders, "locationManager.allProviders");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = allProviders.iterator();
            while (it.hasNext()) {
                Location lastKnownLocation = this.locationManager.getLastKnownLocation((String) it.next());
                if (lastKnownLocation != null) {
                    arrayList.add(lastKnownLocation);
                }
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    long elapsedRealtimeMillis = LocationCompat.getElapsedRealtimeMillis((Location) next);
                    do {
                        Object next2 = it2.next();
                        long elapsedRealtimeMillis2 = LocationCompat.getElapsedRealtimeMillis((Location) next2);
                        if (elapsedRealtimeMillis < elapsedRealtimeMillis2) {
                            next = next2;
                            elapsedRealtimeMillis = elapsedRealtimeMillis2;
                        }
                    } while (it2.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            final Location location = (Location) obj;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mapbox.common.location.compat.f
                @Override // java.lang.Runnable
                public final void run() {
                    LocationEngineImpl.SystemLocationClient.m1806getLastLocation$lambda2(callback, location);
                }
            });
        }

        @Override // com.mapbox.common.location.compat.LocationEngineImpl.LocationClient
        public void removeLocationUpdates(@NotNull PendingIntent pendingIntent) {
            Intrinsics.j(pendingIntent, "pendingIntent");
            this.locationManager.removeUpdates(pendingIntent);
        }

        @Override // com.mapbox.common.location.compat.LocationEngineImpl.LocationClient
        @SuppressLint({"MissingPermission"})
        public void requestLocationUpdates(@NotNull LocationEngineRequest request, @NotNull PendingIntent pendingIntent) {
            Intrinsics.j(request, "request");
            Intrinsics.j(pendingIntent, "pendingIntent");
            Triple<Long, Float, Criteria> locationManagerRequest = LocationEngineRequestKt.toLocationManagerRequest(request);
            this.locationManager.requestLocationUpdates(getProvider((Criteria) locationManagerRequest.getThird()), ((Number) locationManagerRequest.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).longValue(), ((Number) locationManagerRequest.getSecond()).floatValue(), pendingIntent);
        }
    }

    public LocationEngineImpl(@NotNull Context context) throws IncompatibleGooglePlayServicesLocationVersion {
        LocationClient systemLocationClient;
        Intrinsics.j(context, "context");
        LocationService locationService = LocationServiceFactory.locationService();
        Intrinsics.i(locationService, "locationService()");
        this.locationService = locationService;
        this.liveTrackingConsumers = new CopyOnWriteArraySet<>();
        this.liveTrackingObserver = new LocationEngineImpl$liveTrackingObserver$1(this);
        Context appContext = context.getApplicationContext();
        try {
            if (GoogleLiveTrackingClient.INSTANCE.isAvailable()) {
                Intrinsics.i(appContext, "appContext");
                systemLocationClient = new GoogleFusedLocationClient(appContext);
            } else {
                Intrinsics.i(appContext, "appContext");
                systemLocationClient = new SystemLocationClient(appContext);
            }
        } catch (IncompatibleGooglePlayServicesLocationVersion e7) {
            if (!GoogleLiveTrackingClient.INSTANCE.getSkipIfInvalidVersion$common_release()) {
                throw e7;
            }
            Logger.w(TAG, "Skipping incompatible Google Play Services location version");
            Intrinsics.i(appContext, "appContext");
            systemLocationClient = new SystemLocationClient(appContext);
        }
        this.locationClient = systemLocationClient;
        this.locationService.getLiveTrackingClient(null, null).onValue(new Expected.Action() { // from class: com.mapbox.common.location.compat.b
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                LocationEngineImpl.m1801_init_$lambda2(this.f44996a, (LiveTrackingClient) obj);
            }
        }).onError(new Expected.Action() { // from class: com.mapbox.common.location.compat.c
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                LocationEngineImpl.m1802_init_$lambda3((LocationError) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-2, reason: not valid java name */
    public static final void m1801_init_$lambda2(LocationEngineImpl this$0, LiveTrackingClient it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.liveTrackingClient = it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-3, reason: not valid java name */
    public static final void m1802_init_$lambda3(LocationError it) {
        Intrinsics.j(it, "it");
        Logger.e(TAG, Intrinsics.s("Failed to get live tracking client: ", it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyConsumersError(final LocationError error) {
        Iterator<T> it = this.liveTrackingConsumers.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            final LocationEngineCallback locationEngineCallback = (LocationEngineCallback) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
            Handler handler = (Handler) pair.getSecond();
            if (Intrinsics.e(handler.getLooper(), Looper.myLooper())) {
                locationEngineCallback.onFailure(new LocationEngineException(error));
            } else {
                handler.post(new Runnable() { // from class: com.mapbox.common.location.compat.LocationEngineImpl$notifyConsumersError$lambda-1$$inlined$postOrCall$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        locationEngineCallback.onFailure(new LocationEngineException(error));
                    }
                });
            }
        }
    }

    private final void postOrCall(Handler handler, final Function0<Unit> function0) {
        if (Intrinsics.e(handler.getLooper(), Looper.myLooper())) {
            function0.invoke();
        } else {
            handler.post(new Runnable() { // from class: com.mapbox.common.location.compat.LocationEngineImpl.postOrCall.1
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: removeLocationUpdates$lambda-11$lambda-10$lambda-9, reason: not valid java name */
    public static final void m1803removeLocationUpdates$lambda11$lambda10$lambda9(LocationEngineCallback callback, LocationError locationError) {
        Intrinsics.j(callback, "$callback");
        if (locationError != null) {
            callback.onFailure(new LocationEngineException(locationError));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestLocationUpdates$lambda-6$lambda-5$lambda-4, reason: not valid java name */
    public static final void m1804requestLocationUpdates$lambda6$lambda5$lambda4(LocationEngineImpl this$0, Pair liveTrackingConsumerPair, LocationError locationError) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(liveTrackingConsumerPair, "$liveTrackingConsumerPair");
        if (locationError != null) {
            this$0.notifyConsumersError(locationError);
            this$0.liveTrackingConsumers.remove(liveTrackingConsumerPair);
        }
    }

    @Override // com.mapbox.common.location.compat.LocationEngine
    public void getLastLocation(@NotNull LocationEngineCallback<LocationEngineResult> callback) {
        Intrinsics.j(callback, "callback");
        this.locationClient.getLastLocation(callback);
    }

    @Override // com.mapbox.common.location.compat.LocationEngine
    public void removeLocationUpdates(@NotNull final LocationEngineCallback<LocationEngineResult> callback) {
        Object next;
        Handler handler;
        Intrinsics.j(callback, "callback");
        LiveTrackingClient liveTrackingClient = this.liveTrackingClient;
        if (liveTrackingClient == null) {
            callback.onFailure(new LocationEngineException(new LocationError(LocationErrorCode.NOT_READY, "no live tracking client available")));
            return;
        }
        synchronized (this.liveTrackingConsumers) {
            try {
                Iterator<T> it = this.liveTrackingConsumers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((Pair) next).h(), callback));
                Pair pair = (Pair) next;
                this.liveTrackingConsumers.remove(pair);
                if (pair != null && (handler = (Handler) pair.i()) != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                if (this.liveTrackingConsumers.isEmpty()) {
                    liveTrackingClient.unregisterObserver(this.liveTrackingObserver);
                    liveTrackingClient.stop(new LocationClientStartStopCallback() { // from class: com.mapbox.common.location.compat.d
                        @Override // com.mapbox.common.location.LocationClientStartStopCallback
                        public final void run(LocationError locationError) {
                            LocationEngineImpl.m1803removeLocationUpdates$lambda11$lambda10$lambda9(callback, locationError);
                        }
                    });
                }
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.mapbox.common.location.compat.LocationEngine
    public void requestLocationUpdates(@NotNull LocationEngineRequest request, @NotNull LocationEngineCallback<LocationEngineResult> callback, @Nullable Looper looper) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        LiveTrackingClient liveTrackingClient = this.liveTrackingClient;
        if (liveTrackingClient == null) {
            callback.onFailure(new LocationEngineException(new LocationError(LocationErrorCode.NOT_READY, "no live tracking client available")));
            return;
        }
        synchronized (this.liveTrackingConsumers) {
            try {
                boolean zIsEmpty = this.liveTrackingConsumers.isEmpty();
                if (looper == null) {
                    looper = Looper.getMainLooper();
                }
                final Pair<LocationEngineCallback<LocationEngineResult>, Handler> pairA = TuplesKt.a(callback, new Handler(looper));
                this.liveTrackingConsumers.add(pairA);
                if (zIsEmpty) {
                    liveTrackingClient.registerObserver(this.liveTrackingObserver);
                }
                liveTrackingClient.start(LocationEngineRequestKt.toCommonSettings(request), new LocationClientStartStopCallback() { // from class: com.mapbox.common.location.compat.a
                    @Override // com.mapbox.common.location.LocationClientStartStopCallback
                    public final void run(LocationError locationError) {
                        LocationEngineImpl.m1804requestLocationUpdates$lambda6$lambda5$lambda4(this.f44994a, pairA, locationError);
                    }
                });
                Unit unit = Unit.f48771a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.mapbox.common.location.compat.LocationEngine
    public void requestLocationUpdates(@NotNull LocationEngineRequest request, @Nullable PendingIntent pendingIntent) {
        Intrinsics.j(request, "request");
        if (pendingIntent == null) {
            return;
        }
        this.locationClient.requestLocationUpdates(request, pendingIntent);
    }

    @Override // com.mapbox.common.location.compat.LocationEngine
    public void removeLocationUpdates(@Nullable PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            return;
        }
        this.locationClient.removeLocationUpdates(pendingIntent);
    }
}
