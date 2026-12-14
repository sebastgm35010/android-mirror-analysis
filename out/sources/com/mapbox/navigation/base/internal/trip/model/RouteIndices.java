package com.mapbox.navigation.base.internal.trip.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/base/internal/trip/model/RouteIndices;", "", "legIndex", "", "stepIndex", "routeGeometryIndex", "legGeometryIndex", "intersectionIndex", "(IIIII)V", "getIntersectionIndex", "()I", "getLegGeometryIndex", "getLegIndex", "getRouteGeometryIndex", "getStepIndex", "equals", "", "other", "hashCode", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteIndices {
    private final int intersectionIndex;
    private final int legGeometryIndex;
    private final int legIndex;
    private final int routeGeometryIndex;
    private final int stepIndex;

    public RouteIndices(int i7, int i8, int i9, int i10, int i11) {
        this.legIndex = i7;
        this.stepIndex = i8;
        this.routeGeometryIndex = i9;
        this.legGeometryIndex = i10;
        this.intersectionIndex = i11;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteIndices.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.internal.trip.model.RouteIndices");
        }
        RouteIndices routeIndices = (RouteIndices) other;
        return this.legIndex == routeIndices.legIndex && this.stepIndex == routeIndices.stepIndex && this.routeGeometryIndex == routeIndices.routeGeometryIndex && this.legGeometryIndex == routeIndices.legGeometryIndex && this.intersectionIndex == routeIndices.intersectionIndex;
    }

    public final int getIntersectionIndex() {
        return this.intersectionIndex;
    }

    public final int getLegGeometryIndex() {
        return this.legGeometryIndex;
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    public final int getRouteGeometryIndex() {
        return this.routeGeometryIndex;
    }

    public final int getStepIndex() {
        return this.stepIndex;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.legIndex) * 31) + this.stepIndex) * 31) + this.routeGeometryIndex) * 31) + this.legGeometryIndex) * 31) + this.intersectionIndex;
    }

    @NotNull
    public String toString() {
        return "RouteIndices(legIndex=" + this.legIndex + ", stepIndex=" + this.stepIndex + ", routeGeometryIndex=" + this.routeGeometryIndex + ", legGeometryIndex=" + this.legGeometryIndex + ", intersectionIndex=" + this.intersectionIndex + ')';
    }
}
