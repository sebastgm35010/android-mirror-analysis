package com.mapbox.navigation.base.trip.model.roadobject.location;

import com.mapbox.geojson.Geometry;
import com.mapbox.navigation.base.trip.model.eh.EHorizonGraphPosition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B+\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/location/OpenLRPointLocation;", "Lcom/mapbox/navigation/base/trip/model/roadobject/location/RoadObjectLocation;", "position", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;", "shape", "Lcom/mapbox/geojson/Geometry;", "openLRSideOfRoad", "", "openLROrientation", "(Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;Lcom/mapbox/geojson/Geometry;II)V", "getOpenLROrientation", "()I", "getOpenLRSideOfRoad", "getPosition", "()Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;", "equals", "", "other", "", "hashCode", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OpenLRPointLocation extends RoadObjectLocation {
    private final int openLROrientation;
    private final int openLRSideOfRoad;

    @NotNull
    private final EHorizonGraphPosition position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenLRPointLocation(@NotNull EHorizonGraphPosition position, @NotNull Geometry shape, @OpenLRSideOfRoad.Type int i7, @OpenLROrientation.Type int i8) {
        super(2, shape);
        Intrinsics.j(position, "position");
        Intrinsics.j(shape, "shape");
        this.position = position;
        this.openLRSideOfRoad = i7;
        this.openLROrientation = i8;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(OpenLRPointLocation.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.location.OpenLRPointLocation");
        }
        OpenLRPointLocation openLRPointLocation = (OpenLRPointLocation) other;
        return Intrinsics.e(this.position, openLRPointLocation.position) && this.openLRSideOfRoad == openLRPointLocation.openLRSideOfRoad && this.openLROrientation == openLRPointLocation.openLROrientation;
    }

    public final int getOpenLROrientation() {
        return this.openLROrientation;
    }

    public final int getOpenLRSideOfRoad() {
        return this.openLRSideOfRoad;
    }

    @NotNull
    public final EHorizonGraphPosition getPosition() {
        return this.position;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    public int hashCode() {
        return (((((super.hashCode() * 31) + this.position.hashCode()) * 31) + this.openLRSideOfRoad) * 31) + this.openLROrientation;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation
    @NotNull
    public String toString() {
        return "OpenLRPointLocation(position=" + this.position + ", openLRSideOfRoad=" + this.openLRSideOfRoad + ", openLROrientation=" + this.openLROrientation + "), " + super.toString();
    }
}
