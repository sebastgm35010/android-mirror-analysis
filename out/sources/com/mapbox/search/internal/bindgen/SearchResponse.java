package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class SearchResponse implements Serializable {

    @NonNull
    private final RequestOptions request;

    @NonNull
    private final String responseUUID;

    @NonNull
    private final Expected<Error, List<SearchResult>> results;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public SearchResponse(@NonNull RequestOptions requestOptions, @NonNull Expected<Error, List<SearchResult>> expected, @NonNull String str) {
        this.request = requestOptions;
        this.results = expected;
        this.responseUUID = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchResponse searchResponse = (SearchResponse) obj;
        return Objects.equals(this.request, searchResponse.request) && Objects.equals(this.results, searchResponse.results) && Objects.equals(this.responseUUID, searchResponse.responseUUID);
    }

    @NonNull
    public RequestOptions getRequest() {
        return this.request;
    }

    @NonNull
    public String getResponseUUID() {
        return this.responseUUID;
    }

    @NonNull
    public Expected<Error, List<SearchResult>> getResults() {
        return this.results;
    }

    public int hashCode() {
        return Objects.hash(this.request, this.results, this.responseUUID);
    }

    public String toString() {
        return "[request: " + RecordUtils.fieldToString(this.request) + ", results: " + RecordUtils.fieldToString(this.results) + ", responseUUID: " + RecordUtils.fieldToString(this.responseUUID) + "]";
    }
}
