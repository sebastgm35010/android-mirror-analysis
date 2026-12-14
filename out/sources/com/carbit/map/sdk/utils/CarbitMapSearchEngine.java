package com.carbit.map.sdk.utils;

import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.http.data.ApiResponse;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.entity.Feature;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.entity.SearchRetrieveResponse;
import com.carbit.map.sdk.entity.SearchSuggestItem;
import com.carbit.map.sdk.entity.SuggestResponse;
import com.carbit.map.sdk.service.SearchServiceKt;
import com.google.android.gms.actions.SearchIntents;
import com.mapbox.api.geocoding.v5.MapboxGeocoding;
import com.mapbox.api.geocoding.v5.models.CarmenFeature;
import com.mapbox.api.geocoding.v5.models.GeocodingResponse;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import com.mapbox.search.ResponseInfo;
import com.mapbox.search.ReverseGeoOptions;
import com.mapbox.search.SearchCallback;
import com.mapbox.search.SearchEngine;
import com.mapbox.search.SearchEngineSettings;
import com.mapbox.search.SearchMultipleSelectionCallback;
import com.mapbox.search.SearchOptions;
import com.mapbox.search.SearchSuggestionsCallback;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.common.Language;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.search.result.SearchResult;
import com.mapbox.search.result.SearchSuggestion;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u0011J^\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u001a\u0010\u0010\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u000b0\u00162\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0007JT\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00042\u001a\u0010\u0010\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u000b0\u00162\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u001bJT\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\u001a\u0010\u0010\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u000b0\u00162\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u001bJB\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00162\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b0\u0016JR\u0010 \u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001b2\u001a\u0010\u0010\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u000b0\u00162\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016JJ\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00042\u001a\u0010\u0010\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u000b0\u00162\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016J*\u0010$\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u001a\u0010\u0010\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b0\u0011JJ\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00042\u001a\u0010\u0010\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u000b0\u00162\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/carbit/map/sdk/utils/CarbitMapSearchEngine;", "", "()V", "TAG", "", "asyncOperationTask", "Lcom/mapbox/search/common/AsyncOperationTask;", "searchEngine", "Lcom/mapbox/search/SearchEngine;", "session_token", SearchIntents.EXTRA_QUERY, "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "timestamp", "", "onResponse", "Lkotlin/Function2;", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "key", "autocomplete", "", "Lkotlin/Function1;", "", "error", "Lcom/carbit/http/data/ApiResponse;", MapboxMap.QFE_LIMIT, "", "queryForCategory", "category", "queryForKey", "queryForPoint", "queryForSuggest", "Lcom/carbit/map/sdk/entity/SearchSuggestItem;", "queryForward", "q", "queryName", "queryRetrieveSuggest", "mapbox_id", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CarbitMapSearchEngine {

    @NotNull
    public static final CarbitMapSearchEngine INSTANCE = new CarbitMapSearchEngine();

    @NotNull
    private static final String TAG = "CarbitMapSearchEngine";

    @Nullable
    private static AsyncOperationTask asyncOperationTask;

    @NotNull
    private static SearchEngine searchEngine;

    @NotNull
    private static final String session_token;

    static {
        String string = UUID.randomUUID().toString();
        Intrinsics.i(string, "randomUUID().toString()");
        session_token = string;
        searchEngine = SearchEngine.INSTANCE.createSearchEngine(new SearchEngineSettings(CarbitMapSDK.INSTANCE.getMapboxAccessToken(), null, null, null, null, 30, null));
    }

    private CarbitMapSearchEngine() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void query$default(CarbitMapSearchEngine carbitMapSearchEngine, String str, boolean z6, Function1 function1, Function1 function2, int i7, int i8, Object obj) {
        if ((i8 & 8) != 0) {
            function2 = null;
        }
        Function1 function3 = function2;
        if ((i8 & 16) != 0) {
            i7 = 10;
        }
        carbitMapSearchEngine.query(str, z6, function1, function3, i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void queryForCategory$default(CarbitMapSearchEngine carbitMapSearchEngine, String str, Function1 function1, Function1 function2, int i7, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            function2 = null;
        }
        if ((i8 & 8) != 0) {
            i7 = 10;
        }
        carbitMapSearchEngine.queryForCategory(str, function1, function2, i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void queryForKey$default(CarbitMapSearchEngine carbitMapSearchEngine, String str, Function1 function1, Function1 function2, int i7, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            function2 = null;
        }
        if ((i8 & 8) != 0) {
            i7 = 10;
        }
        carbitMapSearchEngine.queryForKey(str, function1, function2, i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void queryForPoint$default(CarbitMapSearchEngine carbitMapSearchEngine, Point point, Function1 function1, Function1 function2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        carbitMapSearchEngine.queryForPoint(point, function1, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void queryForSuggest$default(CarbitMapSearchEngine carbitMapSearchEngine, String str, int i7, Function1 function1, Function1 function2, int i8, Object obj) {
        if ((i8 & 8) != 0) {
            function2 = null;
        }
        carbitMapSearchEngine.queryForSuggest(str, i7, function1, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void queryForward$default(CarbitMapSearchEngine carbitMapSearchEngine, String str, Function1 function1, Function1 function2, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            function2 = null;
        }
        carbitMapSearchEngine.queryForward(str, function1, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void queryRetrieveSuggest$default(CarbitMapSearchEngine carbitMapSearchEngine, String str, Function1 function1, Function1 function2, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            function2 = null;
        }
        carbitMapSearchEngine.queryRetrieveSuggest(str, function1, function2);
    }

    @Deprecated(message = "关键词使用queryForKey，分类搜索使用queryForCate")
    public final void query(@NotNull String key, boolean autocomplete, @NotNull final Function1<? super List<SearchResultItem>, Unit> onResponse, @Nullable final Function1<? super ApiResponse<Object>, Unit> error, int limit) {
        Intrinsics.j(key, "key");
        Intrinsics.j(onResponse, "onResponse");
        if (TextUtils.isEmpty(key)) {
            L.w(TAG, "query key word is null");
            return;
        }
        MapboxGeocoding.Builder builderBaseUrl = MapboxGeocoding.builder().baseUrl("https://api.mapbox.com");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        MapboxGeocoding.Builder builderLimit = builderBaseUrl.accessToken(carbitMapSDK.getMapboxAccessToken()).query(key).limit(limit);
        Point locationPoint = carbitMapSDK.getLocationPoint();
        Intrinsics.g(locationPoint);
        MapboxGeocoding mapboxGeocodingBuild = builderLimit.proximity(locationPoint).languages(Utils.getApp().getResources().getConfiguration().locale).autocomplete(Boolean.valueOf(autocomplete)).build();
        L.d(TAG, SearchIntents.EXTRA_QUERY);
        mapboxGeocodingBuild.enqueueCall(new Callback<GeocodingResponse>() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine.query.1
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<GeocodingResponse> call, @NotNull Throwable t6) {
                Intrinsics.j(call, "call");
                Intrinsics.j(t6, "t");
                Function1<ApiResponse<Object>, Unit> function1 = error;
                if (function1 == null) {
                    return;
                }
                function1.invoke(new ApiResponse(-1, t6.toString()));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<GeocodingResponse> call, @NotNull Response<GeocodingResponse> response) {
                List<CarmenFeature> listFeatures;
                Intrinsics.j(call, "call");
                Intrinsics.j(response, "response");
                GeocodingResponse geocodingResponseBody = response.body();
                Function1<List<SearchResultItem>, Unit> function1 = onResponse;
                ArrayList arrayList = null;
                if (geocodingResponseBody != null && (listFeatures = geocodingResponseBody.features()) != null) {
                    List<CarmenFeature> list = listFeatures;
                    arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                    int i7 = 0;
                    for (Object obj : list) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            kotlin.collections.f.u();
                        }
                        CarmenFeature it = (CarmenFeature) obj;
                        Intrinsics.i(it, "it");
                        SearchResultItem searchResultItem = new SearchResultItem(it);
                        searchResultItem.setIndex(i7);
                        arrayList.add(searchResultItem);
                        i7 = i8;
                    }
                }
                function1.invoke(arrayList);
            }
        });
    }

    public final void queryForCategory(@NotNull String category, @NotNull final Function1<? super List<SearchResultItem>, Unit> onResponse, @Nullable final Function1<? super ApiResponse<Object>, Unit> error, int limit) {
        Intrinsics.j(category, "category");
        Intrinsics.j(onResponse, "onResponse");
        HashMap<String, String> map = new HashMap<>();
        map.put(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM, CarbitMapSDK.INSTANCE.getMapboxAccessToken());
        map.put(bc.N, Utils.getApp().getResources().getConfiguration().locale.getLanguage());
        StringBuilder sb = new StringBuilder();
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        Point location = mapSettingUtil.getLocation();
        sb.append(location == null ? null : Double.valueOf(location.longitude()));
        sb.append(SearchAddress.SEPARATOR);
        Point location2 = mapSettingUtil.getLocation();
        sb.append(location2 != null ? Double.valueOf(location2.latitude()) : null);
        map.put("proximity", sb.toString());
        map.put(MapboxMap.QFE_LIMIT, String.valueOf(limit));
        L.d(TAG, Intrinsics.s("queryForCategory data ", map));
        SearchServiceKt.createSearchSuggestService().searchCategory(category, map).enqueue(new Callback<SearchRetrieveResponse>() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine.queryForCategory.1
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<SearchRetrieveResponse> call, @NotNull Throwable t6) {
                Intrinsics.j(call, "call");
                Intrinsics.j(t6, "t");
                L.d(CarbitMapSearchEngine.TAG, Intrinsics.s("queryForSuggest error: ", t6.getMessage()));
                Function1<ApiResponse<Object>, Unit> function1 = error;
                if (function1 == null) {
                    return;
                }
                function1.invoke(new ApiResponse(-1, t6.toString()));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<SearchRetrieveResponse> call, @NotNull Response<SearchRetrieveResponse> response) {
                List<Feature> features;
                Intrinsics.j(call, "call");
                Intrinsics.j(response, "response");
                L.d(CarbitMapSearchEngine.TAG, Intrinsics.s("queryForCategory response: ", response.body()));
                SearchRetrieveResponse searchRetrieveResponseBody = response.body();
                if (searchRetrieveResponseBody == null || (features = searchRetrieveResponseBody.getFeatures()) == null) {
                    return;
                }
                Function1<List<SearchResultItem>, Unit> function1 = onResponse;
                List<Feature> list = features;
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                int i7 = 0;
                for (Object obj : list) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        kotlin.collections.f.u();
                    }
                    SearchResultItem searchResultItem = new SearchResultItem((Feature) obj);
                    searchResultItem.setIndex(i7);
                    arrayList.add(searchResultItem);
                    i7 = i8;
                }
                function1.invoke(arrayList);
            }
        });
    }

    public final void queryForKey(@NotNull String key, @NotNull final Function1<? super List<SearchResultItem>, Unit> onResponse, @Nullable final Function1<? super ApiResponse<Object>, Unit> error, int limit) {
        Intrinsics.j(key, "key");
        Intrinsics.j(onResponse, "onResponse");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.isSearchBox()) {
            L.d(TAG, Intrinsics.s("queryForKeyOther: ", key));
            Function5<String, Double, Double, Function1<? super List<SearchResultItem>, Unit>, Function1<? super String, Unit>, Unit> searchResultByKeyCallback = carbitMapSDK.getSearchResultByKeyCallback();
            Intrinsics.g(searchResultByKeyCallback);
            MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
            Point location = mapSettingUtil.getLocation();
            Double dValueOf = location == null ? null : Double.valueOf(location.latitude());
            Point location2 = mapSettingUtil.getLocation();
            searchResultByKeyCallback.k(key, dValueOf, location2 == null ? null : Double.valueOf(location2.longitude()), onResponse, new Function1<String, Unit>() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine.queryForKey.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@Nullable String str) {
                    Function1<ApiResponse<Object>, Unit> function1;
                    if (str == null || (function1 = error) == null) {
                        return;
                    }
                    function1.invoke(new ApiResponse(-1, str));
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("queryForKey: ");
        sb.append(key);
        sb.append("   langues: ");
        String language = Utils.getApp().getResources().getConfiguration().locale.getLanguage();
        Intrinsics.i(language, "getApp().resources.configuration.locale.language");
        sb.append(kotlin.collections.e.e(new Language(language)));
        sb.append("   location: ");
        MapSettingUtil mapSettingUtil2 = MapSettingUtil.INSTANCE;
        sb.append(mapSettingUtil2.getLocation());
        L.d(TAG, sb.toString());
        AsyncOperationTask asyncOperationTask2 = asyncOperationTask;
        if (asyncOperationTask2 != null) {
            asyncOperationTask2.cancel();
        }
        SearchEngine searchEngine2 = searchEngine;
        String language2 = Utils.getApp().getResources().getConfiguration().locale.getLanguage();
        Intrinsics.i(language2, "getApp().resources.configuration.locale.language");
        asyncOperationTask = searchEngine2.search(key, new SearchOptions(mapSettingUtil2.getLocation(), null, null, null, kotlin.collections.e.e(new Language(language2)), Integer.valueOf(limit), null, null, null, null, null, null, false, null, 16334, null), new SearchSuggestionsCallback() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine.queryForKey.2
            @Override // com.mapbox.search.SearchSuggestionsCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                Function1<ApiResponse<Object>, Unit> function1 = error;
                if (function1 == null) {
                    return;
                }
                function1.invoke(new ApiResponse(-1, e7.toString()));
            }

            @Override // com.mapbox.search.SearchSuggestionsCallback
            public void onSuggestions(@NotNull List<SearchSuggestion> suggestions, @NotNull ResponseInfo responseInfo) {
                Intrinsics.j(suggestions, "suggestions");
                Intrinsics.j(responseInfo, "responseInfo");
                if (suggestions.isEmpty()) {
                    onResponse.invoke(null);
                    return;
                }
                SearchEngine searchEngine3 = CarbitMapSearchEngine.searchEngine;
                final Function1<ApiResponse<Object>, Unit> function1 = error;
                final Function1<List<SearchResultItem>, Unit> function2 = onResponse;
                CarbitMapSearchEngine.asyncOperationTask = searchEngine3.select(suggestions, new SearchMultipleSelectionCallback() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine$queryForKey$2$onSuggestions$1
                    @Override // com.mapbox.search.SearchMultipleSelectionCallback
                    public void onError(@NotNull Exception e7) {
                        Intrinsics.j(e7, "e");
                        Function1<ApiResponse<Object>, Unit> function3 = function1;
                        if (function3 == null) {
                            return;
                        }
                        function3.invoke(new ApiResponse(-1, e7.toString()));
                    }

                    @Override // com.mapbox.search.SearchMultipleSelectionCallback
                    public void onResult(@NotNull List<SearchSuggestion> suggestions2, @NotNull List<SearchResult> results, @NotNull ResponseInfo responseInfo2) {
                        Intrinsics.j(suggestions2, "suggestions");
                        Intrinsics.j(results, "results");
                        Intrinsics.j(responseInfo2, "responseInfo");
                        Function1<List<SearchResultItem>, Unit> function3 = function2;
                        List<SearchResult> list = results;
                        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                        int i7 = 0;
                        for (Object obj : list) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                kotlin.collections.f.u();
                            }
                            SearchResultItem searchResultItem = new SearchResultItem((SearchResult) obj);
                            searchResultItem.setIndex(i7);
                            arrayList.add(searchResultItem);
                            i7 = i8;
                        }
                        function3.invoke(arrayList);
                    }
                });
            }
        });
    }

    public final void queryForPoint(@NotNull Point point, @Nullable final Function1<? super ApiResponse<Object>, Unit> error, @NotNull final Function1<? super SearchResultItem, Unit> onResponse) {
        Intrinsics.j(point, "point");
        Intrinsics.j(onResponse, "onResponse");
        ReverseGeoOptions reverseGeoOptions = new ReverseGeoOptions(point, null, null, 1, null, null, 54, null);
        L.d(TAG, Intrinsics.s("queryForPoint1 point ", point));
        AsyncOperationTask asyncOperationTask2 = asyncOperationTask;
        if (asyncOperationTask2 != null) {
            asyncOperationTask2.cancel();
        }
        asyncOperationTask = searchEngine.search(reverseGeoOptions, new SearchCallback() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine.queryForPoint.1
            @Override // com.mapbox.search.SearchCallback
            public void onError(@NotNull Exception e7) {
                Intrinsics.j(e7, "e");
                Function1<ApiResponse<Object>, Unit> function1 = error;
                if (function1 == null) {
                    return;
                }
                function1.invoke(new ApiResponse(-1, e7.toString()));
            }

            @Override // com.mapbox.search.SearchCallback
            public void onResults(@NotNull List<SearchResult> results, @NotNull ResponseInfo responseInfo) {
                Intrinsics.j(results, "results");
                Intrinsics.j(responseInfo, "responseInfo");
                if (!results.isEmpty()) {
                    onResponse.invoke(new SearchResultItem((SearchResult) CollectionsKt___CollectionsKt.g0(results)));
                    return;
                }
                Function1<ApiResponse<Object>, Unit> function1 = error;
                if (function1 == null) {
                    return;
                }
                function1.invoke(new ApiResponse(-1, null));
            }
        });
    }

    public final void queryForSuggest(@NotNull String key, int limit, @NotNull final Function1<? super List<SearchSuggestItem>, Unit> onResponse, @Nullable final Function1<? super ApiResponse<Object>, Unit> error) {
        Intrinsics.j(key, "key");
        Intrinsics.j(onResponse, "onResponse");
        HashMap<String, String> map = new HashMap<>();
        map.put(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM, CarbitMapSDK.INSTANCE.getMapboxAccessToken());
        map.put("q", key);
        map.put(MapboxMap.QFE_LIMIT, String.valueOf(limit));
        map.put(bc.N, Utils.getApp().getResources().getConfiguration().locale.getLanguage());
        StringBuilder sb = new StringBuilder();
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        Point location = mapSettingUtil.getLocation();
        sb.append(location == null ? null : Double.valueOf(location.longitude()));
        sb.append(SearchAddress.SEPARATOR);
        Point location2 = mapSettingUtil.getLocation();
        sb.append(location2 != null ? Double.valueOf(location2.latitude()) : null);
        map.put("proximity", sb.toString());
        map.put("session_token", session_token);
        L.d(TAG, Intrinsics.s("data2:", map));
        SearchServiceKt.createSearchSuggestService().searchSuggest(map).enqueue(new Callback<SuggestResponse>() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine.queryForSuggest.1
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<SuggestResponse> call, @NotNull Throwable t6) {
                Intrinsics.j(call, "call");
                Intrinsics.j(t6, "t");
                L.d(CarbitMapSearchEngine.TAG, Intrinsics.s("queryForSuggest error: ", t6.getMessage()));
                Function1<ApiResponse<Object>, Unit> function1 = error;
                if (function1 == null) {
                    return;
                }
                function1.invoke(new ApiResponse(-1, t6.toString()));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<SuggestResponse> call, @NotNull Response<SuggestResponse> response) {
                List<SuggestResponse.Suggestion> suggestions;
                Intrinsics.j(call, "call");
                Intrinsics.j(response, "response");
                L.v(CarbitMapSearchEngine.TAG, Intrinsics.s("queryForSuggest response: ", response.body()));
                SuggestResponse suggestResponseBody = response.body();
                if (suggestResponseBody == null || (suggestions = suggestResponseBody.getSuggestions()) == null) {
                    return;
                }
                Function1<List<SearchSuggestItem>, Unit> function1 = onResponse;
                List<SuggestResponse.Suggestion> list = suggestions;
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                int i7 = 0;
                for (Object obj : list) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        kotlin.collections.f.u();
                    }
                    SearchSuggestItem searchSuggestItem = new SearchSuggestItem((SuggestResponse.Suggestion) obj);
                    searchSuggestItem.setIndex(i7);
                    arrayList.add(searchSuggestItem);
                    i7 = i8;
                }
                function1.invoke(arrayList);
            }
        });
    }

    public final void queryForward(@NotNull String q6, @NotNull final Function1<? super List<SearchResultItem>, Unit> onResponse, @Nullable final Function1<? super ApiResponse<Object>, Unit> error) {
        Intrinsics.j(q6, "q");
        Intrinsics.j(onResponse, "onResponse");
        HashMap<String, String> map = new HashMap<>();
        map.put(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM, CarbitMapSDK.INSTANCE.getMapboxAccessToken());
        map.put(bc.N, Utils.getApp().getResources().getConfiguration().locale.getLanguage());
        map.put("q", q6);
        StringBuilder sb = new StringBuilder();
        MapSettingUtil mapSettingUtil = MapSettingUtil.INSTANCE;
        Point location = mapSettingUtil.getLocation();
        sb.append(location == null ? null : Double.valueOf(location.longitude()));
        sb.append(SearchAddress.SEPARATOR);
        Point location2 = mapSettingUtil.getLocation();
        sb.append(location2 != null ? Double.valueOf(location2.latitude()) : null);
        map.put("proximity", sb.toString());
        map.put(MapboxMap.QFE_LIMIT, "10");
        L.d(TAG, "queryForward q: " + q6 + " data " + map);
        SearchServiceKt.createSearchSuggestService().searchForward(map).enqueue(new Callback<SearchRetrieveResponse>() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine.queryForward.1
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<SearchRetrieveResponse> call, @NotNull Throwable t6) {
                Intrinsics.j(call, "call");
                Intrinsics.j(t6, "t");
                L.d(CarbitMapSearchEngine.TAG, Intrinsics.s("queryForSuggest error: ", t6.getMessage()));
                Function1<ApiResponse<Object>, Unit> function1 = error;
                if (function1 == null) {
                    return;
                }
                function1.invoke(new ApiResponse(-1, t6.toString()));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<SearchRetrieveResponse> call, @NotNull Response<SearchRetrieveResponse> response) {
                List<Feature> features;
                Intrinsics.j(call, "call");
                Intrinsics.j(response, "response");
                SearchRetrieveResponse searchRetrieveResponseBody = response.body();
                if (searchRetrieveResponseBody == null || (features = searchRetrieveResponseBody.getFeatures()) == null) {
                    return;
                }
                Function1<List<SearchResultItem>, Unit> function1 = onResponse;
                List<Feature> list = features;
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                int i7 = 0;
                for (Object obj : list) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        kotlin.collections.f.u();
                    }
                    SearchResultItem searchResultItem = new SearchResultItem((Feature) obj);
                    searchResultItem.setIndex(i7);
                    arrayList.add(searchResultItem);
                    i7 = i8;
                }
                function1.invoke(arrayList);
            }
        });
    }

    public final void queryName(@NotNull Point point, @NotNull final Function2<? super SearchResultItem, ? super Integer, Unit> onResponse) {
        Intrinsics.j(point, "point");
        Intrinsics.j(onResponse, "onResponse");
        MapboxGeocoding mapboxGeocodingBuild = MapboxGeocoding.builder().baseUrl("https://api.mapbox.com").accessToken(CarbitMapSDK.INSTANCE.getMapboxAccessToken()).query(point).languages(Utils.getApp().getResources().getConfiguration().locale).build();
        L.d(TAG, Intrinsics.s("queryName:", point));
        mapboxGeocodingBuild.enqueueCall(new Callback<GeocodingResponse>() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine.queryName.1
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<GeocodingResponse> call, @NotNull Throwable t6) {
                Intrinsics.j(call, "call");
                Intrinsics.j(t6, "t");
                L.w(CarbitMapSearchEngine.TAG, "queryName geocoding error");
                onResponse.invoke(null, -1);
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<GeocodingResponse> call, @NotNull Response<GeocodingResponse> response) {
                Intrinsics.j(call, "call");
                Intrinsics.j(response, "response");
                GeocodingResponse geocodingResponseBody = response.body();
                List<CarmenFeature> listFeatures = geocodingResponseBody == null ? null : geocodingResponseBody.features();
                if (listFeatures == null || listFeatures.isEmpty()) {
                    L.w(CarbitMapSearchEngine.TAG, "queryName featureList is empty");
                    onResponse.invoke(null, 0);
                    return;
                }
                CarmenFeature carmenFeature = (CarmenFeature) CollectionsKt___CollectionsKt.g0(listFeatures);
                if (carmenFeature != null) {
                    onResponse.invoke(new SearchResultItem(carmenFeature), 1);
                } else {
                    onResponse.invoke(null, 0);
                    L.w(CarbitMapSearchEngine.TAG, "queryName geocoding empty");
                }
            }
        });
    }

    public final void queryRetrieveSuggest(@NotNull String mapbox_id, @NotNull final Function1<? super List<SearchResultItem>, Unit> onResponse, @Nullable Function1<? super ApiResponse<Object>, Unit> error) {
        Intrinsics.j(mapbox_id, "mapbox_id");
        Intrinsics.j(onResponse, "onResponse");
        HashMap<String, String> map = new HashMap<>();
        map.put(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM, CarbitMapSDK.INSTANCE.getMapboxAccessToken());
        map.put(bc.N, Utils.getApp().getResources().getConfiguration().locale.getLanguage());
        map.put("session_token", session_token);
        L.d(TAG, Intrinsics.s("queryRetrieveSuggest data ", map));
        SearchServiceKt.createSearchSuggestService().searchRetrieve(mapbox_id, map).enqueue(new Callback<SearchRetrieveResponse>() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine.queryRetrieveSuggest.1
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<SearchRetrieveResponse> call, @NotNull Throwable t6) {
                Intrinsics.j(call, "call");
                Intrinsics.j(t6, "t");
                L.d(CarbitMapSearchEngine.TAG, Intrinsics.s("queryForSuggest error: ", t6.getMessage()));
                onResponse.invoke(null);
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<SearchRetrieveResponse> call, @NotNull Response<SearchRetrieveResponse> response) {
                List<Feature> features;
                Intrinsics.j(call, "call");
                Intrinsics.j(response, "response");
                SearchRetrieveResponse searchRetrieveResponseBody = response.body();
                if (searchRetrieveResponseBody == null || (features = searchRetrieveResponseBody.getFeatures()) == null) {
                    return;
                }
                Function1<List<SearchResultItem>, Unit> function1 = onResponse;
                List<Feature> list = features;
                ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
                int i7 = 0;
                for (Object obj : list) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        kotlin.collections.f.u();
                    }
                    SearchResultItem searchResultItem = new SearchResultItem((Feature) obj);
                    searchResultItem.setIndex(i7);
                    arrayList.add(searchResultItem);
                    i7 = i8;
                }
                function1.invoke(arrayList);
            }
        });
    }

    public static /* synthetic */ void query$default(CarbitMapSearchEngine carbitMapSearchEngine, Point point, long j7, Function2 function2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j7 = new Date().getTime();
        }
        carbitMapSearchEngine.query(point, j7, function2);
    }

    public final void query(@NotNull Point point, final long timestamp, @NotNull final Function2<? super SearchResultItem, ? super Long, Unit> onResponse) {
        Intrinsics.j(point, "point");
        Intrinsics.j(onResponse, "onResponse");
        MapboxGeocoding mapboxGeocodingBuild = MapboxGeocoding.builder().baseUrl("https://api.mapbox.com").accessToken(CarbitMapSDK.INSTANCE.getMapboxAccessToken()).query(point).languages(Utils.getApp().getResources().getConfiguration().locale).build();
        L.d(TAG, Intrinsics.s("query1:", point));
        mapboxGeocodingBuild.enqueueCall(new Callback<GeocodingResponse>() { // from class: com.carbit.map.sdk.utils.CarbitMapSearchEngine.query.2
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<GeocodingResponse> call, @NotNull Throwable t6) {
                Intrinsics.j(call, "call");
                Intrinsics.j(t6, "t");
                L.w(CarbitMapSearchEngine.TAG, "geocoding error");
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<GeocodingResponse> call, @NotNull Response<GeocodingResponse> response) {
                Intrinsics.j(call, "call");
                Intrinsics.j(response, "response");
                GeocodingResponse geocodingResponseBody = response.body();
                List<CarmenFeature> listFeatures = geocodingResponseBody == null ? null : geocodingResponseBody.features();
                if (listFeatures == null || listFeatures.isEmpty()) {
                    L.w(CarbitMapSearchEngine.TAG, "featureList is empty");
                    return;
                }
                CarmenFeature carmenFeature = (CarmenFeature) CollectionsKt___CollectionsKt.g0(listFeatures);
                if (carmenFeature == null) {
                    L.w(CarbitMapSearchEngine.TAG, "geocoding empty");
                } else {
                    onResponse.invoke(new SearchResultItem(carmenFeature), Long.valueOf(timestamp));
                }
            }
        });
    }
}
