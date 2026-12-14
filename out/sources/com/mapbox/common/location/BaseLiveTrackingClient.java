package com.mapbox.common.location;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.core.os.BuildCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b&\u0018\u0000 ;2\u00020\u0001:\u0002;<B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\"\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005H&J\u0010\u0010(\u001a\u00020#2\u0006\u0010%\u001a\u00020&H&J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010,\u001a\u00020-H&J\b\u0010.\u001a\u00020#H\u0016J\n\u0010/\u001a\u0004\u0018\u00010\bH\u0016J\b\u00100\u001a\u00020\u001eH\u0016J\u001b\u00101\u001a\u00020#2\f\u00102\u001a\b\u0012\u0004\u0012\u00020+0*H\u0000¢\u0006\u0002\b3J\u0010\u00104\u001a\u00020#2\u0006\u00105\u001a\u00020\u0019H\u0016J\u001a\u00106\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010%\u001a\u00020&H\u0017J\u0010\u00107\u001a\u00020#2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u00108\u001a\u00020#2\u0006\u00105\u001a\u00020\u0019H\u0016J\u0010\u00109\u001a\u00020#2\u0006\u0010:\u001a\u00020\u001eH\u0004R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0011\u001a\u00020\u00128DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\f¨\u0006="}, d2 = {"Lcom/mapbox/common/location/BaseLiveTrackingClient;", "Lcom/mapbox/common/location/LiveTrackingClient;", "context", "Landroid/content/Context;", "lifecycleMode", "Lcom/mapbox/common/location/BaseLiveTrackingClient$LifecycleMode;", "(Landroid/content/Context;Lcom/mapbox/common/location/BaseLiveTrackingClient$LifecycleMode;)V", "activeSettings", "Lcom/mapbox/bindgen/Value;", "getActiveSettings$common_release", "()Lcom/mapbox/bindgen/Value;", "setActiveSettings$common_release", "(Lcom/mapbox/bindgen/Value;)V", "getContext", "()Landroid/content/Context;", "getLifecycleMode", "()Lcom/mapbox/common/location/BaseLiveTrackingClient$LifecycleMode;", "locationUpdatePendingIntent", "Landroid/app/PendingIntent;", "getLocationUpdatePendingIntent", "()Landroid/app/PendingIntent;", "locationUpdatePendingIntent$delegate", "Lkotlin/Lazy;", "observers", "Ljava/util/HashMap;", "Lcom/mapbox/common/location/LiveTrackingClientObserver;", "Landroid/os/Handler;", "getObservers", "()Ljava/util/HashMap;", "state", "Lcom/mapbox/common/location/LiveTrackingState;", "supportedSettings", "getSupportedSettings$common_release", "setSupportedSettings$common_release", "doStart", "", "settings", "callback", "Lcom/mapbox/common/location/LocationClientStartStopCallback;", "mode", "doStop", "extractResult", "", "Lcom/mapbox/common/location/Location;", "intent", "Landroid/content/Intent;", "flush", "getActiveSettings", "getState", "notifyLocationUpdate", com.umeng.analytics.pro.f.B, "notifyLocationUpdate$common_release", "registerObserver", "observer", TtmlNode.START, "stop", "unregisterObserver", "updateStateAndNotify", "newState", "Companion", "LifecycleMode", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BaseLiveTrackingClient implements LiveTrackingClient {

    @NotNull
    public static final String TAG = "LiveTrackingClient";

    @Nullable
    private Value activeSettings;

    @NotNull
    private final Context context;

    @NotNull
    private final LifecycleMode lifecycleMode;

    /* JADX INFO: renamed from: locationUpdatePendingIntent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy locationUpdatePendingIntent;

    @NotNull
    private final HashMap<LiveTrackingClientObserver, Handler> observers;

    @NotNull
    private LiveTrackingState state;

    @Nullable
    private Value supportedSettings;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/common/location/BaseLiveTrackingClient$LifecycleMode;", "", "(Ljava/lang/String;I)V", "Foreground", "Background", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum LifecycleMode {
        Foreground,
        Background
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LiveTrackingState.values().length];
            iArr[LiveTrackingState.STARTING.ordinal()] = 1;
            iArr[LiveTrackingState.STARTED.ordinal()] = 2;
            iArr[LiveTrackingState.STOPPED.ordinal()] = 3;
            iArr[LiveTrackingState.STOPPING.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BaseLiveTrackingClient(@NotNull Context context, @NotNull LifecycleMode lifecycleMode) {
        Intrinsics.j(context, "context");
        Intrinsics.j(lifecycleMode, "lifecycleMode");
        this.context = context;
        this.lifecycleMode = lifecycleMode;
        this.observers = new HashMap<>();
        this.state = LiveTrackingState.STOPPED;
        this.locationUpdatePendingIntent = LazyKt__LazyJVMKt.b(new Function0<PendingIntent>() { // from class: com.mapbox.common.location.BaseLiveTrackingClient$locationUpdatePendingIntent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final PendingIntent invoke() {
                Intent intent = new Intent(this.this$0.getContext(), (Class<?>) LocationUpdatesReceiver.class);
                intent.setAction(LocationUpdatesReceiver.ACTION_PROCESS_LOCATION_UPDATES);
                return PendingIntent.getBroadcast(this.this$0.getContext(), 0, intent, BuildCompat.isAtLeastS() ? 167772160 : 134217728);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyLocationUpdate$lambda-15$lambda-13$lambda-12, reason: not valid java name */
    public static final void m1789notifyLocationUpdate$lambda15$lambda13$lambda12(Map.Entry observer, Expected locationUpdate) {
        Intrinsics.j(observer, "$observer");
        Intrinsics.j(locationUpdate, "$locationUpdate");
        ((LiveTrackingClientObserver) observer.getKey()).onLocationUpdateReceived(locationUpdate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: start$lambda-2$lambda-1, reason: not valid java name */
    public static final void m1790start$lambda2$lambda1(LocationError locationError) {
        if (locationError == null) {
            Logger.e(TAG, "Live tracking client was stopped");
        } else {
            Logger.e(TAG, Intrinsics.s("Failed to stop live tracking client: ", locationError.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unregisterObserver$lambda-7, reason: not valid java name */
    public static final void m1791unregisterObserver$lambda7(LocationError locationError) {
        if (locationError != null) {
            Logger.w(TAG, Intrinsics.s("Unable to stop LiveTrackingClient: ", locationError.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateStateAndNotify$lambda-11$lambda-9$lambda-8, reason: not valid java name */
    public static final void m1792updateStateAndNotify$lambda11$lambda9$lambda8(Map.Entry observer, LiveTrackingState newState) {
        Intrinsics.j(observer, "$observer");
        Intrinsics.j(newState, "$newState");
        ((LiveTrackingClientObserver) observer.getKey()).onLiveTrackingStateChanged(newState, null);
    }

    public abstract void doStart(@Nullable Value settings, @NotNull LocationClientStartStopCallback callback, @NotNull LifecycleMode mode);

    public abstract void doStop(@NotNull LocationClientStartStopCallback callback);

    @NotNull
    public abstract List<Location> extractResult(@NotNull Intent intent);

    @Override // com.mapbox.common.location.LiveTrackingClient
    public void flush() {
    }

    @Override // com.mapbox.common.location.LiveTrackingClient
    @Nullable
    public Value getActiveSettings() {
        return this.activeSettings;
    }

    @Nullable
    public final Value getActiveSettings$common_release() {
        return this.activeSettings;
    }

    @NotNull
    protected final Context getContext() {
        return this.context;
    }

    @NotNull
    protected final LifecycleMode getLifecycleMode() {
        return this.lifecycleMode;
    }

    @NotNull
    protected final PendingIntent getLocationUpdatePendingIntent() {
        Object obj = this.locationUpdatePendingIntent.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
        Intrinsics.i(obj, "<get-locationUpdatePendingIntent>(...)");
        return (PendingIntent) obj;
    }

    @NotNull
    protected final HashMap<LiveTrackingClientObserver, Handler> getObservers() {
        return this.observers;
    }

    @Override // com.mapbox.common.location.LiveTrackingClient
    @NotNull
    public synchronized LiveTrackingState getState() {
        return this.state;
    }

    @Nullable
    /* JADX INFO: renamed from: getSupportedSettings$common_release, reason: from getter */
    public final Value getSupportedSettings() {
        return this.supportedSettings;
    }

    public final synchronized void notifyLocationUpdate$common_release(@NotNull List<? extends Location> locations) {
        Intrinsics.j(locations, "locations");
        updateStateAndNotify(LiveTrackingState.STARTED);
        final Expected<LocationError, List<Location>> expectedCreateValue = ExpectedFactory.createValue(locations);
        Intrinsics.i(expectedCreateValue, "createValue(locations)");
        for (final Map.Entry<LiveTrackingClientObserver, Handler> entry : this.observers.entrySet()) {
            Handler value = entry.getValue();
            if ((value == null ? null : Boolean.valueOf(value.post(new Runnable() { // from class: com.mapbox.common.location.d
                @Override // java.lang.Runnable
                public final void run() {
                    BaseLiveTrackingClient.m1789notifyLocationUpdate$lambda15$lambda13$lambda12(entry, expectedCreateValue);
                }
            }))) == null) {
                entry.getKey().onLocationUpdateReceived(expectedCreateValue);
            }
        }
    }

    @Override // com.mapbox.common.location.LiveTrackingClient
    public synchronized void registerObserver(@NotNull LiveTrackingClientObserver observer) {
        Unit unit;
        Intrinsics.j(observer, "observer");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            unit = null;
        } else {
            getObservers().put(observer, new Handler(looperMyLooper));
            unit = Unit.f48771a;
        }
        if (unit == null) {
            getObservers().put(observer, null);
        }
    }

    public final void setActiveSettings$common_release(@Nullable Value value) {
        this.activeSettings = value;
    }

    public final void setSupportedSettings$common_release(@Nullable Value value) {
        this.supportedSettings = value;
    }

    @Override // com.mapbox.common.location.LiveTrackingClient
    @CallSuper
    public void start(@Nullable Value settings, @NotNull LocationClientStartStopCallback callback) {
        Object objB;
        LocationError locationError;
        Intrinsics.j(callback, "callback");
        try {
            Result.Companion companion = Result.INSTANCE;
            LiveTrackingState state = getState();
            int i7 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
            if (i7 == 1 || i7 == 2) {
                Logger.w(TAG, Intrinsics.s("Skipping request to start: state == ", state));
                callback.run(null);
            } else if (i7 == 3 || i7 == 4) {
                updateStateAndNotify(LiveTrackingState.STARTING);
                doStart(settings, callback, getLifecycleMode());
            }
            objB = Result.b(Unit.f48771a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thD = Result.d(objB);
        if (thD != null) {
            Logger.e(TAG, "Failed to start: " + thD + ". Stopping the live tracking client...");
            stop(new LocationClientStartStopCallback() { // from class: com.mapbox.common.location.e
                @Override // com.mapbox.common.location.LocationClientStartStopCallback
                public final void run(LocationError locationError2) {
                    BaseLiveTrackingClient.m1790start$lambda2$lambda1(locationError2);
                }
            });
            if (thD instanceof SecurityException) {
                LocationErrorCode locationErrorCode = LocationErrorCode.ACCESS_DENIED;
                String message = thD.getMessage();
                if (message == null) {
                    message = "not authorized to access location";
                }
                locationError = new LocationError(locationErrorCode, message);
            } else {
                LocationErrorCode locationErrorCode2 = LocationErrorCode.UNKNOWN;
                String message2 = thD.getMessage();
                if (message2 == null) {
                    message2 = "unknown error";
                }
                locationError = new LocationError(locationErrorCode2, message2);
            }
            callback.run(locationError);
        }
    }

    @Override // com.mapbox.common.location.LiveTrackingClient
    public synchronized void stop(@NotNull LocationClientStartStopCallback callback) {
        Object objB;
        try {
            Intrinsics.j(callback, "callback");
            try {
                Result.Companion companion = Result.INSTANCE;
                LiveTrackingState state = getState();
                int i7 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
                if (i7 == 1 || i7 == 2) {
                    updateStateAndNotify(LiveTrackingState.STOPPING);
                    doStop(callback);
                } else if (i7 == 3 || i7 == 4) {
                    Logger.w(TAG, Intrinsics.s("Skipping request to stop: state == ", state));
                    callback.run(null);
                }
                objB = Result.b(Unit.f48771a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objB = Result.b(ResultKt.a(th));
            }
            Throwable thD = Result.d(objB);
            if (thD != null) {
                Logger.e(TAG, Intrinsics.s("Failed to stop: ", thD));
                LocationErrorCode locationErrorCode = LocationErrorCode.UNKNOWN;
                String message = thD.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                callback.run(new LocationError(locationErrorCode, message));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.mapbox.common.location.LiveTrackingClient
    public synchronized void unregisterObserver(@NotNull LiveTrackingClientObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.remove(observer);
        if (this.observers.isEmpty()) {
            stop(new LocationClientStartStopCallback() { // from class: com.mapbox.common.location.c
                @Override // com.mapbox.common.location.LocationClientStartStopCallback
                public final void run(LocationError locationError) {
                    BaseLiveTrackingClient.m1791unregisterObserver$lambda7(locationError);
                }
            });
        }
    }

    protected final synchronized void updateStateAndNotify(@NotNull final LiveTrackingState newState) {
        Intrinsics.j(newState, "newState");
        if (this.state == newState) {
            return;
        }
        this.state = newState;
        for (final Map.Entry<LiveTrackingClientObserver, Handler> entry : this.observers.entrySet()) {
            Handler value = entry.getValue();
            if ((value == null ? null : Boolean.valueOf(value.post(new Runnable() { // from class: com.mapbox.common.location.b
                @Override // java.lang.Runnable
                public final void run() {
                    BaseLiveTrackingClient.m1792updateStateAndNotify$lambda11$lambda9$lambda8(entry, newState);
                }
            }))) == null) {
                entry.getKey().onLiveTrackingStateChanged(newState, null);
            }
        }
    }
}
