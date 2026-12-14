package com.mapbox.navigation.base.internal.factory;

import com.mapbox.api.directions.v5.models.MapboxShield;
import com.mapbox.navigation.base.ExperimentalMapboxNavigationAPI;
import com.mapbox.navigation.base.internal.extensions.ShieldExtensions;
import com.mapbox.navigation.base.road.model.Road;
import com.mapbox.navigation.base.road.model.RoadComponent;
import com.mapbox.navigator.NavigationStatus;
import com.mapbox.navigator.RoadName;
import com.mapbox.navigator.Shield;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMapboxNavigationAPI
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/base/internal/factory/RoadFactory;", "", "()V", "buildRoadObject", "Lcom/mapbox/navigation/base/road/model/Road;", "navigationStatus", "Lcom/mapbox/navigator/NavigationStatus;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadFactory {

    @NotNull
    public static final RoadFactory INSTANCE = new RoadFactory();

    private RoadFactory() {
    }

    @NotNull
    public final Road buildRoadObject(@NotNull NavigationStatus navigationStatus) {
        Shield shield;
        Intrinsics.j(navigationStatus, "navigationStatus");
        List<RoadName> roads = navigationStatus.getRoads();
        Intrinsics.i(roads, "navigationStatus.roads");
        List<RoadName> list = roads;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        for (RoadName roadName : list) {
            String text = roadName.getText();
            MapboxShield mapboxShield = ShieldExtensions.toMapboxShield(roadName.getShield());
            String imageBaseUrl = roadName.getImageBaseUrl();
            String language = roadName.getLanguage();
            Intrinsics.i(text, "text");
            Intrinsics.i(language, "language");
            arrayList.add(new RoadComponent(text, language, mapboxShield, imageBaseUrl));
        }
        List<RoadName> roads2 = navigationStatus.getRoads();
        Intrinsics.i(roads2, "navigationStatus.roads");
        RoadName roadName2 = (RoadName) CollectionsKt___CollectionsKt.i0(roads2);
        String text2 = roadName2 == null ? null : roadName2.getText();
        List<RoadName> roads3 = navigationStatus.getRoads();
        Intrinsics.i(roads3, "navigationStatus.roads");
        RoadName roadName3 = (RoadName) CollectionsKt___CollectionsKt.i0(roads3);
        String name = (roadName3 == null || (shield = roadName3.getShield()) == null) ? null : shield.getName();
        List<RoadName> roads4 = navigationStatus.getRoads();
        Intrinsics.i(roads4, "navigationStatus.roads");
        RoadName roadName4 = (RoadName) CollectionsKt___CollectionsKt.i0(roads4);
        return new Road(arrayList, text2, roadName4 != null ? roadName4.getImageBaseUrl() : null, name);
    }
}
