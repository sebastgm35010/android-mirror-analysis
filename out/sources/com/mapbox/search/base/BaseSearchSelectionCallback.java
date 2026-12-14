package com.mapbox.search.base;

import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J&\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010\b\u001a\u00020\tH&¨\u0006\r"}, d2 = {"Lcom/mapbox/search/base/BaseSearchSelectionCallback;", "Lcom/mapbox/search/base/BaseSearchSuggestionsCallback;", "onResult", "", "suggestion", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "result", "Lcom/mapbox/search/base/result/BaseSearchResult;", "responseInfo", "Lcom/mapbox/search/base/BaseResponseInfo;", "onResults", "results", "", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface BaseSearchSelectionCallback extends BaseSearchSuggestionsCallback {
    void onResult(@NotNull BaseSearchSuggestion suggestion, @NotNull BaseSearchResult result, @NotNull BaseResponseInfo responseInfo);

    void onResults(@NotNull BaseSearchSuggestion suggestion, @NotNull List<? extends BaseSearchResult> results, @NotNull BaseResponseInfo responseInfo);
}
