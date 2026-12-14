package com.mapbox.navigation.ui.maps.route.line.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001eBR\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "", "baseExpressionProvider", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;", "casingExpressionProvider", "trafficExpressionProvider", "restrictedSectionExpressionProvider", "trimOffset", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineTrimOffset;", "trailExpressionProvider", "trailCasingExpressionProvider", "(Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineTrimOffset;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBaseExpressionProvider", "()Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;", "getCasingExpressionProvider", "getRestrictedSectionExpressionProvider", "getTrafficExpressionProvider", "getTrailCasingExpressionProvider", "getTrailExpressionProvider", "getTrimOffset-MWEJ4U4", "()Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineTrimOffset;", "equals", "", "other", "hashCode", "", "toMutableValue", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData$MutableRouteLineDynamicData;", "toString", "", "MutableRouteLineDynamicData", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteLineDynamicData {

    @NotNull
    private final RouteLineExpressionProvider baseExpressionProvider;

    @NotNull
    private final RouteLineExpressionProvider casingExpressionProvider;

    @Nullable
    private final RouteLineExpressionProvider restrictedSectionExpressionProvider;

    @Nullable
    private final RouteLineExpressionProvider trafficExpressionProvider;

    @Nullable
    private final RouteLineExpressionProvider trailCasingExpressionProvider;

    @Nullable
    private final RouteLineExpressionProvider trailExpressionProvider;

    @Nullable
    private final RouteLineTrimOffset trimOffset;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BR\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u001e\u001a\u00020\u001fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR%\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData$MutableRouteLineDynamicData;", "", "baseExpressionProvider", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;", "casingExpressionProvider", "trafficExpressionProvider", "restrictedSectionExpressionProvider", "trimOffset", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineTrimOffset;", "trailExpressionProvider", "trailCasingExpressionProvider", "(Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineTrimOffset;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBaseExpressionProvider", "()Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;", "setBaseExpressionProvider", "(Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionProvider;)V", "getCasingExpressionProvider", "setCasingExpressionProvider", "getRestrictedSectionExpressionProvider", "setRestrictedSectionExpressionProvider", "getTrafficExpressionProvider", "setTrafficExpressionProvider", "getTrailCasingExpressionProvider", "setTrailCasingExpressionProvider", "getTrailExpressionProvider", "setTrailExpressionProvider", "getTrimOffset-MWEJ4U4", "()Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineTrimOffset;", "setTrimOffset-0QZvuK8", "(Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineTrimOffset;)V", "toImmutableValue", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineDynamicData;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MutableRouteLineDynamicData {

        @NotNull
        private RouteLineExpressionProvider baseExpressionProvider;

        @NotNull
        private RouteLineExpressionProvider casingExpressionProvider;

        @Nullable
        private RouteLineExpressionProvider restrictedSectionExpressionProvider;

        @Nullable
        private RouteLineExpressionProvider trafficExpressionProvider;

        @Nullable
        private RouteLineExpressionProvider trailCasingExpressionProvider;

        @Nullable
        private RouteLineExpressionProvider trailExpressionProvider;

        @Nullable
        private RouteLineTrimOffset trimOffset;

        public /* synthetic */ MutableRouteLineDynamicData(RouteLineExpressionProvider routeLineExpressionProvider, RouteLineExpressionProvider routeLineExpressionProvider2, RouteLineExpressionProvider routeLineExpressionProvider3, RouteLineExpressionProvider routeLineExpressionProvider4, RouteLineTrimOffset routeLineTrimOffset, RouteLineExpressionProvider routeLineExpressionProvider5, RouteLineExpressionProvider routeLineExpressionProvider6, DefaultConstructorMarker defaultConstructorMarker) {
            this(routeLineExpressionProvider, routeLineExpressionProvider2, routeLineExpressionProvider3, routeLineExpressionProvider4, routeLineTrimOffset, routeLineExpressionProvider5, routeLineExpressionProvider6);
        }

        @NotNull
        public final RouteLineExpressionProvider getBaseExpressionProvider() {
            return this.baseExpressionProvider;
        }

        @NotNull
        public final RouteLineExpressionProvider getCasingExpressionProvider() {
            return this.casingExpressionProvider;
        }

        @Nullable
        public final RouteLineExpressionProvider getRestrictedSectionExpressionProvider() {
            return this.restrictedSectionExpressionProvider;
        }

        @Nullable
        public final RouteLineExpressionProvider getTrafficExpressionProvider() {
            return this.trafficExpressionProvider;
        }

        @Nullable
        public final RouteLineExpressionProvider getTrailCasingExpressionProvider() {
            return this.trailCasingExpressionProvider;
        }

        @Nullable
        public final RouteLineExpressionProvider getTrailExpressionProvider() {
            return this.trailExpressionProvider;
        }

        @Nullable
        /* JADX INFO: renamed from: getTrimOffset-MWEJ4U4, reason: not valid java name and from getter */
        public final RouteLineTrimOffset getTrimOffset() {
            return this.trimOffset;
        }

        public final void setBaseExpressionProvider(@NotNull RouteLineExpressionProvider routeLineExpressionProvider) {
            Intrinsics.j(routeLineExpressionProvider, "<set-?>");
            this.baseExpressionProvider = routeLineExpressionProvider;
        }

        public final void setCasingExpressionProvider(@NotNull RouteLineExpressionProvider routeLineExpressionProvider) {
            Intrinsics.j(routeLineExpressionProvider, "<set-?>");
            this.casingExpressionProvider = routeLineExpressionProvider;
        }

        public final void setRestrictedSectionExpressionProvider(@Nullable RouteLineExpressionProvider routeLineExpressionProvider) {
            this.restrictedSectionExpressionProvider = routeLineExpressionProvider;
        }

        public final void setTrafficExpressionProvider(@Nullable RouteLineExpressionProvider routeLineExpressionProvider) {
            this.trafficExpressionProvider = routeLineExpressionProvider;
        }

        public final void setTrailCasingExpressionProvider(@Nullable RouteLineExpressionProvider routeLineExpressionProvider) {
            this.trailCasingExpressionProvider = routeLineExpressionProvider;
        }

        public final void setTrailExpressionProvider(@Nullable RouteLineExpressionProvider routeLineExpressionProvider) {
            this.trailExpressionProvider = routeLineExpressionProvider;
        }

        /* JADX INFO: renamed from: setTrimOffset-0QZvuK8, reason: not valid java name */
        public final void m2233setTrimOffset0QZvuK8(@Nullable RouteLineTrimOffset routeLineTrimOffset) {
            this.trimOffset = routeLineTrimOffset;
        }

        @NotNull
        public final RouteLineDynamicData toImmutableValue() {
            return new RouteLineDynamicData(this.baseExpressionProvider, this.casingExpressionProvider, this.trafficExpressionProvider, this.restrictedSectionExpressionProvider, getTrimOffset(), this.trailExpressionProvider, this.trailCasingExpressionProvider, null);
        }

        private MutableRouteLineDynamicData(RouteLineExpressionProvider routeLineExpressionProvider, RouteLineExpressionProvider routeLineExpressionProvider2, RouteLineExpressionProvider routeLineExpressionProvider3, RouteLineExpressionProvider routeLineExpressionProvider4, RouteLineTrimOffset routeLineTrimOffset, RouteLineExpressionProvider routeLineExpressionProvider5, RouteLineExpressionProvider routeLineExpressionProvider6) {
            this.baseExpressionProvider = routeLineExpressionProvider;
            this.casingExpressionProvider = routeLineExpressionProvider2;
            this.trafficExpressionProvider = routeLineExpressionProvider3;
            this.restrictedSectionExpressionProvider = routeLineExpressionProvider4;
            this.trimOffset = routeLineTrimOffset;
            this.trailExpressionProvider = routeLineExpressionProvider5;
            this.trailCasingExpressionProvider = routeLineExpressionProvider6;
        }

        public /* synthetic */ MutableRouteLineDynamicData(RouteLineExpressionProvider routeLineExpressionProvider, RouteLineExpressionProvider routeLineExpressionProvider2, RouteLineExpressionProvider routeLineExpressionProvider3, RouteLineExpressionProvider routeLineExpressionProvider4, RouteLineTrimOffset routeLineTrimOffset, RouteLineExpressionProvider routeLineExpressionProvider5, RouteLineExpressionProvider routeLineExpressionProvider6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this(routeLineExpressionProvider, routeLineExpressionProvider2, routeLineExpressionProvider3, routeLineExpressionProvider4, (i7 & 16) != 0 ? null : routeLineTrimOffset, (i7 & 32) != 0 ? null : routeLineExpressionProvider5, (i7 & 64) != 0 ? null : routeLineExpressionProvider6, null);
        }
    }

    public /* synthetic */ RouteLineDynamicData(RouteLineExpressionProvider routeLineExpressionProvider, RouteLineExpressionProvider routeLineExpressionProvider2, RouteLineExpressionProvider routeLineExpressionProvider3, RouteLineExpressionProvider routeLineExpressionProvider4, RouteLineTrimOffset routeLineTrimOffset, RouteLineExpressionProvider routeLineExpressionProvider5, RouteLineExpressionProvider routeLineExpressionProvider6, DefaultConstructorMarker defaultConstructorMarker) {
        this(routeLineExpressionProvider, routeLineExpressionProvider2, routeLineExpressionProvider3, routeLineExpressionProvider4, routeLineTrimOffset, routeLineExpressionProvider5, routeLineExpressionProvider6);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteLineDynamicData.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.route.line.model.RouteLineDynamicData");
        }
        RouteLineDynamicData routeLineDynamicData = (RouteLineDynamicData) other;
        return Intrinsics.e(this.baseExpressionProvider, routeLineDynamicData.baseExpressionProvider) && Intrinsics.e(this.casingExpressionProvider, routeLineDynamicData.casingExpressionProvider) && Intrinsics.e(this.trafficExpressionProvider, routeLineDynamicData.trafficExpressionProvider) && Intrinsics.e(this.restrictedSectionExpressionProvider, routeLineDynamicData.restrictedSectionExpressionProvider) && Intrinsics.e(getTrimOffset(), routeLineDynamicData.getTrimOffset()) && Intrinsics.e(this.trailExpressionProvider, routeLineDynamicData.trailExpressionProvider) && Intrinsics.e(this.trailCasingExpressionProvider, routeLineDynamicData.trailCasingExpressionProvider);
    }

    @NotNull
    public final RouteLineExpressionProvider getBaseExpressionProvider() {
        return this.baseExpressionProvider;
    }

    @NotNull
    public final RouteLineExpressionProvider getCasingExpressionProvider() {
        return this.casingExpressionProvider;
    }

    @Nullable
    public final RouteLineExpressionProvider getRestrictedSectionExpressionProvider() {
        return this.restrictedSectionExpressionProvider;
    }

    @Nullable
    public final RouteLineExpressionProvider getTrafficExpressionProvider() {
        return this.trafficExpressionProvider;
    }

    @Nullable
    public final RouteLineExpressionProvider getTrailCasingExpressionProvider() {
        return this.trailCasingExpressionProvider;
    }

    @Nullable
    public final RouteLineExpressionProvider getTrailExpressionProvider() {
        return this.trailExpressionProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: getTrimOffset-MWEJ4U4, reason: not valid java name and from getter */
    public final RouteLineTrimOffset getTrimOffset() {
        return this.trimOffset;
    }

    public int hashCode() {
        int iHashCode = ((this.baseExpressionProvider.hashCode() * 31) + this.casingExpressionProvider.hashCode()) * 31;
        RouteLineExpressionProvider routeLineExpressionProvider = this.trafficExpressionProvider;
        int iHashCode2 = (iHashCode + (routeLineExpressionProvider == null ? 0 : routeLineExpressionProvider.hashCode())) * 31;
        RouteLineExpressionProvider routeLineExpressionProvider2 = this.restrictedSectionExpressionProvider;
        int iHashCode3 = (iHashCode2 + (routeLineExpressionProvider2 == null ? 0 : routeLineExpressionProvider2.hashCode())) * 31;
        RouteLineTrimOffset trimOffset = getTrimOffset();
        int iM2253hashCodeimpl = (iHashCode3 + (trimOffset == null ? 0 : RouteLineTrimOffset.m2253hashCodeimpl(trimOffset.m2255unboximpl()))) * 31;
        RouteLineExpressionProvider routeLineExpressionProvider3 = this.trailExpressionProvider;
        int iHashCode4 = (iM2253hashCodeimpl + (routeLineExpressionProvider3 == null ? 0 : routeLineExpressionProvider3.hashCode())) * 31;
        RouteLineExpressionProvider routeLineExpressionProvider4 = this.trailCasingExpressionProvider;
        return iHashCode4 + (routeLineExpressionProvider4 != null ? routeLineExpressionProvider4.hashCode() : 0);
    }

    @NotNull
    public final MutableRouteLineDynamicData toMutableValue() {
        return new MutableRouteLineDynamicData(this.baseExpressionProvider, this.casingExpressionProvider, this.trafficExpressionProvider, this.restrictedSectionExpressionProvider, getTrimOffset(), this.trailExpressionProvider, this.trailCasingExpressionProvider, null);
    }

    @NotNull
    public String toString() {
        return "RouteLineDynamicData(baseExpressionProvider=" + this.baseExpressionProvider + ", casingExpressionProvider=" + this.casingExpressionProvider + ", trafficExpressionProvider=" + this.trafficExpressionProvider + ", restrictedSectionExpressionProvider=" + this.restrictedSectionExpressionProvider + ",trimOffset=" + getTrimOffset() + ",trailExpressionProvider=" + this.trailExpressionProvider + ",trailCasingExpressionProvider=" + this.trailCasingExpressionProvider + ",)";
    }

    private RouteLineDynamicData(RouteLineExpressionProvider routeLineExpressionProvider, RouteLineExpressionProvider routeLineExpressionProvider2, RouteLineExpressionProvider routeLineExpressionProvider3, RouteLineExpressionProvider routeLineExpressionProvider4, RouteLineTrimOffset routeLineTrimOffset, RouteLineExpressionProvider routeLineExpressionProvider5, RouteLineExpressionProvider routeLineExpressionProvider6) {
        this.baseExpressionProvider = routeLineExpressionProvider;
        this.casingExpressionProvider = routeLineExpressionProvider2;
        this.trafficExpressionProvider = routeLineExpressionProvider3;
        this.restrictedSectionExpressionProvider = routeLineExpressionProvider4;
        this.trimOffset = routeLineTrimOffset;
        this.trailExpressionProvider = routeLineExpressionProvider5;
        this.trailCasingExpressionProvider = routeLineExpressionProvider6;
    }

    public /* synthetic */ RouteLineDynamicData(RouteLineExpressionProvider routeLineExpressionProvider, RouteLineExpressionProvider routeLineExpressionProvider2, RouteLineExpressionProvider routeLineExpressionProvider3, RouteLineExpressionProvider routeLineExpressionProvider4, RouteLineTrimOffset routeLineTrimOffset, RouteLineExpressionProvider routeLineExpressionProvider5, RouteLineExpressionProvider routeLineExpressionProvider6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(routeLineExpressionProvider, routeLineExpressionProvider2, routeLineExpressionProvider3, routeLineExpressionProvider4, (i7 & 16) != 0 ? null : routeLineTrimOffset, (i7 & 32) != 0 ? null : routeLineExpressionProvider5, (i7 & 64) != 0 ? null : routeLineExpressionProvider6, null);
    }
}
