package com.mapbox.maps.plugin.delegates;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'¨\u0006\u0004"}, d2 = {"Lcom/mapbox/maps/plugin/delegates/MapStyleStateDelegate;", "", "isFullyLoaded", "", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapStyleStateDelegate {
    @Deprecated(message = "Use getStyle()?.isStyleLoaded instead.", replaceWith = @ReplaceWith(expression = "getStyle()?.isStyleLoaded", imports = {}))
    boolean isFullyLoaded();
}
