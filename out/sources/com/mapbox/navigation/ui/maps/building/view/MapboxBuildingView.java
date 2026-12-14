package com.mapbox.navigation.ui.maps.building.view;

import androidx.annotation.UiThread;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.QueriedFeature;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.style.expressions.dsl.generated.ExpressionDslKt;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.Layer;
import com.mapbox.maps.extension.style.layers.LayerUtils;
import com.mapbox.maps.extension.style.layers.generated.FillExtrusionLayer;
import com.mapbox.navigation.ui.maps.building.model.BuildingArrivalOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ(\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007J&\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/view/MapboxBuildingView;", "", "()V", "buildingHeightExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "clear", "", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "highlightBuilding", "buildings", "", "Lcom/mapbox/maps/QueriedFeature;", "options", "Lcom/mapbox/navigation/ui/maps/building/model/MapboxBuildingHighlightOptions;", "removeBuildingHighlight", "updateBuildingLayer", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxBuildingView {

    @Deprecated
    @NotNull
    private static final String BUILDING_LAYER_ID = "building";

    @Deprecated
    @NotNull
    private static final String COMPOSITE_SOURCE_ID = "composite";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String HEIGHT = "height";

    @Deprecated
    @NotNull
    private static final String HIGHLIGHT_BUILDING_LAYER_ID = "mapbox-building-highlight-layer";

    @Deprecated
    @NotNull
    private static final String MIN_HEIGHT = "min-height";

    @NotNull
    private final Expression buildingHeightExpression;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/view/MapboxBuildingView$Companion;", "", "()V", "BUILDING_LAYER_ID", "", "COMPOSITE_SOURCE_ID", "HEIGHT", "HIGHLIGHT_BUILDING_LAYER_ID", "MIN_HEIGHT", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public MapboxBuildingView() {
        Expression.Companion companion = Expression.INSTANCE;
        this.buildingHeightExpression = companion.interpolate(companion.linear(), companion.zoom(), ExpressionDslKt.literal(15.0d), ExpressionDslKt.literal(0L), ExpressionDslKt.literal(15.05d), companion.get(HEIGHT));
    }

    public static /* synthetic */ void highlightBuilding$default(MapboxBuildingView mapboxBuildingView, Style style, List list, BuildingArrivalOptions buildingArrivalOptions, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            buildingArrivalOptions = new BuildingArrivalOptions.Builder().build();
        }
        mapboxBuildingView.highlightBuilding(style, list, buildingArrivalOptions);
    }

    public static /* synthetic */ void removeBuildingHighlight$default(MapboxBuildingView mapboxBuildingView, Style style, BuildingArrivalOptions buildingArrivalOptions, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            buildingArrivalOptions = new BuildingArrivalOptions.Builder().build();
        }
        mapboxBuildingView.removeBuildingHighlight(style, buildingArrivalOptions);
    }

    private final void updateBuildingLayer(Style style, List<QueriedFeature> buildings, BuildingArrivalOptions options) {
        FillExtrusionLayer fillExtrusionLayer;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = buildings.iterator();
        while (true) {
            fillExtrusionLayer = null;
            if (!it.hasNext()) {
                break;
            }
            String strId = ((QueriedFeature) it.next()).getFeature().id();
            Long lValueOf = strId != null ? Long.valueOf(Long.parseLong(strId)) : null;
            if (lValueOf != null) {
                arrayList.add(lValueOf);
            }
        }
        Expression.Companion companion = Expression.INSTANCE;
        Expression expressionInExpression = companion.inExpression(companion.id(), ExpressionDslKt.literal(arrayList));
        if (!style.styleLayerExists(HIGHLIGHT_BUILDING_LAYER_ID)) {
            LayerUtils.addPersistentLayer$default(style, new FillExtrusionLayer(HIGHLIGHT_BUILDING_LAYER_ID, COMPOSITE_SOURCE_ID).sourceLayer("building").filter(expressionInExpression).fillExtrusionColor(options.getFillExtrusionColor()).fillExtrusionOpacity(options.getFillExtrusionOpacity()).fillExtrusionBase(companion.get(MIN_HEIGHT)).fillExtrusionHeight(this.buildingHeightExpression), null, 2, null);
            return;
        }
        Layer layer = LayerUtils.getLayer(style, HIGHLIGHT_BUILDING_LAYER_ID);
        if (!(layer instanceof FillExtrusionLayer)) {
            layer = null;
        }
        FillExtrusionLayer fillExtrusionLayer2 = (FillExtrusionLayer) layer;
        if (fillExtrusionLayer2 == null) {
            MapboxLogger.logE(LayerUtils.TAG, "Given layerId = " + HIGHLIGHT_BUILDING_LAYER_ID + " is not requested type in Layer");
        } else {
            fillExtrusionLayer = fillExtrusionLayer2;
        }
        if (fillExtrusionLayer == null) {
            return;
        }
        fillExtrusionLayer.filter(expressionInExpression);
    }

    public final void clear(@NotNull Style style) {
        Intrinsics.j(style, "style");
        style.removeStyleLayer(HIGHLIGHT_BUILDING_LAYER_ID);
    }

    @JvmOverloads
    public final void highlightBuilding(@NotNull Style style, @NotNull List<QueriedFeature> buildings) {
        Intrinsics.j(style, "style");
        Intrinsics.j(buildings, "buildings");
        highlightBuilding$default(this, style, buildings, null, 4, null);
    }

    @JvmOverloads
    public final void removeBuildingHighlight(@NotNull Style style) {
        Intrinsics.j(style, "style");
        removeBuildingHighlight$default(this, style, null, 2, null);
    }

    @JvmOverloads
    public final void highlightBuilding(@NotNull Style style, @NotNull List<QueriedFeature> buildings, @NotNull BuildingArrivalOptions options) {
        Intrinsics.j(style, "style");
        Intrinsics.j(buildings, "buildings");
        Intrinsics.j(options, "options");
        updateBuildingLayer(style, buildings, options);
    }

    @JvmOverloads
    public final void removeBuildingHighlight(@NotNull Style style, @NotNull BuildingArrivalOptions options) {
        Intrinsics.j(style, "style");
        Intrinsics.j(options, "options");
        updateBuildingLayer(style, f.k(), options);
    }
}
