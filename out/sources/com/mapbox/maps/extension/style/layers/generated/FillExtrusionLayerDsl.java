package com.mapbox.maps.extension.style.layers.generated;

import androidx.annotation.ColorInt;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.FillExtrusionTranslateAnchor;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.types.LayersDsl;
import com.mapbox.maps.extension.style.types.StyleTransition;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@LayersDsl
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\u0006\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0004H&J\u0012\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\u000f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0004H&J\u0012\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\u0011\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0004H&J\u0012\u0010\u0012\u001a\u00020\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0013H&J\u0012\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\u0015\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0004H&J\u0012\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\u0017\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0004H&J\u0012\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0005H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\u0019\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0004H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0014H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\u001b\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0004H&J\u0018\u0010\u001c\u001a\u00020\u00032\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0004H&J\u0012\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010 \u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0004H&J\u0012\u0010!\u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\"H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0004H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0005H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0005H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0014H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H&¨\u0006)"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/FillExtrusionLayerDsl;", "", "fillExtrusionAmbientOcclusionIntensity", "Lcom/mapbox/maps/extension/style/layers/generated/FillExtrusionLayer;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "", "fillExtrusionAmbientOcclusionIntensityTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "fillExtrusionAmbientOcclusionRadius", "fillExtrusionAmbientOcclusionRadiusTransition", "fillExtrusionBase", "fillExtrusionBaseTransition", "fillExtrusionColor", "", "", "fillExtrusionColorTransition", "fillExtrusionHeight", "fillExtrusionHeightTransition", "fillExtrusionOpacity", "fillExtrusionOpacityTransition", "fillExtrusionPattern", "fillExtrusionPatternTransition", "fillExtrusionTranslate", "", "fillExtrusionTranslateAnchor", "Lcom/mapbox/maps/extension/style/layers/properties/generated/FillExtrusionTranslateAnchor;", "fillExtrusionTranslateTransition", "fillExtrusionVerticalGradient", "", "filter", "maxZoom", "minZoom", "sourceLayer", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface FillExtrusionLayerDsl {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ FillExtrusionLayer fillExtrusionAmbientOcclusionIntensity$default(FillExtrusionLayerDsl fillExtrusionLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillExtrusionAmbientOcclusionIntensity");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return fillExtrusionLayerDsl.fillExtrusionAmbientOcclusionIntensity(d7);
        }

        public static /* synthetic */ FillExtrusionLayer fillExtrusionAmbientOcclusionRadius$default(FillExtrusionLayerDsl fillExtrusionLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillExtrusionAmbientOcclusionRadius");
            }
            if ((i7 & 1) != 0) {
                d7 = 3.0d;
            }
            return fillExtrusionLayerDsl.fillExtrusionAmbientOcclusionRadius(d7);
        }

        public static /* synthetic */ FillExtrusionLayer fillExtrusionBase$default(FillExtrusionLayerDsl fillExtrusionLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillExtrusionBase");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return fillExtrusionLayerDsl.fillExtrusionBase(d7);
        }

        public static /* synthetic */ FillExtrusionLayer fillExtrusionColor$default(FillExtrusionLayerDsl fillExtrusionLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillExtrusionColor");
            }
            if ((i7 & 1) != 0) {
                str = "#000000";
            }
            return fillExtrusionLayerDsl.fillExtrusionColor(str);
        }

        public static /* synthetic */ FillExtrusionLayer fillExtrusionHeight$default(FillExtrusionLayerDsl fillExtrusionLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillExtrusionHeight");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return fillExtrusionLayerDsl.fillExtrusionHeight(d7);
        }

        public static /* synthetic */ FillExtrusionLayer fillExtrusionOpacity$default(FillExtrusionLayerDsl fillExtrusionLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillExtrusionOpacity");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return fillExtrusionLayerDsl.fillExtrusionOpacity(d7);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FillExtrusionLayer fillExtrusionTranslate$default(FillExtrusionLayerDsl fillExtrusionLayerDsl, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillExtrusionTranslate");
            }
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(0.0d), Double.valueOf(0.0d));
            }
            return fillExtrusionLayerDsl.fillExtrusionTranslate((List<Double>) list);
        }

        public static /* synthetic */ FillExtrusionLayer fillExtrusionTranslateAnchor$default(FillExtrusionLayerDsl fillExtrusionLayerDsl, FillExtrusionTranslateAnchor fillExtrusionTranslateAnchor, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillExtrusionTranslateAnchor");
            }
            if ((i7 & 1) != 0) {
                fillExtrusionTranslateAnchor = FillExtrusionTranslateAnchor.MAP;
            }
            return fillExtrusionLayerDsl.fillExtrusionTranslateAnchor(fillExtrusionTranslateAnchor);
        }

        public static /* synthetic */ FillExtrusionLayer fillExtrusionVerticalGradient$default(FillExtrusionLayerDsl fillExtrusionLayerDsl, boolean z6, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillExtrusionVerticalGradient");
            }
            if ((i7 & 1) != 0) {
                z6 = true;
            }
            return fillExtrusionLayerDsl.fillExtrusionVerticalGradient(z6);
        }
    }

    @NotNull
    FillExtrusionLayer fillExtrusionAmbientOcclusionIntensity(double fillExtrusionAmbientOcclusionIntensity);

    @NotNull
    FillExtrusionLayer fillExtrusionAmbientOcclusionIntensity(@NotNull Expression fillExtrusionAmbientOcclusionIntensity);

    @NotNull
    FillExtrusionLayer fillExtrusionAmbientOcclusionIntensityTransition(@NotNull StyleTransition options);

    @NotNull
    FillExtrusionLayer fillExtrusionAmbientOcclusionIntensityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillExtrusionLayer fillExtrusionAmbientOcclusionRadius(double fillExtrusionAmbientOcclusionRadius);

    @NotNull
    FillExtrusionLayer fillExtrusionAmbientOcclusionRadius(@NotNull Expression fillExtrusionAmbientOcclusionRadius);

    @NotNull
    FillExtrusionLayer fillExtrusionAmbientOcclusionRadiusTransition(@NotNull StyleTransition options);

    @NotNull
    FillExtrusionLayer fillExtrusionAmbientOcclusionRadiusTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillExtrusionLayer fillExtrusionBase(double fillExtrusionBase);

    @NotNull
    FillExtrusionLayer fillExtrusionBase(@NotNull Expression fillExtrusionBase);

    @NotNull
    FillExtrusionLayer fillExtrusionBaseTransition(@NotNull StyleTransition options);

    @NotNull
    FillExtrusionLayer fillExtrusionBaseTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillExtrusionLayer fillExtrusionColor(@ColorInt int fillExtrusionColor);

    @NotNull
    FillExtrusionLayer fillExtrusionColor(@NotNull Expression fillExtrusionColor);

    @NotNull
    FillExtrusionLayer fillExtrusionColor(@NotNull String fillExtrusionColor);

    @NotNull
    FillExtrusionLayer fillExtrusionColorTransition(@NotNull StyleTransition options);

    @NotNull
    FillExtrusionLayer fillExtrusionColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillExtrusionLayer fillExtrusionHeight(double fillExtrusionHeight);

    @NotNull
    FillExtrusionLayer fillExtrusionHeight(@NotNull Expression fillExtrusionHeight);

    @NotNull
    FillExtrusionLayer fillExtrusionHeightTransition(@NotNull StyleTransition options);

    @NotNull
    FillExtrusionLayer fillExtrusionHeightTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillExtrusionLayer fillExtrusionOpacity(double fillExtrusionOpacity);

    @NotNull
    FillExtrusionLayer fillExtrusionOpacity(@NotNull Expression fillExtrusionOpacity);

    @NotNull
    FillExtrusionLayer fillExtrusionOpacityTransition(@NotNull StyleTransition options);

    @NotNull
    FillExtrusionLayer fillExtrusionOpacityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillExtrusionLayer fillExtrusionPattern(@NotNull Expression fillExtrusionPattern);

    @NotNull
    FillExtrusionLayer fillExtrusionPattern(@NotNull String fillExtrusionPattern);

    @NotNull
    FillExtrusionLayer fillExtrusionPatternTransition(@NotNull StyleTransition options);

    @NotNull
    FillExtrusionLayer fillExtrusionPatternTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillExtrusionLayer fillExtrusionTranslate(@NotNull Expression fillExtrusionTranslate);

    @NotNull
    FillExtrusionLayer fillExtrusionTranslate(@NotNull List<Double> fillExtrusionTranslate);

    @NotNull
    FillExtrusionLayer fillExtrusionTranslateAnchor(@NotNull Expression fillExtrusionTranslateAnchor);

    @NotNull
    FillExtrusionLayer fillExtrusionTranslateAnchor(@NotNull FillExtrusionTranslateAnchor fillExtrusionTranslateAnchor);

    @NotNull
    FillExtrusionLayer fillExtrusionTranslateTransition(@NotNull StyleTransition options);

    @NotNull
    FillExtrusionLayer fillExtrusionTranslateTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillExtrusionLayer fillExtrusionVerticalGradient(@NotNull Expression fillExtrusionVerticalGradient);

    @NotNull
    FillExtrusionLayer fillExtrusionVerticalGradient(boolean fillExtrusionVerticalGradient);

    @NotNull
    FillExtrusionLayer filter(@NotNull Expression filter);

    @NotNull
    FillExtrusionLayer maxZoom(double maxZoom);

    @NotNull
    FillExtrusionLayer minZoom(double minZoom);

    @NotNull
    FillExtrusionLayer sourceLayer(@NotNull String sourceLayer);

    @NotNull
    FillExtrusionLayer visibility(@NotNull Visibility visibility);
}
