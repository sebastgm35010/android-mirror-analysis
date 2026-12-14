package com.mapbox.navigation.core.replay;

import android.content.Context;
import android.location.Location;
import androidx.annotation.RequiresPermission;
import androidx.annotation.UiThread;
import com.mapbox.android.core.location.LocationEngineCallback;
import com.mapbox.android.core.location.LocationEngineProvider;
import com.mapbox.android.core.location.LocationEngineResult;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.core.replay.history.ReplayEventBase;
import com.mapbox.navigation.core.replay.history.ReplayEventSimulator;
import com.mapbox.navigation.core.replay.history.ReplayEventUpdateLocation;
import com.mapbox.navigation.core.replay.history.ReplayEvents;
import com.mapbox.navigation.core.replay.history.ReplayEventsObserver;
import com.mapbox.navigation.core.replay.route.ReplayRouteMapper;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\u000bH\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\u000bJ\r\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\u0006\u0010\u0016\u001a\u00020\u000bJ\u0006\u0010\u0017\u001a\u00020\u000bJ\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000eJ\u0014\u0010\u001a\u001a\u00020\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0018\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u000eH\u0007J\u000e\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\tJ\u000e\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u001dJ\u000e\u0010#\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000eJ\u0006\u0010&\u001a\u00020\u000bJ\u000e\u0010'\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\tJ\u0006\u0010(\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mapbox/navigation/core/replay/MapboxReplayer;", "", "()V", "replayEventSimulator", "Lcom/mapbox/navigation/core/replay/history/ReplayEventSimulator;", "replayEvents", "Lcom/mapbox/navigation/core/replay/history/ReplayEvents;", "replayEventsObservers", "", "Lcom/mapbox/navigation/core/replay/history/ReplayEventsObserver;", "clearEvents", "", "clearPlayedEvents", "durationSeconds", "", "eventRealtimeOffset", "eventTimestamp", "eventSeconds", "finish", "isPlaying", "", "isPlaying$libnavigation_core_release", "play", "playFirstLocation", "playbackSpeed", "scale", "pushEvents", f.ax, "", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "pushRealLocation", "context", "Landroid/content/Context;", "registerObserver", "observer", "seekTo", "replayEvent", "replayTime", "stop", "unregisterObserver", "unregisterObservers", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxReplayer {

    @NotNull
    private final ReplayEventSimulator replayEventSimulator;

    @NotNull
    private final ReplayEvents replayEvents;

    @NotNull
    private final Set<ReplayEventsObserver> replayEventsObservers;

    public MapboxReplayer() {
        ReplayEvents replayEvents = new ReplayEvents(new ArrayList());
        this.replayEvents = replayEvents;
        this.replayEventSimulator = new ReplayEventSimulator(replayEvents);
        this.replayEventsObservers = new LinkedHashSet();
    }

    public final void clearEvents() {
        this.replayEventSimulator.stopAndClearEvents();
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void clearPlayedEvents() {
        this.replayEventSimulator.clearPlayedEvents();
    }

    public final double durationSeconds() {
        ReplayEventBase replayEventBase = (ReplayEventBase) CollectionsKt___CollectionsKt.i0(this.replayEvents.getEvents());
        if (replayEventBase == null) {
            return 0.0d;
        }
        return ((ReplayEventBase) CollectionsKt___CollectionsKt.r0(this.replayEvents.getEvents())).getEventTimestamp() - replayEventBase.getEventTimestamp();
    }

    public final double eventRealtimeOffset(double eventTimestamp) {
        return this.replayEventSimulator.eventRealtimeOffset(eventTimestamp);
    }

    public final double eventSeconds(double eventTimestamp) {
        ReplayEventBase replayEventBase = (ReplayEventBase) CollectionsKt___CollectionsKt.i0(this.replayEvents.getEvents());
        if (replayEventBase == null) {
            return 0.0d;
        }
        return eventTimestamp - replayEventBase.getEventTimestamp();
    }

    public final void finish() {
        stop();
        unregisterObservers();
        clearEvents();
    }

    public final boolean isPlaying$libnavigation_core_release() {
        return this.replayEventSimulator.isPlaying();
    }

    public final void play() {
        this.replayEventSimulator.launchSimulator(new Function1<List<? extends ReplayEventBase>, Unit>() { // from class: com.mapbox.navigation.core.replay.MapboxReplayer.play.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends ReplayEventBase>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull List<? extends ReplayEventBase> replayEvents) {
                Intrinsics.j(replayEvents, "replayEvents");
                Iterator it = MapboxReplayer.this.replayEventsObservers.iterator();
                while (it.hasNext()) {
                    ((ReplayEventsObserver) it.next()).replayEvents(replayEvents);
                }
            }
        });
    }

    public final void playFirstLocation() {
        Iterator<ReplayEventBase> it = this.replayEvents.getEvents().iterator();
        int i7 = 0;
        while (true) {
            if (!it.hasNext()) {
                i7 = -1;
                break;
            } else if (it.next() instanceof ReplayEventUpdateLocation) {
                break;
            } else {
                i7++;
            }
        }
        ReplayEventBase replayEventBase = (ReplayEventBase) CollectionsKt___CollectionsKt.j0(this.replayEvents.getEvents(), i7);
        if (replayEventBase == null) {
            return;
        }
        seekTo(replayEventBase);
        List<? extends ReplayEventBase> replayEvents = Collections.singletonList(replayEventBase);
        for (ReplayEventsObserver replayEventsObserver : this.replayEventsObservers) {
            Intrinsics.i(replayEvents, "replayEvents");
            replayEventsObserver.replayEvents(replayEvents);
        }
    }

    public final void playbackSpeed(double scale) {
        if (!(scale >= 0.0d)) {
            throw new IllegalStateException(Intrinsics.s("Negative playback is not supported: ", Double.valueOf(scale)).toString());
        }
        this.replayEventSimulator.playbackSpeed(scale);
    }

    @NotNull
    public final MapboxReplayer pushEvents(@NotNull List<? extends ReplayEventBase> events) {
        Intrinsics.j(events, "events");
        this.replayEventSimulator.pushEvents(events);
        return this;
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final void pushRealLocation(@NotNull Context context, final double eventTimestamp) {
        Intrinsics.j(context, "context");
        LocationEngineProvider.getBestLocationEngine(context.getApplicationContext()).getLastLocation(new LocationEngineCallback<LocationEngineResult>() { // from class: com.mapbox.navigation.core.replay.MapboxReplayer.pushRealLocation.1
            @Override // com.mapbox.android.core.location.LocationEngineCallback
            public void onFailure(@NotNull Exception exception) {
                Intrinsics.j(exception, "exception");
            }

            @Override // com.mapbox.android.core.location.LocationEngineCallback
            public void onSuccess(@Nullable LocationEngineResult result) {
                Location lastLocation;
                if (result == null || (lastLocation = result.getLastLocation()) == null) {
                    return;
                }
                double d7 = eventTimestamp;
                MapboxReplayer mapboxReplayer = this;
                List<? extends ReplayEventBase> listSingletonList = Collections.singletonList(ReplayRouteMapper.INSTANCE.mapToUpdateLocation(d7, lastLocation));
                Intrinsics.i(listSingletonList, "singletonList(event)");
                mapboxReplayer.pushEvents(listSingletonList);
            }
        });
    }

    public final void registerObserver(@NotNull ReplayEventsObserver observer) {
        Intrinsics.j(observer, "observer");
        this.replayEventsObservers.add(observer);
    }

    public final void seekTo(double replayTime) {
        ReplayEventBase replayEventBase = (ReplayEventBase) CollectionsKt___CollectionsKt.i0(this.replayEvents.getEvents());
        Double dValueOf = replayEventBase == null ? null : Double.valueOf(replayEventBase.getEventTimestamp());
        if (dValueOf == null) {
            return;
        }
        double dDoubleValue = dValueOf.doubleValue() + replayTime;
        Iterator<ReplayEventBase> it = this.replayEvents.getEvents().iterator();
        int i7 = 0;
        while (true) {
            if (!it.hasNext()) {
                i7 = -1;
                break;
            } else if (dDoubleValue <= it.next().getEventTimestamp()) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 >= 0) {
            this.replayEventSimulator.seekTo(i7);
            return;
        }
        throw new IllegalStateException(("Make sure your replayTime is less than replayDurationSeconds " + replayTime + " > " + durationSeconds() + ": ").toString());
    }

    public final void stop() {
        this.replayEventSimulator.stopSimulator();
    }

    public final void unregisterObserver(@NotNull ReplayEventsObserver observer) {
        Intrinsics.j(observer, "observer");
        this.replayEventsObservers.remove(observer);
    }

    public final void unregisterObservers() {
        this.replayEventsObservers.clear();
    }

    public final void seekTo(@NotNull ReplayEventBase replayEvent) {
        Intrinsics.j(replayEvent, "replayEvent");
        int iIndexOf = this.replayEvents.getEvents().indexOf(replayEvent);
        if (iIndexOf >= 0) {
            this.replayEventSimulator.seekTo(iIndexOf);
            return;
        }
        throw new IllegalStateException("You must first pushEvents and then seekTo an event".toString());
    }
}
