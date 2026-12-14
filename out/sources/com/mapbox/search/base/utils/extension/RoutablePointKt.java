package com.mapbox.search.base.utils.extension;

import com.mapbox.geojson.Point;
import com.mapbox.search.internal.bindgen.RoutablePoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u0003*\u00060\u0001j\u0002`\u0002¨\u0006\u0005"}, d2 = {"mapToCore", "Lcom/mapbox/search/internal/bindgen/RoutablePoint;", "Lcom/mapbox/search/base/core/CoreRoutablePoint;", "Lcom/mapbox/search/common/RoutablePoint;", "mapToPlatform", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RoutablePointKt {
    @NotNull
    public static final RoutablePoint mapToCore(@NotNull com.mapbox.search.common.RoutablePoint routablePoint) {
        Intrinsics.j(routablePoint, "<this>");
        return new RoutablePoint(routablePoint.getPoint(), routablePoint.getName());
    }

    @NotNull
    public static final com.mapbox.search.common.RoutablePoint mapToPlatform(@NotNull RoutablePoint routablePoint) {
        Intrinsics.j(routablePoint, "<this>");
        Point point = routablePoint.getPoint();
        Intrinsics.i(point, "point");
        String name = routablePoint.getName();
        Intrinsics.i(name, "name");
        return new com.mapbox.search.common.RoutablePoint(point, name);
    }
}
