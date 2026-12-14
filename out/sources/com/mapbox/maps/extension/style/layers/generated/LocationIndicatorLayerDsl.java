package com.mapbox.maps.extension.style.layers.generated;

import androidx.annotation.ColorInt;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.Visibility;
import com.mapbox.maps.extension.style.types.LayersDsl;
import com.mapbox.maps.extension.style.types.StyleTransition;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@LayersDsl
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0004H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\t\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H&J\u0012\u0010\u0011\u001a\u00020\u00032\b\b\u0001\u0010\u0011\u001a\u00020\u0007H&J\u0012\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\bH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u0012\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u0013\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0004H&J\u0012\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0005H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0004H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\bH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0004H&J\u0012\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u0017\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u0018\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0004H&J\u0012\u0010\u0019\u001a\u00020\u00032\b\b\u0001\u0010\u0019\u001a\u00020\u0007H&J\u0012\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\bH&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u001a\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0012\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u0005H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\u001c\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0004H&J\u0012\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u0005H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0004H&J\u0018\u0010\u001e\u001a\u00020\u00032\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0004H&J\u0012\u0010 \u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u0005H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010!\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010\"\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0005H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0005H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0004H&J\u0012\u0010%\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u0005H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0004H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\bH&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0004H&J\u0012\u0010'\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u0005H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010(\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0004H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\bH&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0004H&J\u0012\u0010*\u001a\u00020\u00032\b\b\u0002\u0010*\u001a\u00020\u0005H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J!\u0010+\u001a\u00020\u00032\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010,\u001a\u00020-H&¨\u0006."}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/LocationIndicatorLayerDsl;", "", "accuracyRadius", "Lcom/mapbox/maps/extension/style/layers/generated/LocationIndicatorLayer;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "", "accuracyRadiusBorderColor", "", "", "accuracyRadiusBorderColorTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "accuracyRadiusColor", "accuracyRadiusColorTransition", "accuracyRadiusTransition", "bearing", "bearingImage", "bearingImageSize", "bearingImageSizeTransition", "bearingTransition", "emphasisCircleColor", "emphasisCircleColorTransition", "emphasisCircleRadius", "emphasisCircleRadiusTransition", "imagePitchDisplacement", EasyDriveProp.LOC, "", "locationIndicatorOpacity", "locationIndicatorOpacityTransition", "locationTransition", "maxZoom", "minZoom", "perspectiveCompensation", "shadowImage", "shadowImageSize", "shadowImageSizeTransition", "topImage", "topImageSize", "topImageSizeTransition", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LocationIndicatorLayerDsl {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ LocationIndicatorLayer accuracyRadius$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: accuracyRadius");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return locationIndicatorLayerDsl.accuracyRadius(d7);
        }

        public static /* synthetic */ LocationIndicatorLayer accuracyRadiusBorderColor$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: accuracyRadiusBorderColor");
            }
            if ((i7 & 1) != 0) {
                str = "#ffffff";
            }
            return locationIndicatorLayerDsl.accuracyRadiusBorderColor(str);
        }

        public static /* synthetic */ LocationIndicatorLayer accuracyRadiusColor$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: accuracyRadiusColor");
            }
            if ((i7 & 1) != 0) {
                str = "#ffffff";
            }
            return locationIndicatorLayerDsl.accuracyRadiusColor(str);
        }

        public static /* synthetic */ LocationIndicatorLayer bearing$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bearing");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return locationIndicatorLayerDsl.bearing(d7);
        }

        public static /* synthetic */ LocationIndicatorLayer bearingImageSize$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bearingImageSize");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return locationIndicatorLayerDsl.bearingImageSize(d7);
        }

        public static /* synthetic */ LocationIndicatorLayer emphasisCircleColor$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: emphasisCircleColor");
            }
            if ((i7 & 1) != 0) {
                str = "#ffffff";
            }
            return locationIndicatorLayerDsl.emphasisCircleColor(str);
        }

        public static /* synthetic */ LocationIndicatorLayer emphasisCircleRadius$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: emphasisCircleRadius");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return locationIndicatorLayerDsl.emphasisCircleRadius(d7);
        }

        public static /* synthetic */ LocationIndicatorLayer imagePitchDisplacement$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: imagePitchDisplacement");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.0d;
            }
            return locationIndicatorLayerDsl.imagePitchDisplacement(d7);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LocationIndicatorLayer location$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: location");
            }
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d));
            }
            return locationIndicatorLayerDsl.location((List<Double>) list);
        }

        public static /* synthetic */ LocationIndicatorLayer locationIndicatorOpacity$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: locationIndicatorOpacity");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return locationIndicatorLayerDsl.locationIndicatorOpacity(d7);
        }

        public static /* synthetic */ LocationIndicatorLayer perspectiveCompensation$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: perspectiveCompensation");
            }
            if ((i7 & 1) != 0) {
                d7 = 0.85d;
            }
            return locationIndicatorLayerDsl.perspectiveCompensation(d7);
        }

        public static /* synthetic */ LocationIndicatorLayer shadowImageSize$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shadowImageSize");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return locationIndicatorLayerDsl.shadowImageSize(d7);
        }

        public static /* synthetic */ LocationIndicatorLayer topImageSize$default(LocationIndicatorLayerDsl locationIndicatorLayerDsl, double d7, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: topImageSize");
            }
            if ((i7 & 1) != 0) {
                d7 = 1.0d;
            }
            return locationIndicatorLayerDsl.topImageSize(d7);
        }
    }

    @NotNull
    LocationIndicatorLayer accuracyRadius(double accuracyRadius);

    @NotNull
    LocationIndicatorLayer accuracyRadius(@NotNull Expression accuracyRadius);

    @NotNull
    LocationIndicatorLayer accuracyRadiusBorderColor(@ColorInt int accuracyRadiusBorderColor);

    @NotNull
    LocationIndicatorLayer accuracyRadiusBorderColor(@NotNull Expression accuracyRadiusBorderColor);

    @NotNull
    LocationIndicatorLayer accuracyRadiusBorderColor(@NotNull String accuracyRadiusBorderColor);

    @NotNull
    LocationIndicatorLayer accuracyRadiusBorderColorTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer accuracyRadiusBorderColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer accuracyRadiusColor(@ColorInt int accuracyRadiusColor);

    @NotNull
    LocationIndicatorLayer accuracyRadiusColor(@NotNull Expression accuracyRadiusColor);

    @NotNull
    LocationIndicatorLayer accuracyRadiusColor(@NotNull String accuracyRadiusColor);

    @NotNull
    LocationIndicatorLayer accuracyRadiusColorTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer accuracyRadiusColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer accuracyRadiusTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer accuracyRadiusTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer bearing(double bearing);

    @NotNull
    LocationIndicatorLayer bearing(@NotNull Expression bearing);

    @NotNull
    LocationIndicatorLayer bearingImage(@NotNull Expression bearingImage);

    @NotNull
    LocationIndicatorLayer bearingImage(@NotNull String bearingImage);

    @NotNull
    LocationIndicatorLayer bearingImageSize(double bearingImageSize);

    @NotNull
    LocationIndicatorLayer bearingImageSize(@NotNull Expression bearingImageSize);

    @NotNull
    LocationIndicatorLayer bearingImageSizeTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer bearingImageSizeTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer bearingTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer bearingTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer emphasisCircleColor(@ColorInt int emphasisCircleColor);

    @NotNull
    LocationIndicatorLayer emphasisCircleColor(@NotNull Expression emphasisCircleColor);

    @NotNull
    LocationIndicatorLayer emphasisCircleColor(@NotNull String emphasisCircleColor);

    @NotNull
    LocationIndicatorLayer emphasisCircleColorTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer emphasisCircleColorTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer emphasisCircleRadius(double emphasisCircleRadius);

    @NotNull
    LocationIndicatorLayer emphasisCircleRadius(@NotNull Expression emphasisCircleRadius);

    @NotNull
    LocationIndicatorLayer emphasisCircleRadiusTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer emphasisCircleRadiusTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer imagePitchDisplacement(double imagePitchDisplacement);

    @NotNull
    LocationIndicatorLayer imagePitchDisplacement(@NotNull Expression imagePitchDisplacement);

    @NotNull
    LocationIndicatorLayer location(@NotNull Expression location);

    @NotNull
    LocationIndicatorLayer location(@NotNull List<Double> location);

    @NotNull
    LocationIndicatorLayer locationIndicatorOpacity(double locationIndicatorOpacity);

    @NotNull
    LocationIndicatorLayer locationIndicatorOpacity(@NotNull Expression locationIndicatorOpacity);

    @NotNull
    LocationIndicatorLayer locationIndicatorOpacityTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer locationIndicatorOpacityTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer locationTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer locationTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer maxZoom(double maxZoom);

    @NotNull
    LocationIndicatorLayer minZoom(double minZoom);

    @NotNull
    LocationIndicatorLayer perspectiveCompensation(double perspectiveCompensation);

    @NotNull
    LocationIndicatorLayer perspectiveCompensation(@NotNull Expression perspectiveCompensation);

    @NotNull
    LocationIndicatorLayer shadowImage(@NotNull Expression shadowImage);

    @NotNull
    LocationIndicatorLayer shadowImage(@NotNull String shadowImage);

    @NotNull
    LocationIndicatorLayer shadowImageSize(double shadowImageSize);

    @NotNull
    LocationIndicatorLayer shadowImageSize(@NotNull Expression shadowImageSize);

    @NotNull
    LocationIndicatorLayer shadowImageSizeTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer shadowImageSizeTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer topImage(@NotNull Expression topImage);

    @NotNull
    LocationIndicatorLayer topImage(@NotNull String topImage);

    @NotNull
    LocationIndicatorLayer topImageSize(double topImageSize);

    @NotNull
    LocationIndicatorLayer topImageSize(@NotNull Expression topImageSize);

    @NotNull
    LocationIndicatorLayer topImageSizeTransition(@NotNull StyleTransition options);

    @NotNull
    LocationIndicatorLayer topImageSizeTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @NotNull
    LocationIndicatorLayer visibility(@NotNull Visibility visibility);
}
