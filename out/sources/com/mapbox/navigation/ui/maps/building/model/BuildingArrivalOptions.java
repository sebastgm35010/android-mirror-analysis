package com.mapbox.navigation.ui.maps.building.model;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.building.model.MapboxBuildingHighlightOptions, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/model/MapboxBuildingHighlightOptions;", "", "fillExtrusionColor", "", "fillExtrusionOpacity", "", "(ID)V", "getFillExtrusionColor", "()I", "getFillExtrusionOpacity", "()D", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/maps/building/model/MapboxBuildingHighlightOptions$Builder;", "toString", "", "Builder", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BuildingArrivalOptions {
    private final int fillExtrusionColor;
    private final double fillExtrusionOpacity;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.building.model.MapboxBuildingHighlightOptions$Builder */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0003\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/model/MapboxBuildingHighlightOptions$Builder;", "", "()V", "fillExtrusionColor", "", "fillExtrusionOpacity", "", "build", "Lcom/mapbox/navigation/ui/maps/building/model/MapboxBuildingHighlightOptions;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private int fillExtrusionColor = Color.parseColor("#FC2B14");
        private double fillExtrusionOpacity = 0.6d;

        @NotNull
        public final BuildingArrivalOptions build() {
            return new BuildingArrivalOptions(this.fillExtrusionColor, this.fillExtrusionOpacity, null);
        }

        @NotNull
        public final Builder fillExtrusionColor(@ColorInt int fillExtrusionColor) {
            this.fillExtrusionColor = fillExtrusionColor;
            return this;
        }

        @NotNull
        public final Builder fillExtrusionOpacity(double fillExtrusionOpacity) {
            this.fillExtrusionOpacity = fillExtrusionOpacity;
            return this;
        }
    }

    public /* synthetic */ BuildingArrivalOptions(int i7, double d7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, d7);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(BuildingArrivalOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.building.model.MapboxBuildingHighlightOptions");
        }
        BuildingArrivalOptions buildingArrivalOptions = (BuildingArrivalOptions) other;
        return this.fillExtrusionColor == buildingArrivalOptions.fillExtrusionColor && this.fillExtrusionOpacity == buildingArrivalOptions.fillExtrusionOpacity;
    }

    public final int getFillExtrusionColor() {
        return this.fillExtrusionColor;
    }

    public final double getFillExtrusionOpacity() {
        return this.fillExtrusionOpacity;
    }

    public int hashCode() {
        return (Integer.hashCode(this.fillExtrusionColor) * 31) + Double.hashCode(this.fillExtrusionOpacity);
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.fillExtrusionColor(getFillExtrusionColor());
        builder.fillExtrusionOpacity(getFillExtrusionOpacity());
        return builder;
    }

    @NotNull
    public String toString() {
        return "BuildingArrivalOptions(fillExtrusionColor=" + this.fillExtrusionColor + ", fillExtrusionOpacity=" + this.fillExtrusionOpacity + ')';
    }

    private BuildingArrivalOptions(int i7, double d7) {
        this.fillExtrusionColor = i7;
        this.fillExtrusionOpacity = d7;
    }
}
