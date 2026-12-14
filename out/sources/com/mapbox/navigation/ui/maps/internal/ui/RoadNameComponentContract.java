package com.mapbox.navigation.ui.maps.internal.ui;

import kotlin.Metadata;
import kotlinx.coroutines.flow.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/RoadNameComponentContract;", "", "Lkotlinx/coroutines/flow/i0;", "Lcom/mapbox/navigation/base/road/model/Road;", "getRoadInfo", "()Lkotlinx/coroutines/flow/i0;", "roadInfo", "Lcom/mapbox/maps/Style;", "getMapStyle", "mapStyle", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1})
public interface RoadNameComponentContract {
    @NotNull
    i0 getMapStyle();

    @NotNull
    i0 getRoadInfo();
}
