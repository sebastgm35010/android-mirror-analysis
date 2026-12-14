package com.mapbox.navigation.base.trip.model.roadobject.location;

import com.mapbox.geojson.Geometry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/location/RoadObjectLocation;", "", "locationType", "", "shape", "Lcom/mapbox/geojson/Geometry;", "(ILcom/mapbox/geojson/Geometry;)V", "getLocationType", "()I", "getShape", "()Lcom/mapbox/geojson/Geometry;", "equals", "", "other", "hashCode", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class RoadObjectLocation {
    private final int locationType;

    @NotNull
    private final Geometry shape;

    public RoadObjectLocation(@RoadObjectLocationType.Type int i7, @NotNull Geometry shape) {
        Intrinsics.j(shape, "shape");
        this.locationType = i7;
        this.shape = shape;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(getClass(), other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation");
        }
        RoadObjectLocation roadObjectLocation = (RoadObjectLocation) other;
        return this.locationType == roadObjectLocation.locationType && Intrinsics.e(this.shape, roadObjectLocation.shape);
    }

    public final int getLocationType() {
        return this.locationType;
    }

    @NotNull
    public final Geometry getShape() {
        return this.shape;
    }

    public int hashCode() {
        return (this.locationType * 31) + this.shape.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoadObjectLocation(locationType=" + this.locationType + ", shape=" + this.shape + ')';
    }
}
