package com.mapbox.navigation.base.trip.model.roadobject.location;

import com.mapbox.geojson.Geometry;
import com.mapbox.navigation.base.trip.model.eh.EHorizonGraphPath;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/location/OpenLRLineLocation;", "Lcom/mapbox/navigation/base/trip/model/roadobject/location/RoadObjectLocation;", "graphPath", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPath;", "shape", "Lcom/mapbox/geojson/Geometry;", "(Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPath;Lcom/mapbox/geojson/Geometry;)V", "getGraphPath", "()Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPath;", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OpenLRLineLocation extends RoadObjectLocation {

    @NotNull
    private final EHorizonGraphPath graphPath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenLRLineLocation(@NotNull EHorizonGraphPath graphPath, @NotNull Geometry shape) {
        super(1, shape);
        Intrinsics.j(graphPath, "graphPath");
        Intrinsics.j(shape, "shape");
        this.graphPath = graphPath;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(OpenLRLineLocation.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.graphPath, ((OpenLRLineLocation) other).graphPath);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.location.OpenLRLineLocation");
    }

    @NotNull
    public final EHorizonGraphPath getGraphPath() {
        return this.graphPath;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    public int hashCode() {
        return (super.hashCode() * 31) + this.graphPath.hashCode();
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    @NotNull
    public String toString() {
        return "OpenLRLineLocation(graphPath=" + this.graphPath + "), " + super.toString();
    }
}
