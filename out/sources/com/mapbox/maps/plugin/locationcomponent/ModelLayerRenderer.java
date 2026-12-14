package com.mapbox.maps.plugin.locationcomponent;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Value;
import com.mapbox.common.location.LiveTrackingClientSettings;
import com.mapbox.geojson.Point;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.plugin.LocationPuck3D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0016J\b\u0010#\u001a\u00020\u001dH\u0002J\b\u0010$\u001a\u00020\u0018H\u0016J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\bH\u0016J\u0010\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\nH\u0016J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\bH\u0002J\u0010\u0010-\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\nH\u0002J\u0010\u0010.\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010/\u001a\u00020\u0018H\u0016J\u0018\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0016J\u0010\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u000206H\u0016J\b\u00107\u001a\u00020\u0018H\u0002J'\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u0002022\u0006\u0010:\u001a\u00020'2\b\u0010;\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\t\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/ModelLayerRenderer;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerRenderer;", "layerSourceProvider", "Lcom/mapbox/maps/plugin/locationcomponent/LayerSourceProvider;", "locationModelLayerOptions", "Lcom/mapbox/maps/plugin/LocationPuck3D;", "(Lcom/mapbox/maps/plugin/locationcomponent/LayerSourceProvider;Lcom/mapbox/maps/plugin/LocationPuck3D;)V", "lastBearing", "", "lastLocation", "Lcom/mapbox/geojson/Point;", "getLastLocation$plugin_locationcomponent_publicRelease$annotations", "()V", "getLastLocation$plugin_locationcomponent_publicRelease", "()Lcom/mapbox/geojson/Point;", "setLastLocation$plugin_locationcomponent_publicRelease", "(Lcom/mapbox/geojson/Point;)V", "modelLayer", "Lcom/mapbox/maps/plugin/locationcomponent/ModelLayerWrapper;", "source", "Lcom/mapbox/maps/plugin/locationcomponent/ModelSourceWrapper;", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/extension/style/StyleInterface;", "addLayers", "", "positionManager", "Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPositionManager;", "adjustPulsingCircleLayerVisibility", "visible", "", "clearBitmaps", "hide", "initializeComponents", "isLayerInitialised", "isRendererInitialised", "isSourceInitialised", "removeLayers", "setAccuracyRadius", LiveTrackingClientSettings.ACCURACY, "", "setBearing", "bearing", "setLatLng", "latLng", "setLayerBearing", "setLayerLocation", "setLayerVisibility", "show", "styleAccuracy", "accuracyColor", "", "accuracyBorderColor", "styleScaling", "scaleExpression", "Lcom/mapbox/bindgen/Value;", "updateLocationOrBearing", "updatePulsingUi", "pulsingColorInt", "radius", "opacity", "(IFLjava/lang/Float;)V", "updateStyle", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ModelLayerRenderer implements LocationLayerRenderer {
    private double lastBearing;

    @Nullable
    private Point lastLocation;

    @NotNull
    private final LocationPuck3D locationModelLayerOptions;

    @NotNull
    private ModelLayerWrapper modelLayer;

    @NotNull
    private ModelSourceWrapper source;

    @Nullable
    private StyleInterface style;

    public ModelLayerRenderer(@NotNull LayerSourceProvider layerSourceProvider, @NotNull LocationPuck3D locationModelLayerOptions) {
        Intrinsics.j(layerSourceProvider, "layerSourceProvider");
        Intrinsics.j(locationModelLayerOptions, "locationModelLayerOptions");
        this.locationModelLayerOptions = locationModelLayerOptions;
        this.modelLayer = layerSourceProvider.getModelLayer(locationModelLayerOptions);
        this.source = layerSourceProvider.getModelSource(locationModelLayerOptions);
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getLastLocation$plugin_locationcomponent_publicRelease$annotations() {
    }

    private final boolean isLayerInitialised() {
        StyleInterface styleInterface = this.style;
        if (styleInterface == null) {
            return false;
        }
        return styleInterface.styleLayerExists(LocationComponentConstants.MODEL_LAYER);
    }

    private final boolean isSourceInitialised() {
        StyleInterface styleInterface = this.style;
        if (styleInterface == null) {
            return false;
        }
        return styleInterface.styleSourceExists(LocationComponentConstants.MODEL_SOURCE);
    }

    private final void setLayerBearing(double bearing) {
        this.lastBearing = bearing;
        updateLocationOrBearing();
    }

    private final void setLayerLocation(Point latLng) {
        this.lastLocation = latLng;
        updateLocationOrBearing();
    }

    private final void setLayerVisibility(boolean visible) {
        this.modelLayer.visibility(visible);
    }

    private final void updateLocationOrBearing() {
        Point point = this.lastLocation;
        if (point == null) {
            return;
        }
        this.source.setPositionAndOrientation(kotlin.collections.f.n(Double.valueOf(point.longitude()), Double.valueOf(point.latitude())), kotlin.collections.f.n(Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(this.lastBearing)));
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void addLayers(@NotNull LocationComponentPositionManager positionManager) {
        Intrinsics.j(positionManager, "positionManager");
        ModelLayerWrapper modelLayerWrapper = this.modelLayer;
        List<Float> modelRotation = this.locationModelLayerOptions.getModelRotation();
        ArrayList arrayList = new ArrayList(g.v(modelRotation, 10));
        Iterator<T> it = modelRotation.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Number) it.next()).floatValue()));
        }
        modelLayerWrapper.modelRotation(arrayList);
        this.modelLayer.modelOpacity(this.locationModelLayerOptions.getModelOpacity());
        positionManager.addLayerToMap(this.modelLayer);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void adjustPulsingCircleLayerVisibility(boolean visible) {
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void clearBitmaps() {
    }

    @Nullable
    /* JADX INFO: renamed from: getLastLocation$plugin_locationcomponent_publicRelease, reason: from getter */
    public final Point getLastLocation() {
        return this.lastLocation;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void hide() {
        setLayerVisibility(false);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void initializeComponents(@NotNull StyleInterface style) {
        Intrinsics.j(style, "style");
        this.style = style;
        this.source.bindTo(style);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public boolean isRendererInitialised() {
        return isLayerInitialised() && isSourceInitialised();
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void removeLayers() {
        StyleInterface styleInterface = this.style;
        if (styleInterface != null) {
            styleInterface.removeStyleLayer(this.modelLayer.getLayerId());
        }
        StyleInterface styleInterface2 = this.style;
        if (styleInterface2 == null) {
            return;
        }
        styleInterface2.removeStyleSource(this.source.getSourceId());
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void setAccuracyRadius(float accuracy) {
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void setBearing(double bearing) {
        setLayerBearing(bearing);
    }

    public final void setLastLocation$plugin_locationcomponent_publicRelease(@Nullable Point point) {
        this.lastLocation = point;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void setLatLng(@NotNull Point latLng) {
        Intrinsics.j(latLng, "latLng");
        setLayerLocation(latLng);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void show() {
        setLayerVisibility(true);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void styleAccuracy(int accuracyColor, int accuracyBorderColor) {
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void styleScaling(@NotNull Value scaleExpression) {
        Intrinsics.j(scaleExpression, "scaleExpression");
        this.modelLayer.modelScaleExpression(scaleExpression);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void updatePulsingUi(int pulsingColorInt, float radius, @Nullable Float opacity) {
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer
    public void updateStyle(@NotNull StyleInterface style) {
        Intrinsics.j(style, "style");
        this.style = style;
        this.modelLayer.updateStyle(style);
        this.source.updateStyle(style);
    }
}
