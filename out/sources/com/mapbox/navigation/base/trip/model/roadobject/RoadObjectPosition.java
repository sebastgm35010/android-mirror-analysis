package com.mapbox.navigation.base.trip.model.roadobject;

import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.trip.model.eh.EHorizonGraphPosition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectPosition;", "", "eHorizonGraphPosition", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;", "coordinate", "Lcom/mapbox/geojson/Point;", "(Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;Lcom/mapbox/geojson/Point;)V", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "getEHorizonGraphPosition", "()Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadObjectPosition {

    @NotNull
    private final Point coordinate;

    @NotNull
    private final EHorizonGraphPosition eHorizonGraphPosition;

    public RoadObjectPosition(@NotNull EHorizonGraphPosition eHorizonGraphPosition, @NotNull Point coordinate) {
        Intrinsics.j(eHorizonGraphPosition, "eHorizonGraphPosition");
        Intrinsics.j(coordinate, "coordinate");
        this.eHorizonGraphPosition = eHorizonGraphPosition;
        this.coordinate = coordinate;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoadObjectPosition.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.RoadObjectPosition");
        }
        RoadObjectPosition roadObjectPosition = (RoadObjectPosition) other;
        return Intrinsics.e(this.eHorizonGraphPosition, roadObjectPosition.eHorizonGraphPosition) && Intrinsics.e(this.coordinate, roadObjectPosition.coordinate);
    }

    @NotNull
    public final Point getCoordinate() {
        return this.coordinate;
    }

    @NotNull
    public final EHorizonGraphPosition getEHorizonGraphPosition() {
        return this.eHorizonGraphPosition;
    }

    public int hashCode() {
        return (this.eHorizonGraphPosition.hashCode() * 31) + this.coordinate.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoadObjectPosition(eHorizonGraphPosition=" + this.eHorizonGraphPosition + ", coordinate=" + this.coordinate + ')';
    }
}
