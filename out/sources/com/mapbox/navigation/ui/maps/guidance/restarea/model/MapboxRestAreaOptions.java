package com.mapbox.navigation.ui.maps.guidance.restarea.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/MapboxRestAreaOptions;", "", "desiredGuideMapWidth", "", "(I)V", "getDesiredGuideMapWidth", "()I", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/MapboxRestAreaOptions$Builder;", "toString", "", "Builder", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxRestAreaOptions {
    private final int desiredGuideMapWidth;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/MapboxRestAreaOptions$Builder;", "", "()V", "desiredGuideMapWidth", "", "build", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/MapboxRestAreaOptions;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private int desiredGuideMapWidth = 600;

        @NotNull
        public final MapboxRestAreaOptions build() {
            return new MapboxRestAreaOptions(this.desiredGuideMapWidth, null);
        }

        @NotNull
        public final Builder desiredGuideMapWidth(int desiredGuideMapWidth) {
            this.desiredGuideMapWidth = desiredGuideMapWidth;
            return this;
        }
    }

    public /* synthetic */ MapboxRestAreaOptions(int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(MapboxRestAreaOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return this.desiredGuideMapWidth == ((MapboxRestAreaOptions) other).desiredGuideMapWidth;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.guidance.restarea.model.MapboxRestAreaOptions");
    }

    public final int getDesiredGuideMapWidth() {
        return this.desiredGuideMapWidth;
    }

    public int hashCode() {
        return Integer.hashCode(this.desiredGuideMapWidth);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.desiredGuideMapWidth(getDesiredGuideMapWidth());
        return builder;
    }

    @NotNull
    public String toString() {
        return "MapboxRestAreaOptions(desiredGuideMapWidth=" + this.desiredGuideMapWidth + ')';
    }

    private MapboxRestAreaOptions(int i7) {
        this.desiredGuideMapWidth = i7;
    }
}
