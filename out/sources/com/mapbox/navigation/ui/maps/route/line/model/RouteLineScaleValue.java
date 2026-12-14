package com.mapbox.navigation.ui.maps.route.line.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineScaleValue;", "", "scaleStop", "", "scaleMultiplier", "scale", "(FFF)V", "getScale", "()F", "getScaleMultiplier", "getScaleStop", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouteLineScaleValue {
    private final float scale;
    private final float scaleMultiplier;
    private final float scaleStop;

    public RouteLineScaleValue(float f7, float f8, float f9) {
        this.scaleStop = f7;
        this.scaleMultiplier = f8;
        this.scale = f9;
    }

    public static /* synthetic */ RouteLineScaleValue copy$default(RouteLineScaleValue routeLineScaleValue, float f7, float f8, float f9, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            f7 = routeLineScaleValue.scaleStop;
        }
        if ((i7 & 2) != 0) {
            f8 = routeLineScaleValue.scaleMultiplier;
        }
        if ((i7 & 4) != 0) {
            f9 = routeLineScaleValue.scale;
        }
        return routeLineScaleValue.copy(f7, f8, f9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getScaleStop() {
        return this.scaleStop;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getScaleMultiplier() {
        return this.scaleMultiplier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    @NotNull
    public final RouteLineScaleValue copy(float scaleStop, float scaleMultiplier, float scale) {
        return new RouteLineScaleValue(scaleStop, scaleMultiplier, scale);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteLineScaleValue)) {
            return false;
        }
        RouteLineScaleValue routeLineScaleValue = (RouteLineScaleValue) other;
        return Intrinsics.e(Float.valueOf(this.scaleStop), Float.valueOf(routeLineScaleValue.scaleStop)) && Intrinsics.e(Float.valueOf(this.scaleMultiplier), Float.valueOf(routeLineScaleValue.scaleMultiplier)) && Intrinsics.e(Float.valueOf(this.scale), Float.valueOf(routeLineScaleValue.scale));
    }

    public final float getScale() {
        return this.scale;
    }

    public final float getScaleMultiplier() {
        return this.scaleMultiplier;
    }

    public final float getScaleStop() {
        return this.scaleStop;
    }

    public int hashCode() {
        return (((Float.hashCode(this.scaleStop) * 31) + Float.hashCode(this.scaleMultiplier)) * 31) + Float.hashCode(this.scale);
    }

    @NotNull
    public String toString() {
        return "RouteLineScaleValue(scaleStop=" + this.scaleStop + ", scaleMultiplier=" + this.scaleMultiplier + ", scale=" + this.scale + ')';
    }
}
