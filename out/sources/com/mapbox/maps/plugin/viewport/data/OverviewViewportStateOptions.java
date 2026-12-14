package com.mapbox.maps.plugin.viewport.data;

import com.mapbox.geojson.Geometry;
import com.mapbox.maps.EdgeInsets;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB3\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000f¨\u0006 "}, d2 = {"Lcom/mapbox/maps/plugin/viewport/data/OverviewViewportStateOptions;", "", "geometry", "Lcom/mapbox/geojson/Geometry;", "padding", "Lcom/mapbox/maps/EdgeInsets;", "bearing", "", "pitch", "animationDurationMs", "", "(Lcom/mapbox/geojson/Geometry;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;J)V", "getAnimationDurationMs", "()J", "getBearing", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getGeometry", "()Lcom/mapbox/geojson/Geometry;", "getPadding", "()Lcom/mapbox/maps/EdgeInsets;", "getPitch", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/maps/plugin/viewport/data/OverviewViewportStateOptions$Builder;", "toString", "", "Builder", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OverviewViewportStateOptions {
    private final long animationDurationMs;

    @Nullable
    private final Double bearing;

    @NotNull
    private final Geometry geometry;

    @NotNull
    private final EdgeInsets padding;

    @Nullable
    private final Double pitch;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0004J\u0015\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u0015\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mapbox/maps/plugin/viewport/data/OverviewViewportStateOptions$Builder;", "", "()V", "animationDurationMs", "", "bearing", "", "Ljava/lang/Double;", "geometry", "Lcom/mapbox/geojson/Geometry;", "padding", "Lcom/mapbox/maps/EdgeInsets;", "pitch", "duration", "(Ljava/lang/Double;)Lcom/mapbox/maps/plugin/viewport/data/OverviewViewportStateOptions$Builder;", "build", "Lcom/mapbox/maps/plugin/viewport/data/OverviewViewportStateOptions;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private long animationDurationMs;

        @Nullable
        private Double bearing;

        @Nullable
        private Geometry geometry;

        @NotNull
        private EdgeInsets padding = new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d);

        @Nullable
        private Double pitch;

        public Builder() {
            Double dValueOf = Double.valueOf(0.0d);
            this.bearing = dValueOf;
            this.pitch = dValueOf;
            this.animationDurationMs = 1000L;
        }

        @NotNull
        public final Builder animationDurationMs(long duration) {
            this.animationDurationMs = duration;
            return this;
        }

        @NotNull
        public final Builder bearing(@Nullable Double bearing) {
            this.bearing = bearing;
            return this;
        }

        @NotNull
        public final OverviewViewportStateOptions build() {
            Geometry geometry = this.geometry;
            OverviewViewportStateOptions overviewViewportStateOptions = geometry == null ? null : new OverviewViewportStateOptions(geometry, this.padding, this.bearing, this.pitch, this.animationDurationMs, null);
            if (overviewViewportStateOptions != null) {
                return overviewViewportStateOptions;
            }
            throw new IllegalArgumentException("Geometry is required for OverviewViewportStateOptions and shouldn't be null");
        }

        @NotNull
        public final Builder geometry(@NotNull Geometry geometry) {
            Intrinsics.j(geometry, "geometry");
            this.geometry = geometry;
            return this;
        }

        @NotNull
        public final Builder padding(@NotNull EdgeInsets padding) {
            Intrinsics.j(padding, "padding");
            this.padding = padding;
            return this;
        }

        @NotNull
        public final Builder pitch(@Nullable Double pitch) {
            this.pitch = pitch;
            return this;
        }
    }

    public /* synthetic */ OverviewViewportStateOptions(Geometry geometry, EdgeInsets edgeInsets, Double d7, Double d8, long j7, DefaultConstructorMarker defaultConstructorMarker) {
        this(geometry, edgeInsets, d7, d8, j7);
    }

    public boolean equals(@Nullable Object other) {
        if (other instanceof OverviewViewportStateOptions) {
            OverviewViewportStateOptions overviewViewportStateOptions = (OverviewViewportStateOptions) other;
            if (Intrinsics.e(this.geometry, overviewViewportStateOptions.geometry) && Intrinsics.e(this.padding, overviewViewportStateOptions.padding) && Objects.equals(this.bearing, overviewViewportStateOptions.bearing) && Objects.equals(this.pitch, overviewViewportStateOptions.pitch) && this.animationDurationMs == overviewViewportStateOptions.animationDurationMs) {
                return true;
            }
        }
        return false;
    }

    public final long getAnimationDurationMs() {
        return this.animationDurationMs;
    }

    @Nullable
    public final Double getBearing() {
        return this.bearing;
    }

    @NotNull
    public final Geometry getGeometry() {
        return this.geometry;
    }

    @NotNull
    public final EdgeInsets getPadding() {
        return this.padding;
    }

    @Nullable
    public final Double getPitch() {
        return this.pitch;
    }

    public int hashCode() {
        return Objects.hash(this.geometry, this.padding, this.bearing, this.pitch, Long.valueOf(this.animationDurationMs));
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().geometry(this.geometry).padding(this.padding).bearing(this.bearing).pitch(this.pitch).animationDurationMs(this.animationDurationMs);
    }

    @NotNull
    public String toString() {
        return "OverviewViewportStateOptions(geometry=" + this.geometry + ", padding=" + this.padding + ", bearing=" + this.bearing + ", pitch=" + this.pitch + ", animationDurationMs=" + this.animationDurationMs + ')';
    }

    private OverviewViewportStateOptions(Geometry geometry, EdgeInsets edgeInsets, Double d7, Double d8, long j7) {
        this.geometry = geometry;
        this.padding = edgeInsets;
        this.bearing = d7;
        this.pitch = d8;
        this.animationDurationMs = j7;
    }
}
