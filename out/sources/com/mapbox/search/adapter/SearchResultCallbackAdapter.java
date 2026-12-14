package com.mapbox.search.adapter;

import com.google.api.client.http.HttpStatusCodes;
import com.mapbox.search.ResponseInfoKt;
import com.mapbox.search.SearchResultCallback;
import com.mapbox.search.base.BaseResponseInfo;
import com.mapbox.search.base.BaseSearchCallback;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.common.SearchRequestException;
import com.mapbox.search.result.SearchResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0016J\u001e\u0010\n\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/search/adapter/SearchResultCallbackAdapter;", "Lcom/mapbox/search/base/BaseSearchCallback;", "callback", "Lcom/mapbox/search/SearchResultCallback;", "(Lcom/mapbox/search/SearchResultCallback;)V", "onError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onResults", "results", "", "Lcom/mapbox/search/base/result/BaseSearchResult;", "responseInfo", "Lcom/mapbox/search/base/BaseResponseInfo;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchResultCallbackAdapter implements BaseSearchCallback {

    @NotNull
    private final SearchResultCallback callback;

    public SearchResultCallbackAdapter(@NotNull SearchResultCallback callback) {
        Intrinsics.j(callback, "callback");
        this.callback = callback;
    }

    @Override // com.mapbox.search.base.BaseSearchCallback
    public void onError(@NotNull Exception e7) {
        Intrinsics.j(e7, "e");
        this.callback.onError(e7);
    }

    @Override // com.mapbox.search.base.BaseSearchCallback
    public void onResults(@NotNull List<? extends BaseSearchResult> results, @NotNull BaseResponseInfo responseInfo) {
        Intrinsics.j(results, "results");
        Intrinsics.j(responseInfo, "responseInfo");
        if (!results.isEmpty()) {
            this.callback.onResult(new SearchResult((BaseSearchResult) CollectionsKt___CollectionsKt.g0(results)), ResponseInfoKt.mapToPlatform(responseInfo));
        } else {
            this.callback.onError(new SearchRequestException("Not found", HttpStatusCodes.STATUS_CODE_NOT_FOUND, null, 4, null));
        }
    }
}
