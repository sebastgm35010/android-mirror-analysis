package com.mapbox.navigation.core.trip.session;

import android.annotation.SuppressLint;
import android.location.Location;
import android.os.Looper;
import android.os.SystemClock;
import com.mapbox.android.core.location.LocationEngineCallback;
import com.mapbox.android.core.location.LocationEngineResult;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.core.replay.MapboxReplayer;
import com.mapbox.navigation.core.replay.ReplayLocationEngine;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n*\u0001\u0010\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0018H\u0002J$\u0010 \u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0005H\u0007J\u0006\u0010!\u001a\u00020\u0019R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine;", "", "navigationOptions", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "replayLocationEngineProvider", "Lkotlin/Function1;", "Lcom/mapbox/navigation/core/replay/MapboxReplayer;", "Lcom/mapbox/navigation/core/replay/ReplayLocationEngine;", "(Lcom/mapbox/navigation/base/options/NavigationOptions;Lkotlin/jvm/functions/Function1;)V", "activeLocationEngine", "Lcom/mapbox/navigation/core/trip/session/CancellableLocationEngine;", "<set-?>", "", "isReplayEnabled", "()Z", "locationEngineCallback", "com/mapbox/navigation/core/trip/session/TripSessionLocationEngine$locationEngineCallback$1", "Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine$locationEngineCallback$1;", "mapboxReplayer", "getMapboxReplayer", "()Lcom/mapbox/navigation/core/replay/MapboxReplayer;", "mapboxReplayer$delegate", "Lkotlin/Lazy;", "onRawLocationUpdate", "Landroid/location/Location;", "", "replayLocationEngine", "getReplayLocationEngine", "()Lcom/mapbox/navigation/core/replay/ReplayLocationEngine;", "replayLocationEngine$delegate", "logIfLocationIsNotFreshEnough", EasyDriveProp.LOC, "startLocationUpdates", "stopLocationUpdates", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TripSessionLocationEngine {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final int DELAYED_LOCATION_WARNING_THRESHOLD_MS = 500;

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "TripSessionLocationEngine";

    @Nullable
    private CancellableLocationEngine activeLocationEngine;
    private boolean isReplayEnabled;

    @NotNull
    private final TripSessionLocationEngine$locationEngineCallback$1 locationEngineCallback;

    /* JADX INFO: renamed from: mapboxReplayer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapboxReplayer;

    @NotNull
    private final NavigationOptions navigationOptions;

    @NotNull
    private Function1<? super Location, Unit> onRawLocationUpdate;

    /* JADX INFO: renamed from: replayLocationEngine$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy replayLocationEngine;

    @NotNull
    private final Function1<MapboxReplayer, ReplayLocationEngine> replayLocationEngineProvider;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/TripSessionLocationEngine$Companion;", "", "()V", "DELAYED_LOCATION_WARNING_THRESHOLD_MS", "", "LOG_CATEGORY", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.mapbox.navigation.core.trip.session.TripSessionLocationEngine$locationEngineCallback$1] */
    public TripSessionLocationEngine(@NotNull NavigationOptions navigationOptions, @NotNull Function1<? super MapboxReplayer, ReplayLocationEngine> replayLocationEngineProvider) {
        Intrinsics.j(navigationOptions, "navigationOptions");
        Intrinsics.j(replayLocationEngineProvider, "replayLocationEngineProvider");
        this.navigationOptions = navigationOptions;
        this.replayLocationEngineProvider = replayLocationEngineProvider;
        this.mapboxReplayer = LazyKt__LazyJVMKt.b(new Function0<MapboxReplayer>() { // from class: com.mapbox.navigation.core.trip.session.TripSessionLocationEngine$mapboxReplayer$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MapboxReplayer invoke() {
                return new MapboxReplayer();
            }
        });
        this.replayLocationEngine = LazyKt__LazyJVMKt.b(new Function0<ReplayLocationEngine>() { // from class: com.mapbox.navigation.core.trip.session.TripSessionLocationEngine$replayLocationEngine$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ReplayLocationEngine invoke() {
                return (ReplayLocationEngine) this.this$0.replayLocationEngineProvider.invoke(this.this$0.getMapboxReplayer());
            }
        });
        this.onRawLocationUpdate = new Function1<Location, Unit>() { // from class: com.mapbox.navigation.core.trip.session.TripSessionLocationEngine$onRawLocationUpdate$1
            public final void invoke(@NotNull Location it) {
                Intrinsics.j(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Location) obj);
                return Unit.f48771a;
            }
        };
        this.locationEngineCallback = new LocationEngineCallback<LocationEngineResult>() { // from class: com.mapbox.navigation.core.trip.session.TripSessionLocationEngine$locationEngineCallback$1
            @Override // com.mapbox.android.core.location.LocationEngineCallback
            public void onFailure(@NotNull Exception exception) {
                Intrinsics.j(exception, "exception");
                LoggerProviderKt.logD(Intrinsics.s("location on failure exception=", exception), "TripSessionLocationEngine");
            }

            @Override // com.mapbox.android.core.location.LocationEngineCallback
            public void onSuccess(@Nullable LocationEngineResult result) {
                List<Location> locations;
                Location location;
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
                    LoggerProviderKt.logD(Intrinsics.s("successful location engine callback ", result), "TripSessionLocationEngine");
                }
                if (result == null || (locations = result.getLocations()) == null || (location = (Location) CollectionsKt___CollectionsKt.t0(locations)) == null) {
                    return;
                }
                TripSessionLocationEngine tripSessionLocationEngine = this.this$0;
                tripSessionLocationEngine.logIfLocationIsNotFreshEnough(location);
                tripSessionLocationEngine.onRawLocationUpdate.invoke(location);
            }
        };
    }

    private final ReplayLocationEngine getReplayLocationEngine() {
        return (ReplayLocationEngine) this.replayLocationEngine.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logIfLocationIsNotFreshEnough(Location location) {
        long jConvert = TimeUnit.MILLISECONDS.convert(SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos(), TimeUnit.NANOSECONDS);
        if (jConvert > 500) {
            LoggerProviderKt.logW("Got an obsolete location: age = " + jConvert + " ms", LOG_CATEGORY);
        }
    }

    @NotNull
    public final MapboxReplayer getMapboxReplayer() {
        return (MapboxReplayer) this.mapboxReplayer.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: renamed from: isReplayEnabled, reason: from getter */
    public final boolean getIsReplayEnabled() {
        return this.isReplayEnabled;
    }

    @SuppressLint({"MissingPermission"})
    public final void startLocationUpdates(boolean isReplayEnabled, @NotNull Function1<? super Location, Unit> onRawLocationUpdate) {
        Intrinsics.j(onRawLocationUpdate, "onRawLocationUpdate");
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.DEBUG)) {
            StringBuilder sb = new StringBuilder();
            sb.append("starting location updates for ");
            sb.append(isReplayEnabled ? "replay " : "");
            sb.append("location engine");
            LoggerProviderKt.logD(sb.toString(), LOG_CATEGORY);
        }
        stopLocationUpdates();
        this.onRawLocationUpdate = onRawLocationUpdate;
        CancellableLocationEngine cancellableLocationEngine = new CancellableLocationEngine(isReplayEnabled ? getReplayLocationEngine() : this.navigationOptions.getLocationEngine());
        this.activeLocationEngine = cancellableLocationEngine;
        this.isReplayEnabled = isReplayEnabled;
        cancellableLocationEngine.requestLocationUpdates(this.navigationOptions.getLocationEngineRequest(), this.locationEngineCallback, Looper.getMainLooper());
        CancellableLocationEngine cancellableLocationEngine2 = this.activeLocationEngine;
        if (cancellableLocationEngine2 == null) {
            return;
        }
        cancellableLocationEngine2.getLastLocation(this.locationEngineCallback);
    }

    public final void stopLocationUpdates() {
        if (this.isReplayEnabled) {
            getReplayLocationEngine().cleanUpLastLocation$libnavigation_core_release();
        }
        this.isReplayEnabled = false;
        this.onRawLocationUpdate = new Function1<Location, Unit>() { // from class: com.mapbox.navigation.core.trip.session.TripSessionLocationEngine.stopLocationUpdates.1
            public final void invoke(@NotNull Location it) {
                Intrinsics.j(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Location) obj);
                return Unit.f48771a;
            }
        };
        CancellableLocationEngine cancellableLocationEngine = this.activeLocationEngine;
        if (cancellableLocationEngine != null) {
            cancellableLocationEngine.cancelLastLocationTask(this.locationEngineCallback);
            cancellableLocationEngine.removeLocationUpdates(this.locationEngineCallback);
        }
        this.activeLocationEngine = null;
    }

    public /* synthetic */ TripSessionLocationEngine(NavigationOptions navigationOptions, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(navigationOptions, (i7 & 2) != 0 ? new Function1<MapboxReplayer, ReplayLocationEngine>() { // from class: com.mapbox.navigation.core.trip.session.TripSessionLocationEngine.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ReplayLocationEngine invoke(@NotNull MapboxReplayer it) {
                Intrinsics.j(it, "it");
                return new ReplayLocationEngine(it);
            }
        } : function1);
    }
}
