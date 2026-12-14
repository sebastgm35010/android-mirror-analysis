package com.mapbox.search;

import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.result.SearchRequestContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0010\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0002*\u00020\u0001H\u0000¨\u0006\u0007"}, d2 = {"mapToBase", "Lcom/mapbox/search/base/BaseRequestOptions;", "Lcom/mapbox/search/RequestOptions;", "mapToCore", "Lcom/mapbox/search/internal/bindgen/RequestOptions;", "Lcom/mapbox/search/base/core/CoreRequestOptions;", "mapToPlatform", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RequestOptionsKt {
    public static final /* synthetic */ BaseRequestOptions mapToBase(RequestOptions requestOptions) {
        Intrinsics.j(requestOptions, "<this>");
        return new BaseRequestOptions(new com.mapbox.search.internal.bindgen.RequestOptions(requestOptions.getQuery(), requestOptions.getEndpoint(), SearchOptionsKt.mapToCore(requestOptions.getOptions()), requestOptions.getProximityRewritten(), requestOptions.getOriginRewritten(), requestOptions.getSessionID()), requestOptions.getRequestContext());
    }

    public static final /* synthetic */ com.mapbox.search.internal.bindgen.RequestOptions mapToCore(RequestOptions requestOptions) {
        Intrinsics.j(requestOptions, "<this>");
        return new com.mapbox.search.internal.bindgen.RequestOptions(requestOptions.getQuery(), requestOptions.getEndpoint(), SearchOptionsKt.mapToCore(requestOptions.getOptions()), requestOptions.getProximityRewritten(), requestOptions.getOriginRewritten(), requestOptions.getSessionID());
    }

    public static final /* synthetic */ RequestOptions mapToPlatform(BaseRequestOptions baseRequestOptions) {
        Intrinsics.j(baseRequestOptions, "<this>");
        String query = baseRequestOptions.getCore().getQuery();
        String endpoint = baseRequestOptions.getCore().getEndpoint();
        com.mapbox.search.internal.bindgen.SearchOptions options = baseRequestOptions.getCore().getOptions();
        Intrinsics.i(options, "core.options");
        SearchOptions searchOptionsMapToPlatform = SearchOptionsKt.mapToPlatform(options);
        boolean proximityRewritten = baseRequestOptions.getCore().getProximityRewritten();
        boolean originRewritten = baseRequestOptions.getCore().getOriginRewritten();
        String sessionID = baseRequestOptions.getCore().getSessionID();
        SearchRequestContext requestContext = baseRequestOptions.getRequestContext();
        Intrinsics.i(query, "query");
        Intrinsics.i(endpoint, "endpoint");
        Intrinsics.i(sessionID, "sessionID");
        return new RequestOptions(query, searchOptionsMapToPlatform, proximityRewritten, originRewritten, endpoint, sessionID, requestContext);
    }
}
