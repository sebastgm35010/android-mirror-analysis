package com.mapbox.maps.extension.style.layers.generated;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.RasterResampling;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.types.LayersDsl;
import com.mapbox.maps.extension.style.types.StyleTransition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@LayersDsl
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0004H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J!\u0010\b\u001a\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H&J\u0012\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0004H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J!\u0010\u0011\u001a\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0007H&J\u0012\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0004H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J!\u0010\u0013\u001a\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0004H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0007H&J\u0012\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0004H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J!\u0010\u0016\u001a\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007H&J\u0012\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0004H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J!\u0010\u0018\u001a\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0007H&J\u0012\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0007H&J\u0012\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u0004H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J!\u0010\u001c\u001a\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H&¨\u0006!"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/RasterLayerDsl;", "", "maxZoom", "Lcom/mapbox/maps/extension/style/layers/generated/RasterLayer;", "", "minZoom", "rasterBrightnessMax", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "rasterBrightnessMaxTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "rasterBrightnessMin", "rasterBrightnessMinTransition", "rasterContrast", "rasterContrastTransition", "rasterFadeDuration", "rasterHueRotate", "rasterHueRotateTransition", "rasterOpacity", "rasterOpacityTransition", "rasterResampling", "Lcom/mapbox/maps/extension/style/layers/properties/generated/RasterResampling;", "rasterSaturation", "rasterSaturationTransition", "sourceLayer", "", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RasterLayerDsl {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ RasterLayer rasterBrightnessMax$default(RasterLayerDsl rasterLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rasterBrightnessMax");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return rasterLayerDsl.rasterBrightnessMax(d7);
        }

        public static /* synthetic */ RasterLayer rasterBrightnessMin$default(RasterLayerDsl rasterLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rasterBrightnessMin");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return rasterLayerDsl.rasterBrightnessMin(d7);
        }

        public static /* synthetic */ RasterLayer rasterContrast$default(RasterLayerDsl rasterLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rasterContrast");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return rasterLayerDsl.rasterContrast(d7);
        }

        public static /* synthetic */ RasterLayer rasterFadeDuration$default(RasterLayerDsl rasterLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rasterFadeDuration");
            }
            if ((i7 & 1) != 0) {
                d7 = 300.0d;
            }
            return rasterLayerDsl.rasterFadeDuration(d7);
        }

        public static /* synthetic */ RasterLayer rasterHueRotate$default(RasterLayerDsl rasterLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rasterHueRotate");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return rasterLayerDsl.rasterHueRotate(d7);
        }

        public static /* synthetic */ RasterLayer rasterOpacity$default(RasterLayerDsl rasterLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rasterOpacity");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return rasterLayerDsl.rasterOpacity(d7);
        }

        public static /* synthetic */ RasterLayer rasterResampling$default(RasterLayerDsl rasterLayerDsl, RasterResampling rasterResampling, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rasterResampling");
            }
            if ((i7 & 1) != 0) {
                rasterResampling = RasterResampling.LINEAR;
            }
            return rasterLayerDsl.rasterResampling(rasterResampling);
        }

        public static /* synthetic */ RasterLayer rasterSaturation$default(RasterLayerDsl rasterLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rasterSaturation");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return rasterLayerDsl.rasterSaturation(d7);
        }
    }

    @NotNull
    RasterLayer maxZoom(double maxZoom);

    @NotNull
    RasterLayer minZoom(double minZoom);

    @NotNull
    RasterLayer rasterBrightnessMax(double rasterBrightnessMax);

    @NotNull
    RasterLayer rasterBrightnessMax(@NotNull Expression rasterBrightnessMax);

    @NotNull
    RasterLayer rasterBrightnessMaxTransition(@NotNull StyleTransition options);

    @NotNull
    RasterLayer rasterBrightnessMaxTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    RasterLayer rasterBrightnessMin(double rasterBrightnessMin);

    @NotNull
    RasterLayer rasterBrightnessMin(@NotNull Expression rasterBrightnessMin);

    @NotNull
    RasterLayer rasterBrightnessMinTransition(@NotNull StyleTransition options);

    @NotNull
    RasterLayer rasterBrightnessMinTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    RasterLayer rasterContrast(double rasterContrast);

    @NotNull
    RasterLayer rasterContrast(@NotNull Expression rasterContrast);

    @NotNull
    RasterLayer rasterContrastTransition(@NotNull StyleTransition options);

    @NotNull
    RasterLayer rasterContrastTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    RasterLayer rasterFadeDuration(double rasterFadeDuration);

    @NotNull
    RasterLayer rasterFadeDuration(@NotNull Expression rasterFadeDuration);

    @NotNull
    RasterLayer rasterHueRotate(double rasterHueRotate);

    @NotNull
    RasterLayer rasterHueRotate(@NotNull Expression rasterHueRotate);

    @NotNull
    RasterLayer rasterHueRotateTransition(@NotNull StyleTransition options);

    @NotNull
    RasterLayer rasterHueRotateTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    RasterLayer rasterOpacity(double rasterOpacity);

    @NotNull
    RasterLayer rasterOpacity(@NotNull Expression rasterOpacity);

    @NotNull
    RasterLayer rasterOpacityTransition(@NotNull StyleTransition options);

    @NotNull
    RasterLayer rasterOpacityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    RasterLayer rasterResampling(@NotNull Expression rasterResampling);

    @NotNull
    RasterLayer rasterResampling(@NotNull RasterResampling rasterResampling);

    @NotNull
    RasterLayer rasterSaturation(double rasterSaturation);

    @NotNull
    RasterLayer rasterSaturation(@NotNull Expression rasterSaturation);

    @NotNull
    RasterLayer rasterSaturationTransition(@NotNull StyleTransition options);

    @NotNull
    RasterLayer rasterSaturationTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    RasterLayer sourceLayer(@NotNull String sourceLayer);

    @NotNull
    RasterLayer visibility(@NotNull Visibility visibility);
}
