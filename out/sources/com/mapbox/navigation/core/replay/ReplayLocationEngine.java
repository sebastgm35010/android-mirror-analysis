package com.mapbox.navigation.core.replay;

import android.app.PendingIntent;
import android.os.Looper;
import androidx.annotation.UiThread;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.android.core.location.LocationEngineCallback;
import com.mapbox.android.core.location.LocationEngineRequest;
import com.mapbox.android.core.location.LocationEngineResult;
import com.mapbox.navigation.core.replay.history.ReplayEventBase;
import com.mapbox.navigation.core.replay.history.ReplayEventLocationMapperKt;
import com.mapbox.navigation.core.replay.history.ReplayEventUpdateLocation;
import com.mapbox.navigation.core.replay.history.ReplayEventsObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\u001a\u0010\u0010\u001a\u00020\u000e2\u0010\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\nH\u0016J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0012\u001a\u00020\u000e2\u0010\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\nH\u0016J\u0016\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001a\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J,\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\u0010\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u001e\u0010\u0006\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/core/replay/ReplayLocationEngine;", "Lcom/mapbox/android/core/location/LocationEngine;", "Lcom/mapbox/navigation/core/replay/history/ReplayEventsObserver;", "mapboxReplayer", "Lcom/mapbox/navigation/core/replay/MapboxReplayer;", "(Lcom/mapbox/navigation/core/replay/MapboxReplayer;)V", "lastLocationCallbacks", "", "Lcom/mapbox/android/core/location/LocationEngineCallback;", "Lcom/mapbox/android/core/location/LocationEngineResult;", "Lcom/mapbox/navigation/core/replay/EngineCallback;", "lastLocationEngineResult", "registeredCallbacks", "cleanUpLastLocation", "", "cleanUpLastLocation$libnavigation_core_release", "getLastLocation", "callback", "removeLocationUpdates", BaseGmsClient.KEY_PENDING_INTENT, "Landroid/app/PendingIntent;", "replayEvents", "", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "replayLocation", NotificationCompat.CATEGORY_EVENT, "Lcom/mapbox/navigation/core/replay/history/ReplayEventUpdateLocation;", "requestLocationUpdates", "request", "Lcom/mapbox/android/core/location/LocationEngineRequest;", "looper", "Landroid/os/Looper;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class ReplayLocationEngine implements LocationEngine, ReplayEventsObserver {

    @NotNull
    private final List<LocationEngineCallback<LocationEngineResult>> lastLocationCallbacks;

    @Nullable
    private LocationEngineResult lastLocationEngineResult;

    @NotNull
    private final MapboxReplayer mapboxReplayer;

    @NotNull
    private final List<LocationEngineCallback<LocationEngineResult>> registeredCallbacks;

    public ReplayLocationEngine(@NotNull MapboxReplayer mapboxReplayer) {
        Intrinsics.j(mapboxReplayer, "mapboxReplayer");
        this.mapboxReplayer = mapboxReplayer;
        this.registeredCallbacks = new CopyOnWriteArrayList();
        this.lastLocationCallbacks = new ArrayList();
        mapboxReplayer.registerObserver(this);
    }

    private final void replayLocation(ReplayEventUpdateLocation event) {
        LocationEngineResult locationEngineResultCreate = LocationEngineResult.create(ReplayEventLocationMapperKt.mapToLocation$default(event.getLocation(), this.mapboxReplayer.eventRealtimeOffset(event.getEventTimestamp()), 0L, 0L, 6, null));
        Intrinsics.i(locationEngineResultCreate, "create(location)");
        this.lastLocationEngineResult = locationEngineResultCreate;
        Iterator<T> it = this.registeredCallbacks.iterator();
        while (it.hasNext()) {
            ((LocationEngineCallback) it.next()).onSuccess(locationEngineResultCreate);
        }
        Iterator<T> it2 = this.lastLocationCallbacks.iterator();
        while (it2.hasNext()) {
            ((LocationEngineCallback) it2.next()).onSuccess(locationEngineResultCreate);
        }
        this.lastLocationCallbacks.clear();
    }

    public final void cleanUpLastLocation$libnavigation_core_release() {
        this.lastLocationEngineResult = null;
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void getLastLocation(@NotNull LocationEngineCallback<LocationEngineResult> callback) {
        Intrinsics.j(callback, "callback");
        LocationEngineResult locationEngineResult = this.lastLocationEngineResult;
        if (locationEngineResult != null) {
            callback.onSuccess(locationEngineResult);
        } else {
            this.lastLocationCallbacks.add(callback);
        }
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void removeLocationUpdates(@NotNull LocationEngineCallback<LocationEngineResult> callback) {
        Intrinsics.j(callback, "callback");
        this.registeredCallbacks.remove(callback);
    }

    @Override // com.mapbox.navigation.core.replay.history.ReplayEventsObserver
    public void replayEvents(@NotNull List<? extends ReplayEventBase> replayEvents) {
        Intrinsics.j(replayEvents, "replayEvents");
        for (ReplayEventBase replayEventBase : replayEvents) {
            if (replayEventBase instanceof ReplayEventUpdateLocation) {
                replayLocation((ReplayEventUpdateLocation) replayEventBase);
            }
        }
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void requestLocationUpdates(@NotNull LocationEngineRequest request, @NotNull LocationEngineCallback<LocationEngineResult> callback, @Nullable Looper looper) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        this.registeredCallbacks.add(callback);
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void removeLocationUpdates(@Nullable PendingIntent pendingIntent) {
        throw new UnsupportedOperationException("removeLocationUpdates with intents is unsupported");
    }

    @Override // com.mapbox.android.core.location.LocationEngine
    public void requestLocationUpdates(@NotNull LocationEngineRequest request, @Nullable PendingIntent pendingIntent) {
        Intrinsics.j(request, "request");
        throw new UnsupportedOperationException("requestLocationUpdates with intents is unsupported");
    }
}
