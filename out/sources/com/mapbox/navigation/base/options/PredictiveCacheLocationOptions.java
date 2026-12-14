package com.mapbox.navigation.base.options;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "", "currentLocationRadiusInMeters", "", "routeBufferRadiusInMeters", "destinationLocationRadiusInMeters", "(III)V", "getCurrentLocationRadiusInMeters", "()I", "getDestinationLocationRadiusInMeters", "getRouteBufferRadiusInMeters", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions$Builder;", "toString", "", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PredictiveCacheLocationOptions {
    private final int currentLocationRadiusInMeters;
    private final int destinationLocationRadiusInMeters;
    private final int routeBufferRadiusInMeters;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions$Builder;", "", "()V", "currentLocationRadiusInMeters", "", "destinationLocationRadiusInMeters", "routeBufferRadiusInMeters", "build", "Lcom/mapbox/navigation/base/options/PredictiveCacheLocationOptions;", "radiusInMeters", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private int currentLocationRadiusInMeters = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
        private int routeBufferRadiusInMeters = 50000;
        private int destinationLocationRadiusInMeters = 50000;

        @NotNull
        public final PredictiveCacheLocationOptions build() {
            return new PredictiveCacheLocationOptions(this.currentLocationRadiusInMeters, this.routeBufferRadiusInMeters, this.destinationLocationRadiusInMeters, null);
        }

        @NotNull
        public final Builder currentLocationRadiusInMeters(int radiusInMeters) {
            this.currentLocationRadiusInMeters = radiusInMeters;
            return this;
        }

        @NotNull
        public final Builder destinationLocationRadiusInMeters(int radiusInMeters) {
            this.destinationLocationRadiusInMeters = radiusInMeters;
            return this;
        }

        @NotNull
        public final Builder routeBufferRadiusInMeters(int radiusInMeters) {
            this.routeBufferRadiusInMeters = radiusInMeters;
            return this;
        }
    }

    public /* synthetic */ PredictiveCacheLocationOptions(int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, i8, i9);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(PredictiveCacheLocationOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.PredictiveCacheLocationOptions");
        }
        PredictiveCacheLocationOptions predictiveCacheLocationOptions = (PredictiveCacheLocationOptions) other;
        return this.currentLocationRadiusInMeters == predictiveCacheLocationOptions.currentLocationRadiusInMeters && this.routeBufferRadiusInMeters == predictiveCacheLocationOptions.routeBufferRadiusInMeters && this.destinationLocationRadiusInMeters == predictiveCacheLocationOptions.destinationLocationRadiusInMeters;
    }

    public final int getCurrentLocationRadiusInMeters() {
        return this.currentLocationRadiusInMeters;
    }

    public final int getDestinationLocationRadiusInMeters() {
        return this.destinationLocationRadiusInMeters;
    }

    public final int getRouteBufferRadiusInMeters() {
        return this.routeBufferRadiusInMeters;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.currentLocationRadiusInMeters) * 31) + Integer.hashCode(this.routeBufferRadiusInMeters)) * 31) + Integer.hashCode(this.destinationLocationRadiusInMeters);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.currentLocationRadiusInMeters(getCurrentLocationRadiusInMeters());
        builder.routeBufferRadiusInMeters(getRouteBufferRadiusInMeters());
        builder.destinationLocationRadiusInMeters(getDestinationLocationRadiusInMeters());
        return builder;
    }

    @NotNull
    public String toString() {
        return "PredictiveCacheLocationOptions(currentLocationRadiusInMeters=" + this.currentLocationRadiusInMeters + ", routeBufferRadiusInMeters=" + this.routeBufferRadiusInMeters + ", destinationLocationRadiusInMeters=" + this.destinationLocationRadiusInMeters + ')';
    }

    private PredictiveCacheLocationOptions(int i7, int i8, int i9) {
        this.currentLocationRadiusInMeters = i7;
        this.routeBufferRadiusInMeters = i8;
        this.destinationLocationRadiusInMeters = i9;
    }
}
