package com.mapbox.navigation.ui.maps.route.line.api;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/api/DataIdHolder;", "", "()V", "sourceIdToDataIdAndRouteId", "", "", "", "incrementDataId", "sourceId", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DataIdHolder {

    @NotNull
    private final Map<String, Integer> sourceIdToDataIdAndRouteId = new LinkedHashMap();

    public final int incrementDataId(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        Integer num = this.sourceIdToDataIdAndRouteId.get(sourceId);
        int iIntValue = (num == null ? 0 : num.intValue()) + 1;
        this.sourceIdToDataIdAndRouteId.put(sourceId, Integer.valueOf(iIntValue));
        return iIntValue;
    }
}
