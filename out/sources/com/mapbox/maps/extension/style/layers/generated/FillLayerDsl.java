package com.mapbox.maps.extension.style.layers.generated;

import androidx.annotation.ColorInt;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.FillTranslateAnchor;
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
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0004H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\t\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H&J\u0012\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u0013\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0004H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u0007H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\bH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u0015\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0004H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\bH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u0017\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0004H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0012H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0004H&J\u0018\u0010\u0019\u001a\u00020\u00032\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0012\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u001d\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0004H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0012H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0012H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\bH&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H&¨\u0006$"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/FillLayerDsl;", "", "fillAntialias", "Lcom/mapbox/maps/extension/style/layers/generated/FillLayer;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "", "fillColor", "", "", "fillColorTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "fillOpacity", "", "fillOpacityTransition", "fillOutlineColor", "fillOutlineColorTransition", "fillPattern", "fillPatternTransition", "fillSortKey", "fillTranslate", "", "fillTranslateAnchor", "Lcom/mapbox/maps/extension/style/layers/properties/generated/FillTranslateAnchor;", "fillTranslateTransition", "filter", "maxZoom", "minZoom", "sourceLayer", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface FillLayerDsl {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ FillLayer fillAntialias$default(FillLayerDsl fillLayerDsl, boolean z6, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillAntialias");
            }
            if ((i7 & 1) != 0) {
                z6 = true;
            }
            return fillLayerDsl.fillAntialias(z6);
        }

        public static /* synthetic */ FillLayer fillColor$default(FillLayerDsl fillLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillColor");
            }
            if ((i7 & 1) != 0) {
                str = "#000000";
            }
            return fillLayerDsl.fillColor(str);
        }

        public static /* synthetic */ FillLayer fillOpacity$default(FillLayerDsl fillLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillOpacity");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return fillLayerDsl.fillOpacity(d7);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FillLayer fillTranslate$default(FillLayerDsl fillLayerDsl, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillTranslate");
            }
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(0.0d), Double.valueOf(0.0d));
            }
            return fillLayerDsl.fillTranslate((List<Double>) list);
        }

        public static /* synthetic */ FillLayer fillTranslateAnchor$default(FillLayerDsl fillLayerDsl, FillTranslateAnchor fillTranslateAnchor, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillTranslateAnchor");
            }
            if ((i7 & 1) != 0) {
                fillTranslateAnchor = FillTranslateAnchor.MAP;
            }
            return fillLayerDsl.fillTranslateAnchor(fillTranslateAnchor);
        }
    }

    @NotNull
    FillLayer fillAntialias(@NotNull Expression fillAntialias);

    @NotNull
    FillLayer fillAntialias(boolean fillAntialias);

    @NotNull
    FillLayer fillColor(@ColorInt int fillColor);

    @NotNull
    FillLayer fillColor(@NotNull Expression fillColor);

    @NotNull
    FillLayer fillColor(@NotNull String fillColor);

    @NotNull
    FillLayer fillColorTransition(@NotNull StyleTransition options);

    @NotNull
    FillLayer fillColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillLayer fillOpacity(double fillOpacity);

    @NotNull
    FillLayer fillOpacity(@NotNull Expression fillOpacity);

    @NotNull
    FillLayer fillOpacityTransition(@NotNull StyleTransition options);

    @NotNull
    FillLayer fillOpacityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillLayer fillOutlineColor(@ColorInt int fillOutlineColor);

    @NotNull
    FillLayer fillOutlineColor(@NotNull Expression fillOutlineColor);

    @NotNull
    FillLayer fillOutlineColor(@NotNull String fillOutlineColor);

    @NotNull
    FillLayer fillOutlineColorTransition(@NotNull StyleTransition options);

    @NotNull
    FillLayer fillOutlineColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillLayer fillPattern(@NotNull Expression fillPattern);

    @NotNull
    FillLayer fillPattern(@NotNull String fillPattern);

    @NotNull
    FillLayer fillPatternTransition(@NotNull StyleTransition options);

    @NotNull
    FillLayer fillPatternTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillLayer fillSortKey(double fillSortKey);

    @NotNull
    FillLayer fillSortKey(@NotNull Expression fillSortKey);

    @NotNull
    FillLayer fillTranslate(@NotNull Expression fillTranslate);

    @NotNull
    FillLayer fillTranslate(@NotNull List<Double> fillTranslate);

    @NotNull
    FillLayer fillTranslateAnchor(@NotNull Expression fillTranslateAnchor);

    @NotNull
    FillLayer fillTranslateAnchor(@NotNull FillTranslateAnchor fillTranslateAnchor);

    @NotNull
    FillLayer fillTranslateTransition(@NotNull StyleTransition options);

    @NotNull
    FillLayer fillTranslateTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    FillLayer filter(@NotNull Expression filter);

    @NotNull
    FillLayer maxZoom(double maxZoom);

    @NotNull
    FillLayer minZoom(double minZoom);

    @NotNull
    FillLayer sourceLayer(@NotNull String sourceLayer);

    @NotNull
    FillLayer visibility(@NotNull Visibility visibility);
}
