package com.mapbox.maps.extension.style.layers.generated;

import androidx.annotation.ColorInt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0002\u001a\u00020\u0005H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0007\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0004H&J\u0012\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0011\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0004H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0006H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0013\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0010H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0010H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&¨\u0006\u0018"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/BackgroundLayerDsl;", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/mapbox/maps/extension/style/layers/generated/BackgroundLayer;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "", "", "backgroundColorTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "backgroundOpacity", "", "backgroundOpacityTransition", "backgroundPattern", "backgroundPatternTransition", "maxZoom", "minZoom", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface BackgroundLayerDsl {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ BackgroundLayer backgroundColor$default(BackgroundLayerDsl backgroundLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: backgroundColor");
            }
            if ((i7 & 1) != 0) {
                str = "#000000";
            }
            return backgroundLayerDsl.backgroundColor(str);
        }

        public static /* synthetic */ BackgroundLayer backgroundOpacity$default(BackgroundLayerDsl backgroundLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: backgroundOpacity");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return backgroundLayerDsl.backgroundOpacity(d7);
        }
    }

    @NotNull
    BackgroundLayer backgroundColor(@ColorInt int backgroundColor);

    @NotNull
    BackgroundLayer backgroundColor(@NotNull Expression backgroundColor);

    @NotNull
    BackgroundLayer backgroundColor(@NotNull String backgroundColor);

    @NotNull
    BackgroundLayer backgroundColorTransition(@NotNull StyleTransition options);

    @NotNull
    BackgroundLayer backgroundColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    BackgroundLayer backgroundOpacity(double backgroundOpacity);

    @NotNull
    BackgroundLayer backgroundOpacity(@NotNull Expression backgroundOpacity);

    @NotNull
    BackgroundLayer backgroundOpacityTransition(@NotNull StyleTransition options);

    @NotNull
    BackgroundLayer backgroundOpacityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    BackgroundLayer backgroundPattern(@NotNull Expression backgroundPattern);

    @NotNull
    BackgroundLayer backgroundPattern(@NotNull String backgroundPattern);

    @NotNull
    BackgroundLayer backgroundPatternTransition(@NotNull StyleTransition options);

    @NotNull
    BackgroundLayer backgroundPatternTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    BackgroundLayer maxZoom(double maxZoom);

    @NotNull
    BackgroundLayer minZoom(double minZoom);

    @NotNull
    BackgroundLayer visibility(@NotNull Visibility visibility);
}
