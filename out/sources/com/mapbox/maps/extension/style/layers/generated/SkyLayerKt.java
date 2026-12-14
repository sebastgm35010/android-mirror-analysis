package com.mapbox.maps.extension.style.layers.generated;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"skyLayer", "Lcom/mapbox/maps/extension/style/layers/generated/SkyLayer;", "layerId", "", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/layers/generated/SkyLayerDsl;", "", "Lkotlin/ExtensionFunctionType;", "extension-style_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SkyLayerKt {
    @NotNull
    public static final SkyLayer skyLayer(@NotNull String layerId, @NotNull Function1<? super SkyLayerDsl, Unit> block) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(block, "block");
        SkyLayer skyLayer = new SkyLayer(layerId);
        block.invoke(skyLayer);
        return skyLayer;
    }
}
