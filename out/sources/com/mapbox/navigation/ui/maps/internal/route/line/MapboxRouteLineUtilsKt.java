package com.mapbox.navigation.ui.maps.internal.route.line;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.Style;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u0007"}, d2 = {"layerLineDepthOcclusionFactor", "", "Lcom/mapbox/maps/Style;", "layerId", "", "factor", "", "libnavui-maps_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapboxRouteLineUtilsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void layerLineDepthOcclusionFactor(Style style, String str, double d7) {
        style.setStyleLayerProperty(str, "line-depth-occlusion-factor", new Value(d7));
    }
}
