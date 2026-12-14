package com.mapbox.search.autocomplete;

import android.app.Application;
import com.google.android.gms.actions.SearchIntents;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.search.base.BaseRequestOptions;
import com.mapbox.search.base.BaseResponseInfo;
import com.mapbox.search.base.BaseSearchCallback;
import com.mapbox.search.base.BaseSearchMultipleSelectionCallback;
import com.mapbox.search.base.BaseSearchSelectionCallback;
import com.mapbox.search.base.BaseSearchSuggestionsCallback;
import com.mapbox.search.base.SearchRequestContextProvider;
import com.mapbox.search.base.engine.BaseSearchEngine;
import com.mapbox.search.base.engine.OneStepRequestCallbackWrapper;
import com.mapbox.search.base.engine.TwoStepsBatchRequestCallbackWrapper;
import com.mapbox.search.base.engine.TwoStepsRequestCallbackWrapper;
import com.mapbox.search.base.location.LocationEngineAdapter;
import com.mapbox.search.base.location.WrapperLocationProvider;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.record.IndexableRecordResolver;
import com.mapbox.search.base.record.SearchHistoryService;
import com.mapbox.search.base.result.BaseGeocodingCompatSearchSuggestion;
import com.mapbox.search.base.result.BaseIndexableRecordSearchSuggestion;
import com.mapbox.search.base.result.BaseRawSearchResultKt;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import com.mapbox.search.base.result.BaseServerSearchSuggestion;
import com.mapbox.search.base.result.SearchResultFactory;
import com.mapbox.search.base.task.AsyncOperationTaskImpl;
import com.mapbox.search.base.utils.UserAgentProvider;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.concurrent.SearchSdkMainThreadWorker;
import com.mapbox.search.internal.bindgen.ApiType;
import com.mapbox.search.internal.bindgen.EngineOptions;
import com.mapbox.search.internal.bindgen.ReverseGeoOptions;
import com.mapbox.search.internal.bindgen.SearchEngine;
import com.mapbox.search.internal.bindgen.SearchEngineInterface;
import com.mapbox.search.internal.bindgen.SearchOptions;
import com.mapbox.search.internal.bindgen.SearchResult;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.p;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 12\u00020\u0001:\u000212BA\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ?\u0010\u0010\u001a$\u0012\b\u0012\u00060\u0012j\u0002`\u0013\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00020\u00170\u00140\u00112\n\u0010\u0018\u001a\u00060\u0019j\u0002`\u001aH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ\"\u0010\u0010\u001a\u00020\u001c2\n\u0010\u0018\u001a\u00060\u0019j\u0002`\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 JG\u0010\u0010\u001a$\u0012\b\u0012\u00060\u0012j\u0002`\u0013\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u0015\u0012\u0004\u0012\u00020\u00170\u00140\u00112\u0006\u0010\"\u001a\u00020#2\n\u0010\u0018\u001a\u00060$j\u0002`%H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J*\u0010\u0010\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#2\n\u0010\u0018\u001a\u00060$j\u0002`%2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020'J)\u0010(\u001a\u0012\u0012\b\u0012\u00060\u0012j\u0002`\u0013\u0012\u0004\u0012\u00020)0\u00112\u0006\u0010*\u001a\u00020!H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010+J\u001e\u0010(\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020,JM\u0010(\u001a0\u0012\b\u0012\u00060\u0012j\u0002`\u0013\u0012\"\u0012 \u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00020\u00170-0\u00112\f\u0010.\u001a\b\u0012\u0004\u0012\u00020!0\u0015H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010/J$\u0010(\u001a\u00020\u001c2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020!0\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u000200R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine;", "Lcom/mapbox/search/base/engine/BaseSearchEngine;", "coreEngine", "Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;", "Lcom/mapbox/search/base/core/CoreSearchEngineInterface;", "requestContextProvider", "Lcom/mapbox/search/base/SearchRequestContextProvider;", "historyService", "Lcom/mapbox/search/base/record/SearchHistoryService;", "searchResultFactory", "Lcom/mapbox/search/base/result/SearchResultFactory;", "engineExecutorService", "Ljava/util/concurrent/ExecutorService;", "apiType", "Lcom/mapbox/search/internal/bindgen/ApiType;", "(Lcom/mapbox/search/internal/bindgen/SearchEngineInterface;Lcom/mapbox/search/base/SearchRequestContextProvider;Lcom/mapbox/search/base/record/SearchHistoryService;Lcom/mapbox/search/base/result/SearchResultFactory;Ljava/util/concurrent/ExecutorService;Lcom/mapbox/search/internal/bindgen/ApiType;)V", "search", "Lcom/mapbox/bindgen/Expected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/Pair;", "", "Lcom/mapbox/search/base/result/BaseSearchResult;", "Lcom/mapbox/search/base/BaseResponseInfo;", "options", "Lcom/mapbox/search/internal/bindgen/ReverseGeoOptions;", "Lcom/mapbox/search/base/core/CoreReverseGeoOptions;", "(Lcom/mapbox/search/internal/bindgen/ReverseGeoOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/search/common/AsyncOperationTask;", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lcom/mapbox/search/base/BaseSearchCallback;", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", SearchIntents.EXTRA_QUERY, "", "Lcom/mapbox/search/internal/bindgen/SearchOptions;", "Lcom/mapbox/search/base/core/CoreSearchOptions;", "(Ljava/lang/String;Lcom/mapbox/search/internal/bindgen/SearchOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/search/base/BaseSearchSuggestionsCallback;", "select", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse;", "suggestion", "(Lcom/mapbox/search/base/result/BaseSearchSuggestion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/search/base/BaseSearchSelectionCallback;", "Lkotlin/Triple;", "suggestions", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/search/base/BaseSearchMultipleSelectionCallback;", "Companion", "SearchSelectionResponse", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PlaceAutocompleteEngine extends BaseSearchEngine {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ExecutorService DEFAULT_EXECUTOR;

    @NotNull
    private final ApiType apiType;

    @NotNull
    private final SearchEngineInterface coreEngine;

    @NotNull
    private final ExecutorService engineExecutorService;

    @NotNull
    private final SearchHistoryService historyService;

    @NotNull
    private final SearchRequestContextProvider requestContextProvider;

    @NotNull
    private final SearchResultFactory searchResultFactory;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$Companion;", "", "()V", "DEFAULT_EXECUTOR", "Ljava/util/concurrent/ExecutorService;", "create", "Lcom/mapbox/search/base/engine/BaseSearchEngine;", "accessToken", "", "app", "Landroid/app/Application;", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BaseSearchEngine create(@NotNull String accessToken, @NotNull Application app, @NotNull LocationEngine locationEngine) {
            Intrinsics.j(accessToken, "accessToken");
            Intrinsics.j(app, "app");
            Intrinsics.j(locationEngine, "locationEngine");
            ExecutorService executorService = null;
            ApiType apiType = null;
            return new PlaceAutocompleteEngine(new SearchEngine(new EngineOptions(accessToken, null, ApiType.SBS, UserAgentProvider.INSTANCE.getUserAgent(), null), new WrapperLocationProvider(new LocationEngineAdapter(app, locationEngine, null, null, 12, null), null)), new SearchRequestContextProvider(app), null, null, executorService, apiType, 60, null);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse;", "", "()V", "Result", "Results", "Suggestions", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse$Suggestions;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse$Result;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse$Results;", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class SearchSelectionResponse {

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse$Result;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse;", "suggestion", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "result", "Lcom/mapbox/search/base/result/BaseSearchResult;", "responseInfo", "Lcom/mapbox/search/base/BaseResponseInfo;", "(Lcom/mapbox/search/base/result/BaseSearchSuggestion;Lcom/mapbox/search/base/result/BaseSearchResult;Lcom/mapbox/search/base/BaseResponseInfo;)V", "getResponseInfo", "()Lcom/mapbox/search/base/BaseResponseInfo;", "getResult", "()Lcom/mapbox/search/base/result/BaseSearchResult;", "getSuggestion", "()Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Result extends SearchSelectionResponse {

            @NotNull
            private final BaseResponseInfo responseInfo;

            @NotNull
            private final BaseSearchResult result;

            @NotNull
            private final BaseSearchSuggestion suggestion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Result(@NotNull BaseSearchSuggestion suggestion, @NotNull BaseSearchResult result, @NotNull BaseResponseInfo responseInfo) {
                super(null);
                Intrinsics.j(suggestion, "suggestion");
                Intrinsics.j(result, "result");
                Intrinsics.j(responseInfo, "responseInfo");
                this.suggestion = suggestion;
                this.result = result;
                this.responseInfo = responseInfo;
            }

            public static /* synthetic */ Result copy$default(Result result, BaseSearchSuggestion baseSearchSuggestion, BaseSearchResult baseSearchResult, BaseResponseInfo baseResponseInfo, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    baseSearchSuggestion = result.suggestion;
                }
                if ((i7 & 2) != 0) {
                    baseSearchResult = result.result;
                }
                if ((i7 & 4) != 0) {
                    baseResponseInfo = result.responseInfo;
                }
                return result.copy(baseSearchSuggestion, baseSearchResult, baseResponseInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final BaseSearchSuggestion getSuggestion() {
                return this.suggestion;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final BaseSearchResult getResult() {
                return this.result;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final BaseResponseInfo getResponseInfo() {
                return this.responseInfo;
            }

            @NotNull
            public final Result copy(@NotNull BaseSearchSuggestion suggestion, @NotNull BaseSearchResult result, @NotNull BaseResponseInfo responseInfo) {
                Intrinsics.j(suggestion, "suggestion");
                Intrinsics.j(result, "result");
                Intrinsics.j(responseInfo, "responseInfo");
                return new Result(suggestion, result, responseInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Result)) {
                    return false;
                }
                Result result = (Result) other;
                return Intrinsics.e(this.suggestion, result.suggestion) && Intrinsics.e(this.result, result.result) && Intrinsics.e(this.responseInfo, result.responseInfo);
            }

            @NotNull
            public final BaseResponseInfo getResponseInfo() {
                return this.responseInfo;
            }

            @NotNull
            public final BaseSearchResult getResult() {
                return this.result;
            }

            @NotNull
            public final BaseSearchSuggestion getSuggestion() {
                return this.suggestion;
            }

            public int hashCode() {
                return (((this.suggestion.hashCode() * 31) + this.result.hashCode()) * 31) + this.responseInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "Result(suggestion=" + this.suggestion + ", result=" + this.result + ", responseInfo=" + this.responseInfo + ')';
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse$Results;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse;", "suggestion", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "results", "", "Lcom/mapbox/search/base/result/BaseSearchResult;", "responseInfo", "Lcom/mapbox/search/base/BaseResponseInfo;", "(Lcom/mapbox/search/base/result/BaseSearchSuggestion;Ljava/util/List;Lcom/mapbox/search/base/BaseResponseInfo;)V", "getResponseInfo", "()Lcom/mapbox/search/base/BaseResponseInfo;", "getResults", "()Ljava/util/List;", "getSuggestion", "()Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Results extends SearchSelectionResponse {

            @NotNull
            private final BaseResponseInfo responseInfo;

            @NotNull
            private final List<BaseSearchResult> results;

            @NotNull
            private final BaseSearchSuggestion suggestion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Results(@NotNull BaseSearchSuggestion suggestion, @NotNull List<? extends BaseSearchResult> results, @NotNull BaseResponseInfo responseInfo) {
                super(null);
                Intrinsics.j(suggestion, "suggestion");
                Intrinsics.j(results, "results");
                Intrinsics.j(responseInfo, "responseInfo");
                this.suggestion = suggestion;
                this.results = results;
                this.responseInfo = responseInfo;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Results copy$default(Results results, BaseSearchSuggestion baseSearchSuggestion, List list, BaseResponseInfo baseResponseInfo, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    baseSearchSuggestion = results.suggestion;
                }
                if ((i7 & 2) != 0) {
                    list = results.results;
                }
                if ((i7 & 4) != 0) {
                    baseResponseInfo = results.responseInfo;
                }
                return results.copy(baseSearchSuggestion, list, baseResponseInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final BaseSearchSuggestion getSuggestion() {
                return this.suggestion;
            }

            @NotNull
            public final List<BaseSearchResult> component2() {
                return this.results;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final BaseResponseInfo getResponseInfo() {
                return this.responseInfo;
            }

            @NotNull
            public final Results copy(@NotNull BaseSearchSuggestion suggestion, @NotNull List<? extends BaseSearchResult> results, @NotNull BaseResponseInfo responseInfo) {
                Intrinsics.j(suggestion, "suggestion");
                Intrinsics.j(results, "results");
                Intrinsics.j(responseInfo, "responseInfo");
                return new Results(suggestion, results, responseInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Results)) {
                    return false;
                }
                Results results = (Results) other;
                return Intrinsics.e(this.suggestion, results.suggestion) && Intrinsics.e(this.results, results.results) && Intrinsics.e(this.responseInfo, results.responseInfo);
            }

            @NotNull
            public final BaseResponseInfo getResponseInfo() {
                return this.responseInfo;
            }

            @NotNull
            public final List<BaseSearchResult> getResults() {
                return this.results;
            }

            @NotNull
            public final BaseSearchSuggestion getSuggestion() {
                return this.suggestion;
            }

            public int hashCode() {
                return (((this.suggestion.hashCode() * 31) + this.results.hashCode()) * 31) + this.responseInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "Results(suggestion=" + this.suggestion + ", results=" + this.results + ", responseInfo=" + this.responseInfo + ')';
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse$Suggestions;", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteEngine$SearchSelectionResponse;", "suggestions", "", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "responseInfo", "Lcom/mapbox/search/base/BaseResponseInfo;", "(Ljava/util/List;Lcom/mapbox/search/base/BaseResponseInfo;)V", "getResponseInfo", "()Lcom/mapbox/search/base/BaseResponseInfo;", "getSuggestions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Suggestions extends SearchSelectionResponse {

            @NotNull
            private final BaseResponseInfo responseInfo;

            @NotNull
            private final List<BaseSearchSuggestion> suggestions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Suggestions(@NotNull List<? extends BaseSearchSuggestion> suggestions, @NotNull BaseResponseInfo responseInfo) {
                super(null);
                Intrinsics.j(suggestions, "suggestions");
                Intrinsics.j(responseInfo, "responseInfo");
                this.suggestions = suggestions;
                this.responseInfo = responseInfo;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Suggestions copy$default(Suggestions suggestions, List list, BaseResponseInfo baseResponseInfo, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    list = suggestions.suggestions;
                }
                if ((i7 & 2) != 0) {
                    baseResponseInfo = suggestions.responseInfo;
                }
                return suggestions.copy(list, baseResponseInfo);
            }

            @NotNull
            public final List<BaseSearchSuggestion> component1() {
                return this.suggestions;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final BaseResponseInfo getResponseInfo() {
                return this.responseInfo;
            }

            @NotNull
            public final Suggestions copy(@NotNull List<? extends BaseSearchSuggestion> suggestions, @NotNull BaseResponseInfo responseInfo) {
                Intrinsics.j(suggestions, "suggestions");
                Intrinsics.j(responseInfo, "responseInfo");
                return new Suggestions(suggestions, responseInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Suggestions)) {
                    return false;
                }
                Suggestions suggestions = (Suggestions) other;
                return Intrinsics.e(this.suggestions, suggestions.suggestions) && Intrinsics.e(this.responseInfo, suggestions.responseInfo);
            }

            @NotNull
            public final BaseResponseInfo getResponseInfo() {
                return this.responseInfo;
            }

            @NotNull
            public final List<BaseSearchSuggestion> getSuggestions() {
                return this.suggestions;
            }

            public int hashCode() {
                return (this.suggestions.hashCode() * 31) + this.responseInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "Suggestions(suggestions=" + this.suggestions + ", responseInfo=" + this.responseInfo + ')';
            }
        }

        public /* synthetic */ SearchSelectionResponse(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private SearchSelectionResponse() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$search$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/base/BaseSearchSuggestionsCallback;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<AsyncOperationTaskImpl<BaseSearchSuggestionsCallback>, Unit> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ SearchOptions $options;
        final /* synthetic */ String $query;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, SearchOptions searchOptions, Executor executor) {
            super(1);
            this.$query = str;
            this.$options = searchOptions;
            this.$executor = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2340invoke$lambda0(PlaceAutocompleteEngine this$0, long j7) {
            Intrinsics.j(this$0, "this$0");
            this$0.coreEngine.cancel(j7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AsyncOperationTaskImpl<BaseSearchSuggestionsCallback>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull AsyncOperationTaskImpl<BaseSearchSuggestionsCallback> task) {
            Intrinsics.j(task, "task");
            final long jSearch = PlaceAutocompleteEngine.this.coreEngine.search(this.$query, kotlin.collections.f.k(), this.$options, new TwoStepsRequestCallbackWrapper(PlaceAutocompleteEngine.this.apiType, PlaceAutocompleteEngine.this.coreEngine, PlaceAutocompleteEngine.this.historyService, PlaceAutocompleteEngine.this.searchResultFactory, this.$executor, PlaceAutocompleteEngine.this.engineExecutorService, task, PlaceAutocompleteEngine.this.requestContextProvider.provide(PlaceAutocompleteEngine.this.apiType), null, false));
            final PlaceAutocompleteEngine placeAutocompleteEngine = PlaceAutocompleteEngine.this;
            task.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.autocomplete.e
                @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
                public final void onCancelled() {
                    PlaceAutocompleteEngine.AnonymousClass1.m2340invoke$lambda0(placeAutocompleteEngine, jSearch);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$search$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/base/BaseSearchCallback;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass4 extends Lambda implements Function1<AsyncOperationTaskImpl<BaseSearchCallback>, Unit> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ ReverseGeoOptions $options;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(ReverseGeoOptions reverseGeoOptions, Executor executor) {
            super(1);
            this.$options = reverseGeoOptions;
            this.$executor = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2341invoke$lambda0(PlaceAutocompleteEngine this$0, long j7) {
            Intrinsics.j(this$0, "this$0");
            this$0.coreEngine.cancel(j7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AsyncOperationTaskImpl<BaseSearchCallback>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull AsyncOperationTaskImpl<BaseSearchCallback> task) {
            Intrinsics.j(task, "task");
            final long jReverseGeocoding = PlaceAutocompleteEngine.this.coreEngine.reverseGeocoding(this.$options, new OneStepRequestCallbackWrapper(PlaceAutocompleteEngine.this.searchResultFactory, this.$executor, PlaceAutocompleteEngine.this.engineExecutorService, task, PlaceAutocompleteEngine.this.requestContextProvider.provide(PlaceAutocompleteEngine.this.apiType), false));
            final PlaceAutocompleteEngine placeAutocompleteEngine = PlaceAutocompleteEngine.this;
            task.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.autocomplete.f
                @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
                public final void onCancelled() {
                    PlaceAutocompleteEngine.AnonymousClass4.m2341invoke$lambda0(placeAutocompleteEngine, jReverseGeocoding);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$select$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/base/BaseSearchSuggestionsCallback;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class C08431 extends Lambda implements Function1<AsyncOperationTaskImpl<BaseSearchSuggestionsCallback>, Unit> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ BaseSearchSuggestion $suggestion;
        final /* synthetic */ PlaceAutocompleteEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08431(BaseSearchSuggestion baseSearchSuggestion, PlaceAutocompleteEngine placeAutocompleteEngine, Executor executor) {
            super(1);
            this.$suggestion = baseSearchSuggestion;
            this.this$0 = placeAutocompleteEngine;
            this.$executor = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2342invoke$lambda0(PlaceAutocompleteEngine this$0, long j7) {
            Intrinsics.j(this$0, "this$0");
            this$0.coreEngine.cancel(j7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AsyncOperationTaskImpl<BaseSearchSuggestionsCallback>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull AsyncOperationTaskImpl<BaseSearchSuggestionsCallback> task) {
            Intrinsics.j(task, "task");
            final long jRetrieve = this.this$0.coreEngine.retrieve(this.$suggestion.getRequestOptions().getCore(), BaseRawSearchResultKt.mapToCore(this.$suggestion.getRawSearchResult()), new TwoStepsRequestCallbackWrapper(this.this$0.apiType, this.this$0.coreEngine, this.this$0.historyService, this.this$0.searchResultFactory, this.$executor, this.this$0.engineExecutorService, task, this.$suggestion.getRequestOptions().getRequestContext(), this.$suggestion, false));
            final PlaceAutocompleteEngine placeAutocompleteEngine = this.this$0;
            task.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.autocomplete.g
                @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
                public final void onCancelled() {
                    PlaceAutocompleteEngine.C08431.m2342invoke$lambda0(placeAutocompleteEngine, jRetrieve);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$select$10, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "task", "Lcom/mapbox/search/base/task/AsyncOperationTaskImpl;", "Lcom/mapbox/search/base/BaseSearchMultipleSelectionCallback;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class AnonymousClass10 extends Lambda implements Function1<AsyncOperationTaskImpl<BaseSearchMultipleSelectionCallback>, Unit> {
        final /* synthetic */ List<SearchResult> $coreSearchResults;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ List<BaseServerSearchSuggestion> $filtered;
        final /* synthetic */ Function1<List<? extends BaseSearchResult>, List<BaseSearchResult>> $resultingFunction;
        final /* synthetic */ PlaceAutocompleteEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass10(List<BaseServerSearchSuggestion> list, PlaceAutocompleteEngine placeAutocompleteEngine, List<? extends SearchResult> list2, Executor executor, Function1<? super List<? extends BaseSearchResult>, ? extends List<? extends BaseSearchResult>> function1) {
            super(1);
            this.$filtered = list;
            this.this$0 = placeAutocompleteEngine;
            this.$coreSearchResults = list2;
            this.$executor = executor;
            this.$resultingFunction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m2343invoke$lambda0(PlaceAutocompleteEngine this$0, long j7) {
            Intrinsics.j(this$0, "this$0");
            this$0.coreEngine.cancel(j7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AsyncOperationTaskImpl<BaseSearchMultipleSelectionCallback>) obj);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull AsyncOperationTaskImpl<BaseSearchMultipleSelectionCallback> task) {
            Intrinsics.j(task, "task");
            BaseRequestOptions requestOptions = ((BaseServerSearchSuggestion) CollectionsKt___CollectionsKt.g0(this.$filtered)).getRequestOptions();
            final long jRetrieveBucket = this.this$0.coreEngine.retrieveBucket(requestOptions.getCore(), this.$coreSearchResults, new TwoStepsBatchRequestCallbackWrapper(this.$filtered, this.this$0.searchResultFactory, this.$executor, this.this$0.engineExecutorService, task, this.$resultingFunction, requestOptions.getRequestContext()));
            final PlaceAutocompleteEngine placeAutocompleteEngine = this.this$0;
            task.addOnCancelledCallback(new AsyncOperationTaskImpl.OnCancelledCallback() { // from class: com.mapbox.search.autocomplete.h
                @Override // com.mapbox.search.base.task.AsyncOperationTaskImpl.OnCancelledCallback
                public final void onCancelled() {
                    PlaceAutocompleteEngine.AnonymousClass10.m2343invoke$lambda0(placeAutocompleteEngine, jRetrieveBucket);
                }
            });
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mapbox.search.autocomplete.a
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return PlaceAutocompleteEngine.m2336DEFAULT_EXECUTOR$lambda13(runnable);
            }
        });
        Intrinsics.i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor … executor\")\n            }");
        DEFAULT_EXECUTOR = executorServiceNewSingleThreadExecutor;
    }

    public /* synthetic */ PlaceAutocompleteEngine(SearchEngineInterface searchEngineInterface, SearchRequestContextProvider searchRequestContextProvider, SearchHistoryService searchHistoryService, SearchResultFactory searchResultFactory, ExecutorService executorService, ApiType apiType, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(searchEngineInterface, searchRequestContextProvider, (i7 & 4) != 0 ? SearchHistoryService.INSTANCE.getSTUB() : searchHistoryService, (i7 & 8) != 0 ? new SearchResultFactory(IndexableRecordResolver.INSTANCE.getEMPTY()) : searchResultFactory, (i7 & 16) != 0 ? DEFAULT_EXECUTOR : executorService, (i7 & 32) != 0 ? ApiType.SBS : apiType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: DEFAULT_EXECUTOR$lambda-13, reason: not valid java name */
    public static final Thread m2336DEFAULT_EXECUTOR$lambda13(Runnable runnable) {
        return new Thread(runnable, "AddressAutofill executor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: select$lambda-2, reason: not valid java name */
    public static final void m2337select$lambda2(BaseSearchSelectionCallback callback, String errorMsg) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(errorMsg, "$errorMsg");
        callback.onError(new Exception(errorMsg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: select$lambda-6, reason: not valid java name */
    public static final void m2338select$lambda6(BaseSearchMultipleSelectionCallback callback) {
        Intrinsics.j(callback, "$callback");
        callback.onError(new IllegalArgumentException("All provided suggestions must originate from the same search result!"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: select$lambda-9, reason: not valid java name */
    public static final void m2339select$lambda9(BaseSearchMultipleSelectionCallback callback, List filtered, BaseResponseInfo searchResponseInfo) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(filtered, "$filtered");
        Intrinsics.j(searchResponseInfo, "$searchResponseInfo");
        callback.onResult(filtered, kotlin.collections.f.k(), searchResponseInfo);
    }

    @NotNull
    public final AsyncOperationTask search(@NotNull String query, @NotNull SearchOptions options, @NotNull Executor executor, @NotNull BaseSearchSuggestionsCallback callback) {
        Intrinsics.j(query, "query");
        Intrinsics.j(options, "options");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        return makeRequest(callback, new AnonymousClass1(query, options, executor));
    }

    @NotNull
    public final AsyncOperationTask select(@NotNull BaseSearchSuggestion suggestion, @NotNull Executor executor, @NotNull final BaseSearchSelectionCallback callback) {
        Intrinsics.j(suggestion, "suggestion");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        if (suggestion instanceof BaseServerSearchSuggestion) {
            return makeRequest(callback, new C08431(suggestion, this, executor));
        }
        if (!(suggestion instanceof BaseGeocodingCompatSearchSuggestion) && !(suggestion instanceof BaseIndexableRecordSearchSuggestion)) {
            throw new NoWhenBranchMatchedException();
        }
        final String strS = Intrinsics.s("Unsupported in Autofill suggestion type: ", suggestion);
        new IllegalStateException(strS.toString(), null);
        LogKt.logw$default(strS.toString(), null, 2, null);
        executor.execute(new Runnable() { // from class: com.mapbox.search.autocomplete.d
            @Override // java.lang.Runnable
            public final void run() {
                PlaceAutocompleteEngine.m2337select$lambda2(callback, strS);
            }
        });
        return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
    }

    @NotNull
    public final AsyncOperationTask search(@NotNull ReverseGeoOptions options, @NotNull Executor executor, @NotNull BaseSearchCallback callback) {
        Intrinsics.j(options, "options");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        return makeRequest(callback, new AnonymousClass4(options, executor));
    }

    @Nullable
    public final Object search(@NotNull String str, @NotNull SearchOptions searchOptions, @NotNull Continuation<? super Expected<Exception, Pair<List<BaseSearchSuggestion>, BaseResponseInfo>>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        final AsyncOperationTask asyncOperationTaskSearch = search(str, searchOptions, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), new BaseSearchSuggestionsCallback() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$search$3$task$1
            @Override // com.mapbox.search.base.BaseSearchSuggestionsCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                p pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.b(ExpectedFactory.createError(e7)));
            }

            @Override // com.mapbox.search.base.BaseSearchSuggestionsCallback
            public void onSuggestions(@NotNull List<? extends BaseSearchSuggestion> suggestions, @NotNull BaseResponseInfo responseInfo) {
                Intrinsics.j(suggestions, "suggestions");
                Intrinsics.j(responseInfo, "responseInfo");
                p pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.b(ExpectedFactory.createValue(TuplesKt.a(suggestions, responseInfo))));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$search$3$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                asyncOperationTaskSearch.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    public PlaceAutocompleteEngine(@NotNull SearchEngineInterface coreEngine, @NotNull SearchRequestContextProvider requestContextProvider, @NotNull SearchHistoryService historyService, @NotNull SearchResultFactory searchResultFactory, @NotNull ExecutorService engineExecutorService, @NotNull ApiType apiType) {
        Intrinsics.j(coreEngine, "coreEngine");
        Intrinsics.j(requestContextProvider, "requestContextProvider");
        Intrinsics.j(historyService, "historyService");
        Intrinsics.j(searchResultFactory, "searchResultFactory");
        Intrinsics.j(engineExecutorService, "engineExecutorService");
        Intrinsics.j(apiType, "apiType");
        this.coreEngine = coreEngine;
        this.requestContextProvider = requestContextProvider;
        this.historyService = historyService;
        this.searchResultFactory = searchResultFactory;
        this.engineExecutorService = engineExecutorService;
        this.apiType = apiType;
    }

    @Nullable
    public final Object search(@NotNull ReverseGeoOptions reverseGeoOptions, @NotNull Continuation<? super Expected<Exception, Pair<List<BaseSearchResult>, BaseResponseInfo>>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        final AsyncOperationTask asyncOperationTaskSearch = search(reverseGeoOptions, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), new BaseSearchCallback() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$search$6$task$1
            @Override // com.mapbox.search.base.BaseSearchCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                p pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.b(ExpectedFactory.createError(e7)));
            }

            @Override // com.mapbox.search.base.BaseSearchCallback
            public void onResults(@NotNull List<? extends BaseSearchResult> results, @NotNull BaseResponseInfo responseInfo) {
                Intrinsics.j(results, "results");
                Intrinsics.j(responseInfo, "responseInfo");
                p pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.b(ExpectedFactory.createValue(TuplesKt.a(results, responseInfo))));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$search$6$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                asyncOperationTaskSearch.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @NotNull
    public final AsyncOperationTask select(@NotNull List<? extends BaseSearchSuggestion> suggestions, @NotNull Executor executor, @NotNull final BaseSearchMultipleSelectionCallback callback) {
        Intrinsics.j(suggestions, "suggestions");
        Intrinsics.j(executor, "executor");
        Intrinsics.j(callback, "callback");
        if (!suggestions.isEmpty()) {
            List<? extends BaseSearchSuggestion> list = suggestions;
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (hashSet.add(((BaseSearchSuggestion) obj).getRequestOptions())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() != 1) {
                executor.execute(new Runnable() { // from class: com.mapbox.search.autocomplete.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlaceAutocompleteEngine.m2338select$lambda6(callback);
                    }
                });
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            }
            LogKt.logd$default("batch select(" + suggestions + ") called", null, 2, null);
            final BaseResponseInfo baseResponseInfo = new BaseResponseInfo(((BaseSearchSuggestion) CollectionsKt___CollectionsKt.g0(suggestions)).getRequestOptions(), null, false);
            ArrayList arrayList2 = new ArrayList();
            for (BaseSearchSuggestion baseSearchSuggestion : list) {
                BaseServerSearchSuggestion baseServerSearchSuggestion = baseSearchSuggestion instanceof BaseServerSearchSuggestion ? (BaseServerSearchSuggestion) baseSearchSuggestion : null;
                if (baseServerSearchSuggestion != null) {
                    arrayList2.add(baseServerSearchSuggestion);
                }
            }
            final ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (((BaseServerSearchSuggestion) obj2).isBatchResolveSupported()) {
                    arrayList3.add(obj2);
                }
            }
            if (arrayList3.isEmpty()) {
                executor.execute(new Runnable() { // from class: com.mapbox.search.autocomplete.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlaceAutocompleteEngine.m2339select$lambda9(callback, arrayList3, baseResponseInfo);
                    }
                });
                return AsyncOperationTaskImpl.INSTANCE.getCOMPLETED();
            }
            LogKt.logd$default("Batch retrieve. " + suggestions.size() + " requested, " + arrayList3.size() + " took for processing", null, 2, null);
            ArrayList arrayList4 = new ArrayList(kotlin.collections.g.v(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(BaseRawSearchResultKt.mapToCore(((BaseServerSearchSuggestion) it.next()).getRawSearchResult()));
            }
            return makeRequest(callback, new AnonymousClass10(arrayList3, this, arrayList4, executor, new Function1<List<? extends BaseSearchResult>, List<? extends BaseSearchResult>>() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$select$resultingFunction$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final List<BaseSearchResult> invoke(@NotNull List<? extends BaseSearchResult> remoteResults) {
                    Intrinsics.j(remoteResults, "remoteResults");
                    boolean z6 = remoteResults.size() == arrayList3.size();
                    List<BaseServerSearchSuggestion> list2 = arrayList3;
                    if (!z6) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Not all items have been resolved. To resolve: ");
                        List<BaseServerSearchSuggestion> list3 = list2;
                        ArrayList arrayList5 = new ArrayList(kotlin.collections.g.v(list3, 10));
                        for (BaseServerSearchSuggestion baseServerSearchSuggestion2 : list3) {
                            arrayList5.add(TuplesKt.a(baseServerSearchSuggestion2.getId(), baseServerSearchSuggestion2.getType()));
                        }
                        sb.append(arrayList5);
                        sb.append(", actual: ");
                        List<? extends BaseSearchResult> list4 = remoteResults;
                        ArrayList arrayList6 = new ArrayList(kotlin.collections.g.v(list4, 10));
                        for (BaseSearchResult baseSearchResult : list4) {
                            arrayList6.add(TuplesKt.a(baseSearchResult.getId(), baseSearchResult.getTypes()));
                        }
                        sb.append(arrayList6);
                        LogKt.logw$default(sb.toString().toString(), null, 2, null);
                    }
                    return remoteResults;
                }
            }));
        }
        throw new IllegalArgumentException("No suggestions were provided! Please, provide at least 1 suggestion.".toString());
    }

    @Nullable
    public final Object select(@NotNull BaseSearchSuggestion baseSearchSuggestion, @NotNull Continuation<? super Expected<Exception, SearchSelectionResponse>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        final AsyncOperationTask asyncOperationTaskSelect = select(baseSearchSuggestion, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), new BaseSearchSelectionCallback() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$select$5$task$1
            @Override // com.mapbox.search.base.BaseSearchSuggestionsCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                p pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.b(ExpectedFactory.createError(e7)));
            }

            @Override // com.mapbox.search.base.BaseSearchSelectionCallback
            public void onResult(@NotNull BaseSearchSuggestion suggestion, @NotNull BaseSearchResult result, @NotNull BaseResponseInfo responseInfo) {
                Intrinsics.j(suggestion, "suggestion");
                Intrinsics.j(result, "result");
                Intrinsics.j(responseInfo, "responseInfo");
                p pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.b(ExpectedFactory.createValue(new PlaceAutocompleteEngine.SearchSelectionResponse.Result(suggestion, result, responseInfo))));
            }

            @Override // com.mapbox.search.base.BaseSearchSelectionCallback
            public void onResults(@NotNull BaseSearchSuggestion suggestion, @NotNull List<? extends BaseSearchResult> results, @NotNull BaseResponseInfo responseInfo) {
                Intrinsics.j(suggestion, "suggestion");
                Intrinsics.j(results, "results");
                Intrinsics.j(responseInfo, "responseInfo");
                p pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.b(ExpectedFactory.createValue(new PlaceAutocompleteEngine.SearchSelectionResponse.Results(suggestion, results, responseInfo))));
            }

            @Override // com.mapbox.search.base.BaseSearchSuggestionsCallback
            public void onSuggestions(@NotNull List<? extends BaseSearchSuggestion> suggestions, @NotNull BaseResponseInfo responseInfo) {
                Intrinsics.j(suggestions, "suggestions");
                Intrinsics.j(responseInfo, "responseInfo");
                p pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.b(ExpectedFactory.createValue(new PlaceAutocompleteEngine.SearchSelectionResponse.Suggestions(suggestions, responseInfo))));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$select$5$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                asyncOperationTaskSelect.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    @Nullable
    public final Object select(@NotNull List<? extends BaseSearchSuggestion> list, @NotNull Continuation<? super Expected<Exception, Triple<List<BaseSearchSuggestion>, List<BaseSearchResult>, BaseResponseInfo>>> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        final AsyncOperationTask asyncOperationTaskSelect = select(list, SearchSdkMainThreadWorker.INSTANCE.getMainExecutor(), new BaseSearchMultipleSelectionCallback() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$select$12$task$1
            @Override // com.mapbox.search.base.BaseSearchMultipleSelectionCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                p pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.b(ExpectedFactory.createError(e7)));
            }

            @Override // com.mapbox.search.base.BaseSearchMultipleSelectionCallback
            public void onResult(@NotNull List<? extends BaseSearchSuggestion> suggestions, @NotNull List<? extends BaseSearchResult> results, @NotNull BaseResponseInfo responseInfo) {
                Intrinsics.j(suggestions, "suggestions");
                Intrinsics.j(results, "results");
                Intrinsics.j(responseInfo, "responseInfo");
                p pVar = qVar;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.b(ExpectedFactory.createValue(new Triple(suggestions, results, responseInfo))));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.search.autocomplete.PlaceAutocompleteEngine$select$12$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                asyncOperationTaskSelect.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }
}
