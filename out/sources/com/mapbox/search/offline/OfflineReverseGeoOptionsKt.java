package com.mapbox.search.offline;

import com.mapbox.search.internal.bindgen.ReverseGeoOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"mapToCore", "Lcom/mapbox/search/internal/bindgen/ReverseGeoOptions;", "Lcom/mapbox/search/base/core/CoreReverseGeoOptions;", "Lcom/mapbox/search/offline/OfflineReverseGeoOptions;", "offline-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class OfflineReverseGeoOptionsKt {
    public static final /* synthetic */ ReverseGeoOptions mapToCore(OfflineReverseGeoOptions offlineReverseGeoOptions) {
        Intrinsics.j(offlineReverseGeoOptions, "<this>");
        return new ReverseGeoOptions(offlineReverseGeoOptions.getCenter(), null, null, null, null, null);
    }
}
