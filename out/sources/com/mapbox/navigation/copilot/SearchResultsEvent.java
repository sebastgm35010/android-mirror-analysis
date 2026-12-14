package com.mapbox.navigation.copilot;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/copilot/SearchResultsEvent;", "Lcom/mapbox/navigation/copilot/HistoryEvent;", "searchResults", "Lcom/mapbox/navigation/copilot/SearchResults;", "(Lcom/mapbox/navigation/copilot/SearchResults;)V", "getSearchResults", "()Lcom/mapbox/navigation/copilot/SearchResults;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final /* data */ class SearchResultsEvent extends HistoryEvent {

    @NotNull
    private final SearchResults searchResults;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultsEvent(@NotNull SearchResults searchResults) {
        super("search_results", searchResults, null);
        Intrinsics.j(searchResults, "searchResults");
        this.searchResults = searchResults;
    }

    public static /* synthetic */ SearchResultsEvent copy$default(SearchResultsEvent searchResultsEvent, SearchResults searchResults, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            searchResults = searchResultsEvent.searchResults;
        }
        return searchResultsEvent.copy(searchResults);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SearchResults getSearchResults() {
        return this.searchResults;
    }

    @NotNull
    public final SearchResultsEvent copy(@NotNull SearchResults searchResults) {
        Intrinsics.j(searchResults, "searchResults");
        return new SearchResultsEvent(searchResults);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SearchResultsEvent) && Intrinsics.e(this.searchResults, ((SearchResultsEvent) other).searchResults);
    }

    @NotNull
    public final SearchResults getSearchResults() {
        return this.searchResults;
    }

    public int hashCode() {
        return this.searchResults.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchResultsEvent(searchResults=" + this.searchResults + ')';
    }
}
