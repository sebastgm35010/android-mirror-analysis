package com.mapbox.maps.extension.style.atmosphere.generated;

import androidx.annotation.ColorInt;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.types.AtmosphereDsl;
import com.mapbox.maps.extension.style.types.StyleTransition;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0002\u001a\u00020\u0005H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0007\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0004H&J\u0012\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u0005H&J\u0012\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0006H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0010\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0012\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0004H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0013\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0004H&J\u0018\u0010\u0014\u001a\u00020\u00032\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0016\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0012\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0004H&J\u0012\u0010\u0017\u001a\u00020\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u0018\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&J\u0012\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0004H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0012H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J!\u0010\u001a\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH&¨\u0006\u001b"}, d2 = {"Lcom/mapbox/maps/extension/style/atmosphere/generated/AtmosphereDslReceiver;", "", "color", "Lcom/mapbox/maps/extension/style/atmosphere/generated/Atmosphere;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "", "", "colorTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "highColor", "highColorTransition", "horizonBlend", "", "horizonBlendTransition", "range", "", "rangeTransition", "spaceColor", "spaceColorTransition", "starIntensity", "starIntensityTransition", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AtmosphereDsl
public interface AtmosphereDslReceiver {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Atmosphere color$default(AtmosphereDslReceiver atmosphereDslReceiver, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: color");
            }
            if ((i7 & 1) != 0) {
                str = "#ffffff";
            }
            return atmosphereDslReceiver.color(str);
        }

        public static /* synthetic */ Atmosphere highColor$default(AtmosphereDslReceiver atmosphereDslReceiver, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: highColor");
            }
            if ((i7 & 1) != 0) {
                str = "#245cdf";
            }
            return atmosphereDslReceiver.highColor(str);
        }

        public static /* synthetic */ Atmosphere horizonBlend$default(AtmosphereDslReceiver atmosphereDslReceiver, Expression expression, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: horizonBlend");
            }
            if ((i7 & 1) != 0) {
                expression = Expression.INSTANCE.fromRaw("[\"interpolate\",[\"linear\"],[\"zoom\"],4,0.2,7,0.1]");
            }
            return atmosphereDslReceiver.horizonBlend(expression);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Atmosphere range$default(AtmosphereDslReceiver atmosphereDslReceiver, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: range");
            }
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(0.5d), Double.valueOf(10.0d));
            }
            return atmosphereDslReceiver.range((List<Double>) list);
        }

        public static /* synthetic */ Atmosphere spaceColor$default(AtmosphereDslReceiver atmosphereDslReceiver, Expression expression, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: spaceColor");
            }
            if ((i7 & 1) != 0) {
                expression = Expression.INSTANCE.fromRaw("[\"interpolate\",[\"linear\"],[\"zoom\"],4,\"#010b19\",7,\"#367ab9\"]");
            }
            return atmosphereDslReceiver.spaceColor(expression);
        }

        public static /* synthetic */ Atmosphere starIntensity$default(AtmosphereDslReceiver atmosphereDslReceiver, Expression expression, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: starIntensity");
            }
            if ((i7 & 1) != 0) {
                expression = Expression.INSTANCE.fromRaw("[\"interpolate\",[\"linear\"],[\"zoom\"],5,0.35,6,0]");
            }
            return atmosphereDslReceiver.starIntensity(expression);
        }
    }

    @NotNull
    Atmosphere color(@ColorInt int color);

    @NotNull
    Atmosphere color(@NotNull Expression color);

    @NotNull
    Atmosphere color(@NotNull String color);

    @NotNull
    Atmosphere colorTransition(@NotNull StyleTransition options);

    @NotNull
    Atmosphere colorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    Atmosphere highColor(@ColorInt int highColor);

    @NotNull
    Atmosphere highColor(@NotNull Expression highColor);

    @NotNull
    Atmosphere highColor(@NotNull String highColor);

    @NotNull
    Atmosphere highColorTransition(@NotNull StyleTransition options);

    @NotNull
    Atmosphere highColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    Atmosphere horizonBlend(double horizonBlend);

    @NotNull
    Atmosphere horizonBlend(@NotNull Expression horizonBlend);

    @NotNull
    Atmosphere horizonBlendTransition(@NotNull StyleTransition options);

    @NotNull
    Atmosphere horizonBlendTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    Atmosphere range(@NotNull Expression range);

    @NotNull
    Atmosphere range(@NotNull List<Double> range);

    @NotNull
    Atmosphere rangeTransition(@NotNull StyleTransition options);

    @NotNull
    Atmosphere rangeTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    Atmosphere spaceColor(@ColorInt int spaceColor);

    @NotNull
    Atmosphere spaceColor(@NotNull Expression spaceColor);

    @NotNull
    Atmosphere spaceColor(@NotNull String spaceColor);

    @NotNull
    Atmosphere spaceColorTransition(@NotNull StyleTransition options);

    @NotNull
    Atmosphere spaceColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    Atmosphere starIntensity(double starIntensity);

    @NotNull
    Atmosphere starIntensity(@NotNull Expression starIntensity);

    @NotNull
    Atmosphere starIntensityTransition(@NotNull StyleTransition options);

    @NotNull
    Atmosphere starIntensityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);
}
