package com.mapbox.maps.extension.style.light.generated;

import androidx.annotation.ColorInt;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.Anchor;
import com.mapbox.maps.extension.style.light.LightPosition;
import com.mapbox.maps.extension.style.types.LightDsl;
import com.mapbox.maps.extension.style.types.StyleTransition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@LightDsl
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0004H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\t\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H&J\u0012\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u0013\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0004H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015H&J \u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u0019\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&¨\u0006\u001a"}, d2 = {"Lcom/mapbox/maps/extension/style/light/generated/LightDslReceiver;", "", "anchor", "Lcom/mapbox/maps/extension/style/light/generated/Light;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Anchor;", "color", "", "", "colorTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "intensity", "", "intensityTransition", "position", "Lcom/mapbox/maps/extension/style/light/LightPosition;", "radialCoordinate", "azimuthalAngle", "polarAngle", "positionTransition", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LightDslReceiver {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Light anchor$default(LightDslReceiver lightDslReceiver, Anchor anchor, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: anchor");
            }
            if ((i7 & 1) != 0) {
                anchor = Anchor.VIEWPORT;
            }
            return lightDslReceiver.anchor(anchor);
        }

        public static /* synthetic */ Light color$default(LightDslReceiver lightDslReceiver, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: color");
            }
            if ((i7 & 1) != 0) {
                str = "#ffffff";
            }
            return lightDslReceiver.color(str);
        }

        public static /* synthetic */ Light intensity$default(LightDslReceiver lightDslReceiver, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: intensity");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.5d;
            }
            return lightDslReceiver.intensity(d7);
        }

        public static /* synthetic */ Light position$default(LightDslReceiver lightDslReceiver, LightPosition lightPosition, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: position");
            }
            if ((i7 & 1) != 0) {
                lightPosition = new LightPosition(1.15d, 210.0d, 30.0d);
            }
            return lightDslReceiver.position(lightPosition);
        }
    }

    @NotNull
    Light anchor(@NotNull Expression anchor);

    @NotNull
    Light anchor(@NotNull Anchor anchor);

    @NotNull
    Light color(@ColorInt int color);

    @NotNull
    Light color(@NotNull Expression color);

    @NotNull
    Light color(@NotNull String color);

    @NotNull
    Light colorTransition(@NotNull StyleTransition options);

    @NotNull
    Light colorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    Light intensity(double intensity);

    @NotNull
    Light intensity(@NotNull Expression intensity);

    @NotNull
    Light intensityTransition(@NotNull StyleTransition options);

    @NotNull
    Light intensityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    Light position(double radialCoordinate, double azimuthalAngle, double polarAngle);

    @NotNull
    Light position(@NotNull Expression position);

    @NotNull
    Light position(@NotNull LightPosition position);

    @NotNull
    Light positionTransition(@NotNull StyleTransition options);

    @NotNull
    Light positionTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);
}
