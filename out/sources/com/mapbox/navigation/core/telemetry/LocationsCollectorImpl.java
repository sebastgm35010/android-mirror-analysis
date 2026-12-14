package com.mapbox.navigation.core.telemetry;

import android.location.Location;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001a\"\u0004\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u0002H\u001b0\u0004H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/LocationsCollectorImpl;", "Lcom/mapbox/navigation/core/telemetry/LocationsCollector;", "()V", "eventsLocationsBuffer", "", "Lcom/mapbox/navigation/core/telemetry/EventLocations;", "lastLocation", "Landroid/location/Location;", "getLastLocation", "()Landroid/location/Location;", "locationsBuffer", "accumulateLocation", "", EasyDriveProp.LOC, "accumulatePostEventLocation", "collectLocations", "locationsCollectorListener", "Lcom/mapbox/navigation/core/telemetry/LocationsCollector$LocationsCollectorListener;", "flushBufferFor", "flushBuffers", "onNewLocationMatcherResult", "locationMatcherResult", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "onNewRawLocation", "rawLocation", "getCopy", "", ExifInterface.GPS_DIRECTION_TRUE, "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationsCollectorImpl implements LocationsCollector {
    private static final int LOCATION_BUFFER_MAX_SIZE = 20;

    @NotNull
    private final List<Location> locationsBuffer = new ArrayList();

    @NotNull
    private final List<EventLocations> eventsLocationsBuffer = new ArrayList();

    private final void accumulateLocation(Location location) {
        List<Location> list = this.locationsBuffer;
        if (list.size() >= 20) {
            list.remove(0);
        }
        list.add(location);
    }

    private final void accumulatePostEventLocation(Location location) {
        Iterator<EventLocations> it = this.eventsLocationsBuffer.iterator();
        while (it.hasNext()) {
            EventLocations next = it.next();
            next.addPostEventLocation(location);
            if (next.postEventLocationsSize() >= 20) {
                next.onBufferFull();
                it.remove();
            }
        }
    }

    private final synchronized <T> List<T> getCopy(List<T> list) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(list);
        return arrayList;
    }

    @Override // com.mapbox.navigation.core.telemetry.LocationsCollector
    public void collectLocations(@NotNull LocationsCollector.LocationsCollectorListener locationsCollectorListener) {
        Intrinsics.j(locationsCollectorListener, "locationsCollectorListener");
        this.eventsLocationsBuffer.add(new EventLocations(getCopy(this.locationsBuffer), new ArrayList(), locationsCollectorListener));
    }

    @Override // com.mapbox.navigation.core.telemetry.LocationsCollector
    public void flushBufferFor(@NotNull LocationsCollector.LocationsCollectorListener locationsCollectorListener) {
        Object next;
        Intrinsics.j(locationsCollectorListener, "locationsCollectorListener");
        LoggerProviderKt.logD("flush buffer for only one observer", MapboxNavigationTelemetry.LOG_CATEGORY);
        Iterator<T> it = this.eventsLocationsBuffer.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((EventLocations) next).getLocationsCollectorListener() != locationsCollectorListener);
        EventLocations eventLocations = (EventLocations) next;
        if (eventLocations == null) {
            return;
        }
        eventLocations.onBufferFull();
        this.eventsLocationsBuffer.remove(eventLocations);
    }

    @Override // com.mapbox.navigation.core.telemetry.LocationsCollector
    public void flushBuffers() {
        LoggerProviderKt.logD(Intrinsics.s("flush buffer. Pending events = ", Integer.valueOf(this.eventsLocationsBuffer.size())), MapboxNavigationTelemetry.LOG_CATEGORY);
        Iterator<T> it = this.eventsLocationsBuffer.iterator();
        while (it.hasNext()) {
            ((EventLocations) it.next()).onBufferFull();
        }
        this.eventsLocationsBuffer.clear();
    }

    @Override // com.mapbox.navigation.core.telemetry.LocationsCollector
    @Nullable
    public Location getLastLocation() {
        return (Location) CollectionsKt___CollectionsKt.t0(this.locationsBuffer);
    }

    @Override // com.mapbox.navigation.core.trip.session.LocationObserver
    public void onNewLocationMatcherResult(@NotNull LocationMatcherResult locationMatcherResult) {
        Intrinsics.j(locationMatcherResult, "locationMatcherResult");
    }

    @Override // com.mapbox.navigation.core.trip.session.LocationObserver
    public void onNewRawLocation(@NotNull Location rawLocation) {
        Intrinsics.j(rawLocation, "rawLocation");
        accumulateLocation(rawLocation);
        accumulatePostEventLocation(rawLocation);
    }
}
