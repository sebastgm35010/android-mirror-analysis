package com.mapbox.maps.extension.style.layers.generated;

import androidx.annotation.ColorInt;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.LineCap;
import com.mapbox.maps.extension.style.layers.properties.generated.LineJoin;
import com.mapbox.maps.extension.style.layers.properties.generated.LineTranslateAnchor;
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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0012\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0007\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0004H&J\u0012\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H&J\u0012\u0010\u0011\u001a\u00020\u00032\b\b\u0001\u0010\u0011\u001a\u00020\u0012H&J\u0012\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0014\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0004H&J\u0016\u0010\u0015\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0017\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0004H&J\u0012\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0006H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0019\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0004H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0012\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0004H&J\u0012\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u0006H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0004H&J\u0012\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u0006H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u001f\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0004H&J\u0012\u0010 \u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u0006H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010!\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0004H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0013H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010#\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0004H&J\u0012\u0010$\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u0006H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0004H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0006H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0004H&J\u0018\u0010&\u001a\u00020\u00032\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0004H&J\u0012\u0010'\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020(H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010)\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0004H&J\u0018\u0010*\u001a\u00020\u00032\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0004H&J\u0012\u0010+\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u0006H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010,\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0006H&J\u0010\u0010.\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0006H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u0013H&J\u0010\u00100\u001a\u00020\u00032\u0006\u00100\u001a\u000201H&¨\u00062"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/LineLayerDsl;", "", "filter", "Lcom/mapbox/maps/extension/style/layers/generated/LineLayer;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "lineBlur", "", "lineBlurTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "lineCap", "Lcom/mapbox/maps/extension/style/layers/properties/generated/LineCap;", "lineColor", "", "", "lineColorTransition", "lineDasharray", "", "lineDasharrayTransition", "lineGapWidth", "lineGapWidthTransition", "lineGradient", "lineJoin", "Lcom/mapbox/maps/extension/style/layers/properties/generated/LineJoin;", "lineMiterLimit", "lineOffset", "lineOffsetTransition", "lineOpacity", "lineOpacityTransition", "linePattern", "linePatternTransition", "lineRoundLimit", "lineSortKey", "lineTranslate", "lineTranslateAnchor", "Lcom/mapbox/maps/extension/style/layers/properties/generated/LineTranslateAnchor;", "lineTranslateTransition", "lineTrimOffset", "lineWidth", "lineWidthTransition", "maxZoom", "minZoom", "sourceLayer", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LineLayerDsl {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ LineLayer lineBlur$default(LineLayerDsl lineLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineBlur");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return lineLayerDsl.lineBlur(d7);
        }

        public static /* synthetic */ LineLayer lineCap$default(LineLayerDsl lineLayerDsl, LineCap lineCap, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineCap");
            }
            if ((i7 & 1) != 0) {
                lineCap = LineCap.BUTT;
            }
            return lineLayerDsl.lineCap(lineCap);
        }

        public static /* synthetic */ LineLayer lineColor$default(LineLayerDsl lineLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineColor");
            }
            if ((i7 & 1) != 0) {
                str = "#000000";
            }
            return lineLayerDsl.lineColor(str);
        }

        public static /* synthetic */ LineLayer lineGapWidth$default(LineLayerDsl lineLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineGapWidth");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return lineLayerDsl.lineGapWidth(d7);
        }

        public static /* synthetic */ LineLayer lineJoin$default(LineLayerDsl lineLayerDsl, LineJoin lineJoin, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineJoin");
            }
            if ((i7 & 1) != 0) {
                lineJoin = LineJoin.MITER;
            }
            return lineLayerDsl.lineJoin(lineJoin);
        }

        public static /* synthetic */ LineLayer lineMiterLimit$default(LineLayerDsl lineLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineMiterLimit");
            }
            if ((i7 & 1) != 0) {
                d7 = 2.0d;
            }
            return lineLayerDsl.lineMiterLimit(d7);
        }

        public static /* synthetic */ LineLayer lineOffset$default(LineLayerDsl lineLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineOffset");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return lineLayerDsl.lineOffset(d7);
        }

        public static /* synthetic */ LineLayer lineOpacity$default(LineLayerDsl lineLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineOpacity");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return lineLayerDsl.lineOpacity(d7);
        }

        public static /* synthetic */ LineLayer lineRoundLimit$default(LineLayerDsl lineLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineRoundLimit");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.05d;
            }
            return lineLayerDsl.lineRoundLimit(d7);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LineLayer lineTranslate$default(LineLayerDsl lineLayerDsl, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineTranslate");
            }
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(0.0d), Double.valueOf(0.0d));
            }
            return lineLayerDsl.lineTranslate((List<Double>) list);
        }

        public static /* synthetic */ LineLayer lineTranslateAnchor$default(LineLayerDsl lineLayerDsl, LineTranslateAnchor lineTranslateAnchor, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineTranslateAnchor");
            }
            if ((i7 & 1) != 0) {
                lineTranslateAnchor = LineTranslateAnchor.MAP;
            }
            return lineLayerDsl.lineTranslateAnchor(lineTranslateAnchor);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LineLayer lineTrimOffset$default(LineLayerDsl lineLayerDsl, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineTrimOffset");
            }
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(0.0d), Double.valueOf(0.0d));
            }
            return lineLayerDsl.lineTrimOffset((List<Double>) list);
        }

        public static /* synthetic */ LineLayer lineWidth$default(LineLayerDsl lineLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lineWidth");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return lineLayerDsl.lineWidth(d7);
        }
    }

    @NotNull
    LineLayer filter(@NotNull Expression filter);

    @NotNull
    LineLayer lineBlur(double lineBlur);

    @NotNull
    LineLayer lineBlur(@NotNull Expression lineBlur);

    @NotNull
    LineLayer lineBlurTransition(@NotNull StyleTransition options);

    @NotNull
    LineLayer lineBlurTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LineLayer lineCap(@NotNull Expression lineCap);

    @NotNull
    LineLayer lineCap(@NotNull LineCap lineCap);

    @NotNull
    LineLayer lineColor(@ColorInt int lineColor);

    @NotNull
    LineLayer lineColor(@NotNull Expression lineColor);

    @NotNull
    LineLayer lineColor(@NotNull String lineColor);

    @NotNull
    LineLayer lineColorTransition(@NotNull StyleTransition options);

    @NotNull
    LineLayer lineColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LineLayer lineDasharray(@NotNull Expression lineDasharray);

    @NotNull
    LineLayer lineDasharray(@NotNull List<Double> lineDasharray);

    @NotNull
    LineLayer lineDasharrayTransition(@NotNull StyleTransition options);

    @NotNull
    LineLayer lineDasharrayTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LineLayer lineGapWidth(double lineGapWidth);

    @NotNull
    LineLayer lineGapWidth(@NotNull Expression lineGapWidth);

    @NotNull
    LineLayer lineGapWidthTransition(@NotNull StyleTransition options);

    @NotNull
    LineLayer lineGapWidthTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LineLayer lineGradient(@NotNull Expression lineGradient);

    @NotNull
    LineLayer lineJoin(@NotNull Expression lineJoin);

    @NotNull
    LineLayer lineJoin(@NotNull LineJoin lineJoin);

    @NotNull
    LineLayer lineMiterLimit(double lineMiterLimit);

    @NotNull
    LineLayer lineMiterLimit(@NotNull Expression lineMiterLimit);

    @NotNull
    LineLayer lineOffset(double lineOffset);

    @NotNull
    LineLayer lineOffset(@NotNull Expression lineOffset);

    @NotNull
    LineLayer lineOffsetTransition(@NotNull StyleTransition options);

    @NotNull
    LineLayer lineOffsetTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LineLayer lineOpacity(double lineOpacity);

    @NotNull
    LineLayer lineOpacity(@NotNull Expression lineOpacity);

    @NotNull
    LineLayer lineOpacityTransition(@NotNull StyleTransition options);

    @NotNull
    LineLayer lineOpacityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LineLayer linePattern(@NotNull Expression linePattern);

    @NotNull
    LineLayer linePattern(@NotNull String linePattern);

    @NotNull
    LineLayer linePatternTransition(@NotNull StyleTransition options);

    @NotNull
    LineLayer linePatternTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LineLayer lineRoundLimit(double lineRoundLimit);

    @NotNull
    LineLayer lineRoundLimit(@NotNull Expression lineRoundLimit);

    @NotNull
    LineLayer lineSortKey(double lineSortKey);

    @NotNull
    LineLayer lineSortKey(@NotNull Expression lineSortKey);

    @NotNull
    LineLayer lineTranslate(@NotNull Expression lineTranslate);

    @NotNull
    LineLayer lineTranslate(@NotNull List<Double> lineTranslate);

    @NotNull
    LineLayer lineTranslateAnchor(@NotNull Expression lineTranslateAnchor);

    @NotNull
    LineLayer lineTranslateAnchor(@NotNull LineTranslateAnchor lineTranslateAnchor);

    @NotNull
    LineLayer lineTranslateTransition(@NotNull StyleTransition options);

    @NotNull
    LineLayer lineTranslateTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LineLayer lineTrimOffset(@NotNull Expression lineTrimOffset);

    @NotNull
    LineLayer lineTrimOffset(@NotNull List<Double> lineTrimOffset);

    @NotNull
    LineLayer lineWidth(double lineWidth);

    @NotNull
    LineLayer lineWidth(@NotNull Expression lineWidth);

    @NotNull
    LineLayer lineWidthTransition(@NotNull StyleTransition options);

    @NotNull
    LineLayer lineWidthTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LineLayer maxZoom(double maxZoom);

    @NotNull
    LineLayer minZoom(double minZoom);

    @NotNull
    LineLayer sourceLayer(@NotNull String sourceLayer);

    @NotNull
    LineLayer visibility(@NotNull Visibility visibility);
}
