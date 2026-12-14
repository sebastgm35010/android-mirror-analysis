package com.mapbox.navigation.base.trip.model.roadobject.distanceinfo;

import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B#\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;", "", "roadObjectId", "", "roadObjectType", "", "distanceInfoType", "(Ljava/lang/String;II)V", "getDistanceInfoType", "()I", "distanceToStart", "", "getDistanceToStart", "()Ljava/lang/Double;", "getRoadObjectId", "()Ljava/lang/String;", "getRoadObjectType", "equals", "", "other", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class RoadObjectDistanceInfo {
    private final int distanceInfoType;

    @NotNull
    private final String roadObjectId;
    private final int roadObjectType;

    public RoadObjectDistanceInfo(@NotNull String roadObjectId, @RoadObjectType.Type int i7, @RoadObjectDistanceInfoType.Type int i8) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        this.roadObjectId = roadObjectId;
        this.roadObjectType = i7;
        this.distanceInfoType = i8;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(getClass(), other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo");
        }
        RoadObjectDistanceInfo roadObjectDistanceInfo = (RoadObjectDistanceInfo) other;
        return Intrinsics.e(this.roadObjectId, roadObjectDistanceInfo.roadObjectId) && this.roadObjectType == roadObjectDistanceInfo.roadObjectType && this.distanceInfoType == roadObjectDistanceInfo.distanceInfoType && Intrinsics.c(getDistanceToStart(), roadObjectDistanceInfo.getDistanceToStart());
    }

    public final int getDistanceInfoType() {
        return this.distanceInfoType;
    }

    @Nullable
    public abstract Double getDistanceToStart();

    @NotNull
    public final String getRoadObjectId() {
        return this.roadObjectId;
    }

    public final int getRoadObjectType() {
        return this.roadObjectType;
    }

    public int hashCode() {
        int iHashCode = ((((this.roadObjectId.hashCode() * 31) + this.roadObjectType) * 31) + this.distanceInfoType) * 31;
        Double distanceToStart = getDistanceToStart();
        return iHashCode + (distanceToStart != null ? distanceToStart.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RoadObjectDistanceInfo(roadObjectId='" + this.roadObjectId + "', roadObjectType=" + this.roadObjectType + ", distanceInfoType=" + this.distanceInfoType + ", distanceToStart=" + getDistanceToStart() + ')';
    }
}
