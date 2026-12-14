package com.mapbox.search.base.utils.extension;

import com.mapbox.geojson.BoundingBox;
import com.mapbox.search.internal.bindgen.LonLatBBox;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u0003*\u00060\u0001j\u0002`\u0002¨\u0006\u0005"}, d2 = {"mapToCore", "Lcom/mapbox/search/internal/bindgen/LonLatBBox;", "Lcom/mapbox/search/base/core/CoreBoundingBox;", "Lcom/mapbox/geojson/BoundingBox;", "mapToPlatform", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BoundingBoxKt {
    @NotNull
    public static final LonLatBBox mapToCore(@NotNull BoundingBox boundingBox) {
        Intrinsics.j(boundingBox, "<this>");
        return new LonLatBBox(boundingBox.southwest(), boundingBox.northeast());
    }

    @NotNull
    public static final BoundingBox mapToPlatform(@NotNull LonLatBBox lonLatBBox) {
        Intrinsics.j(lonLatBBox, "<this>");
        BoundingBox boundingBoxFromPoints = BoundingBox.fromPoints(lonLatBBox.getMin(), lonLatBBox.getMax());
        Intrinsics.i(boundingBoxFromPoints, "fromPoints(min, max)");
        return boundingBoxFromPoints;
    }
}
