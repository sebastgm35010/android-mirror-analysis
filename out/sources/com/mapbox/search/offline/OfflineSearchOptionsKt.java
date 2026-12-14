package com.mapbox.search.offline;

import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.utils.extension.BoundingBoxKt;
import com.mapbox.search.internal.bindgen.SearchOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"mapToCore", "Lcom/mapbox/search/internal/bindgen/SearchOptions;", "Lcom/mapbox/search/base/core/CoreSearchOptions;", "Lcom/mapbox/search/offline/OfflineSearchOptions;", "offline-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class OfflineSearchOptionsKt {
    public static final /* synthetic */ SearchOptions mapToCore(OfflineSearchOptions offlineSearchOptions) {
        Intrinsics.j(offlineSearchOptions, "<this>");
        Point proximity = offlineSearchOptions.getProximity();
        Point origin = offlineSearchOptions.getOrigin();
        BoundingBox boundingBox = offlineSearchOptions.getBoundingBox();
        return new SearchOptions(proximity, origin, null, null, boundingBox == null ? null : BoundingBoxKt.mapToCore(boundingBox), null, null, null, offlineSearchOptions.getLimit(), null, false, null, null, null, null, null, null);
    }
}
