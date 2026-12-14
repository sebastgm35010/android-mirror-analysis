package com.mapbox.navigation.ui.maps.route.arrow;

import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.LayerUtils;
import com.mapbox.maps.extension.style.layers.generated.LineLayer;
import com.mapbox.maps.extension.style.layers.generated.SymbolLayer;
import com.mapbox.maps.extension.style.layers.properties.generated.IconRotationAlignment;
import com.mapbox.maps.extension.style.layers.properties.generated.LineCap;
import com.mapbox.maps.extension.style.layers.properties.generated.LineJoin;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSource;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSourceKt;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteStepProgress;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions;
import com.mapbox.navigation.ui.utils.internal.extensions.DrawableExKt;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMisc;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/arrow/RouteArrowUtils;", "", "()V", "initializeLayers", "", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "options", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions;", "layersAreInitialized", "", "layersAreInitialized$libnavui_maps_release", "obtainArrowPointsFrom", "", "Lcom/mapbox/geojson/Point;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "removeLayersAndSources", "removeLayersAndSources$libnavui_maps_release", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteArrowUtils {

    @NotNull
    public static final RouteArrowUtils INSTANCE = new RouteArrowUtils();

    private RouteArrowUtils() {
    }

    public final void initializeLayers(@NotNull Style style, @NotNull final RouteArrowOptions options) {
        Intrinsics.j(style, "style");
        Intrinsics.j(options, "options");
        if (layersAreInitialized$libnavui_maps_release(style)) {
            return;
        }
        String aboveLayerId = style.styleLayerExists(options.getAboveLayerId()) ? options.getAboveLayerId() : null;
        if (!style.styleSourceExists(RouteLayerConstants.ARROW_SHAFT_SOURCE_ID)) {
            GeoJsonSourceKt.geoJsonSource(RouteLayerConstants.ARROW_SHAFT_SOURCE_ID, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils.initializeLayers.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GeoJsonSource.Builder) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                    Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                    geoJsonSource.maxzoom(16L);
                    geoJsonSource.tolerance(options.getTolerance());
                }
            }).bindTo(style);
        }
        if (!style.styleSourceExists(RouteLayerConstants.ARROW_HEAD_SOURCE_ID)) {
            GeoJsonSourceKt.geoJsonSource(RouteLayerConstants.ARROW_HEAD_SOURCE_ID, new Function1<GeoJsonSource.Builder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils.initializeLayers.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GeoJsonSource.Builder) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull GeoJsonSource.Builder geoJsonSource) {
                    Intrinsics.j(geoJsonSource, "$this$geoJsonSource");
                    geoJsonSource.maxzoom(16L);
                    geoJsonSource.tolerance(options.getTolerance());
                }
            }).bindTo(style);
        }
        if (style.getStyleImage(RouteLayerConstants.ARROW_HEAD_ICON_CASING) != null) {
            style.removeStyleImage(RouteLayerConstants.ARROW_HEAD_ICON_CASING);
        }
        if (options.getArrowHeadIconCasing().getIntrinsicHeight() > 0 && options.getArrowHeadIconCasing().getIntrinsicWidth() > 0) {
            Drawable arrowHeadCasingDrawable = DrawableCompat.wrap(options.getArrowHeadIconCasing());
            DrawableCompat.setTint(arrowHeadCasingDrawable.mutate(), options.getArrowCasingColor());
            Intrinsics.i(arrowHeadCasingDrawable, "arrowHeadCasingDrawable");
            style.addImage(RouteLayerConstants.ARROW_HEAD_ICON_CASING, DrawableExKt.getBitmap(arrowHeadCasingDrawable));
        }
        if (style.getStyleImage(RouteLayerConstants.ARROW_HEAD_ICON) != null) {
            style.removeStyleImage(RouteLayerConstants.ARROW_HEAD_ICON);
        }
        if (options.getArrowHeadIcon().getIntrinsicHeight() > 0 && options.getArrowHeadIcon().getIntrinsicWidth() > 0) {
            Drawable arrowHeadDrawable = DrawableCompat.wrap(options.getArrowHeadIcon());
            DrawableCompat.setTint(arrowHeadDrawable.mutate(), options.getArrowColor());
            Intrinsics.i(arrowHeadDrawable, "arrowHeadDrawable");
            style.addImage(RouteLayerConstants.ARROW_HEAD_ICON, DrawableExKt.getBitmap(arrowHeadDrawable));
        }
        if (style.styleLayerExists(RouteLayerConstants.ARROW_SHAFT_CASING_LINE_LAYER_ID)) {
            style.removeStyleLayer(RouteLayerConstants.ARROW_SHAFT_CASING_LINE_LAYER_ID);
        }
        LineLayer lineLayer = new LineLayer(RouteLayerConstants.ARROW_SHAFT_CASING_LINE_LAYER_ID, RouteLayerConstants.ARROW_SHAFT_SOURCE_ID);
        Expression.Companion companion = Expression.INSTANCE;
        LineLayer lineLayerLineWidth = lineLayer.lineColor(companion.color(options.getArrowCasingColor())).lineWidth(options.getArrowShaftCasingScaleExpression());
        LineCap lineCap = LineCap.ROUND;
        LineLayer lineLayerLineCap = lineLayerLineWidth.lineCap(lineCap);
        LineJoin lineJoin = LineJoin.ROUND;
        LineLayer lineLayerLineJoin = lineLayerLineCap.lineJoin(lineJoin);
        Visibility visibility = Visibility.VISIBLE;
        LineLayer lineLayerLineOpacity = lineLayerLineJoin.visibility(visibility).lineOpacity(companion.step(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils$initializeLayers$arrowShaftCasingLayer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder step) {
                Intrinsics.j(step, "$this$step");
                step.zoom();
                step.literal(0.0d);
                step.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils$initializeLayers$arrowShaftCasingLayer$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(14.0d);
                        stop.literal(1.0d);
                    }
                });
            }
        }));
        if (style.styleLayerExists(RouteLayerConstants.ARROW_HEAD_CASING_LAYER_ID)) {
            style.removeStyleLayer(RouteLayerConstants.ARROW_HEAD_CASING_LAYER_ID);
        }
        SymbolLayer symbolLayerIconSize = new SymbolLayer(RouteLayerConstants.ARROW_HEAD_CASING_LAYER_ID, RouteLayerConstants.ARROW_HEAD_SOURCE_ID).iconImage(RouteLayerConstants.ARROW_HEAD_ICON_CASING).iconAllowOverlap(true).iconIgnorePlacement(true).iconSize(options.getArrowHeadCasingScaleExpression());
        RouteLayerConstants routeLayerConstants = RouteLayerConstants.INSTANCE;
        SymbolLayer symbolLayerIconOffset = symbolLayerIconSize.iconOffset(ArraysKt___ArraysKt.z0(routeLayerConstants.getARROW_HEAD_OFFSET$libnavui_maps_release()));
        IconRotationAlignment iconRotationAlignment = IconRotationAlignment.MAP;
        SymbolLayer symbolLayerIconOpacity = symbolLayerIconOffset.iconRotationAlignment(iconRotationAlignment).iconRotate(ExpressionDslKt.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils$initializeLayers$arrowHeadCasingLayer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                Intrinsics.j(get, "$this$get");
                get.literal(RouteLayerConstants.ARROW_BEARING);
            }
        })).visibility(visibility).iconOpacity(companion.step(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils$initializeLayers$arrowHeadCasingLayer$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder step) {
                Intrinsics.j(step, "$this$step");
                step.zoom();
                step.literal(0.0d);
                step.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils$initializeLayers$arrowHeadCasingLayer$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(14.0d);
                        stop.literal(1.0d);
                    }
                });
            }
        }));
        if (style.styleLayerExists(RouteLayerConstants.ARROW_SHAFT_LINE_LAYER_ID)) {
            style.removeStyleLayer(RouteLayerConstants.ARROW_SHAFT_LINE_LAYER_ID);
        }
        LineLayer lineLayerLineOpacity2 = new LineLayer(RouteLayerConstants.ARROW_SHAFT_LINE_LAYER_ID, RouteLayerConstants.ARROW_SHAFT_SOURCE_ID).lineColor(companion.color(options.getArrowColor())).lineWidth(options.getArrowShaftScaleExpression()).lineCap(lineCap).lineJoin(lineJoin).visibility(visibility).lineOpacity(companion.step(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils$initializeLayers$arrowShaftLayer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder step) {
                Intrinsics.j(step, "$this$step");
                step.zoom();
                step.literal(0.0d);
                step.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils$initializeLayers$arrowShaftLayer$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(14.0d);
                        stop.literal(1.0d);
                    }
                });
            }
        }));
        if (style.styleLayerExists(RouteLayerConstants.ARROW_HEAD_LAYER_ID)) {
            style.removeStyleLayer(RouteLayerConstants.ARROW_HEAD_LAYER_ID);
        }
        SymbolLayer symbolLayerIconOpacity2 = new SymbolLayer(RouteLayerConstants.ARROW_HEAD_LAYER_ID, RouteLayerConstants.ARROW_HEAD_SOURCE_ID).iconImage(RouteLayerConstants.ARROW_HEAD_ICON).iconAllowOverlap(true).iconIgnorePlacement(true).iconSize(options.getArrowHeadScaleExpression()).iconOffset(ArraysKt___ArraysKt.z0(routeLayerConstants.getARROW_HEAD_CASING_OFFSET$libnavui_maps_release())).iconRotationAlignment(iconRotationAlignment).iconRotate(ExpressionDslKt.get(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils$initializeLayers$arrowHeadLayer$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder get) {
                Intrinsics.j(get, "$this$get");
                get.literal(RouteLayerConstants.ARROW_BEARING);
            }
        })).visibility(visibility).iconOpacity(companion.step(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils$initializeLayers$arrowHeadLayer$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Expression.ExpressionBuilder) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull Expression.ExpressionBuilder step) {
                Intrinsics.j(step, "$this$step");
                step.zoom();
                step.literal(0.0d);
                step.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils$initializeLayers$arrowHeadLayer$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.ExpressionBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                        Intrinsics.j(stop, "$this$stop");
                        stop.literal(14.0d);
                        stop.literal(1.0d);
                    }
                });
            }
        }));
        LayerUtils.addPersistentLayer(style, lineLayerLineOpacity, new LayerPosition(aboveLayerId, null, null));
        LayerUtils.addPersistentLayer(style, symbolLayerIconOpacity, new LayerPosition(lineLayerLineOpacity.getLayerId(), null, null));
        LayerUtils.addPersistentLayer(style, lineLayerLineOpacity2, new LayerPosition(symbolLayerIconOpacity.getLayerId(), null, null));
        LayerUtils.addPersistentLayer(style, symbolLayerIconOpacity2, new LayerPosition(lineLayerLineOpacity2.getLayerId(), null, null));
    }

    public final boolean layersAreInitialized$libnavui_maps_release(@NotNull Style style) {
        Intrinsics.j(style, "style");
        return style.styleSourceExists(RouteLayerConstants.ARROW_SHAFT_SOURCE_ID) && style.styleSourceExists(RouteLayerConstants.ARROW_HEAD_SOURCE_ID) && style.styleLayerExists(RouteLayerConstants.ARROW_SHAFT_CASING_LINE_LAYER_ID) && style.styleLayerExists(RouteLayerConstants.ARROW_HEAD_CASING_LAYER_ID) && style.styleLayerExists(RouteLayerConstants.ARROW_SHAFT_LINE_LAYER_ID) && style.styleLayerExists(RouteLayerConstants.ARROW_HEAD_LAYER_ID);
    }

    @NotNull
    public final List<Point> obtainArrowPointsFrom(@NotNull RouteProgress routeProgress) {
        RouteStepProgress currentStepProgress;
        List<Point> stepPoints;
        Intrinsics.j(routeProgress, "routeProgress");
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        List listK = null;
        if (currentLegProgress != null && (currentStepProgress = currentLegProgress.getCurrentStepProgress()) != null && (stepPoints = currentStepProgress.getStepPoints()) != null) {
            listK = CollectionsKt___CollectionsKt.C0(stepPoints);
        }
        if (listK == null) {
            listK = f.k();
        }
        LineString lineStringFromLngLats = LineString.fromLngLats((List<Point>) listK);
        if (listK.size() < 2) {
            return f.k();
        }
        List<Point> upcomingStepPoints = routeProgress.getUpcomingStepPoints();
        if (upcomingStepPoints == null) {
            upcomingStepPoints = f.k();
        }
        LineString lineStringFromLngLats2 = LineString.fromLngLats(upcomingStepPoints);
        if (upcomingStepPoints.size() < 2) {
            return f.k();
        }
        LineString lineStringLineSliceAlong = TurfMisc.lineSliceAlong(lineStringFromLngLats, 0.0d, 30.0d, TurfConstants.UNIT_METERS);
        Intrinsics.i(lineStringLineSliceAlong, "lineSliceAlong(\n        …nts.UNIT_METERS\n        )");
        LineString lineStringLineSliceAlong2 = TurfMisc.lineSliceAlong(lineStringFromLngLats2, 0.0d, 30.0d, TurfConstants.UNIT_METERS);
        Intrinsics.i(lineStringLineSliceAlong2, "lineSliceAlong(\n        …nts.UNIT_METERS\n        )");
        List<Point> listCoordinates = lineStringLineSliceAlong.coordinates();
        Intrinsics.i(listCoordinates, "arrowCurrentSliced.coordinates()");
        List listC0 = CollectionsKt___CollectionsKt.C0(listCoordinates);
        List<Point> listCoordinates2 = lineStringLineSliceAlong2.coordinates();
        Intrinsics.i(listCoordinates2, "arrowUpcomingSliced.coordinates()");
        return CollectionsKt___CollectionsKt.A0(listC0, listCoordinates2);
    }

    public final void removeLayersAndSources$libnavui_maps_release(@NotNull Style style) {
        Intrinsics.j(style, "style");
        style.removeStyleImage(RouteLayerConstants.ARROW_HEAD_ICON_CASING);
        style.removeStyleImage(RouteLayerConstants.ARROW_HEAD_ICON);
        style.removeStyleLayer(RouteLayerConstants.ARROW_SHAFT_CASING_LINE_LAYER_ID);
        style.removeStyleLayer(RouteLayerConstants.ARROW_HEAD_CASING_LAYER_ID);
        style.removeStyleLayer(RouteLayerConstants.ARROW_SHAFT_LINE_LAYER_ID);
        style.removeStyleLayer(RouteLayerConstants.ARROW_HEAD_LAYER_ID);
        style.removeStyleSource(RouteLayerConstants.ARROW_SHAFT_SOURCE_ID);
        style.removeStyleSource(RouteLayerConstants.ARROW_HEAD_SOURCE_ID);
    }
}
