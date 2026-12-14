package com.mapbox.navigation.base.trip.model.roadobject.location;

import com.mapbox.geojson.Geometry;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B;\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/location/SubgraphEdge;", "", "id", "", "innerEdgeIds", "", "outerEdgeIds", "shape", "Lcom/mapbox/geojson/Geometry;", "length", "", "(JLjava/util/List;Ljava/util/List;Lcom/mapbox/geojson/Geometry;D)V", "getId", "()J", "getInnerEdgeIds", "()Ljava/util/List;", "getLength", "()D", "getOuterEdgeIds", "getShape", "()Lcom/mapbox/geojson/Geometry;", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SubgraphEdge {
    private final long id;

    @NotNull
    private final List<Long> innerEdgeIds;
    private final double length;

    @NotNull
    private final List<Long> outerEdgeIds;

    @NotNull
    private final Geometry shape;

    public SubgraphEdge(long j7, @NotNull List<Long> innerEdgeIds, @NotNull List<Long> outerEdgeIds, @NotNull Geometry shape, double d7) {
        Intrinsics.j(innerEdgeIds, "innerEdgeIds");
        Intrinsics.j(outerEdgeIds, "outerEdgeIds");
        Intrinsics.j(shape, "shape");
        this.id = j7;
        this.innerEdgeIds = innerEdgeIds;
        this.outerEdgeIds = outerEdgeIds;
        this.shape = shape;
        this.length = d7;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SubgraphEdge.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.location.SubgraphEdge");
        }
        SubgraphEdge subgraphEdge = (SubgraphEdge) other;
        return this.id == subgraphEdge.id && Intrinsics.e(this.innerEdgeIds, subgraphEdge.innerEdgeIds) && Intrinsics.e(this.outerEdgeIds, subgraphEdge.outerEdgeIds) && Intrinsics.e(this.shape, subgraphEdge.shape) && this.length == subgraphEdge.length;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final List<Long> getInnerEdgeIds() {
        return this.innerEdgeIds;
    }

    public final double getLength() {
        return this.length;
    }

    @NotNull
    public final List<Long> getOuterEdgeIds() {
        return this.outerEdgeIds;
    }

    @NotNull
    public final Geometry getShape() {
        return this.shape;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.innerEdgeIds.hashCode()) * 31) + this.outerEdgeIds.hashCode()) * 31) + this.shape.hashCode()) * 31) + Double.hashCode(this.length);
    }

    @NotNull
    public String toString() {
        return "SubgraphEdge(id=" + this.id + ", innerEdgeIds=" + this.innerEdgeIds + ", outerEdgeIds=" + this.outerEdgeIds + ", shape=" + this.shape + ", length=" + this.length + ')';
    }
}
