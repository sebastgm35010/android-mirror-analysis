package com.mapbox.navigation.base.trip.model.roadobject.distanceinfo;

import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectPosition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/Gate;", "", "id", "", "position", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectPosition;", "probability", "", "distance", "(ILcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectPosition;DD)V", "getDistance", "()D", "getId", "()I", "getPosition", "()Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectPosition;", "getProbability", "equals", "", "other", "hashCode", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Gate {
    private final double distance;
    private final int id;

    @NotNull
    private final RoadObjectPosition position;
    private final double probability;

    public Gate(int i7, @NotNull RoadObjectPosition position, double d7, double d8) {
        Intrinsics.j(position, "position");
        this.id = i7;
        this.position = position;
        this.probability = d7;
        this.distance = d8;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Gate.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.Gate");
        }
        Gate gate = (Gate) other;
        return this.id == gate.id && Intrinsics.e(this.position, gate.position) && this.probability == gate.probability && this.distance == gate.distance;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final RoadObjectPosition getPosition() {
        return this.position;
    }

    public final double getProbability() {
        return this.probability;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.position.hashCode()) * 31) + Double.hashCode(this.probability)) * 31) + Double.hashCode(this.distance);
    }

    @NotNull
    public String toString() {
        return "Gate(id=" + this.id + ", position=" + this.position + ", probability=" + this.probability + ", distance=" + this.distance + ')';
    }
}
