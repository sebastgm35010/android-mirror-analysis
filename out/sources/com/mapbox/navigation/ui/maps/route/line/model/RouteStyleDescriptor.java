package com.mapbox.navigation.ui.maps.route.line.model;

import androidx.annotation.ColorInt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteStyleDescriptor;", "", "routeIdentifier", "", "lineColor", "", "lineCasingColor", "(Ljava/lang/String;II)V", "getLineCasingColor", "()I", "getLineColor", "getRouteIdentifier", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouteStyleDescriptor {
    private final int lineCasingColor;
    private final int lineColor;

    @NotNull
    private final String routeIdentifier;

    public RouteStyleDescriptor(@NotNull String routeIdentifier, @ColorInt int i7, @ColorInt int i8) {
        Intrinsics.j(routeIdentifier, "routeIdentifier");
        this.routeIdentifier = routeIdentifier;
        this.lineColor = i7;
        this.lineCasingColor = i8;
    }

    public static /* synthetic */ RouteStyleDescriptor copy$default(RouteStyleDescriptor routeStyleDescriptor, String str, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = routeStyleDescriptor.routeIdentifier;
        }
        if ((i9 & 2) != 0) {
            i7 = routeStyleDescriptor.lineColor;
        }
        if ((i9 & 4) != 0) {
            i8 = routeStyleDescriptor.lineCasingColor;
        }
        return routeStyleDescriptor.copy(str, i7, i8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRouteIdentifier() {
        return this.routeIdentifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLineColor() {
        return this.lineColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLineCasingColor() {
        return this.lineCasingColor;
    }

    @NotNull
    public final RouteStyleDescriptor copy(@NotNull String routeIdentifier, @ColorInt int lineColor, @ColorInt int lineCasingColor) {
        Intrinsics.j(routeIdentifier, "routeIdentifier");
        return new RouteStyleDescriptor(routeIdentifier, lineColor, lineCasingColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteStyleDescriptor)) {
            return false;
        }
        RouteStyleDescriptor routeStyleDescriptor = (RouteStyleDescriptor) other;
        return Intrinsics.e(this.routeIdentifier, routeStyleDescriptor.routeIdentifier) && this.lineColor == routeStyleDescriptor.lineColor && this.lineCasingColor == routeStyleDescriptor.lineCasingColor;
    }

    public final int getLineCasingColor() {
        return this.lineCasingColor;
    }

    public final int getLineColor() {
        return this.lineColor;
    }

    @NotNull
    public final String getRouteIdentifier() {
        return this.routeIdentifier;
    }

    public int hashCode() {
        return (((this.routeIdentifier.hashCode() * 31) + Integer.hashCode(this.lineColor)) * 31) + Integer.hashCode(this.lineCasingColor);
    }

    @NotNull
    public String toString() {
        return "RouteStyleDescriptor(routeIdentifier=" + this.routeIdentifier + ", lineColor=" + this.lineColor + ", lineCasingColor=" + this.lineCasingColor + ')';
    }
}
