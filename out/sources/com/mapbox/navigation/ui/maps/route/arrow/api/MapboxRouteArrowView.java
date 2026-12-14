package com.mapbox.navigation.ui.maps.route.arrow.api;

import androidx.annotation.UiThread;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.style.layers.Layer;
import com.mapbox.maps.extension.style.layers.LayerUtils;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.sources.Source;
import com.mapbox.maps.extension.style.sources.SourceUtils;
import com.mapbox.maps.extension.style.sources.generated.GeoJsonSource;
import com.mapbox.navigation.ui.maps.internal.route.line.MapboxRouteLineUtils;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.mapbox.navigation.ui.maps.route.arrow.RouteArrowUtils;
import com.mapbox.navigation.ui.maps.route.arrow.model.ArrowAddedValue;
import com.mapbox.navigation.ui.maps.route.arrow.model.ArrowVisibilityChangeValue;
import com.mapbox.navigation.ui.maps.route.arrow.model.ClearArrowsValue;
import com.mapbox.navigation.ui.maps.route.arrow.model.InvalidPointError;
import com.mapbox.navigation.ui.maps.route.arrow.model.RemoveArrowValue;
import com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions;
import com.mapbox.navigation.ui.maps.route.arrow.model.UpdateManeuverArrowValue;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002J\"\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010J\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012J\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0018J\"\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001a0\u0010J \u0010\u001b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\bH\u0002J \u0010\u001f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0002J \u0010\u001f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/arrow/api/MapboxRouteArrowView;", "", "options", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions;", "(Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions;)V", "rebuildLayersOnFirstRender", "", "getVisibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "rebuildLayersAndSources", "", "rebuildSourcesAndLayersIfNeeded", "render", "expectedValue", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/InvalidPointError;", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/ArrowAddedValue;", "arrowAdded", "visibilityChange", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/ArrowVisibilityChangeValue;", "state", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/ClearArrowsValue;", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/RemoveArrowValue;", "renderManeuverUpdate", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/UpdateManeuverArrowValue;", "updateLayerVisibility", "layerId", "", "visibility", "updateSource", "sourceId", "feature", "Lcom/mapbox/geojson/Feature;", "featureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxRouteArrowView {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "MapboxRouteArrowView";

    @NotNull
    private final RouteArrowOptions options;
    private boolean rebuildLayersOnFirstRender;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/arrow/api/MapboxRouteArrowView$Companion;", "", "()V", "LOG_CATEGORY", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public MapboxRouteArrowView(@NotNull RouteArrowOptions options) {
        Intrinsics.j(options, "options");
        this.options = options;
        this.rebuildLayersOnFirstRender = true;
    }

    private final void rebuildLayersAndSources(Style style, RouteArrowOptions options) {
        RouteArrowUtils routeArrowUtils = RouteArrowUtils.INSTANCE;
        routeArrowUtils.removeLayersAndSources$libnavui_maps_release(style);
        routeArrowUtils.initializeLayers(style, options);
    }

    private final void rebuildSourcesAndLayersIfNeeded(Style style) {
        if (this.rebuildLayersOnFirstRender || !RouteArrowUtils.INSTANCE.layersAreInitialized$libnavui_maps_release(style)) {
            this.rebuildLayersOnFirstRender = false;
            rebuildLayersAndSources(style, this.options);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: render$lambda-6, reason: not valid java name */
    public static final Unit m2150render$lambda6(InvalidPointError error) {
        Intrinsics.j(error, "error");
        LoggerProviderKt.logE(error.getErrorMessage(), LOG_CATEGORY);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: render$lambda-7, reason: not valid java name */
    public static final Unit m2151render$lambda7(MapboxRouteArrowView this$0, Style style, ArrowAddedValue value) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(style, "$style");
        Intrinsics.j(value, "value");
        this$0.render(style, value);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: renderManeuverUpdate$lambda-1, reason: not valid java name */
    public static final void m2152renderManeuverUpdate$lambda1(InvalidPointError it) {
        Intrinsics.j(it, "it");
        LoggerProviderKt.logE(it.getErrorMessage(), LOG_CATEGORY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: renderManeuverUpdate$lambda-5, reason: not valid java name */
    public static final void m2153renderManeuverUpdate$lambda5(MapboxRouteArrowView this$0, Style style, UpdateManeuverArrowValue value) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(style, "$style");
        Intrinsics.j(value, "value");
        Iterator<T> it = value.getLayerVisibilityModifications().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            this$0.updateLayerVisibility(style, (String) pair.h(), (Visibility) pair.i());
        }
        Feature arrowHeadFeature = value.getArrowHeadFeature();
        if (arrowHeadFeature != null) {
            this$0.updateSource(style, RouteLayerConstants.ARROW_HEAD_SOURCE_ID, arrowHeadFeature);
        }
        Feature arrowShaftFeature = value.getArrowShaftFeature();
        if (arrowShaftFeature == null) {
            return;
        }
        this$0.updateSource(style, RouteLayerConstants.ARROW_SHAFT_SOURCE_ID, arrowShaftFeature);
    }

    private final void updateLayerVisibility(Style style, String layerId, Visibility visibility) {
        Layer layer = LayerUtils.getLayer(style, layerId);
        if (layer == null || layer.getVisibility() == visibility) {
            return;
        }
        layer.visibility(visibility);
    }

    private final void updateSource(Style style, String sourceId, Feature feature) {
        if (style.styleSourceExists(sourceId)) {
            Source source = SourceUtils.getSource(style, sourceId);
            if (!(source instanceof GeoJsonSource)) {
                MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + sourceId + " is not requested type in getSourceAs.");
                source = null;
            }
            GeoJsonSource geoJsonSource = (GeoJsonSource) source;
            if (geoJsonSource == null) {
                return;
            }
            GeoJsonSource.feature$default(geoJsonSource, feature, null, 2, null);
        }
    }

    @Nullable
    public final Visibility getVisibility(@NotNull Style style) {
        Intrinsics.j(style, "style");
        return MapboxRouteLineUtils.INSTANCE.getLayerVisibility$libnavui_maps_release(style, RouteLayerConstants.ARROW_SHAFT_LINE_LAYER_ID);
    }

    public final void render(@NotNull Style style, @NotNull ArrowVisibilityChangeValue visibilityChange) {
        Intrinsics.j(style, "style");
        Intrinsics.j(visibilityChange, "visibilityChange");
        rebuildSourcesAndLayersIfNeeded(style);
        Iterator<T> it = visibilityChange.getLayerVisibilityModifications().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            updateLayerVisibility(style, (String) pair.h(), (Visibility) pair.i());
        }
    }

    public final void renderManeuverUpdate(@NotNull final Style style, @NotNull Expected<InvalidPointError, UpdateManeuverArrowValue> expectedValue) {
        Intrinsics.j(style, "style");
        Intrinsics.j(expectedValue, "expectedValue");
        rebuildSourcesAndLayersIfNeeded(style);
        expectedValue.onError(new Expected.Action() { // from class: com.mapbox.navigation.ui.maps.route.arrow.api.d
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                MapboxRouteArrowView.m2152renderManeuverUpdate$lambda1((InvalidPointError) obj);
            }
        });
        expectedValue.onValue(new Expected.Action() { // from class: com.mapbox.navigation.ui.maps.route.arrow.api.e
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                MapboxRouteArrowView.m2153renderManeuverUpdate$lambda5(this.f45384a, style, (UpdateManeuverArrowValue) obj);
            }
        });
    }

    public final void render(@NotNull Style style, @NotNull ArrowAddedValue arrowAdded) {
        Intrinsics.j(style, "style");
        Intrinsics.j(arrowAdded, "arrowAdded");
        rebuildSourcesAndLayersIfNeeded(style);
        updateSource(style, RouteLayerConstants.ARROW_SHAFT_SOURCE_ID, arrowAdded.getArrowShaftFeatureCollection());
        updateSource(style, RouteLayerConstants.ARROW_HEAD_SOURCE_ID, arrowAdded.getArrowHeadFeatureCollection());
    }

    private final void updateSource(Style style, String sourceId, FeatureCollection featureCollection) {
        if (style.styleSourceExists(sourceId)) {
            Source source = SourceUtils.getSource(style, sourceId);
            if (!(source instanceof GeoJsonSource)) {
                MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + sourceId + " is not requested type in getSourceAs.");
                source = null;
            }
            GeoJsonSource geoJsonSource = (GeoJsonSource) source;
            if (geoJsonSource == null) {
                return;
            }
            GeoJsonSource.featureCollection$default(geoJsonSource, featureCollection, null, 2, null);
        }
    }

    public final void render(@NotNull final Style style, @NotNull Expected<InvalidPointError, ArrowAddedValue> expectedValue) {
        Intrinsics.j(style, "style");
        Intrinsics.j(expectedValue, "expectedValue");
        expectedValue.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.arrow.api.b
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteArrowView.m2150render$lambda6((InvalidPointError) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.maps.route.arrow.api.c
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRouteArrowView.m2151render$lambda7(this.f45382a, style, (ArrowAddedValue) obj);
            }
        });
    }

    public final void render(@NotNull Style style, @NotNull RemoveArrowValue state) {
        Intrinsics.j(style, "style");
        Intrinsics.j(state, "state");
        rebuildSourcesAndLayersIfNeeded(style);
        updateSource(style, RouteLayerConstants.ARROW_SHAFT_SOURCE_ID, state.getArrowShaftFeatureCollection());
        updateSource(style, RouteLayerConstants.ARROW_HEAD_SOURCE_ID, state.getArrowHeadFeatureCollection());
    }

    public final void render(@NotNull Style style, @NotNull ClearArrowsValue state) {
        Intrinsics.j(style, "style");
        Intrinsics.j(state, "state");
        rebuildSourcesAndLayersIfNeeded(style);
        updateSource(style, RouteLayerConstants.ARROW_SHAFT_SOURCE_ID, state.getArrowShaftFeatureCollection());
        updateSource(style, RouteLayerConstants.ARROW_HEAD_SOURCE_ID, state.getArrowHeadFeatureCollection());
    }
}
