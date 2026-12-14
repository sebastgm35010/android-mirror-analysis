package com.mapbox.navigation.base.trip.model.roadobject.distanceinfo;

import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001BA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0002\u0010\rJ\u0013\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/LineDistanceInfo;", "Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;", "roadObjectId", "", "roadObjectType", "", "distanceToEntry", "", "distanceToExit", "distanceToEnd", "entryFromStart", "", "length", "(Ljava/lang/String;IDDDZD)V", "getDistanceToEnd", "()D", "getDistanceToEntry", "getDistanceToExit", "distanceToStart", "getDistanceToStart", "()Ljava/lang/Double;", "getEntryFromStart", "()Z", "getLength", "equals", "other", "", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LineDistanceInfo extends RoadObjectDistanceInfo {
    private final double distanceToEnd;
    private final double distanceToEntry;
    private final double distanceToExit;
    private final double distanceToStart;
    private final boolean entryFromStart;
    private final double length;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LineDistanceInfo(@NotNull String roadObjectId, @RoadObjectType.Type int i7, double d7, double d8, double d9, boolean z6, double d10) {
        super(roadObjectId, i7, 1);
        Intrinsics.j(roadObjectId, "roadObjectId");
        this.distanceToEntry = d7;
        this.distanceToExit = d8;
        this.distanceToEnd = d9;
        this.entryFromStart = z6;
        this.length = d10;
        this.distanceToStart = d7;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(LineDistanceInfo.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.LineDistanceInfo");
        }
        LineDistanceInfo lineDistanceInfo = (LineDistanceInfo) other;
        return this.distanceToEntry == lineDistanceInfo.distanceToEntry && this.distanceToExit == lineDistanceInfo.distanceToExit && this.distanceToEnd == lineDistanceInfo.distanceToEnd && this.entryFromStart == lineDistanceInfo.entryFromStart && this.length == lineDistanceInfo.length && getDistanceToStart().doubleValue() == lineDistanceInfo.getDistanceToStart().doubleValue();
    }

    public final double getDistanceToEnd() {
        return this.distanceToEnd;
    }

    public final double getDistanceToEntry() {
        return this.distanceToEntry;
    }

    public final double getDistanceToExit() {
        return this.distanceToExit;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo
    @NotNull
    public Double getDistanceToStart() {
        return Double.valueOf(this.distanceToStart);
    }

    public final boolean getEntryFromStart() {
        return this.entryFromStart;
    }

    public final double getLength() {
        return this.length;
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo
    public int hashCode() {
        return (((((((((((super.hashCode() * 31) + Double.hashCode(this.distanceToEntry)) * 31) + Double.hashCode(this.distanceToExit)) * 31) + Double.hashCode(this.distanceToEnd)) * 31) + Boolean.hashCode(this.entryFromStart)) * 31) + Double.hashCode(this.length)) * 31) + Double.hashCode(getDistanceToStart().doubleValue());
    }

    @Override // com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo
    @NotNull
    public String toString() {
        return "LineDistanceInfo(distanceToEntry=" + this.distanceToEntry + ", distanceToExit=" + this.distanceToExit + ", distanceToEnd=" + this.distanceToEnd + ", entryFromStart=" + this.entryFromStart + ", length=" + this.length + ", distanceToStart=" + getDistanceToStart().doubleValue() + "), " + super.toString();
    }
}
