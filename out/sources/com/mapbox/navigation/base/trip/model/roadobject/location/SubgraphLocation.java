package com.mapbox.navigation.base.trip.model.roadobject.location;

import com.mapbox.geojson.Geometry;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectPosition;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B?\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/location/SubgraphLocation;", "Lcom/mapbox/navigation/base/trip/model/roadobject/location/RoadObjectLocation;", "entries", "", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectPosition;", "exits", "edges", "", "", "Lcom/mapbox/navigation/base/trip/model/roadobject/location/SubgraphEdge;", "shape", "Lcom/mapbox/geojson/Geometry;", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/mapbox/geojson/Geometry;)V", "getEdges", "()Ljava/util/Map;", "getEntries", "()Ljava/util/List;", "getExits", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SubgraphLocation extends RoadObjectLocation {

    @NotNull
    private final Map<Long, SubgraphEdge> edges;

    @NotNull
    private final List<RoadObjectPosition> entries;

    @NotNull
    private final List<RoadObjectPosition> exits;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubgraphLocation(@NotNull List<RoadObjectPosition> entries, @NotNull List<RoadObjectPosition> exits, @NotNull Map<Long, SubgraphEdge> edges, @NotNull Geometry shape) {
        super(7, shape);
        Intrinsics.j(entries, "entries");
        Intrinsics.j(exits, "exits");
        Intrinsics.j(edges, "edges");
        Intrinsics.j(shape, "shape");
        this.entries = entries;
        this.exits = exits;
        this.edges = edges;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SubgraphLocation.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.location.SubgraphLocation");
        }
        SubgraphLocation subgraphLocation = (SubgraphLocation) other;
        return Intrinsics.e(this.entries, subgraphLocation.entries) && Intrinsics.e(this.exits, subgraphLocation.exits) && Intrinsics.e(this.edges, subgraphLocation.edges);
    }

    @NotNull
    public final Map<Long, SubgraphEdge> getEdges() {
        return this.edges;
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
        return (((((super.hashCode() * 31) + this.entries.hashCode()) * 31) + this.exits.hashCode()) * 31) + this.edges.hashCode();
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    @NotNull
    public String toString() {
        return "SubgraphLocation(entries=" + this.entries + ", exits=" + this.exits + ", edges=" + this.edges + ')';
    }
}
