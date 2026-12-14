package com.mapbox.navigation.base.trip.model.roadobject;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.base.trip.model.roadobject.RoadObjectEdgeLocation, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectEdgeLocation;", "", "percentAlongBegin", "", "percentAlongEnd", "(DD)V", "getPercentAlongBegin", "()D", "getPercentAlongEnd", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EHorizonObjectEdgeLocation {
    private final double percentAlongBegin;
    private final double percentAlongEnd;

    public EHorizonObjectEdgeLocation(double d7, double d8) {
        this.percentAlongBegin = d7;
        this.percentAlongEnd = d8;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(EHorizonObjectEdgeLocation.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.RoadObjectEdgeLocation");
        }
        EHorizonObjectEdgeLocation eHorizonObjectEdgeLocation = (EHorizonObjectEdgeLocation) other;
        return this.percentAlongBegin == eHorizonObjectEdgeLocation.percentAlongBegin && this.percentAlongEnd == eHorizonObjectEdgeLocation.percentAlongEnd;
    }

    public final double getPercentAlongBegin() {
        return this.percentAlongBegin;
    }

    public final double getPercentAlongEnd() {
        return this.percentAlongEnd;
    }

    public int hashCode() {
        return (Double.hashCode(this.percentAlongBegin) * 31) + Double.hashCode(this.percentAlongEnd);
    }

    @NotNull
    public String toString() {
        return "EHorizonObjectEdgeLocation(percentAlongBegin=" + this.percentAlongBegin + ", percentAlongEnd=" + this.percentAlongEnd + ')';
    }
}
