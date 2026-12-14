package com.mapbox.navigation.core.trip.session.eh;

import com.mapbox.navigation.base.trip.model.eh.EHorizonPosition;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectEnterExitInfo;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectPassInfo;
import com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/eh/EHorizonObserver;", "", "onPositionUpdated", "", "position", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonPosition;", "distances", "", "Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;", "onRoadObjectAdded", "roadObjectId", "", "onRoadObjectEnter", "objectEnterExitInfo", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectEnterExitInfo;", "onRoadObjectExit", "onRoadObjectPassed", "objectPassInfo", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectPassInfo;", "onRoadObjectRemoved", "onRoadObjectUpdated", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface EHorizonObserver {
    void onPositionUpdated(@NotNull EHorizonPosition position, @NotNull List<? extends RoadObjectDistanceInfo> distances);

    void onRoadObjectAdded(@NotNull String roadObjectId);

    void onRoadObjectEnter(@NotNull RoadObjectEnterExitInfo objectEnterExitInfo);

    void onRoadObjectExit(@NotNull RoadObjectEnterExitInfo objectEnterExitInfo);

    void onRoadObjectPassed(@NotNull RoadObjectPassInfo objectPassInfo);

    void onRoadObjectRemoved(@NotNull String roadObjectId);

    void onRoadObjectUpdated(@NotNull String roadObjectId);
}
