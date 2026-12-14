package com.mapbox.navigation.core.telemetry.events;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.navigation.core.telemetry.NavTelemetryUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B1\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\fJ\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/MetricsDirectionsRoute;", "", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "(Lcom/mapbox/api/directions/v5/models/DirectionsRoute;)V", "stepCount", "", "distance", "duration", "requestIdentifier", "", "geometry", "(IIILjava/lang/String;Ljava/lang/String;)V", "getDistance", "()I", "getDuration", "getGeometry", "()Ljava/lang/String;", "getRequestIdentifier", "getStepCount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class MetricsDirectionsRoute {
    private final int distance;
    private final int duration;

    @Nullable
    private final String geometry;

    @Nullable
    private final String requestIdentifier;
    private final int stepCount;

    public MetricsDirectionsRoute(int i7, int i8, int i9, @Nullable String str, @Nullable String str2) {
        this.stepCount = i7;
        this.distance = i8;
        this.duration = i9;
        this.requestIdentifier = str;
        this.geometry = str2;
    }

    public static /* synthetic */ MetricsDirectionsRoute copy$default(MetricsDirectionsRoute metricsDirectionsRoute, int i7, int i8, int i9, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i7 = metricsDirectionsRoute.stepCount;
        }
        if ((i10 & 2) != 0) {
            i8 = metricsDirectionsRoute.distance;
        }
        int i11 = i8;
        if ((i10 & 4) != 0) {
            i9 = metricsDirectionsRoute.duration;
        }
        int i12 = i9;
        if ((i10 & 8) != 0) {
            str = metricsDirectionsRoute.requestIdentifier;
        }
        String str3 = str;
        if ((i10 & 16) != 0) {
            str2 = metricsDirectionsRoute.geometry;
        }
        return metricsDirectionsRoute.copy(i7, i11, i12, str3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStepCount() {
        return this.stepCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRequestIdentifier() {
        return this.requestIdentifier;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGeometry() {
        return this.geometry;
    }

    @NotNull
    public final MetricsDirectionsRoute copy(int stepCount, int distance, int duration, @Nullable String requestIdentifier, @Nullable String geometry) {
        return new MetricsDirectionsRoute(stepCount, distance, duration, requestIdentifier, geometry);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricsDirectionsRoute)) {
            return false;
        }
        MetricsDirectionsRoute metricsDirectionsRoute = (MetricsDirectionsRoute) other;
        return this.stepCount == metricsDirectionsRoute.stepCount && this.distance == metricsDirectionsRoute.distance && this.duration == metricsDirectionsRoute.duration && Intrinsics.e(this.requestIdentifier, metricsDirectionsRoute.requestIdentifier) && Intrinsics.e(this.geometry, metricsDirectionsRoute.geometry);
    }

    public final int getDistance() {
        return this.distance;
    }

    public final int getDuration() {
        return this.duration;
    }

    @Nullable
    public final String getGeometry() {
        return this.geometry;
    }

    @Nullable
    public final String getRequestIdentifier() {
        return this.requestIdentifier;
    }

    public final int getStepCount() {
        return this.stepCount;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.stepCount) * 31) + Integer.hashCode(this.distance)) * 31) + Integer.hashCode(this.duration)) * 31;
        String str = this.requestIdentifier;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.geometry;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MetricsDirectionsRoute(stepCount=" + this.stepCount + ", distance=" + this.distance + ", duration=" + this.duration + ", requestIdentifier=" + ((Object) this.requestIdentifier) + ", geometry=" + ((Object) this.geometry) + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MetricsDirectionsRoute(@Nullable DirectionsRoute directionsRoute) {
        Double dDistance;
        Double dDuration;
        int iObtainStepCount = NavTelemetryUtilsKt.obtainStepCount(directionsRoute);
        int iDoubleValue = 0;
        int iDoubleValue2 = (directionsRoute == null || (dDistance = directionsRoute.distance()) == null) ? 0 : (int) dDistance.doubleValue();
        if (directionsRoute != null && (dDuration = directionsRoute.duration()) != null) {
            iDoubleValue = (int) dDuration.doubleValue();
        }
        this(iObtainStepCount, iDoubleValue2, iDoubleValue, directionsRoute == null ? null : directionsRoute.requestUuid(), directionsRoute == null ? null : directionsRoute.geometry());
    }
}
