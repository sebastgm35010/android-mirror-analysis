package com.mapbox.maps.extension.style.layers.generated;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.MapboxExperimental;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0007¨\u0006\n"}, d2 = {"modelLayer", "Lcom/mapbox/maps/extension/style/layers/generated/ModelLayer;", "layerId", "", "sourceId", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/layers/generated/ModelLayerDsl;", "", "Lkotlin/ExtensionFunctionType;", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ModelLayerKt {
    @MapboxExperimental
    @NotNull
    public static final ModelLayer modelLayer(@NotNull String layerId, @NotNull String sourceId, @NotNull Function1<? super ModelLayerDsl, Unit> block) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(block, "block");
        ModelLayer modelLayer = new ModelLayer(layerId, sourceId);
        block.invoke(modelLayer);
        return modelLayer;
    }
}
