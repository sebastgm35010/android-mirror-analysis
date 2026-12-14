package com.mapbox.search;

import com.mapbox.search.base.BaseResponseInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"mapToPlatform", "Lcom/mapbox/search/ResponseInfo;", "Lcom/mapbox/search/base/BaseResponseInfo;", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ResponseInfoKt {
    public static final /* synthetic */ ResponseInfo mapToPlatform(BaseResponseInfo baseResponseInfo) {
        Intrinsics.j(baseResponseInfo, "<this>");
        return new ResponseInfo(RequestOptionsKt.mapToPlatform(baseResponseInfo.getRequestOptions()), baseResponseInfo.getCoreSearchResponse(), baseResponseInfo.isReproducible());
    }
}
