package com.mapbox.search.ui.adapter.engines;

import com.mapbox.search.ResponseInfo;
import com.mapbox.search.SearchResultCallback;
import com.mapbox.search.SearchSelectionCallback;
import com.mapbox.search.SearchSuggestionsCallback;
import com.mapbox.search.result.SearchResult;
import com.mapbox.search.result.SearchSuggestion;
import com.mapbox.search.ui.view.UiError;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\t\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J&\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\f\u001a\u00020\rH\u0016J\u001e\u0010\u0013\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u0015"}, d2 = {"com/mapbox/search/ui/adapter/engines/SearchEngineUiAdapter$searchCallback$1", "Lcom/mapbox/search/SearchSuggestionsCallback;", "Lcom/mapbox/search/SearchSelectionCallback;", "Lcom/mapbox/search/SearchResultCallback;", "onError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onResult", "result", "Lcom/mapbox/search/result/SearchResult;", "responseInfo", "Lcom/mapbox/search/ResponseInfo;", "suggestion", "Lcom/mapbox/search/result/SearchSuggestion;", "onResults", "results", "", "onSuggestions", "suggestions", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchEngineUiAdapter$searchCallback$1 implements SearchSuggestionsCallback, SearchSelectionCallback, SearchResultCallback {
    final /* synthetic */ SearchEngineUiAdapter this$0;

    SearchEngineUiAdapter$searchCallback$1(SearchEngineUiAdapter searchEngineUiAdapter) {
        this.this$0 = searchEngineUiAdapter;
    }

    @Override // com.mapbox.search.SearchSuggestionsCallback
    public void onError(@NotNull Exception e7) {
        Intrinsics.j(e7, "e");
        if (this.this$0.searchQuery.length() > 0) {
            this.this$0.showError(UiError.INSTANCE.createFromException(e7));
            Iterator it = this.this$0.searchListeners.iterator();
            while (it.hasNext()) {
                ((SearchEngineUiAdapter.SearchListener) it.next()).onError(e7);
            }
        }
    }

    @Override // com.mapbox.search.SearchSelectionCallback
    public void onResult(@NotNull SearchSuggestion suggestion, @NotNull SearchResult result, @NotNull ResponseInfo responseInfo) {
        Intrinsics.j(suggestion, "suggestion");
        Intrinsics.j(result, "result");
        Intrinsics.j(responseInfo, "responseInfo");
        if (this.this$0.searchQuery.length() > 0) {
            Iterator it = this.this$0.searchListeners.iterator();
            while (it.hasNext()) {
                ((SearchEngineUiAdapter.SearchListener) it.next()).onSearchResultSelected(result, responseInfo);
            }
        }
    }

    @Override // com.mapbox.search.SearchSelectionCallback
    public void onResults(@NotNull SearchSuggestion suggestion, @NotNull List<SearchResult> results, @NotNull ResponseInfo responseInfo) {
        Intrinsics.j(suggestion, "suggestion");
        Intrinsics.j(results, "results");
        Intrinsics.j(responseInfo, "responseInfo");
        if (this.this$0.searchQuery.length() > 0) {
            this.this$0.showResults((List<SearchResult>) results, responseInfo);
            Iterator it = this.this$0.searchListeners.iterator();
            while (it.hasNext()) {
                ((SearchEngineUiAdapter.SearchListener) it.next()).onSearchResultsShown(suggestion, results, responseInfo);
            }
        }
    }

    @Override // com.mapbox.search.SearchSuggestionsCallback
    public void onSuggestions(@NotNull List<SearchSuggestion> suggestions, @NotNull ResponseInfo responseInfo) {
        Intrinsics.j(suggestions, "suggestions");
        Intrinsics.j(responseInfo, "responseInfo");
        if (this.this$0.searchQuery.length() > 0) {
            this.this$0.showSuggestions(suggestions, responseInfo);
            Iterator it = this.this$0.searchListeners.iterator();
            while (it.hasNext()) {
                ((SearchEngineUiAdapter.SearchListener) it.next()).onSuggestionsShown(suggestions, responseInfo);
            }
        }
    }

    @Override // com.mapbox.search.SearchResultCallback
    public void onResult(@NotNull SearchResult result, @NotNull ResponseInfo responseInfo) {
        Intrinsics.j(result, "result");
        Intrinsics.j(responseInfo, "responseInfo");
        Iterator it = this.this$0.searchListeners.iterator();
        while (it.hasNext()) {
            ((SearchEngineUiAdapter.SearchListener) it.next()).onSearchResultSelected(result, responseInfo);
        }
    }
}
