package com.mapbox.navigation.base.trip.model.eh;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;", "", "edgeId", "", "percentAlong", "", "(JD)V", "getEdgeId", "()J", "getPercentAlong", "()D", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EHorizonGraphPosition {
    private final long edgeId;
    private final double percentAlong;

    public EHorizonGraphPosition(long j7, double d7) {
        this.edgeId = j7;
        this.percentAlong = d7;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(EHorizonGraphPosition.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.eh.EHorizonGraphPosition");
        }
        EHorizonGraphPosition eHorizonGraphPosition = (EHorizonGraphPosition) other;
        return this.edgeId == eHorizonGraphPosition.edgeId && this.percentAlong == eHorizonGraphPosition.percentAlong;
    }

    public final long getEdgeId() {
        return this.edgeId;
    }

    public final double getPercentAlong() {
        return this.percentAlong;
    }

    public int hashCode() {
        return (Long.hashCode(this.edgeId) * 31) + Double.hashCode(this.percentAlong);
    }

    @NotNull
    public String toString() {
        return "EHorizonGraphPosition(edgeId=" + this.edgeId + ", percentAlong=" + this.percentAlong + ')';
    }
}
