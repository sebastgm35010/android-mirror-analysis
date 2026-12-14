package com.mapbox.navigation.ui.maps;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.maps.building.api.MapboxBuildingsApi;
import com.mapbox.navigation.ui.maps.building.model.BuildingArrivalOptions;
import com.mapbox.navigation.ui.maps.building.view.MapboxBuildingView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maps/BuildingHighlightConfig;", "", "()V", "buildingView", "Lcom/mapbox/navigation/ui/maps/building/view/MapboxBuildingView;", "getBuildingView", "()Lcom/mapbox/navigation/ui/maps/building/view/MapboxBuildingView;", "setBuildingView", "(Lcom/mapbox/navigation/ui/maps/building/view/MapboxBuildingView;)V", "buildingsApi", "Lcom/mapbox/navigation/ui/maps/building/api/MapboxBuildingsApi;", "getBuildingsApi", "()Lcom/mapbox/navigation/ui/maps/building/api/MapboxBuildingsApi;", "setBuildingsApi", "(Lcom/mapbox/navigation/ui/maps/building/api/MapboxBuildingsApi;)V", "options", "Lcom/mapbox/navigation/ui/maps/building/model/MapboxBuildingHighlightOptions;", "getOptions", "()Lcom/mapbox/navigation/ui/maps/building/model/MapboxBuildingHighlightOptions;", "setOptions", "(Lcom/mapbox/navigation/ui/maps/building/model/MapboxBuildingHighlightOptions;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class BuildingHighlightConfig {

    @Nullable
    private MapboxBuildingView buildingView;

    @Nullable
    private MapboxBuildingsApi buildingsApi;

    @NotNull
    private BuildingArrivalOptions options = new BuildingArrivalOptions.Builder().build();

    @Nullable
    public final MapboxBuildingView getBuildingView() {
        return this.buildingView;
    }

    @Nullable
    public final MapboxBuildingsApi getBuildingsApi() {
        return this.buildingsApi;
    }

    @NotNull
    public final BuildingArrivalOptions getOptions() {
        return this.options;
    }

    public final void setBuildingView(@Nullable MapboxBuildingView mapboxBuildingView) {
        this.buildingView = mapboxBuildingView;
    }

    public final void setBuildingsApi(@Nullable MapboxBuildingsApi mapboxBuildingsApi) {
        this.buildingsApi = mapboxBuildingsApi;
    }

    public final void setOptions(@NotNull BuildingArrivalOptions buildingArrivalOptions) {
        Intrinsics.j(buildingArrivalOptions, "<set-?>");
        this.options = buildingArrivalOptions;
    }
}
