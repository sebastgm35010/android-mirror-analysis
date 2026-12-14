package com.mapbox.navigation.core.telemetry;

import android.location.Location;
import com.mapbox.navigation.core.trip.session.LocationObserver;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001:\u0001\fJ\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\u0007H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/LocationsCollector;", "Lcom/mapbox/navigation/core/trip/session/LocationObserver;", "lastLocation", "Landroid/location/Location;", "getLastLocation", "()Landroid/location/Location;", "collectLocations", "", "locationsCollectorListener", "Lcom/mapbox/navigation/core/telemetry/LocationsCollector$LocationsCollectorListener;", "flushBufferFor", "flushBuffers", "LocationsCollectorListener", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LocationsCollector extends LocationObserver {

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/LocationsCollector$LocationsCollectorListener;", "", "onBufferFull", "", "preEventLocations", "", "Landroid/location/Location;", "postEventLocations", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface LocationsCollectorListener {
        void onBufferFull(@NotNull List<? extends Location> preEventLocations, @NotNull List<? extends Location> postEventLocations);
    }

    void collectLocations(@NotNull LocationsCollectorListener locationsCollectorListener);

    void flushBufferFor(@NotNull LocationsCollectorListener locationsCollectorListener);

    void flushBuffers();

    @Nullable
    Location getLastLocation();
}
