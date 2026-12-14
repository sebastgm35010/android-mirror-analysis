package com.mapbox.search.offline;

import com.mapbox.search.internal.bindgen.RequestOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003H\u0000¨\u0006\u0004"}, d2 = {"mapToOfflineSdkType", "Lcom/mapbox/search/offline/OfflineRequestOptions;", "Lcom/mapbox/search/internal/bindgen/RequestOptions;", "Lcom/mapbox/search/base/core/CoreRequestOptions;", "offline-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class OfflineRequestOptionsKt {
    public static final /* synthetic */ OfflineRequestOptions mapToOfflineSdkType(RequestOptions requestOptions) {
        Intrinsics.j(requestOptions, "<this>");
        String query = requestOptions.getQuery();
        Intrinsics.i(query, "query");
        return new OfflineRequestOptions(query, requestOptions.getProximityRewritten(), requestOptions.getOriginRewritten());
    }
}
