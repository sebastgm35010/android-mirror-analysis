package com.mapbox.common.location;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import androidx.core.location.LocationCompat;
import androidx.core.location.LocationManagerCompat;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Logger;
import com.mapbox.common.MapboxSDKCommon;
import com.mapbox.common.ValueUtilsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 <2\u00020\u0001:\u0002<=B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\u001a\u0010!\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0006\u0010#\u001a\u00020$H\u0016J\u0014\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&H\u0017J.\u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020*0&2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.H\u0002J(\u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020*0&2\b\u0010/\u001a\u0004\u0018\u00010,2\b\u00100\u001a\u0004\u0018\u00010\u000eH\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0014\u00101\u001a\u0004\u0018\u00010\u000e2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020,03H\u0016J\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\u0019H\u0016J\u0010\u0010;\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\u0019H\u0016R$\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\n \f*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00060\u0016R\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/mapbox/common/location/LocationServiceImpl;", "Lcom/mapbox/common/location/LocationService;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "backgroundLiveTrackingClients", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Ljava/lang/ref/WeakReference;", "Lcom/mapbox/common/location/BaseLiveTrackingClient;", "Lcom/mapbox/common/location/LiveTrackingClientRef;", "getBackgroundLiveTrackingClients$common_release", "()Ljava/util/concurrent/CopyOnWriteArraySet;", "kotlin.jvm.PlatformType", "liveTrackingClientCapabilities", "Lcom/mapbox/bindgen/Value;", "getLiveTrackingClientCapabilities", "()Lcom/mapbox/bindgen/Value;", "liveTrackingClientCapabilities$delegate", "Lkotlin/Lazy;", "locationManager", "Landroid/location/LocationManager;", "locationModeChangedReceiver", "Lcom/mapbox/common/location/LocationServiceImpl$LocationModeChangedBroadcastReceiver;", "observers", "Ljava/util/HashSet;", "Lcom/mapbox/common/location/LocationServiceObserver;", "Lkotlin/collections/HashSet;", "cancelGetCurrentLocation", "", "requestId", "", "getAccuracyAuthorization", "Lcom/mapbox/common/location/AccuracyAuthorization;", "getCurrentLocation", "settings", "callback", "Lcom/mapbox/common/location/GetLocationCallback;", "getLastLocation", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/common/location/LocationError;", "Lcom/mapbox/common/location/Location;", "getLiveTrackingClient", "Lcom/mapbox/common/location/LiveTrackingClient;", "name", "", "mode", "Lcom/mapbox/common/location/BaseLiveTrackingClient$LifecycleMode;", com.umeng.analytics.pro.f.M, "capabilities", "getLiveTrackingClientSettings", "getLiveTrackingClients", "", "getPermissionStatus", "Lcom/mapbox/common/location/PermissionStatus;", "isAvailable", "", "registerModeChangedReceiver", "registerObserver", "observer", "unregisterObserver", "Companion", "LocationModeChangedBroadcastReceiver", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationServiceImpl implements LocationService {

    @NotNull
    public static final String ERROR_MESSAGE_FAILED_TO_GET_LAST_LOCATION = "failed to get last known location";

    @NotNull
    public static final String ERROR_MESSAGE_GOOGLE_PLAY_NOT_AVAILABLE = "Google Play Location Services are not available on this device";

    @NotNull
    public static final String ERROR_MESSAGE_LAST_LOCATION_NOT_AVAILABLE = "no last known location available";

    @NotNull
    public static final String TAG = "LocationService";

    @NotNull
    private final CopyOnWriteArraySet<WeakReference<BaseLiveTrackingClient>> backgroundLiveTrackingClients;
    private final Context context;

    /* JADX INFO: renamed from: liveTrackingClientCapabilities$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy liveTrackingClientCapabilities;

    @NotNull
    private final LocationManager locationManager;
    private LocationModeChangedBroadcastReceiver locationModeChangedReceiver;

    @NotNull
    private final HashSet<LocationServiceObserver> observers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SuppressLint({"StaticFieldLeak"})
    @NotNull
    private static final LocationServiceImpl INSTANCE = new LocationServiceImpl(MapboxSDKCommon.INSTANCE.getContext());

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/common/location/LocationServiceImpl$Companion;", "", "()V", "ERROR_MESSAGE_FAILED_TO_GET_LAST_LOCATION", "", "ERROR_MESSAGE_GOOGLE_PLAY_NOT_AVAILABLE", "ERROR_MESSAGE_LAST_LOCATION_NOT_AVAILABLE", "INSTANCE", "Lcom/mapbox/common/location/LocationServiceImpl;", "TAG", "createPlatformLocationService", "Lcom/mapbox/common/location/LocationService;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final LocationService createPlatformLocationService() {
            return LocationServiceImpl.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/mapbox/common/location/LocationServiceImpl$LocationModeChangedBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "(Lcom/mapbox/common/location/LocationServiceImpl;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class LocationModeChangedBroadcastReceiver extends BroadcastReceiver {
        final /* synthetic */ LocationServiceImpl this$0;

        public LocationModeChangedBroadcastReceiver(LocationServiceImpl this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(@Nullable Context context, @Nullable Intent intent) {
            if (intent != null) {
                String action = intent.getAction();
                if (action != null) {
                    LocationServiceImpl locationServiceImpl = this.this$0;
                    if (action.hashCode() == -511271086 && action.equals("android.location.MODE_CHANGED")) {
                        Iterator it = locationServiceImpl.observers.iterator();
                        while (it.hasNext()) {
                            ((LocationServiceObserver) it.next()).onAvailabilityChanged(locationServiceImpl.isAvailable());
                        }
                    }
                }
            }
        }
    }

    private LocationServiceImpl(Context context) {
        this.context = context.getApplicationContext();
        Object systemService = context.getSystemService(EasyDriveProp.LOC);
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.location.LocationManager");
        }
        this.locationManager = (LocationManager) systemService;
        this.observers = new HashSet<>();
        this.backgroundLiveTrackingClients = new CopyOnWriteArraySet<>();
        this.liveTrackingClientCapabilities = LazyKt__LazyJVMKt.b(new Function0<Value>() { // from class: com.mapbox.common.location.LocationServiceImpl$liveTrackingClientCapabilities$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Value invoke() {
                return new Value((HashMap<String, Value>) t.k(TuplesKt.a(LiveTrackingClientCapabilities.LIFECYCLE_MODE, ValueUtilsKt.toValue((List<? extends Value>) kotlin.collections.f.g(ValueUtilsKt.toValue("foreground"), ValueUtilsKt.toValue(LiveTrackingClientLifecycleMode.BACKGROUND))))));
            }
        });
        registerModeChangedReceiver(context);
    }

    @JvmStatic
    @NotNull
    public static final LocationService createPlatformLocationService() {
        return INSTANCE.createPlatformLocationService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getLiveTrackingClient$lambda-4, reason: not valid java name */
    public static final Expected m1799getLiveTrackingClient$lambda4(LocationError it) {
        Intrinsics.j(it, "it");
        return ExpectedFactory.createError(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getLiveTrackingClient$lambda-6, reason: not valid java name */
    public static final Expected m1800getLiveTrackingClient$lambda6(LocationServiceImpl this$0, String str, BaseLiveTrackingClient.LifecycleMode lifecycleMode) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(lifecycleMode, "lifecycleMode");
        Context context = this$0.context;
        Intrinsics.i(context, "context");
        Expected<LocationError, LiveTrackingClient> liveTrackingClient = this$0.getLiveTrackingClient(context, str, lifecycleMode);
        if (lifecycleMode == BaseLiveTrackingClient.LifecycleMode.Background && liveTrackingClient.isValue()) {
            CopyOnWriteArraySet<WeakReference<BaseLiveTrackingClient>> backgroundLiveTrackingClients$common_release = this$0.getBackgroundLiveTrackingClients$common_release();
            LiveTrackingClient value = liveTrackingClient.getValue();
            if (value == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.common.location.BaseLiveTrackingClient");
            }
            backgroundLiveTrackingClients$common_release.add(new WeakReference<>((BaseLiveTrackingClient) value));
        }
        return liveTrackingClient;
    }

    private final Value getLiveTrackingClientCapabilities() {
        return (Value) this.liveTrackingClientCapabilities.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final void registerModeChangedReceiver(Context context) {
        this.locationModeChangedReceiver = new LocationModeChangedBroadcastReceiver(this);
        IntentFilter intentFilter = new IntentFilter("android.location.MODE_CHANGED");
        LocationModeChangedBroadcastReceiver locationModeChangedBroadcastReceiver = this.locationModeChangedReceiver;
        if (locationModeChangedBroadcastReceiver == null) {
            Intrinsics.B("locationModeChangedReceiver");
            locationModeChangedBroadcastReceiver = null;
        }
        context.registerReceiver(locationModeChangedBroadcastReceiver, intentFilter);
    }

    @Override // com.mapbox.common.location.LocationService
    public void cancelGetCurrentLocation(int requestId) {
    }

    @Override // com.mapbox.common.location.LocationService
    @NotNull
    public AccuracyAuthorization getAccuracyAuthorization() {
        Context context = this.context;
        Intrinsics.i(context, "context");
        return LocationServiceUtilsKt.getAccuracyAuthorization(context);
    }

    @NotNull
    public final CopyOnWriteArraySet<WeakReference<BaseLiveTrackingClient>> getBackgroundLiveTrackingClients$common_release() {
        return this.backgroundLiveTrackingClients;
    }

    @Override // com.mapbox.common.location.LocationService
    public int getCurrentLocation(@Nullable Value settings, @NotNull GetLocationCallback callback) {
        Intrinsics.j(callback, "callback");
        callback.run(ExpectedFactory.createError(new LocationError(LocationErrorCode.NOT_SUPPORTED, "Not implemented")));
        return 0;
    }

    @Override // com.mapbox.common.location.LocationService
    @SuppressLint({"MissingPermission"})
    @NotNull
    public Expected<LocationError, Location> getLastLocation() {
        Object objB;
        Object obj;
        Expected expectedCreateError;
        try {
            Result.Companion companion = Result.INSTANCE;
            List<String> allProviders = this.locationManager.getAllProviders();
            Intrinsics.i(allProviders, "locationManager.allProviders");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = allProviders.iterator();
            while (it.hasNext()) {
                android.location.Location lastKnownLocation = this.locationManager.getLastKnownLocation((String) it.next());
                if (lastKnownLocation != null) {
                    arrayList.add(lastKnownLocation);
                }
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    long elapsedRealtimeMillis = LocationCompat.getElapsedRealtimeMillis((android.location.Location) next);
                    do {
                        Object next2 = it2.next();
                        long elapsedRealtimeMillis2 = LocationCompat.getElapsedRealtimeMillis((android.location.Location) next2);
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
            android.location.Location location = (android.location.Location) obj;
            if (location != null) {
                expectedCreateError = ExpectedFactory.createValue(LocationServiceUtilsKt.toCommonLocation(location));
            } else {
                LocationError locationError = new LocationError(LocationErrorCode.NOT_AVAILABLE, ERROR_MESSAGE_LAST_LOCATION_NOT_AVAILABLE);
                Logger.w(TAG, Intrinsics.s("failed to get last known location: ", locationError.getMessage()));
                expectedCreateError = ExpectedFactory.createError(locationError);
            }
            Intrinsics.i(expectedCreateError, "if (location != null) {\n…rror(error)\n            }");
            objB = Result.b(expectedCreateError);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thD = Result.d(objB);
        if (thD != null) {
            Logger.w(TAG, Intrinsics.s("failed to get last known location: ", thD.getMessage()));
            objB = ExpectedFactory.createError(thD instanceof SecurityException ? new LocationError(LocationErrorCode.ACCESS_DENIED, ERROR_MESSAGE_LAST_LOCATION_NOT_AVAILABLE) : new LocationError(LocationErrorCode.UNKNOWN, ERROR_MESSAGE_FAILED_TO_GET_LAST_LOCATION));
            Intrinsics.i(objB, "createError(error)");
        }
        return (Expected) objB;
    }

    @Override // com.mapbox.common.location.LocationService
    @NotNull
    public Expected<LocationError, LiveTrackingClient> getLiveTrackingClient(@Nullable final String provider, @Nullable Value capabilities) {
        Object objFold = LocationServiceImplKt.extractLifecycleMode(capabilities).fold(new Expected.Transformer() { // from class: com.mapbox.common.location.l
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return LocationServiceImpl.m1799getLiveTrackingClient$lambda4((LocationError) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.common.location.m
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return LocationServiceImpl.m1800getLiveTrackingClient$lambda6(this.f45014a, provider, (BaseLiveTrackingClient.LifecycleMode) obj);
            }
        });
        Intrinsics.i(objFold, "extractLifecycleMode(cap…\n            }\n        })");
        return (Expected) objFold;
    }

    @Override // com.mapbox.common.location.LocationService
    @Nullable
    public Value getLiveTrackingClientSettings(@Nullable String name) {
        return null;
    }

    @Override // com.mapbox.common.location.LocationService
    @NotNull
    public List<String> getLiveTrackingClients() {
        try {
            if (GoogleLiveTrackingClient.INSTANCE.isAvailable()) {
                return kotlin.collections.f.n("android", LiveTrackingClients.PLAY_SERVICES_LOCATION);
            }
        } catch (IncompatibleGooglePlayServicesLocationVersion unused) {
            Logger.w(TAG, "Skipping incompatible Google Play Services location version");
        }
        return kotlin.collections.e.e("android");
    }

    @Override // com.mapbox.common.location.LocationService
    @NotNull
    public PermissionStatus getPermissionStatus() {
        Context context = this.context;
        Intrinsics.i(context, "context");
        return LocationServiceUtilsKt.getPermissionStatus(context);
    }

    @Override // com.mapbox.common.location.LocationService
    public boolean isAvailable() {
        return LocationManagerCompat.isLocationEnabled(this.locationManager);
    }

    @Override // com.mapbox.common.location.LocationService
    public synchronized void registerObserver(@NotNull LocationServiceObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.add(observer);
    }

    @Override // com.mapbox.common.location.LocationService
    public synchronized void unregisterObserver(@NotNull LocationServiceObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.remove(observer);
    }

    private final Expected<LocationError, LiveTrackingClient> getLiveTrackingClient(Context context, String name, BaseLiveTrackingClient.LifecycleMode mode) {
        Expected<LocationError, LiveTrackingClient> expectedCreateValue;
        Object googleLiveTrackingClient;
        if (Intrinsics.e(name, "android")) {
            Expected<LocationError, LiveTrackingClient> expectedCreateValue2 = ExpectedFactory.createValue(new AndroidLiveTrackingClient(context, mode));
            Intrinsics.i(expectedCreateValue2, "createValue(AndroidLiveT…ingClient(context, mode))");
            return expectedCreateValue2;
        }
        if (Intrinsics.e(name, LiveTrackingClients.PLAY_SERVICES_LOCATION)) {
            try {
                expectedCreateValue = GoogleLiveTrackingClient.INSTANCE.isAvailable() ? ExpectedFactory.createValue(new GoogleLiveTrackingClient(context, mode)) : ExpectedFactory.createError(new LocationError(LocationErrorCode.NOT_AVAILABLE, ERROR_MESSAGE_GOOGLE_PLAY_NOT_AVAILABLE));
            } catch (IncompatibleGooglePlayServicesLocationVersion unused) {
                Logger.e(TAG, "Incompatible Google Play Services Location API.");
            }
            Intrinsics.i(expectedCreateValue, "{\n                val av…          }\n            }");
            return expectedCreateValue;
        }
        if (name == null) {
            try {
                googleLiveTrackingClient = GoogleLiveTrackingClient.INSTANCE.isAvailable() ? new GoogleLiveTrackingClient(context, mode) : new AndroidLiveTrackingClient(context, mode);
            } catch (IncompatibleGooglePlayServicesLocationVersion unused2) {
                Logger.w(TAG, "Skipping incompatible Google Play Services location version");
            }
            Expected<LocationError, LiveTrackingClient> expectedCreateValue3 = ExpectedFactory.createValue(googleLiveTrackingClient);
            Intrinsics.i(expectedCreateValue3, "{ // not specified, sele…lue(client)\n            }");
            return expectedCreateValue3;
        }
        LocationError locationError = new LocationError(LocationErrorCode.INVALID_ARGUMENT, "unknown live tracking client name: \"" + ((Object) name) + '\"');
        Logger.e(TAG, Intrinsics.s("Failed to get foreground live tracking client: ", locationError.getMessage()));
        Expected<LocationError, LiveTrackingClient> expectedCreateError = ExpectedFactory.createError(locationError);
        Intrinsics.i(expectedCreateError, "{\n                val er…rror(error)\n            }");
        return expectedCreateError;
    }

    @Override // com.mapbox.common.location.LocationService
    @Nullable
    public Value getLiveTrackingClientCapabilities(@Nullable String name) {
        return getLiveTrackingClientCapabilities();
    }
}
