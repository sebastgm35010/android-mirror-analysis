package com.mapbox.navigation.base.trip.model.roadobject;

import com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B#\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/UpcomingRoadObject;", "", "roadObject", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;", "distanceToStart", "", "distanceInfo", "Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;", "(Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;Ljava/lang/Double;Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;)V", "getDistanceInfo", "()Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;", "getDistanceToStart", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getRoadObject", "()Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UpcomingRoadObject {

    @Nullable
    private final RoadObjectDistanceInfo distanceInfo;

    @Nullable
    private final Double distanceToStart;

    @NotNull
    private final RoadObject roadObject;

    public UpcomingRoadObject(@NotNull RoadObject roadObject, @Nullable Double d7, @Nullable RoadObjectDistanceInfo roadObjectDistanceInfo) {
        Intrinsics.j(roadObject, "roadObject");
        this.roadObject = roadObject;
        this.distanceToStart = d7;
        this.distanceInfo = roadObjectDistanceInfo;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(UpcomingRoadObject.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.UpcomingRoadObject");
        }
        UpcomingRoadObject upcomingRoadObject = (UpcomingRoadObject) other;
        return Intrinsics.e(this.roadObject, upcomingRoadObject.roadObject) && Intrinsics.c(this.distanceToStart, upcomingRoadObject.distanceToStart) && Intrinsics.e(this.distanceInfo, upcomingRoadObject.distanceInfo);
    }

    @Nullable
    public final RoadObjectDistanceInfo getDistanceInfo() {
        return this.distanceInfo;
    }

    @Nullable
    public final Double getDistanceToStart() {
        return this.distanceToStart;
    }

    @NotNull
    public final RoadObject getRoadObject() {
        return this.roadObject;
    }

    public int hashCode() {
        int iHashCode = this.roadObject.hashCode() * 31;
        Double d7 = this.distanceToStart;
        int iHashCode2 = (iHashCode + (d7 != null ? d7.hashCode() : 0)) * 31;
        RoadObjectDistanceInfo roadObjectDistanceInfo = this.distanceInfo;
        return iHashCode2 + (roadObjectDistanceInfo != null ? roadObjectDistanceInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UpcomingRoadObject(roadObject=" + this.roadObject + ", distanceToStart=" + this.distanceToStart + ", distanceInfo=" + this.distanceInfo + ')';
    }
}
