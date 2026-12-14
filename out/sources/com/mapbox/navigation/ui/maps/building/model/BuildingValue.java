package com.mapbox.navigation.ui.maps.building.model;

import com.mapbox.maps.QueriedFeature;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/building/model/BuildingValue;", "", "buildings", "", "Lcom/mapbox/maps/QueriedFeature;", "(Ljava/util/List;)V", "getBuildings", "()Ljava/util/List;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BuildingValue {

    @NotNull
    private final List<QueriedFeature> buildings;

    public BuildingValue(@NotNull List<QueriedFeature> buildings) {
        Intrinsics.j(buildings, "buildings");
        this.buildings = buildings;
    }

    @NotNull
    public final List<QueriedFeature> getBuildings() {
        return this.buildings;
    }
}
