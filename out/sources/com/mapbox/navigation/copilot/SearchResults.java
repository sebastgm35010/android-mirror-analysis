package com.mapbox.navigation.copilot;

import androidx.annotation.Keep;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/mapbox/navigation/copilot/SearchResults;", "Lcom/mapbox/navigation/copilot/EventDTO;", f.M, "", "request", "response", "error", "searchQuery", "results", "", "Lcom/mapbox/navigation/copilot/HistorySearchResult;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getError", "()Ljava/lang/String;", "getProvider", "getRequest", "getResponse", "getResults", "()Ljava/util/List;", "getSearchQuery", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final /* data */ class SearchResults implements EventDTO {

    @Nullable
    private final String error;

    @NotNull
    private final String provider;

    @NotNull
    private final String request;

    @Nullable
    private final String response;

    @Nullable
    private final List<HistorySearchResult> results;

    @NotNull
    private final String searchQuery;

    public SearchResults(@NotNull String provider, @NotNull String request, @Nullable String str, @Nullable String str2, @NotNull String searchQuery, @Nullable List<HistorySearchResult> list) {
        Intrinsics.j(provider, "provider");
        Intrinsics.j(request, "request");
        Intrinsics.j(searchQuery, "searchQuery");
        this.provider = provider;
        this.request = request;
        this.response = str;
        this.error = str2;
        this.searchQuery = searchQuery;
        this.results = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchResults copy$default(SearchResults searchResults, String str, String str2, String str3, String str4, String str5, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = searchResults.provider;
        }
        if ((i7 & 2) != 0) {
            str2 = searchResults.request;
        }
        String str6 = str2;
        if ((i7 & 4) != 0) {
            str3 = searchResults.response;
        }
        String str7 = str3;
        if ((i7 & 8) != 0) {
            str4 = searchResults.error;
        }
        String str8 = str4;
        if ((i7 & 16) != 0) {
            str5 = searchResults.searchQuery;
        }
        String str9 = str5;
        if ((i7 & 32) != 0) {
            list = searchResults.results;
        }
        return searchResults.copy(str, str6, str7, str8, str9, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequest() {
        return this.request;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSearchQuery() {
        return this.searchQuery;
    }

    @Nullable
    public final List<HistorySearchResult> component6() {
        return this.results;
    }

    @NotNull
    public final SearchResults copy(@NotNull String provider, @NotNull String request, @Nullable String response, @Nullable String error, @NotNull String searchQuery, @Nullable List<HistorySearchResult> results) {
        Intrinsics.j(provider, "provider");
        Intrinsics.j(request, "request");
        Intrinsics.j(searchQuery, "searchQuery");
        return new SearchResults(provider, request, response, error, searchQuery, results);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResults)) {
            return false;
        }
        SearchResults searchResults = (SearchResults) other;
        return Intrinsics.e(this.provider, searchResults.provider) && Intrinsics.e(this.request, searchResults.request) && Intrinsics.e(this.response, searchResults.response) && Intrinsics.e(this.error, searchResults.error) && Intrinsics.e(this.searchQuery, searchResults.searchQuery) && Intrinsics.e(this.results, searchResults.results);
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final String getProvider() {
        return this.provider;
    }

    @NotNull
    public final String getRequest() {
        return this.request;
    }

    @Nullable
    public final String getResponse() {
        return this.response;
    }

    @Nullable
    public final List<HistorySearchResult> getResults() {
        return this.results;
    }

    @NotNull
    public final String getSearchQuery() {
        return this.searchQuery;
    }

    public int hashCode() {
        int iHashCode = ((this.provider.hashCode() * 31) + this.request.hashCode()) * 31;
        String str = this.response;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.error;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.searchQuery.hashCode()) * 31;
        List<HistorySearchResult> list = this.results;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchResults(provider=" + this.provider + ", request=" + this.request + ", response=" + ((Object) this.response) + ", error=" + ((Object) this.error) + ", searchQuery=" + this.searchQuery + ", results=" + this.results + ')';
    }
}
