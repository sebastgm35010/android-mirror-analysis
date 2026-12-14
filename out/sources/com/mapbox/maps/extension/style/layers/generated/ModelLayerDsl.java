package com.mapbox.maps.extension.style.layers.generated;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.MapboxExperimental;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.generated.ModelType;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H'J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0004H'J\u0018\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH'J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH'J!\u0010\f\u001a\u00020\u00032\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H'J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0004H'J\u0018\u0010\u0014\u001a\u00020\u00032\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH'J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH'J!\u0010\u0015\u001a\u00020\u00032\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H'J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0004H'J\u0012\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0017H'J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\tH&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH&¨\u0006\u001b"}, d2 = {"Lcom/mapbox/maps/extension/style/layers/generated/ModelLayerDsl;", "", "filter", "Lcom/mapbox/maps/extension/style/layers/generated/ModelLayer;", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "maxZoom", "", "minZoom", "modelId", "", "modelRotation", "", "modelRotationTransition", "options", "Lcom/mapbox/maps/extension/style/types/StyleTransition;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/types/StyleTransition$Builder;", "", "Lkotlin/ExtensionFunctionType;", "modelScale", "modelScaleTransition", "modelType", "Lcom/mapbox/maps/extension/style/layers/properties/generated/ModelType;", "sourceLayer", "visibility", "Lcom/mapbox/maps/extension/style/layers/properties/generated/Visibility;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ModelLayerDsl {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ModelLayer modelRotation$default(ModelLayerDsl modelLayerDsl, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: modelRotation");
            }
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d));
            }
            return modelLayerDsl.modelRotation((List<Double>) list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ModelLayer modelScale$default(ModelLayerDsl modelLayerDsl, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: modelScale");
            }
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(1.0d), Double.valueOf(1.0d), Double.valueOf(1.0d));
            }
            return modelLayerDsl.modelScale((List<Double>) list);
        }

        public static /* synthetic */ ModelLayer modelType$default(ModelLayerDsl modelLayerDsl, ModelType modelType, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: modelType");
            }
            if ((i7 & 1) != 0) {
                modelType = ModelType.COMMON_3D;
            }
            return modelLayerDsl.modelType(modelType);
        }
    }

    @NotNull
    ModelLayer filter(@NotNull Expression filter);

    @NotNull
    ModelLayer maxZoom(double maxZoom);

    @NotNull
    ModelLayer minZoom(double minZoom);

    @MapboxExperimental
    @NotNull
    ModelLayer modelId(@NotNull Expression modelId);

    @MapboxExperimental
    @NotNull
    ModelLayer modelId(@NotNull String modelId);

    @MapboxExperimental
    @NotNull
    ModelLayer modelRotation(@NotNull Expression modelRotation);

    @MapboxExperimental
    @NotNull
    ModelLayer modelRotation(@NotNull List<Double> modelRotation);

    @MapboxExperimental
    @NotNull
    ModelLayer modelRotationTransition(@NotNull StyleTransition options);

    @MapboxExperimental
    @NotNull
    ModelLayer modelRotationTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @MapboxExperimental
    @NotNull
    ModelLayer modelScale(@NotNull Expression modelScale);

    @MapboxExperimental
    @NotNull
    ModelLayer modelScale(@NotNull List<Double> modelScale);

    @MapboxExperimental
    @NotNull
    ModelLayer modelScaleTransition(@NotNull StyleTransition options);

    @MapboxExperimental
    @NotNull
    ModelLayer modelScaleTransition(@NotNull Function1<? super StyleTransition.Builder, Unit> block);

    @MapboxExperimental
    @NotNull
    ModelLayer modelType(@NotNull Expression modelType);

    @MapboxExperimental
    @NotNull
    ModelLayer modelType(@NotNull ModelType modelType);

    @NotNull
    ModelLayer sourceLayer(@NotNull String sourceLayer);

    @NotNull
    ModelLayer visibility(@NotNull Visibility visibility);
}
