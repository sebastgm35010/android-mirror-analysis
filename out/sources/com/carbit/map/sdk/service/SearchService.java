package com.carbit.map.sdk.service;

import com.carbit.map.sdk.entity.SearchRetrieveResponse;
import com.carbit.map.sdk.entity.SuggestResponse;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.QueryMap;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ>\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062$\b\u0001\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\tH'J4\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032$\b\u0001\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\tH'J>\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062$\b\u0001\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\tH'J4\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032$\b\u0001\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\tH'¨\u0006\u000f"}, d2 = {"Lcom/carbit/map/sdk/service/SearchService;", "", "searchCategory", "Lretrofit2/Call;", "Lcom/carbit/map/sdk/entity/SearchRetrieveResponse;", "id", "", "data", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "searchForward", "searchRetrieve", "searchSuggest", "Lcom/carbit/map/sdk/entity/SuggestResponse;", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SearchService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/carbit/map/sdk/service/SearchService$Companion;", "", "()V", "mTrackBaseUrl", "", "getMTrackBaseUrl", "()Ljava/lang/String;", "setMTrackBaseUrl", "(Ljava/lang/String;)V", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static String mTrackBaseUrl = "https://api.mapbox.com/";

        private Companion() {
        }

        @NotNull
        public final String getMTrackBaseUrl() {
            return mTrackBaseUrl;
        }

        public final void setMTrackBaseUrl(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            mTrackBaseUrl = str;
        }
    }

    @GET("/search/searchbox/v1/category/{canonical_category_id}")
    @NotNull
    Call<SearchRetrieveResponse> searchCategory(@Path("canonical_category_id") @NotNull String id, @QueryMap @NotNull HashMap<String, String> data);

    @GET("/search/searchbox/v1/forward")
    @NotNull
    Call<SearchRetrieveResponse> searchForward(@QueryMap @NotNull HashMap<String, String> data);

    @GET("/search/searchbox/v1/retrieve/{id}")
    @NotNull
    Call<SearchRetrieveResponse> searchRetrieve(@Path("id") @NotNull String id, @QueryMap @NotNull HashMap<String, String> data);

    @GET("/search/searchbox/v1/suggest")
    @NotNull
    Call<SuggestResponse> searchSuggest(@QueryMap @NotNull HashMap<String, String> data);
}
