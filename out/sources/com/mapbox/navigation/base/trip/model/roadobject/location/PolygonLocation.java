package com.mapbox.navigation.base.trip.model.roadobject.location;

import com.mapbox.geojson.Geometry;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectPosition;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B+\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/location/PolygonLocation;", "Lcom/mapbox/navigation/base/trip/model/roadobject/location/RoadObjectLocation;", "entries", "", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectPosition;", "exits", "shape", "Lcom/mapbox/geojson/Geometry;", "(Ljava/util/List;Ljava/util/List;Lcom/mapbox/geojson/Geometry;)V", "getEntries", "()Ljava/util/List;", "getExits", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PolygonLocation extends RoadObjectLocation {

    @NotNull
    private final List<RoadObjectPosition> entries;

    @NotNull
    private final List<RoadObjectPosition> exits;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PolygonLocation(@NotNull List<RoadObjectPosition> entries, @NotNull List<RoadObjectPosition> exits, @NotNull Geometry shape) {
        super(4, shape);
        Intrinsics.j(entries, "entries");
        Intrinsics.j(exits, "exits");
        Intrinsics.j(shape, "shape");
        this.entries = entries;
        this.exits = exits;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(PolygonLocation.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.location.PolygonLocation");
        }
        PolygonLocation polygonLocation = (PolygonLocation) other;
        return Intrinsics.e(this.entries, polygonLocation.entries) && Intrinsics.e(this.exits, polygonLocation.exits);
    }

    @NotNull
    public final List<RoadObjectPosition> getEntries() {
        return this.entries;
    }

    @NotNull
    public final List<RoadObjectPosition> getExits() {
        return this.exits;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    public int hashCode() {
        return (((super.hashCode() * 31) + this.entries.hashCode()) * 31) + this.exits.hashCode();
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    @NotNull
    public String toString() {
        return "PolygonLocation(entries=" + this.entries + ", exits=" + this.exits + "), " + super.toString();
    }
}
