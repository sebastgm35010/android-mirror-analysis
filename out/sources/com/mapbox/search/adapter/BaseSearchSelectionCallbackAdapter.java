package com.mapbox.search.adapter;

import com.mapbox.search.ResponseInfoKt;
import com.mapbox.search.SearchSelectionCallback;
import com.mapbox.search.base.BaseResponseInfo;
import com.mapbox.search.base.BaseSearchSelectionCallback;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import com.mapbox.search.result.SearchResult;
import com.mapbox.search.result.SearchSuggestion;
import com.mapbox.search.result.SearchSuggestionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J&\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mapbox/search/adapter/BaseSearchSelectionCallbackAdapter;", "Lcom/mapbox/search/adapter/BaseSearchSuggestionsCallbackAdapter;", "Lcom/mapbox/search/base/BaseSearchSelectionCallback;", "callback", "Lcom/mapbox/search/SearchSelectionCallback;", "(Lcom/mapbox/search/SearchSelectionCallback;)V", "onResult", "", "suggestion", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "result", "Lcom/mapbox/search/base/result/BaseSearchResult;", "responseInfo", "Lcom/mapbox/search/base/BaseResponseInfo;", "onResults", "results", "", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BaseSearchSelectionCallbackAdapter extends BaseSearchSuggestionsCallbackAdapter implements BaseSearchSelectionCallback {

    @NotNull
    private final SearchSelectionCallback callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSearchSelectionCallbackAdapter(@NotNull SearchSelectionCallback callback) {
        super(callback);
        Intrinsics.j(callback, "callback");
        this.callback = callback;
    }

    @Override // com.mapbox.search.base.BaseSearchSelectionCallback
    public void onResult(@NotNull BaseSearchSuggestion suggestion, @NotNull BaseSearchResult result, @NotNull BaseResponseInfo responseInfo) {
        Intrinsics.j(suggestion, "suggestion");
        Intrinsics.j(result, "result");
        Intrinsics.j(responseInfo, "responseInfo");
        this.callback.onResult(SearchSuggestionKt.mapToPlatform(suggestion), new SearchResult(result), ResponseInfoKt.mapToPlatform(responseInfo));
    }

    @Override // com.mapbox.search.base.BaseSearchSelectionCallback
    public void onResults(@NotNull BaseSearchSuggestion suggestion, @NotNull List<? extends BaseSearchResult> results, @NotNull BaseResponseInfo responseInfo) {
        Intrinsics.j(suggestion, "suggestion");
        Intrinsics.j(results, "results");
        Intrinsics.j(responseInfo, "responseInfo");
        SearchSelectionCallback searchSelectionCallback = this.callback;
        SearchSuggestion searchSuggestionMapToPlatform = SearchSuggestionKt.mapToPlatform(suggestion);
        List<? extends BaseSearchResult> list = results;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new SearchResult((BaseSearchResult) it.next()));
        }
        searchSelectionCallback.onResults(searchSuggestionMapToPlatform, arrayList, ResponseInfoKt.mapToPlatform(responseInfo));
    }
}
