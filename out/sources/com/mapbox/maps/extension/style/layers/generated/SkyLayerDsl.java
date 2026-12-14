package com.mapbox.maps.extension.style.layers.generated;

import androidx.annotation.ColorInt;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.SkyType;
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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H&J\u0012\u0010\b\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\tH&J\u0012\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0004H&J\u0012\u0010\u000b\u001a\u00020\u00032\b\b\u0001\u0010\u000b\u001a\u00020\tH&J\u0012\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\nH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0004H&J\u0016\u0010\f\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0004H&J\u0012\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0004H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0004H&J\u0018\u0010\u0010\u001a\u00020\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\rH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H&J\u0012\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0006H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0004H&J\u0012\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0006H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J!\u0010\u0013\u001a\u00020\u00032\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0002\b\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0012\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&¨\u0006\u001f"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/SkyLayerDsl;", "", "filter", "Lcom/mapbox/maps/extension/style/layers/generated/SkyLayer;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "maxZoom", "", "minZoom", "skyAtmosphereColor", "", "", "skyAtmosphereHaloColor", "skyAtmosphereSun", "", "skyAtmosphereSunIntensity", "skyGradient", "skyGradientCenter", "skyGradientRadius", "skyOpacity", "skyOpacityTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "skyType", "Lcom/mapbox/maps/extension/style/layers/properties/generated/SkyType;", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SkyLayerDsl {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ SkyLayer skyAtmosphereColor$default(SkyLayerDsl skyLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: skyAtmosphereColor");
            }
            if ((i7 & 1) != 0) {
                str = "white";
            }
            return skyLayerDsl.skyAtmosphereColor(str);
        }

        public static /* synthetic */ SkyLayer skyAtmosphereHaloColor$default(SkyLayerDsl skyLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: skyAtmosphereHaloColor");
            }
            if ((i7 & 1) != 0) {
                str = "white";
            }
            return skyLayerDsl.skyAtmosphereHaloColor(str);
        }

        public static /* synthetic */ SkyLayer skyAtmosphereSunIntensity$default(SkyLayerDsl skyLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: skyAtmosphereSunIntensity");
            }
            if ((i7 & 1) != 0) {
                d7 = 10.0d;
            }
            return skyLayerDsl.skyAtmosphereSunIntensity(d7);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SkyLayer skyGradientCenter$default(SkyLayerDsl skyLayerDsl, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: skyGradientCenter");
            }
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(0.0d), Double.valueOf(0.0d));
            }
            return skyLayerDsl.skyGradientCenter((List<Double>) list);
        }

        public static /* synthetic */ SkyLayer skyGradientRadius$default(SkyLayerDsl skyLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: skyGradientRadius");
            }
            if ((i7 & 1) != 0) {
                d7 = 90.0d;
            }
            return skyLayerDsl.skyGradientRadius(d7);
        }

        public static /* synthetic */ SkyLayer skyOpacity$default(SkyLayerDsl skyLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: skyOpacity");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return skyLayerDsl.skyOpacity(d7);
        }

        public static /* synthetic */ SkyLayer skyType$default(SkyLayerDsl skyLayerDsl, SkyType skyType, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: skyType");
            }
            if ((i7 & 1) != 0) {
                skyType = SkyType.ATMOSPHERE;
            }
            return skyLayerDsl.skyType(skyType);
        }
    }

    @NotNull
    SkyLayer filter(@NotNull Expression filter);

    @NotNull
    SkyLayer maxZoom(double maxZoom);

    @NotNull
    SkyLayer minZoom(double minZoom);

    @NotNull
    SkyLayer skyAtmosphereColor(@ColorInt int skyAtmosphereColor);

    @NotNull
    SkyLayer skyAtmosphereColor(@NotNull Expression skyAtmosphereColor);

    @NotNull
    SkyLayer skyAtmosphereColor(@NotNull String skyAtmosphereColor);

    @NotNull
    SkyLayer skyAtmosphereHaloColor(@ColorInt int skyAtmosphereHaloColor);

    @NotNull
    SkyLayer skyAtmosphereHaloColor(@NotNull Expression skyAtmosphereHaloColor);

    @NotNull
    SkyLayer skyAtmosphereHaloColor(@NotNull String skyAtmosphereHaloColor);

    @NotNull
    SkyLayer skyAtmosphereSun(@NotNull Expression skyAtmosphereSun);

    @NotNull
    SkyLayer skyAtmosphereSun(@NotNull List<Double> skyAtmosphereSun);

    @NotNull
    SkyLayer skyAtmosphereSunIntensity(double skyAtmosphereSunIntensity);

    @NotNull
    SkyLayer skyAtmosphereSunIntensity(@NotNull Expression skyAtmosphereSunIntensity);

    @NotNull
    SkyLayer skyGradient(@NotNull Expression skyGradient);

    @NotNull
    SkyLayer skyGradientCenter(@NotNull Expression skyGradientCenter);

    @NotNull
    SkyLayer skyGradientCenter(@NotNull List<Double> skyGradientCenter);

    @NotNull
    SkyLayer skyGradientRadius(double skyGradientRadius);

    @NotNull
    SkyLayer skyGradientRadius(@NotNull Expression skyGradientRadius);

    @NotNull
    SkyLayer skyOpacity(double skyOpacity);

    @NotNull
    SkyLayer skyOpacity(@NotNull Expression skyOpacity);

    @NotNull
    SkyLayer skyOpacityTransition(@NotNull StyleTransition options);

    @NotNull
    SkyLayer skyOpacityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    SkyLayer skyType(@NotNull Expression skyType);

    @NotNull
    SkyLayer skyType(@NotNull SkyType skyType);

    @NotNull
    SkyLayer visibility(@NotNull Visibility visibility);
}
