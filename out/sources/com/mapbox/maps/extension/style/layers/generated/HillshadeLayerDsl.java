package com.mapbox.maps.extension.style.layers.generated;

import androidx.annotation.ColorInt;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.HillshadeIlluminationAnchor;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.types.LayersDsl;
import com.mapbox.maps.extension.style.types.StyleTransition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@LayersDsl
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0002\u001a\u00020\u0005H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0007\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0004H&J\u0012\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0011\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0004H&J\u0012\u0010\u0012\u001a\u00020\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0005H&J\u0012\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0006H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0013\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0004H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0004H&J\u0012\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0010H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0004H&J\u0012\u0010\u0017\u001a\u00020\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u0005H&J\u0012\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0006H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0018\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0010H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0010H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0006H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&¨\u0006\u001e"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/HillshadeLayerDsl;", "", "hillshadeAccentColor", "Lcom/mapbox/maps/extension/style/layers/generated/HillshadeLayer;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "", "", "hillshadeAccentColorTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "hillshadeExaggeration", "", "hillshadeExaggerationTransition", "hillshadeHighlightColor", "hillshadeHighlightColorTransition", "hillshadeIlluminationAnchor", "Lcom/mapbox/maps/extension/style/layers/properties/generated/HillshadeIlluminationAnchor;", "hillshadeIlluminationDirection", "hillshadeShadowColor", "hillshadeShadowColorTransition", "maxZoom", "minZoom", "sourceLayer", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface HillshadeLayerDsl {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ HillshadeLayer hillshadeAccentColor$default(HillshadeLayerDsl hillshadeLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hillshadeAccentColor");
            }
            if ((i7 & 1) != 0) {
                str = "#000000";
            }
            return hillshadeLayerDsl.hillshadeAccentColor(str);
        }

        public static /* synthetic */ HillshadeLayer hillshadeExaggeration$default(HillshadeLayerDsl hillshadeLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hillshadeExaggeration");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.5d;
            }
            return hillshadeLayerDsl.hillshadeExaggeration(d7);
        }

        public static /* synthetic */ HillshadeLayer hillshadeHighlightColor$default(HillshadeLayerDsl hillshadeLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hillshadeHighlightColor");
            }
            if ((i7 & 1) != 0) {
                str = "#FFFFFF";
            }
            return hillshadeLayerDsl.hillshadeHighlightColor(str);
        }

        public static /* synthetic */ HillshadeLayer hillshadeIlluminationAnchor$default(HillshadeLayerDsl hillshadeLayerDsl, HillshadeIlluminationAnchor hillshadeIlluminationAnchor, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hillshadeIlluminationAnchor");
            }
            if ((i7 & 1) != 0) {
                hillshadeIlluminationAnchor = HillshadeIlluminationAnchor.VIEWPORT;
            }
            return hillshadeLayerDsl.hillshadeIlluminationAnchor(hillshadeIlluminationAnchor);
        }

        public static /* synthetic */ HillshadeLayer hillshadeIlluminationDirection$default(HillshadeLayerDsl hillshadeLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hillshadeIlluminationDirection");
            }
            if ((i7 & 1) != 0) {
                d7 = 335.0d;
            }
            return hillshadeLayerDsl.hillshadeIlluminationDirection(d7);
        }

        public static /* synthetic */ HillshadeLayer hillshadeShadowColor$default(HillshadeLayerDsl hillshadeLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hillshadeShadowColor");
            }
            if ((i7 & 1) != 0) {
                str = "#000000";
            }
            return hillshadeLayerDsl.hillshadeShadowColor(str);
        }
    }

    @NotNull
    HillshadeLayer hillshadeAccentColor(@ColorInt int hillshadeAccentColor);

    @NotNull
    HillshadeLayer hillshadeAccentColor(@NotNull Expression hillshadeAccentColor);

    @NotNull
    HillshadeLayer hillshadeAccentColor(@NotNull String hillshadeAccentColor);

    @NotNull
    HillshadeLayer hillshadeAccentColorTransition(@NotNull StyleTransition options);

    @NotNull
    HillshadeLayer hillshadeAccentColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    HillshadeLayer hillshadeExaggeration(double hillshadeExaggeration);

    @NotNull
    HillshadeLayer hillshadeExaggeration(@NotNull Expression hillshadeExaggeration);

    @NotNull
    HillshadeLayer hillshadeExaggerationTransition(@NotNull StyleTransition options);

    @NotNull
    HillshadeLayer hillshadeExaggerationTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    HillshadeLayer hillshadeHighlightColor(@ColorInt int hillshadeHighlightColor);

    @NotNull
    HillshadeLayer hillshadeHighlightColor(@NotNull Expression hillshadeHighlightColor);

    @NotNull
    HillshadeLayer hillshadeHighlightColor(@NotNull String hillshadeHighlightColor);

    @NotNull
    HillshadeLayer hillshadeHighlightColorTransition(@NotNull StyleTransition options);

    @NotNull
    HillshadeLayer hillshadeHighlightColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    HillshadeLayer hillshadeIlluminationAnchor(@NotNull Expression hillshadeIlluminationAnchor);

    @NotNull
    HillshadeLayer hillshadeIlluminationAnchor(@NotNull HillshadeIlluminationAnchor hillshadeIlluminationAnchor);

    @NotNull
    HillshadeLayer hillshadeIlluminationDirection(double hillshadeIlluminationDirection);

    @NotNull
    HillshadeLayer hillshadeIlluminationDirection(@NotNull Expression hillshadeIlluminationDirection);

    @NotNull
    HillshadeLayer hillshadeShadowColor(@ColorInt int hillshadeShadowColor);

    @NotNull
    HillshadeLayer hillshadeShadowColor(@NotNull Expression hillshadeShadowColor);

    @NotNull
    HillshadeLayer hillshadeShadowColor(@NotNull String hillshadeShadowColor);

    @NotNull
    HillshadeLayer hillshadeShadowColorTransition(@NotNull StyleTransition options);

    @NotNull
    HillshadeLayer hillshadeShadowColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    HillshadeLayer maxZoom(double maxZoom);

    @NotNull
    HillshadeLayer minZoom(double minZoom);

    @NotNull
    HillshadeLayer sourceLayer(@NotNull String sourceLayer);

    @NotNull
    HillshadeLayer visibility(@NotNull Visibility visibility);
}
