package com.mapbox.navigation.core.telemetry;

import android.location.Location;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004J\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/EventLocations;", "", "preEventLocations", "", "Landroid/location/Location;", "postEventLocations", "", "locationsCollectorListener", "Lcom/mapbox/navigation/core/telemetry/LocationsCollector$LocationsCollectorListener;", "(Ljava/util/List;Ljava/util/List;Lcom/mapbox/navigation/core/telemetry/LocationsCollector$LocationsCollectorListener;)V", "getLocationsCollectorListener", "()Lcom/mapbox/navigation/core/telemetry/LocationsCollector$LocationsCollectorListener;", "addPostEventLocation", "", EasyDriveProp.LOC, "onBufferFull", "postEventLocationsSize", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EventLocations {

    @NotNull
    private final LocationsCollector.LocationsCollectorListener locationsCollectorListener;

    @NotNull
    private final List<Location> postEventLocations;

    @NotNull
    private final List<Location> preEventLocations;

    /* JADX WARN: Multi-variable type inference failed */
    public EventLocations(@NotNull List<? extends Location> preEventLocations, @NotNull List<Location> postEventLocations, @NotNull LocationsCollector.LocationsCollectorListener locationsCollectorListener) {
        Intrinsics.j(preEventLocations, "preEventLocations");
        Intrinsics.j(postEventLocations, "postEventLocations");
        Intrinsics.j(locationsCollectorListener, "locationsCollectorListener");
        this.preEventLocations = preEventLocations;
        this.postEventLocations = postEventLocations;
        this.locationsCollectorListener = locationsCollectorListener;
    }

    public final void addPostEventLocation(@NotNull Location location) {
        Intrinsics.j(location, "location");
        this.postEventLocations.add(location);
    }

    @NotNull
    public final LocationsCollector.LocationsCollectorListener getLocationsCollectorListener() {
        return this.locationsCollectorListener;
    }

    public final void onBufferFull() {
        this.locationsCollectorListener.onBufferFull(this.preEventLocations, this.postEventLocations);
    }

    public final int postEventLocationsSize() {
        return this.postEventLocations.size();
    }
}
