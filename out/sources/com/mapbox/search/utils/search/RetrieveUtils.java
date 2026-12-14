package com.mapbox.search.utils.search;

import com.mapbox.search.ApiType;
import com.mapbox.search.SearchOptionsKt;
import com.mapbox.search.internal.bindgen.RequestOptions;
import com.mapbox.search.internal.bindgen.ResultType;
import com.mapbox.search.internal.bindgen.SearchOptions;
import com.mapbox.search.internal.bindgen.SearchResult;
import com.mapbox.search.internal.bindgen.SuggestAction;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00060\bj\u0002`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mapbox/search/utils/search/RetrieveUtils;", "", "()V", "EMPTY_REQUEST_OPTIONS", "Lcom/mapbox/search/internal/bindgen/RequestOptions;", "getEMPTY_REQUEST_OPTIONS", "()Lcom/mapbox/search/internal/bindgen/RequestOptions;", "EMPTY_SEARCH_OPTIONS", "Lcom/mapbox/search/internal/bindgen/SearchOptions;", "Lcom/mapbox/search/base/core/CoreSearchOptions;", "NO_SESSION_IDENTIFIER", "", "createSearchResultForRetrieve", "Lcom/mapbox/search/internal/bindgen/SearchResult;", "apiType", "Lcom/mapbox/search/ApiType;", "mapboxId", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RetrieveUtils {

    @NotNull
    private static final RequestOptions EMPTY_REQUEST_OPTIONS;

    @NotNull
    private static final SearchOptions EMPTY_SEARCH_OPTIONS;

    @NotNull
    public static final RetrieveUtils INSTANCE = new RetrieveUtils();

    @NotNull
    private static final String NO_SESSION_IDENTIFIER = "<NO SESSION IDENTIFIER>";

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiType.values().length];
            iArr[ApiType.SBS.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        SearchOptions searchOptionsMapToCore = SearchOptionsKt.mapToCore(new com.mapbox.search.SearchOptions.Builder().build());
        EMPTY_SEARCH_OPTIONS = searchOptionsMapToCore;
        EMPTY_REQUEST_OPTIONS = new RequestOptions("", "", searchOptionsMapToCore, false, false, NO_SESSION_IDENTIFIER);
    }

    private RetrieveUtils() {
    }

    @NotNull
    public final SearchResult createSearchResultForRetrieve(@NotNull ApiType apiType, @NotNull String mapboxId) {
        Intrinsics.j(apiType, "apiType");
        Intrinsics.j(mapboxId, "mapboxId");
        if (WhenMappings.$EnumSwitchMapping$0[apiType.ordinal()] != 1) {
            throw new UnsupportedOperationException("Retrieve is not supported for " + apiType + " API type");
        }
        String str = "{\"id\":\"" + mapboxId + "\"}";
        Charset charset = Charsets.UTF_8;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str.getBytes(charset);
        Intrinsics.i(bytes, "(this as java.lang.String).getBytes(charset)");
        return new SearchResult("", "", e.e(ResultType.POI), f.k(), f.k(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, new SuggestAction("retrieve", "", null, bytes, false), null);
    }

    @NotNull
    public final RequestOptions getEMPTY_REQUEST_OPTIONS() {
        return EMPTY_REQUEST_OPTIONS;
    }
}
