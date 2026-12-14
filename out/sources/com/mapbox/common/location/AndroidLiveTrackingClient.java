package com.mapbox.common.location;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.location.Criteria;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.HandlerThread;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.common.ValueUtilsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\"\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005H\u0017J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0017J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0016J \u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mapbox/common/location/AndroidLiveTrackingClient;", "Lcom/mapbox/common/location/BaseLiveTrackingClient;", "context", "Landroid/content/Context;", "lifecycleMode", "Lcom/mapbox/common/location/BaseLiveTrackingClient$LifecycleMode;", "(Landroid/content/Context;Lcom/mapbox/common/location/BaseLiveTrackingClient$LifecycleMode;)V", "locationListener", "com/mapbox/common/location/AndroidLiveTrackingClient$locationListener$1", "Lcom/mapbox/common/location/AndroidLiveTrackingClient$locationListener$1;", "locationManager", "Landroid/location/LocationManager;", "getLocationManager", "()Landroid/location/LocationManager;", "locationManager$delegate", "Lkotlin/Lazy;", "locationManagerHandlerThread", "Landroid/os/HandlerThread;", "createLocationManagerWithHandlerThread", "", "doStart", "settings", "Lcom/mapbox/bindgen/Value;", "callback", "Lcom/mapbox/common/location/LocationClientStartStopCallback;", "mode", "doStop", "extractResult", "", "Lcom/mapbox/common/location/Location;", "intent", "Landroid/content/Intent;", "getName", "", "updateSettings", "minInterval", "", "minDisplacement", "", "criteria", "Landroid/location/Criteria;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AndroidLiveTrackingClient extends BaseLiveTrackingClient {

    @NotNull
    private final AndroidLiveTrackingClient$locationListener$1 locationListener;

    /* JADX INFO: renamed from: locationManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy locationManager;

    @Nullable
    private HandlerThread locationManagerHandlerThread;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BaseLiveTrackingClient.LifecycleMode.values().length];
            iArr[BaseLiveTrackingClient.LifecycleMode.Foreground.ordinal()] = 1;
            iArr[BaseLiveTrackingClient.LifecycleMode.Background.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ AndroidLiveTrackingClient(Context context, BaseLiveTrackingClient.LifecycleMode lifecycleMode, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? BaseLiveTrackingClient.LifecycleMode.Foreground : lifecycleMode);
    }

    private final void createLocationManagerWithHandlerThread() {
        this.locationManagerHandlerThread = new HandlerThread("locationManagerHandlerThread");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doStart$lambda-1, reason: not valid java name */
    public static final Criteria m1788doStart$lambda1(LocationError it) {
        Intrinsics.j(it, "it");
        return new Criteria();
    }

    private final LocationManager getLocationManager() {
        return (LocationManager) this.locationManager.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final void updateSettings(long minInterval, double minDisplacement, Criteria criteria) {
        HashMap map = new HashMap();
        map.put(LiveTrackingClientSettings.MINIMUM_INTERVAL, ValueUtilsKt.toValue(Long.valueOf(minInterval)));
        map.put(LiveTrackingClientSettings.MINIMUM_DISPLACEMENT, ValueUtilsKt.toValue(Double.valueOf(minDisplacement), false));
        int powerRequirement = criteria.getPowerRequirement();
        if (powerRequirement == 0 || powerRequirement == 1) {
            map.put(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue("low"));
        } else if (powerRequirement == 2) {
            map.put(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.MEDIUM));
        } else if (powerRequirement == 3) {
            if (criteria.isCostAllowed()) {
                map.put(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.EXTRA_HIGH));
            } else {
                map.put(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.HIGH));
            }
        }
        setActiveSettings$common_release(Value.valueOf((HashMap<String, Value>) map));
    }

    @Override // com.mapbox.common.location.BaseLiveTrackingClient
    @SuppressLint({"MissingPermission"})
    public synchronized void doStart(@Nullable Value settings, @NotNull LocationClientStartStopCallback callback, @NotNull BaseLiveTrackingClient.LifecycleMode mode) {
        try {
            Intrinsics.j(callback, "callback");
            Intrinsics.j(mode, "mode");
            createLocationManagerWithHandlerThread();
            Expected<LocationError, Criteria> criteria = LiveTrackingSettingsExtKt.toCriteria(settings);
            LocationError error = criteria.getError();
            if (error != null) {
                callback.run(error);
                return;
            }
            Criteria valueOrElse = criteria.getValueOrElse(new Expected.Transformer() { // from class: com.mapbox.common.location.a
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj) {
                    return AndroidLiveTrackingClient.m1788doStart$lambda1((LocationError) obj);
                }
            });
            Intrinsics.i(valueOrElse, "conversionResult.getValueOrElse { Criteria() }");
            Criteria criteria2 = valueOrElse;
            long jMinimumInterval$default = LiveTrackingSettingsExtKt.minimumInterval$default(settings, 0L, 1, null);
            float fMinimumDisplacement$default = (float) LiveTrackingSettingsExtKt.minimumDisplacement$default(settings, 0.0d, 1, null);
            updateSettings(jMinimumInterval$default, LiveTrackingSettingsExtKt.minimumDisplacement$default(settings, 0.0d, 1, null), criteria2);
            int i7 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
            if (i7 == 1) {
                HandlerThread handlerThread = this.locationManagerHandlerThread;
                if (handlerThread != null) {
                    handlerThread.start();
                }
                if (LiveTrackingSettingsExtKt.isPassiveRequest(settings)) {
                    LocationManager locationManager = getLocationManager();
                    AndroidLiveTrackingClient$locationListener$1 androidLiveTrackingClient$locationListener$1 = this.locationListener;
                    HandlerThread handlerThread2 = this.locationManagerHandlerThread;
                    locationManager.requestLocationUpdates(LiveTrackingClientAccuracyCategory.PASSIVE, jMinimumInterval$default, fMinimumDisplacement$default, androidLiveTrackingClient$locationListener$1, handlerThread2 == null ? null : handlerThread2.getLooper());
                } else {
                    LocationManager locationManager2 = getLocationManager();
                    AndroidLiveTrackingClient$locationListener$1 androidLiveTrackingClient$locationListener$2 = this.locationListener;
                    HandlerThread handlerThread3 = this.locationManagerHandlerThread;
                    locationManager2.requestLocationUpdates(jMinimumInterval$default, fMinimumDisplacement$default, criteria2, androidLiveTrackingClient$locationListener$2, handlerThread3 == null ? null : handlerThread3.getLooper());
                }
                callback.run(null);
                updateStateAndNotify(LiveTrackingState.STARTED);
            }
            if (i7 == 2) {
                if (LiveTrackingSettingsExtKt.isPassiveRequest(settings)) {
                    getLocationManager().requestLocationUpdates(LiveTrackingClientAccuracyCategory.PASSIVE, jMinimumInterval$default, fMinimumDisplacement$default, getLocationUpdatePendingIntent());
                } else {
                    getLocationManager().requestLocationUpdates(jMinimumInterval$default, fMinimumDisplacement$default, criteria2, getLocationUpdatePendingIntent());
                }
            }
            callback.run(null);
            updateStateAndNotify(LiveTrackingState.STARTED);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.mapbox.common.location.BaseLiveTrackingClient
    @SuppressLint({"MissingPermission"})
    public synchronized void doStop(@NotNull LocationClientStartStopCallback callback) {
        try {
            Intrinsics.j(callback, "callback");
            int i7 = WhenMappings.$EnumSwitchMapping$0[getLifecycleMode().ordinal()];
            if (i7 == 1) {
                getLocationManager().removeUpdates(this.locationListener);
                HandlerThread handlerThread = this.locationManagerHandlerThread;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
            } else if (i7 == 2) {
                getLocationManager().removeUpdates(getLocationUpdatePendingIntent());
            }
            callback.run(null);
            setActiveSettings$common_release(null);
            updateStateAndNotify(LiveTrackingState.STOPPED);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.mapbox.common.location.BaseLiveTrackingClient
    @NotNull
    public List<Location> extractResult(@NotNull Intent intent) {
        Bundle extras;
        Intrinsics.j(intent, "intent");
        if (!intent.hasExtra(EasyDriveProp.LOC) || (extras = intent.getExtras()) == null) {
            return kotlin.collections.f.k();
        }
        Object obj = extras.get(EasyDriveProp.LOC);
        if (obj != null) {
            return kotlin.collections.e.e(LocationServiceUtilsKt.toCommonLocation((android.location.Location) obj));
        }
        throw new NullPointerException("null cannot be cast to non-null type android.location.Location");
    }

    @Override // com.mapbox.common.location.LiveTrackingClient
    @NotNull
    public String getName() {
        return "android";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.mapbox.common.location.AndroidLiveTrackingClient$locationListener$1] */
    public AndroidLiveTrackingClient(@NotNull final Context context, @NotNull BaseLiveTrackingClient.LifecycleMode lifecycleMode) {
        super(context, lifecycleMode);
        Intrinsics.j(context, "context");
        Intrinsics.j(lifecycleMode, "lifecycleMode");
        this.locationManager = LazyKt__LazyJVMKt.b(new Function0<LocationManager>() { // from class: com.mapbox.common.location.AndroidLiveTrackingClient$locationManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LocationManager invoke() {
                Object systemService = context.getSystemService(EasyDriveProp.LOC);
                if (systemService != null) {
                    return (LocationManager) systemService;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.location.LocationManager");
            }
        });
        setSupportedSettings$common_release(new Value((HashMap<String, Value>) t.k(TuplesKt.a(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue((List<? extends Value>) kotlin.collections.f.g(ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.EXTRA_HIGH), ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.HIGH), ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.MEDIUM), ValueUtilsKt.toValue("low"), ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.PASSIVE)))), TuplesKt.a(LiveTrackingClientSettings.MINIMUM_INTERVAL, Value.nullValue()), TuplesKt.a(LiveTrackingClientSettings.MINIMUM_DISPLACEMENT, Value.nullValue()))));
        this.locationListener = new LocationListener() { // from class: com.mapbox.common.location.AndroidLiveTrackingClient$locationListener$1
            @Override // android.location.LocationListener
            public void onLocationChanged(@NotNull android.location.Location location) {
                Intrinsics.j(location, "location");
                this.this$0.notifyLocationUpdate$common_release(kotlin.collections.f.g(LocationServiceUtilsKt.toCommonLocation(location)));
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(@NotNull String provider) {
                Intrinsics.j(provider, "provider");
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(@NotNull String provider) {
                Intrinsics.j(provider, "provider");
            }

            @Override // android.location.LocationListener
            @Deprecated(message = "Deprecated in Java")
            public void onStatusChanged(@Nullable String provider, int status, @Nullable Bundle extras) {
            }
        };
    }
}
