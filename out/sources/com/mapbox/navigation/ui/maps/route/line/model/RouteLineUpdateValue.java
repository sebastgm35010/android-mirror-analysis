package com.mapbox.navigation.ui.maps.route.line.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB)\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineUpdateValue;", "", "primaryRouteLineDynamicData", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "alternativeRouteLinesDynamicData", "", "routeLineMaskingLayerDynamicData", "(Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;Ljava/util/List;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;)V", "getAlternativeRouteLinesDynamicData", "()Ljava/util/List;", "ignorePrimaryRouteLineData", "", "getIgnorePrimaryRouteLineData$libnavui_maps_release", "()Z", "setIgnorePrimaryRouteLineData$libnavui_maps_release", "(Z)V", "getPrimaryRouteLineDynamicData", "()Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "getRouteLineMaskingLayerDynamicData", "equals", "other", "hashCode", "", "toMutableValue", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineUpdateValue$MutableRouteLineUpdateValue;", "toString", "", "MutableRouteLineUpdateValue", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteLineUpdateValue {

    @NotNull
    private final List<RouteLineDynamicData> alternativeRouteLinesDynamicData;
    private boolean ignorePrimaryRouteLineData;

    @NotNull
    private final RouteLineDynamicData primaryRouteLineDynamicData;

    @Nullable
    private final RouteLineDynamicData routeLineMaskingLayerDynamicData;

    public RouteLineUpdateValue(@NotNull RouteLineDynamicData primaryRouteLineDynamicData, @NotNull List<RouteLineDynamicData> alternativeRouteLinesDynamicData, @Nullable RouteLineDynamicData routeLineDynamicData) {
        Intrinsics.j(primaryRouteLineDynamicData, "primaryRouteLineDynamicData");
        Intrinsics.j(alternativeRouteLinesDynamicData, "alternativeRouteLinesDynamicData");
        this.primaryRouteLineDynamicData = primaryRouteLineDynamicData;
        this.alternativeRouteLinesDynamicData = alternativeRouteLinesDynamicData;
        this.routeLineMaskingLayerDynamicData = routeLineDynamicData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteLineUpdateValue.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.route.line.model.RouteLineUpdateValue");
        }
        RouteLineUpdateValue routeLineUpdateValue = (RouteLineUpdateValue) other;
        return Intrinsics.e(this.primaryRouteLineDynamicData, routeLineUpdateValue.primaryRouteLineDynamicData) && Intrinsics.e(this.alternativeRouteLinesDynamicData, routeLineUpdateValue.alternativeRouteLinesDynamicData) && Intrinsics.e(this.routeLineMaskingLayerDynamicData, routeLineUpdateValue.routeLineMaskingLayerDynamicData);
    }

    @NotNull
    public final List<RouteLineDynamicData> getAlternativeRouteLinesDynamicData() {
        return this.alternativeRouteLinesDynamicData;
    }

    /* JADX INFO: renamed from: getIgnorePrimaryRouteLineData$libnavui_maps_release, reason: from getter */
    public final boolean getIgnorePrimaryRouteLineData() {
        return this.ignorePrimaryRouteLineData;
    }

    @NotNull
    public final RouteLineDynamicData getPrimaryRouteLineDynamicData() {
        return this.primaryRouteLineDynamicData;
    }

    @Nullable
    public final RouteLineDynamicData getRouteLineMaskingLayerDynamicData() {
        return this.routeLineMaskingLayerDynamicData;
    }

    public int hashCode() {
        int iHashCode = ((this.primaryRouteLineDynamicData.hashCode() * 31) + this.alternativeRouteLinesDynamicData.hashCode()) * 31;
        RouteLineDynamicData routeLineDynamicData = this.routeLineMaskingLayerDynamicData;
        return iHashCode + (routeLineDynamicData != null ? routeLineDynamicData.hashCode() : 0);
    }

    public final void setIgnorePrimaryRouteLineData$libnavui_maps_release(boolean z6) {
        this.ignorePrimaryRouteLineData = z6;
    }

    @NotNull
    public final MutableRouteLineUpdateValue toMutableValue() {
        MutableRouteLineUpdateValue mutableRouteLineUpdateValue = new MutableRouteLineUpdateValue(this.primaryRouteLineDynamicData, this.alternativeRouteLinesDynamicData, this.routeLineMaskingLayerDynamicData);
        mutableRouteLineUpdateValue.setIgnorePrimaryRouteLineData$libnavui_maps_release(getIgnorePrimaryRouteLineData());
        return mutableRouteLineUpdateValue;
    }

    @NotNull
    public String toString() {
        return "RouteLineUpdateValue(primaryRouteLineDynamicData=" + this.primaryRouteLineDynamicData + ", alternativeRouteLinesDynamicData=" + this.alternativeRouteLinesDynamicData + ",routeLineMaskingLayerDynamicData=" + this.routeLineMaskingLayerDynamicData + ')';
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0018\u001a\u00020\u0019R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineUpdateValue$MutableRouteLineUpdateValue;", "", "primaryRouteLineDynamicData", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "alternativeRouteLinesDynamicData", "", "routeLineMaskingLayerDynamicData", "(Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;Ljava/util/List;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;)V", "getAlternativeRouteLinesDynamicData", "()Ljava/util/List;", "setAlternativeRouteLinesDynamicData", "(Ljava/util/List;)V", "ignorePrimaryRouteLineData", "", "getIgnorePrimaryRouteLineData$libnavui_maps_release", "()Z", "setIgnorePrimaryRouteLineData$libnavui_maps_release", "(Z)V", "getPrimaryRouteLineDynamicData", "()Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "setPrimaryRouteLineDynamicData", "(Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;)V", "getRouteLineMaskingLayerDynamicData", "setRouteLineMaskingLayerDynamicData", "toImmutableValue", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineUpdateValue;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MutableRouteLineUpdateValue {

        @NotNull
        private List<RouteLineDynamicData> alternativeRouteLinesDynamicData;
        private boolean ignorePrimaryRouteLineData;

        @NotNull
        private RouteLineDynamicData primaryRouteLineDynamicData;

        @Nullable
        private RouteLineDynamicData routeLineMaskingLayerDynamicData;

        public MutableRouteLineUpdateValue(@NotNull RouteLineDynamicData primaryRouteLineDynamicData, @NotNull List<RouteLineDynamicData> alternativeRouteLinesDynamicData, @Nullable RouteLineDynamicData routeLineDynamicData) {
            Intrinsics.j(primaryRouteLineDynamicData, "primaryRouteLineDynamicData");
            Intrinsics.j(alternativeRouteLinesDynamicData, "alternativeRouteLinesDynamicData");
            this.primaryRouteLineDynamicData = primaryRouteLineDynamicData;
            this.alternativeRouteLinesDynamicData = alternativeRouteLinesDynamicData;
            this.routeLineMaskingLayerDynamicData = routeLineDynamicData;
        }

        @NotNull
        public final List<RouteLineDynamicData> getAlternativeRouteLinesDynamicData() {
            return this.alternativeRouteLinesDynamicData;
        }

        /* JADX INFO: renamed from: getIgnorePrimaryRouteLineData$libnavui_maps_release, reason: from getter */
        public final boolean getIgnorePrimaryRouteLineData() {
            return this.ignorePrimaryRouteLineData;
        }

        @NotNull
        public final RouteLineDynamicData getPrimaryRouteLineDynamicData() {
            return this.primaryRouteLineDynamicData;
        }

        @Nullable
        public final RouteLineDynamicData getRouteLineMaskingLayerDynamicData() {
            return this.routeLineMaskingLayerDynamicData;
        }

        public final void setAlternativeRouteLinesDynamicData(@NotNull List<RouteLineDynamicData> list) {
            Intrinsics.j(list, "<set-?>");
            this.alternativeRouteLinesDynamicData = list;
        }

        public final void setIgnorePrimaryRouteLineData$libnavui_maps_release(boolean z6) {
            this.ignorePrimaryRouteLineData = z6;
        }

        public final void setPrimaryRouteLineDynamicData(@NotNull RouteLineDynamicData routeLineDynamicData) {
            Intrinsics.j(routeLineDynamicData, "<set-?>");
            this.primaryRouteLineDynamicData = routeLineDynamicData;
        }

        public final void setRouteLineMaskingLayerDynamicData(@Nullable RouteLineDynamicData routeLineDynamicData) {
            this.routeLineMaskingLayerDynamicData = routeLineDynamicData;
        }

        @NotNull
        public final RouteLineUpdateValue toImmutableValue() {
            RouteLineUpdateValue routeLineUpdateValue = new RouteLineUpdateValue(this.primaryRouteLineDynamicData, this.alternativeRouteLinesDynamicData, this.routeLineMaskingLayerDynamicData);
            routeLineUpdateValue.setIgnorePrimaryRouteLineData$libnavui_maps_release(getIgnorePrimaryRouteLineData());
            return routeLineUpdateValue;
        }

        public /* synthetic */ MutableRouteLineUpdateValue(RouteLineDynamicData routeLineDynamicData, List list, RouteLineDynamicData routeLineDynamicData2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this(routeLineDynamicData, list, (i7 & 4) != 0 ? null : routeLineDynamicData2);
        }
    }

    public /* synthetic */ RouteLineUpdateValue(RouteLineDynamicData routeLineDynamicData, List list, RouteLineDynamicData routeLineDynamicData2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(routeLineDynamicData, list, (i7 & 4) != 0 ? null : routeLineDynamicData2);
    }
}
