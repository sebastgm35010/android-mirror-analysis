package com.mapbox.search.offline;

import com.mapbox.search.internal.bindgen.OfflineIndexError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003H\u0000¨\u0006\u0004"}, d2 = {"mapToPlatformType", "Lcom/mapbox/search/offline/OfflineIndexErrorEvent;", "Lcom/mapbox/search/internal/bindgen/OfflineIndexError;", "Lcom/mapbox/search/base/core/CoreOfflineIndexError;", "offline-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class OfflineIndexErrorEventKt {
    public static final /* synthetic */ OfflineIndexError mapToPlatformType(OfflineIndexError offlineIndexError) {
        Intrinsics.j(offlineIndexError, "<this>");
        String region = offlineIndexError.getRegion();
        Intrinsics.i(region, "region");
        String dataset = offlineIndexError.getDataset();
        Intrinsics.i(dataset, "dataset");
        String version = offlineIndexError.getVersion();
        Intrinsics.i(version, "version");
        String tile = offlineIndexError.getTile();
        Intrinsics.i(tile, "tile");
        String message = offlineIndexError.getMessage();
        Intrinsics.i(message, "message");
        return new OfflineIndexError(region, dataset, version, tile, message);
    }
}
