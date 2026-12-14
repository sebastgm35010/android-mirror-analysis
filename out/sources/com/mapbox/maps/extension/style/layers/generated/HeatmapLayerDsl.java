package com.mapbox.maps.extension.style.layers.generated;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.types.LayersDsl;
import com.mapbox.maps.extension.style.types.StyleTransition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@LayersDsl
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0004H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J!\u0010\b\u001a\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0004H&J\u0012\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0007H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J!\u0010\u0011\u001a\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0004H&J\u0012\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0007H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J!\u0010\u0013\u001a\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0004H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0007H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0007H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0007H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH&¨\u0006\u001b"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/HeatmapLayerDsl;", "", "filter", "Lcom/mapbox/maps/extension/style/layers/generated/HeatmapLayer;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "heatmapColor", "heatmapIntensity", "", "heatmapIntensityTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "heatmapOpacity", "heatmapOpacityTransition", "heatmapRadius", "heatmapRadiusTransition", "heatmapWeight", "maxZoom", "minZoom", "sourceLayer", "", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface HeatmapLayerDsl {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ HeatmapLayer heatmapIntensity$default(HeatmapLayerDsl heatmapLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: heatmapIntensity");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return heatmapLayerDsl.heatmapIntensity(d7);
        }

        public static /* synthetic */ HeatmapLayer heatmapOpacity$default(HeatmapLayerDsl heatmapLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: heatmapOpacity");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return heatmapLayerDsl.heatmapOpacity(d7);
        }

        public static /* synthetic */ HeatmapLayer heatmapRadius$default(HeatmapLayerDsl heatmapLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: heatmapRadius");
            }
            if ((i7 & 1) != 0) {
                d7 = 30.0d;
            }
            return heatmapLayerDsl.heatmapRadius(d7);
        }

        public static /* synthetic */ HeatmapLayer heatmapWeight$default(HeatmapLayerDsl heatmapLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: heatmapWeight");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return heatmapLayerDsl.heatmapWeight(d7);
        }
    }

    @NotNull
    HeatmapLayer filter(@NotNull Expression filter);

    @NotNull
    HeatmapLayer heatmapColor(@NotNull Expression heatmapColor);

    @NotNull
    HeatmapLayer heatmapIntensity(double heatmapIntensity);

    @NotNull
    HeatmapLayer heatmapIntensity(@NotNull Expression heatmapIntensity);

    @NotNull
    HeatmapLayer heatmapIntensityTransition(@NotNull StyleTransition options);

    @NotNull
    HeatmapLayer heatmapIntensityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    HeatmapLayer heatmapOpacity(double heatmapOpacity);

    @NotNull
    HeatmapLayer heatmapOpacity(@NotNull Expression heatmapOpacity);

    @NotNull
    HeatmapLayer heatmapOpacityTransition(@NotNull StyleTransition options);

    @NotNull
    HeatmapLayer heatmapOpacityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    HeatmapLayer heatmapRadius(double heatmapRadius);

    @NotNull
    HeatmapLayer heatmapRadius(@NotNull Expression heatmapRadius);

    @NotNull
    HeatmapLayer heatmapRadiusTransition(@NotNull StyleTransition options);

    @NotNull
    HeatmapLayer heatmapRadiusTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    HeatmapLayer heatmapWeight(double heatmapWeight);

    @NotNull
    HeatmapLayer heatmapWeight(@NotNull Expression heatmapWeight);

    @NotNull
    HeatmapLayer maxZoom(double maxZoom);

    @NotNull
    HeatmapLayer minZoom(double minZoom);

    @NotNull
    HeatmapLayer sourceLayer(@NotNull String sourceLayer);

    @NotNull
    HeatmapLayer visibility(@NotNull Visibility visibility);
}
