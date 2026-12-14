package com.mapbox.navigation.ui.maps.route.line.model;

import androidx.annotation.DrawableRes;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u00012B\u0087\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\n\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0002\u0010\u0017J\u0013\u0010,\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010.\u001a\u00020\u0007H\u0016J\u0006\u0010/\u001a\u000200J\b\u00101\u001a\u00020\u000bH\u0016R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0016\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 ¨\u00063"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineResources;", "", "routeLineColorResources", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineColorResources;", "roundedLineCap", "", "originWaypointIcon", "", "destinationWaypointIcon", "trafficBackfillRoadClasses", "", "", "routeLineScaleExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "routeCasingLineScaleExpression", "routeTrafficLineScaleExpression", "alternativeRouteLineScaleExpression", "alternativeRouteCasingLineScaleExpression", "alternativeRouteTrafficLineScaleExpression", "restrictedRoadDashArray", "", "restrictedRoadOpacity", "restrictedRoadLineWidth", "(Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineColorResources;ZIILjava/util/List;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;Ljava/util/List;DD)V", "getAlternativeRouteCasingLineScaleExpression", "()Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "getAlternativeRouteLineScaleExpression", "getAlternativeRouteTrafficLineScaleExpression", "getDestinationWaypointIcon", "()I", "getOriginWaypointIcon", "getRestrictedRoadDashArray", "()Ljava/util/List;", "getRestrictedRoadLineWidth", "()D", "getRestrictedRoadOpacity", "getRoundedLineCap", "()Z", "getRouteCasingLineScaleExpression", "getRouteLineColorResources", "()Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineColorResources;", "getRouteLineScaleExpression", "getRouteTrafficLineScaleExpression", "getTrafficBackfillRoadClasses", "equals", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineResources$Builder;", "toString", "Builder", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteLineResources {

    @NotNull
    private final Expression alternativeRouteCasingLineScaleExpression;

    @NotNull
    private final Expression alternativeRouteLineScaleExpression;

    @NotNull
    private final Expression alternativeRouteTrafficLineScaleExpression;
    private final int destinationWaypointIcon;
    private final int originWaypointIcon;

    @NotNull
    private final List<Double> restrictedRoadDashArray;
    private final double restrictedRoadLineWidth;
    private final double restrictedRoadOpacity;
    private final boolean roundedLineCap;

    @NotNull
    private final Expression routeCasingLineScaleExpression;

    @NotNull
    private final RouteLineColorResources routeLineColorResources;

    @NotNull
    private final Expression routeLineScaleExpression;

    @NotNull
    private final Expression routeTrafficLineScaleExpression;

    @NotNull
    private final List<String> trafficBackfillRoadClasses;

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0004J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u0007\u001a\u00020\u00002\b\b\u0001\u0010\u001b\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\u001b\u001a\u00020\bJ\u0014\u0010\n\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0004J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0004J\u0014\u0010\u0016\u001a\u00020\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineResources$Builder;", "", "()V", "alternativeRouteCasingLineScaleExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "alternativeRouteLineScaleExpression", "alternativeRouteTrafficLineScaleExpression", "destinationWaypointIcon", "", "originWaypointIcon", "restrictedRoadDashArray", "", "", "restrictedRoadLineWidth", "restrictedRoadOpacity", "roundedLineCap", "", "routeCasingLineScaleExpression", "routeLineColorResources", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineColorResources;", "routeLineScaleExpression", "routeTrafficLineScaleExpression", "trafficBackfillRoadClasses", "", "expression", "build", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineResources;", "resource", "dashArray", "width", "opacity", "roundLineCap", "roadClasses", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private Expression alternativeRouteCasingLineScaleExpression;

        @NotNull
        private Expression alternativeRouteLineScaleExpression;

        @NotNull
        private Expression alternativeRouteTrafficLineScaleExpression;
        private int destinationWaypointIcon;
        private int originWaypointIcon;

        @NotNull
        private List<Double> restrictedRoadDashArray;
        private double restrictedRoadLineWidth;
        private double restrictedRoadOpacity;
        private boolean roundedLineCap = true;

        @NotNull
        private Expression routeCasingLineScaleExpression;

        @Nullable
        private RouteLineColorResources routeLineColorResources;

        @NotNull
        private Expression routeLineScaleExpression;

        @NotNull
        private Expression routeTrafficLineScaleExpression;

        @NotNull
        private List<String> trafficBackfillRoadClasses;

        public Builder() {
            RouteLayerConstants routeLayerConstants = RouteLayerConstants.INSTANCE;
            this.originWaypointIcon = routeLayerConstants.getORIGIN_WAYPOINT_ICON$libnavui_maps_release();
            this.destinationWaypointIcon = routeLayerConstants.getDESTINATION_WAYPOINT_ICON$libnavui_maps_release();
            this.trafficBackfillRoadClasses = routeLayerConstants.getTRAFFIC_BACKFILL_ROAD_CLASSES$libnavui_maps_release();
            this.restrictedRoadDashArray = routeLayerConstants.getRESTRICTED_ROAD_DASH_ARRAY$libnavui_maps_release();
            this.restrictedRoadOpacity = 1.0d;
            this.restrictedRoadLineWidth = 7.0d;
            MapboxRouteLineUtils mapboxRouteLineUtils = MapboxRouteLineUtils.INSTANCE;
            this.routeLineScaleExpression = mapboxRouteLineUtils.buildScalingExpression$libnavui_maps_release(f.n(new RouteLineScaleValue(4.0f, 3.0f, 1.0f), new RouteLineScaleValue(10.0f, 4.0f, 1.0f), new RouteLineScaleValue(13.0f, 6.0f, 1.0f), new RouteLineScaleValue(16.0f, 10.0f, 1.0f), new RouteLineScaleValue(19.0f, 14.0f, 1.0f), new RouteLineScaleValue(22.0f, 18.0f, 1.0f)));
            this.routeCasingLineScaleExpression = mapboxRouteLineUtils.buildScalingExpression$libnavui_maps_release(f.n(new RouteLineScaleValue(10.0f, 7.0f, 1.0f), new RouteLineScaleValue(14.0f, 10.5f, 1.0f), new RouteLineScaleValue(16.5f, 15.5f, 1.0f), new RouteLineScaleValue(19.0f, 24.0f, 1.0f), new RouteLineScaleValue(22.0f, 29.0f, 1.0f)));
            this.routeTrafficLineScaleExpression = mapboxRouteLineUtils.buildScalingExpression$libnavui_maps_release(f.n(new RouteLineScaleValue(4.0f, 3.0f, 1.0f), new RouteLineScaleValue(10.0f, 4.0f, 1.0f), new RouteLineScaleValue(13.0f, 6.0f, 1.0f), new RouteLineScaleValue(16.0f, 10.0f, 1.0f), new RouteLineScaleValue(19.0f, 14.0f, 1.0f), new RouteLineScaleValue(22.0f, 18.0f, 1.0f)));
            this.alternativeRouteLineScaleExpression = mapboxRouteLineUtils.buildScalingExpression$libnavui_maps_release(f.n(new RouteLineScaleValue(4.0f, 3.0f, 1.0f), new RouteLineScaleValue(10.0f, 4.0f, 1.0f), new RouteLineScaleValue(13.0f, 6.0f, 1.0f), new RouteLineScaleValue(16.0f, 10.0f, 1.0f), new RouteLineScaleValue(19.0f, 14.0f, 1.0f), new RouteLineScaleValue(22.0f, 18.0f, 1.0f)));
            this.alternativeRouteCasingLineScaleExpression = mapboxRouteLineUtils.buildScalingExpression$libnavui_maps_release(f.n(new RouteLineScaleValue(10.0f, 7.0f, 1.0f), new RouteLineScaleValue(14.0f, 10.5f, 1.0f), new RouteLineScaleValue(16.5f, 15.5f, 1.0f), new RouteLineScaleValue(19.0f, 24.0f, 1.0f), new RouteLineScaleValue(22.0f, 29.0f, 1.0f)));
            this.alternativeRouteTrafficLineScaleExpression = mapboxRouteLineUtils.buildScalingExpression$libnavui_maps_release(f.n(new RouteLineScaleValue(4.0f, 3.0f, 1.0f), new RouteLineScaleValue(10.0f, 4.0f, 1.0f), new RouteLineScaleValue(13.0f, 6.0f, 1.0f), new RouteLineScaleValue(16.0f, 10.0f, 1.0f), new RouteLineScaleValue(19.0f, 14.0f, 1.0f), new RouteLineScaleValue(22.0f, 18.0f, 1.0f)));
        }

        @NotNull
        public final Builder alternativeRouteCasingLineScaleExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            this.alternativeRouteCasingLineScaleExpression = expression;
            return this;
        }

        @NotNull
        public final Builder alternativeRouteLineScaleExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            this.alternativeRouteLineScaleExpression = expression;
            return this;
        }

        @NotNull
        public final Builder alternativeRouteTrafficLineScaleExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            this.alternativeRouteTrafficLineScaleExpression = expression;
            return this;
        }

        @NotNull
        public final RouteLineResources build() {
            RouteLineColorResources routeLineColorResourcesBuild = this.routeLineColorResources;
            if (routeLineColorResourcesBuild == null) {
                routeLineColorResourcesBuild = new RouteLineColorResources.Builder().build();
            }
            return new RouteLineResources(routeLineColorResourcesBuild, this.roundedLineCap, this.originWaypointIcon, this.destinationWaypointIcon, this.trafficBackfillRoadClasses, this.routeLineScaleExpression, this.routeCasingLineScaleExpression, this.routeTrafficLineScaleExpression, this.alternativeRouteLineScaleExpression, this.alternativeRouteCasingLineScaleExpression, this.alternativeRouteTrafficLineScaleExpression, this.restrictedRoadDashArray, this.restrictedRoadOpacity, this.restrictedRoadLineWidth, null);
        }

        @NotNull
        public final Builder destinationWaypointIcon(@DrawableRes int resource) {
            this.destinationWaypointIcon = resource;
            return this;
        }

        @NotNull
        public final Builder originWaypointIcon(@DrawableRes int resource) {
            this.originWaypointIcon = resource;
            return this;
        }

        @NotNull
        public final Builder restrictedRoadDashArray(@NotNull List<Double> dashArray) {
            Intrinsics.j(dashArray, "dashArray");
            this.restrictedRoadDashArray = dashArray;
            return this;
        }

        @NotNull
        public final Builder restrictedRoadLineWidth(double width) {
            this.restrictedRoadLineWidth = width;
            return this;
        }

        @NotNull
        public final Builder restrictedRoadOpacity(double opacity) {
            this.restrictedRoadOpacity = opacity;
            return this;
        }

        @NotNull
        public final Builder roundedLineCap(boolean roundLineCap) {
            this.roundedLineCap = roundLineCap;
            return this;
        }

        @NotNull
        public final Builder routeCasingLineScaleExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            this.routeCasingLineScaleExpression = expression;
            return this;
        }

        @NotNull
        public final Builder routeLineColorResources(@NotNull RouteLineColorResources routeLineColorResources) {
            Intrinsics.j(routeLineColorResources, "routeLineColorResources");
            this.routeLineColorResources = routeLineColorResources;
            return this;
        }

        @NotNull
        public final Builder routeLineScaleExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            this.routeLineScaleExpression = expression;
            return this;
        }

        @NotNull
        public final Builder routeTrafficLineScaleExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            this.routeTrafficLineScaleExpression = expression;
            return this;
        }

        @NotNull
        public final Builder trafficBackfillRoadClasses(@NotNull List<String> roadClasses) {
            Intrinsics.j(roadClasses, "roadClasses");
            this.trafficBackfillRoadClasses = roadClasses;
            return this;
        }
    }

    public /* synthetic */ RouteLineResources(RouteLineColorResources routeLineColorResources, boolean z6, int i7, int i8, List list, Expression expression, Expression expression2, Expression expression3, Expression expression4, Expression expression5, Expression expression6, List list2, double d7, double d8, DefaultConstructorMarker defaultConstructorMarker) {
        this(routeLineColorResources, z6, i7, i8, list, expression, expression2, expression3, expression4, expression5, expression6, list2, d7, d8);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteLineResources.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.route.line.model.RouteLineResources");
        }
        RouteLineResources routeLineResources = (RouteLineResources) other;
        return Intrinsics.e(this.routeLineColorResources, routeLineResources.routeLineColorResources) && this.roundedLineCap == routeLineResources.roundedLineCap && this.originWaypointIcon == routeLineResources.originWaypointIcon && this.destinationWaypointIcon == routeLineResources.destinationWaypointIcon && Intrinsics.e(this.trafficBackfillRoadClasses, routeLineResources.trafficBackfillRoadClasses) && Intrinsics.e(this.routeLineScaleExpression, routeLineResources.routeLineScaleExpression) && Intrinsics.e(this.routeCasingLineScaleExpression, routeLineResources.routeCasingLineScaleExpression) && Intrinsics.e(this.routeTrafficLineScaleExpression, routeLineResources.routeTrafficLineScaleExpression) && Intrinsics.e(this.alternativeRouteLineScaleExpression, routeLineResources.alternativeRouteLineScaleExpression) && Intrinsics.e(this.alternativeRouteCasingLineScaleExpression, routeLineResources.alternativeRouteCasingLineScaleExpression) && Intrinsics.e(this.alternativeRouteTrafficLineScaleExpression, routeLineResources.alternativeRouteTrafficLineScaleExpression) && Intrinsics.e(this.restrictedRoadDashArray, routeLineResources.restrictedRoadDashArray) && this.restrictedRoadOpacity == routeLineResources.restrictedRoadOpacity && this.restrictedRoadLineWidth == routeLineResources.restrictedRoadLineWidth;
    }

    @NotNull
    public final Expression getAlternativeRouteCasingLineScaleExpression() {
        return this.alternativeRouteCasingLineScaleExpression;
    }

    @NotNull
    public final Expression getAlternativeRouteLineScaleExpression() {
        return this.alternativeRouteLineScaleExpression;
    }

    @NotNull
    public final Expression getAlternativeRouteTrafficLineScaleExpression() {
        return this.alternativeRouteTrafficLineScaleExpression;
    }

    public final int getDestinationWaypointIcon() {
        return this.destinationWaypointIcon;
    }

    public final int getOriginWaypointIcon() {
        return this.originWaypointIcon;
    }

    @NotNull
    public final List<Double> getRestrictedRoadDashArray() {
        return this.restrictedRoadDashArray;
    }

    public final double getRestrictedRoadLineWidth() {
        return this.restrictedRoadLineWidth;
    }

    public final double getRestrictedRoadOpacity() {
        return this.restrictedRoadOpacity;
    }

    public final boolean getRoundedLineCap() {
        return this.roundedLineCap;
    }

    @NotNull
    public final Expression getRouteCasingLineScaleExpression() {
        return this.routeCasingLineScaleExpression;
    }

    @NotNull
    public final RouteLineColorResources getRouteLineColorResources() {
        return this.routeLineColorResources;
    }

    @NotNull
    public final Expression getRouteLineScaleExpression() {
        return this.routeLineScaleExpression;
    }

    @NotNull
    public final Expression getRouteTrafficLineScaleExpression() {
        return this.routeTrafficLineScaleExpression;
    }

    @NotNull
    public final List<String> getTrafficBackfillRoadClasses() {
        return this.trafficBackfillRoadClasses;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.routeLineColorResources.hashCode() * 961) + Boolean.hashCode(this.roundedLineCap)) * 31) + this.originWaypointIcon) * 31) + this.destinationWaypointIcon) * 31) + this.trafficBackfillRoadClasses.hashCode()) * 31) + this.routeLineScaleExpression.hashCode()) * 31) + this.routeCasingLineScaleExpression.hashCode()) * 31) + this.routeTrafficLineScaleExpression.hashCode()) * 31) + this.alternativeRouteLineScaleExpression.hashCode()) * 31) + this.alternativeRouteCasingLineScaleExpression.hashCode()) * 31) + this.alternativeRouteTrafficLineScaleExpression.hashCode()) * 31) + this.restrictedRoadDashArray.hashCode()) * 31) + Double.hashCode(this.restrictedRoadOpacity)) * 31) + Double.hashCode(this.restrictedRoadLineWidth);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().routeLineColorResources(this.routeLineColorResources).roundedLineCap(this.roundedLineCap).originWaypointIcon(this.originWaypointIcon).destinationWaypointIcon(this.destinationWaypointIcon).trafficBackfillRoadClasses(this.trafficBackfillRoadClasses).routeLineScaleExpression(this.routeLineScaleExpression).routeCasingLineScaleExpression(this.routeCasingLineScaleExpression).routeTrafficLineScaleExpression(this.routeTrafficLineScaleExpression).alternativeRouteLineScaleExpression(this.alternativeRouteLineScaleExpression).alternativeRouteCasingLineScaleExpression(this.alternativeRouteCasingLineScaleExpression).alternativeRouteTrafficLineScaleExpression(this.alternativeRouteTrafficLineScaleExpression).restrictedRoadDashArray(this.restrictedRoadDashArray).restrictedRoadOpacity(this.restrictedRoadOpacity).restrictedRoadLineWidth(this.restrictedRoadLineWidth);
    }

    @NotNull
    public String toString() {
        return "RouteLineResources(routeLineColorResources=" + this.routeLineColorResources + ", roundedLineCap=" + this.roundedLineCap + ", originWaypointIcon=" + this.originWaypointIcon + ", destinationWaypointIcon=" + this.destinationWaypointIcon + ", routeLineScaleExpression=" + this.routeLineScaleExpression + ", routeCasingLineScaleExpression=" + this.routeCasingLineScaleExpression + ", routeTrafficLineScaleExpression=" + this.routeTrafficLineScaleExpression + ", trafficBackfillRoadClasses=" + this.trafficBackfillRoadClasses + ", alternativeRouteLineScaleExpression=" + this.alternativeRouteLineScaleExpression + ", alternativeRouteCasingLineScaleExpression=" + this.alternativeRouteCasingLineScaleExpression + ", alternativeRouteTrafficLineScaleExpression=" + this.alternativeRouteTrafficLineScaleExpression + ", routeLineColorResources=" + this.routeLineColorResources + ", roundedLineCap=" + this.roundedLineCap + ", originWaypointIcon=" + this.originWaypointIcon + ", destinationWaypointIcon=" + this.destinationWaypointIcon + ", routeLineScaleExpression=" + this.routeLineScaleExpression + ", routeCasingLineScaleExpression=" + this.routeCasingLineScaleExpression + ", routeTrafficLineScaleExpression=" + this.routeTrafficLineScaleExpression + ", trafficBackfillRoadClasses=" + this.trafficBackfillRoadClasses + ", restrictedRoadDashArray=" + this.restrictedRoadDashArray + ", restrictedRoadOpacity=" + this.restrictedRoadOpacity + ", restrictedRoadLineWidth=" + this.restrictedRoadLineWidth + ')';
    }

    private RouteLineResources(RouteLineColorResources routeLineColorResources, boolean z6, @DrawableRes int i7, @DrawableRes int i8, List<String> list, Expression expression, Expression expression2, Expression expression3, Expression expression4, Expression expression5, Expression expression6, List<Double> list2, double d7, double d8) {
        this.routeLineColorResources = routeLineColorResources;
        this.roundedLineCap = z6;
        this.originWaypointIcon = i7;
        this.destinationWaypointIcon = i8;
        this.trafficBackfillRoadClasses = list;
        this.routeLineScaleExpression = expression;
        this.routeCasingLineScaleExpression = expression2;
        this.routeTrafficLineScaleExpression = expression3;
        this.alternativeRouteLineScaleExpression = expression4;
        this.alternativeRouteCasingLineScaleExpression = expression5;
        this.alternativeRouteTrafficLineScaleExpression = expression6;
        this.restrictedRoadDashArray = list2;
        this.restrictedRoadOpacity = d7;
        this.restrictedRoadLineWidth = d8;
    }
}
