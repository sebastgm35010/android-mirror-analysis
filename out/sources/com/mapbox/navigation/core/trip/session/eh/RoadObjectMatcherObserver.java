package com.mapbox.navigation.core.trip.session.eh;

import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObject;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectMatcherError;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/eh/RoadObjectMatcherObserver;", "", "onRoadObjectMatched", "", "result", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectMatcherError;", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RoadObjectMatcherObserver {
    void onRoadObjectMatched(@NotNull Expected<RoadObjectMatcherError, RoadObject> result);
}
