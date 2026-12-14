package com.mapbox.search.base.utils.extension;

import com.mapbox.geojson.Point;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.mapbox.search.common.DistanceCalculator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0004"}, d2 = {"distanceTo", "", "Lcom/mapbox/geojson/Point;", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class PointKt {
    public static final /* synthetic */ double distanceTo(Point point, Point destination) {
        Intrinsics.j(point, "<this>");
        Intrinsics.j(destination, "destination");
        return DistanceCalculator.INSTANCE.instance(point.latitude()).distance(point, destination);
    }
}
