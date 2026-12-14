package com.mapbox.navigation.base.trip.model.roadobject.distanceinfo;

import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B=\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/SubGraphDistanceInfo;", "Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;", "roadObjectId", "", "roadObjectType", "", "entrances", "", "Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/Gate;", "exits", "inside", "", "(Ljava/lang/String;ILjava/util/List;Ljava/util/List;Z)V", "distanceToStart", "", "getDistanceToStart", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getEntrances", "()Ljava/util/List;", "getExits", "getInside", "()Z", "equals", "other", "", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SubGraphDistanceInfo extends RoadObjectDistanceInfo {

    @Nullable
    private final Double distanceToStart;

    @NotNull
    private final List<Gate> entrances;

    @NotNull
    private final List<Gate> exits;
    private final boolean inside;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubGraphDistanceInfo(@NotNull String roadObjectId, @RoadObjectType.Type int i7, @NotNull List<Gate> entrances, @NotNull List<Gate> exits, boolean z6) {
        super(roadObjectId, i7, 4);
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(entrances, "entrances");
        Intrinsics.j(exits, "exits");
        this.entrances = entrances;
        this.exits = exits;
        this.inside = z6;
        Gate gate = (Gate) CollectionsKt___CollectionsKt.i0(entrances);
        this.distanceToStart = gate == null ? null : Double.valueOf(gate.getDistance());
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SubGraphDistanceInfo.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.SubGraphDistanceInfo");
        }
        SubGraphDistanceInfo subGraphDistanceInfo = (SubGraphDistanceInfo) other;
        return Intrinsics.e(this.entrances, subGraphDistanceInfo.entrances) && Intrinsics.e(this.exits, subGraphDistanceInfo.exits) && this.inside == subGraphDistanceInfo.inside && Intrinsics.c(getDistanceToStart(), subGraphDistanceInfo.getDistanceToStart());
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo
    @Nullable
    public Double getDistanceToStart() {
        return this.distanceToStart;
    }

    @NotNull
    public final List<Gate> getEntrances() {
        return this.entrances;
    }

    @NotNull
    public final List<Gate> getExits() {
        return this.exits;
    }

    public final boolean getInside() {
        return this.inside;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo
    public int hashCode() {
        int iHashCode = ((((((super.hashCode() * 31) + this.entrances.hashCode()) * 31) + this.exits.hashCode()) * 31) + Boolean.hashCode(this.inside)) * 31;
        Double distanceToStart = getDistanceToStart();
        return iHashCode + (distanceToStart != null ? distanceToStart.hashCode() : 0);
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo
    @NotNull
    public String toString() {
        return "SubGraphDistanceInfo(entrances=" + this.entrances + ", exits=" + this.exits + ", inside=" + this.inside + ", distanceToStart=" + getDistanceToStart() + "), " + super.toString();
    }
}
