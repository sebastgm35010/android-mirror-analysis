package com.mapbox.common.location;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Logger;
import com.mapbox.common.MapboxSDKCommon;
import com.mapbox.common.ValueUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\f\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\"\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0017J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006$"}, d2 = {"Lcom/mapbox/common/location/GoogleLiveTrackingClient;", "Lcom/mapbox/common/location/BaseLiveTrackingClient;", "context", "Landroid/content/Context;", "lifecycleMode", "Lcom/mapbox/common/location/BaseLiveTrackingClient$LifecycleMode;", "(Landroid/content/Context;Lcom/mapbox/common/location/BaseLiveTrackingClient$LifecycleMode;)V", "fusedLocationClientHandlerThread", "Landroid/os/HandlerThread;", "fusedLocationProviderClient", "Lcom/mapbox/common/location/ProxyGoogleFusedLocationProviderClient;", "locationCallback", "com/mapbox/common/location/GoogleLiveTrackingClient$locationCallback$1", "Lcom/mapbox/common/location/GoogleLiveTrackingClient$locationCallback$1;", "createFusedLocationClientHandler", "Landroid/os/Looper;", "doStart", "", "settings", "Lcom/mapbox/bindgen/Value;", "callback", "Lcom/mapbox/common/location/LocationClientStartStopCallback;", "mode", "doStop", "extractResult", "", "Lcom/mapbox/common/location/Location;", "intent", "Landroid/content/Intent;", "getName", "", "quitFusedLocationClientHandler", "updateSettings", "locationRequest", "Lcom/google/android/gms/location/LocationRequest;", "Companion", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GoogleLiveTrackingClient extends BaseLiveTrackingClient {
    private static final boolean SKIP_IF_INVALID_VERSION_DEFAULT = false;

    @NotNull
    public static final String SKIP_IF_INVALID_VERSION_METADATA_KEY = "com.mapbox.maps.location.gms.SKIP_IF_INVALID_VERSION";

    @Nullable
    private HandlerThread fusedLocationClientHandlerThread;

    @NotNull
    private ProxyGoogleFusedLocationProviderClient fusedLocationProviderClient;

    @NotNull
    private final GoogleLiveTrackingClient$locationCallback$1 locationCallback;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<Boolean> skipIfInvalidVersion$delegate = LazyKt__LazyJVMKt.b(new Function0<Boolean>() { // from class: com.mapbox.common.location.GoogleLiveTrackingClient$Companion$skipIfInvalidVersion$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(GoogleLiveTrackingClient.INSTANCE.getResolveSkipInvalidVersion$common_release().invoke());
        }
    });

    @NotNull
    private static Companion.ResolveSkipInvalidVersion resolveSkipInvalidVersion = new Companion.ResolveSkipInvalidVersion() { // from class: com.mapbox.common.location.f
        @Override // com.mapbox.common.location.GoogleLiveTrackingClient.Companion.ResolveSkipInvalidVersion
        public final boolean invoke() {
            return GoogleLiveTrackingClient.m1798resolveSkipInvalidVersion$lambda8();
        }
    };

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0080\u0003\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0013\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\b8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u00048@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/mapbox/common/location/GoogleLiveTrackingClient$Companion;", "", "()V", "SKIP_IF_INVALID_VERSION_DEFAULT", "", "SKIP_IF_INVALID_VERSION_METADATA_KEY", "", "resolveSkipInvalidVersion", "Lcom/mapbox/common/location/GoogleLiveTrackingClient$Companion$ResolveSkipInvalidVersion;", "getResolveSkipInvalidVersion$common_release$annotations", "getResolveSkipInvalidVersion$common_release", "()Lcom/mapbox/common/location/GoogleLiveTrackingClient$Companion$ResolveSkipInvalidVersion;", "setResolveSkipInvalidVersion$common_release", "(Lcom/mapbox/common/location/GoogleLiveTrackingClient$Companion$ResolveSkipInvalidVersion;)V", "skipIfInvalidVersion", "getSkipIfInvalidVersion$common_release", "()Z", "skipIfInvalidVersion$delegate", "Lkotlin/Lazy;", "isAvailable", "ResolveSkipInvalidVersion", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J\t\u0010\u0002\u001a\u00020\u0003H¦\u0002¨\u0006\u0004"}, d2 = {"Lcom/mapbox/common/location/GoogleLiveTrackingClient$Companion$ResolveSkipInvalidVersion;", "", "invoke", "", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public interface ResolveSkipInvalidVersion {
            boolean invoke();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting(otherwise = 2)
        public static /* synthetic */ void getResolveSkipInvalidVersion$common_release$annotations() {
        }

        @NotNull
        public final ResolveSkipInvalidVersion getResolveSkipInvalidVersion$common_release() {
            return GoogleLiveTrackingClient.resolveSkipInvalidVersion;
        }

        public final boolean getSkipIfInvalidVersion$common_release() {
            return ((Boolean) GoogleLiveTrackingClient.skipIfInvalidVersion$delegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).booleanValue();
        }

        public final boolean isAvailable() throws IncompatibleGooglePlayServicesLocationVersion {
            return LocationServiceUtilsKt.getGooglePlayServicesBundled() && ProxyGoogleFusedLocationProviderClient.INSTANCE.getAvailable$common_release() && GoogleLiveTrackingClientKt.getGooglePlayServicesHelper().isGooglePlayServicesReady();
        }

        public final void setResolveSkipInvalidVersion$common_release(@NotNull ResolveSkipInvalidVersion resolveSkipInvalidVersion) {
            Intrinsics.j(resolveSkipInvalidVersion, "<set-?>");
            GoogleLiveTrackingClient.resolveSkipInvalidVersion = resolveSkipInvalidVersion;
        }

        private Companion() {
        }
    }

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

    public /* synthetic */ GoogleLiveTrackingClient(Context context, BaseLiveTrackingClient.LifecycleMode lifecycleMode, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? BaseLiveTrackingClient.LifecycleMode.Foreground : lifecycleMode);
    }

    private final Looper createFusedLocationClientHandler() {
        HandlerThread handlerThread = new HandlerThread("fusedLocationClientHandlerThread");
        this.fusedLocationClientHandlerThread = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = this.fusedLocationClientHandlerThread;
        if (handlerThread2 == null) {
            return null;
        }
        return handlerThread2.getLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doStart$lambda-1, reason: not valid java name */
    public static final LocationRequest m1793doStart$lambda1(LocationError it) {
        Intrinsics.j(it, "it");
        return LocationRequest.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doStart$lambda-2, reason: not valid java name */
    public static final void m1794doStart$lambda2(GoogleLiveTrackingClient this$0, LocationClientStartStopCallback callback, Void r6) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(callback, "$callback");
        if (this$0.getState() == LiveTrackingState.STARTING) {
            this$0.updateStateAndNotify(LiveTrackingState.STARTED);
        } else {
            Logger.d(BaseLiveTrackingClient.TAG, Intrinsics.s("Skipped start state change: current state is ", this$0.getState()));
        }
        callback.run(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doStart$lambda-3, reason: not valid java name */
    public static final void m1795doStart$lambda3(LocationClientStartStopCallback callback, GoogleLiveTrackingClient this$0, BaseLiveTrackingClient.LifecycleMode mode, Exception exception) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(mode, "$mode");
        Intrinsics.j(exception, "exception");
        Logger.e(BaseLiveTrackingClient.TAG, Intrinsics.s("Failed to start: ", exception));
        String message = exception.getMessage();
        if (message == null) {
            message = "failed to start";
        }
        callback.run(new LocationError(LocationErrorCode.UNKNOWN, message));
        this$0.updateStateAndNotify(LiveTrackingState.STOPPED);
        if (mode == BaseLiveTrackingClient.LifecycleMode.Foreground) {
            this$0.quitFusedLocationClientHandler();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doStop$lambda-4, reason: not valid java name */
    public static final void m1796doStop$lambda4(GoogleLiveTrackingClient this$0, LocationClientStartStopCallback callback, Void r6) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(callback, "$callback");
        if (this$0.getState() == LiveTrackingState.STOPPING) {
            this$0.quitFusedLocationClientHandler();
            this$0.setActiveSettings$common_release(null);
            this$0.updateStateAndNotify(LiveTrackingState.STOPPED);
        } else {
            Logger.d(BaseLiveTrackingClient.TAG, Intrinsics.s("Skipped stop state change: current state is ", this$0.getState()));
        }
        callback.run(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doStop$lambda-5, reason: not valid java name */
    public static final void m1797doStop$lambda5(GoogleLiveTrackingClient this$0, LocationClientStartStopCallback callback, Exception exception) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(exception, "exception");
        Logger.e(BaseLiveTrackingClient.TAG, Intrinsics.s("Failed to stop: ", exception));
        this$0.quitFusedLocationClientHandler();
        String message = exception.getMessage();
        if (message == null) {
            message = "failed to stop";
        }
        callback.run(new LocationError(LocationErrorCode.UNKNOWN, message));
        this$0.setActiveSettings$common_release(null);
    }

    private final void quitFusedLocationClientHandler() {
        HandlerThread handlerThread = this.fusedLocationClientHandlerThread;
        if (handlerThread == null) {
            return;
        }
        handlerThread.quitSafely();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: resolveSkipInvalidVersion$lambda-8, reason: not valid java name */
    public static final boolean m1798resolveSkipInvalidVersion$lambda8() {
        try {
            Context context = MapboxSDKCommon.INSTANCE.getContext();
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            Intrinsics.i(bundle, "context.packageManager.g…               ).metaData");
            return bundle.getBoolean(SKIP_IF_INVALID_VERSION_METADATA_KEY, false);
        } catch (Throwable unused) {
            Logger.e(BaseLiveTrackingClient.TAG, "Error while fetching metadata value com.mapbox.maps.location.gms.SKIP_IF_INVALID_VERSION");
            return false;
        }
    }

    private final void updateSettings(LocationRequest locationRequest) {
        HashMap map = new HashMap();
        map.put("interval", ValueUtilsKt.toValue(Long.valueOf(locationRequest.getInterval())));
        map.put(LiveTrackingClientSettings.MINIMUM_INTERVAL, ValueUtilsKt.toValue(Long.valueOf(locationRequest.getFastestInterval())));
        map.put(LiveTrackingClientSettings.MAXIMUM_INTERVAL, ValueUtilsKt.toValue(Long.valueOf(locationRequest.getMaxWaitTime())));
        int priority = locationRequest.getPriority();
        if (priority == 100) {
            map.put(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.HIGH));
        } else if (priority == 102) {
            map.put(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.MEDIUM));
        } else if (priority == 104) {
            map.put(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue("low"));
        } else if (priority == 105) {
            map.put(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.PASSIVE));
        }
        setActiveSettings$common_release(new Value((HashMap<String, Value>) map));
    }

    @Override // com.mapbox.common.location.BaseLiveTrackingClient
    @SuppressLint({"MissingPermission"})
    public synchronized void doStart(@Nullable Value settings, @NotNull final LocationClientStartStopCallback callback, @NotNull final BaseLiveTrackingClient.LifecycleMode mode) {
        Task<Void> taskRequestLocationUpdates;
        Task<Void> taskAddOnSuccessListener;
        try {
            Intrinsics.j(callback, "callback");
            Intrinsics.j(mode, "mode");
            Expected<LocationError, LocationRequest> locationRequest = LiveTrackingSettingsExtKt.toLocationRequest(settings);
            LocationError error = locationRequest.getError();
            if (error != null) {
                callback.run(error);
                return;
            }
            LocationRequest valueOrElse = locationRequest.getValueOrElse(new Expected.Transformer() { // from class: com.mapbox.common.location.g
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj) {
                    return GoogleLiveTrackingClient.m1793doStart$lambda1((LocationError) obj);
                }
            });
            Intrinsics.i(valueOrElse, "conversionResult.getValu…ocationRequest.create() }");
            LocationRequest locationRequest2 = valueOrElse;
            updateSettings(locationRequest2);
            int i7 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
            if (i7 == 1) {
                taskRequestLocationUpdates = this.fusedLocationProviderClient.requestLocationUpdates(locationRequest2, this.locationCallback, createFusedLocationClientHandler());
            } else {
                if (i7 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                taskRequestLocationUpdates = this.fusedLocationProviderClient.requestLocationUpdates(locationRequest2, getLocationUpdatePendingIntent());
            }
            if (taskRequestLocationUpdates != null && (taskAddOnSuccessListener = taskRequestLocationUpdates.addOnSuccessListener(new OnSuccessListener() { // from class: com.mapbox.common.location.h
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    GoogleLiveTrackingClient.m1794doStart$lambda2(this.f45005a, callback, (Void) obj);
                }
            })) != null) {
                taskAddOnSuccessListener.addOnFailureListener(new OnFailureListener() { // from class: com.mapbox.common.location.i
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        GoogleLiveTrackingClient.m1795doStart$lambda3(callback, this, mode, exc);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.mapbox.common.location.BaseLiveTrackingClient
    public synchronized void doStop(@NotNull final LocationClientStartStopCallback callback) {
        Task<Void> taskRemoveLocationUpdates;
        Task<Void> taskAddOnSuccessListener;
        try {
            Intrinsics.j(callback, "callback");
            int i7 = WhenMappings.$EnumSwitchMapping$0[getLifecycleMode().ordinal()];
            if (i7 == 1) {
                taskRemoveLocationUpdates = this.fusedLocationProviderClient.removeLocationUpdates(this.locationCallback);
            } else {
                if (i7 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                taskRemoveLocationUpdates = this.fusedLocationProviderClient.removeLocationUpdates(getLocationUpdatePendingIntent());
            }
            if (taskRemoveLocationUpdates != null && (taskAddOnSuccessListener = taskRemoveLocationUpdates.addOnSuccessListener(new OnSuccessListener() { // from class: com.mapbox.common.location.j
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    GoogleLiveTrackingClient.m1796doStop$lambda4(this.f45010a, callback, (Void) obj);
                }
            })) != null) {
                taskAddOnSuccessListener.addOnFailureListener(new OnFailureListener() { // from class: com.mapbox.common.location.k
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        GoogleLiveTrackingClient.m1797doStop$lambda5(this.f45012a, callback, exc);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.mapbox.common.location.BaseLiveTrackingClient
    @NotNull
    public List<Location> extractResult(@NotNull Intent intent) {
        Intrinsics.j(intent, "intent");
        LocationResult locationResultExtractResult = LocationResult.extractResult(intent);
        if (locationResultExtractResult == null) {
            return kotlin.collections.f.k();
        }
        List<android.location.Location> locations = locationResultExtractResult.getLocations();
        Intrinsics.i(locations, "locationResult.locations");
        List<android.location.Location> list = locations;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        for (android.location.Location location : list) {
            Intrinsics.i(location, "location");
            arrayList.add(LocationServiceUtilsKt.toCommonLocation(location));
        }
        return arrayList;
    }

    @Override // com.mapbox.common.location.LiveTrackingClient
    @NotNull
    public String getName() {
        return LiveTrackingClients.PLAY_SERVICES_LOCATION;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.mapbox.common.location.GoogleLiveTrackingClient$locationCallback$1] */
    public GoogleLiveTrackingClient(@NotNull Context context, @NotNull BaseLiveTrackingClient.LifecycleMode lifecycleMode) {
        super(context, lifecycleMode);
        Intrinsics.j(context, "context");
        Intrinsics.j(lifecycleMode, "lifecycleMode");
        this.locationCallback = new LocationCallback() { // from class: com.mapbox.common.location.GoogleLiveTrackingClient$locationCallback$1
            @Override // com.google.android.gms.location.LocationCallback
            public void onLocationResult(@NotNull LocationResult result) {
                Intrinsics.j(result, "result");
                if (this.this$0.getState() == LiveTrackingState.STARTED) {
                    GoogleLiveTrackingClient googleLiveTrackingClient = this.this$0;
                    List<android.location.Location> locations = result.getLocations();
                    Intrinsics.i(locations, "result.locations");
                    List<android.location.Location> list = locations;
                    ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                    for (android.location.Location it : list) {
                        Intrinsics.i(it, "it");
                        arrayList.add(LocationServiceUtilsKt.toCommonLocation(it));
                    }
                    googleLiveTrackingClient.notifyLocationUpdate$common_release(CollectionsKt___CollectionsKt.S0(arrayList));
                }
            }
        };
        this.fusedLocationProviderClient = new ProxyGoogleFusedLocationProviderClient(context);
        setSupportedSettings$common_release(new Value((HashMap<String, Value>) t.k(TuplesKt.a(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue((List<? extends Value>) kotlin.collections.f.g(ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.EXTRA_HIGH), ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.HIGH), ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.MEDIUM), ValueUtilsKt.toValue("low"), ValueUtilsKt.toValue(LiveTrackingClientAccuracyCategory.PASSIVE)))), TuplesKt.a("interval", Value.nullValue()), TuplesKt.a(LiveTrackingClientSettings.MINIMUM_INTERVAL, Value.nullValue()), TuplesKt.a(LiveTrackingClientSettings.MAXIMUM_INTERVAL, Value.nullValue()), TuplesKt.a(LiveTrackingClientSettings.MINIMUM_DISPLACEMENT, Value.nullValue()))));
    }
}
