package com.mapbox.search.ui.adapter.engines;

import android.content.Context;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.geojson.Point;
import com.mapbox.search.ResponseInfo;
import com.mapbox.search.base.utils.extension.LocationEngineKt;
import com.mapbox.search.base.utils.extension.PointKt;
import com.mapbox.search.common.AsyncOperationTask;
import com.mapbox.search.offline.OfflineResponseInfo;
import com.mapbox.search.offline.OfflineSearchResult;
import com.mapbox.search.record.HistoryRecord;
import com.mapbox.search.result.SearchResult;
import com.mapbox.search.result.SearchSuggestion;
import com.mapbox.search.result.SearchSuggestionType;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.extenstion.ContextKt;
import com.mapbox.search.ui.view.SearchResultAdapterItem;
import com.mapbox.search.ui.view.UiError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u0010J&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130\nJ\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ6\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\n2\u0006\u0010\f\u001a\u00020\u001b2\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u001e0\u001dJ6\u0010\u001f\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020 0\n2\u0006\u0010\f\u001a\u00020\r2\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u001e0\u001dJ\"\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\n2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mapbox/search/ui/adapter/engines/SearchResultsItemsCreator;", "", "context", "Landroid/content/Context;", "searchEntityPresentation", "Lcom/mapbox/search/ui/adapter/engines/SearchEntityPresentation;", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "(Landroid/content/Context;Lcom/mapbox/search/ui/adapter/engines/SearchEntityPresentation;Lcom/mapbox/android/core/location/LocationEngine;)V", "createForEmptySearchResults", "", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "responseInfo", "Lcom/mapbox/search/ResponseInfo;", "createForError", "uiError", "Lcom/mapbox/search/ui/view/UiError;", "createForHistory", "historyItems", "Lkotlin/Pair;", "Lcom/mapbox/search/record/HistoryRecord;", "", "createForLoading", "createForOfflineSearchResults", "Lcom/mapbox/search/common/AsyncOperationTask;", "results", "Lcom/mapbox/search/offline/OfflineSearchResult;", "Lcom/mapbox/search/offline/OfflineResponseInfo;", "callback", "Lkotlin/Function1;", "", "createForSearchResults", "Lcom/mapbox/search/result/SearchResult;", "createForSearchSuggestions", "suggestions", "Lcom/mapbox/search/result/SearchSuggestion;", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchResultsItemsCreator {

    @NotNull
    private final Context context;

    @NotNull
    private final LocationEngine locationEngine;

    @NotNull
    private final SearchEntityPresentation searchEntityPresentation;

    public SearchResultsItemsCreator(@NotNull Context context, @NotNull SearchEntityPresentation searchEntityPresentation, @NotNull LocationEngine locationEngine) {
        Intrinsics.j(context, "context");
        Intrinsics.j(searchEntityPresentation, "searchEntityPresentation");
        Intrinsics.j(locationEngine, "locationEngine");
        this.context = context;
        this.searchEntityPresentation = searchEntityPresentation;
        this.locationEngine = locationEngine;
    }

    private final List<SearchResultAdapterItem> createForEmptySearchResults(ResponseInfo responseInfo) {
        return f.n(SearchResultAdapterItem.EmptySearchResults.INSTANCE, new SearchResultAdapterItem.MissingResultFeedback(responseInfo));
    }

    @NotNull
    public final List<SearchResultAdapterItem> createForError(@NotNull UiError uiError) {
        Intrinsics.j(uiError, "uiError");
        return e.e(new SearchResultAdapterItem.Error(uiError));
    }

    @NotNull
    public final List<SearchResultAdapterItem> createForHistory(@NotNull List<Pair<HistoryRecord, Boolean>> historyItems) {
        Intrinsics.j(historyItems, "historyItems");
        if (historyItems.isEmpty()) {
            return e.e(SearchResultAdapterItem.EmptyHistory.INSTANCE);
        }
        ArrayList arrayList = new ArrayList(historyItems.size() + 1);
        arrayList.add(SearchResultAdapterItem.RecentSearchesHeader.INSTANCE);
        List<Pair<HistoryRecord, Boolean>> list = historyItems;
        ArrayList arrayList2 = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList2.add(new SearchResultAdapterItem.History((HistoryRecord) pair.h(), ((Boolean) pair.i()).booleanValue()));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @NotNull
    public final List<SearchResultAdapterItem> createForLoading() {
        return e.e(SearchResultAdapterItem.Loading.INSTANCE);
    }

    @NotNull
    public final AsyncOperationTask createForOfflineSearchResults(@NotNull final List<OfflineSearchResult> results, @NotNull final OfflineResponseInfo responseInfo, @NotNull final Function1<? super List<? extends SearchResultAdapterItem>, Unit> callback) {
        Intrinsics.j(results, "results");
        Intrinsics.j(responseInfo, "responseInfo");
        Intrinsics.j(callback, "callback");
        if (!results.isEmpty()) {
            return LocationEngineKt.lastKnownLocationOrNull(this.locationEngine, this.context, new Function1<Point, Unit>() { // from class: com.mapbox.search.ui.adapter.engines.SearchResultsItemsCreator.createForOfflineSearchResults.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Point) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@Nullable Point point) {
                    List<OfflineSearchResult> list = results;
                    SearchResultsItemsCreator searchResultsItemsCreator = this;
                    OfflineResponseInfo offlineResponseInfo = responseInfo;
                    ArrayList arrayList = new ArrayList(g.v(list, 10));
                    for (OfflineSearchResult offlineSearchResult : list) {
                        Double distanceMeters = offlineSearchResult.getDistanceMeters();
                        if (distanceMeters == null) {
                            distanceMeters = point == null ? null : Double.valueOf(PointKt.distanceTo(point, offlineSearchResult.getCoordinate()));
                        }
                        arrayList.add(new SearchResultAdapterItem.Result(searchResultsItemsCreator.searchEntityPresentation.getTitle(offlineSearchResult, offlineResponseInfo.getRequestOptions().getQuery()), searchResultsItemsCreator.searchEntityPresentation.getDescription(offlineSearchResult), distanceMeters, R.drawable.mapbox_search_sdk_ic_search_result_address, null, false, TuplesKt.a(offlineSearchResult, offlineResponseInfo), 48, null));
                    }
                    callback.invoke(arrayList);
                }
            });
        }
        callback.invoke(e.e(SearchResultAdapterItem.EmptySearchResults.INSTANCE));
        return AsyncOperationTask.INSTANCE.getCompleted();
    }

    @NotNull
    public final AsyncOperationTask createForSearchResults(@NotNull final List<SearchResult> results, @NotNull final ResponseInfo responseInfo, @NotNull final Function1<? super List<? extends SearchResultAdapterItem>, Unit> callback) {
        Intrinsics.j(results, "results");
        Intrinsics.j(responseInfo, "responseInfo");
        Intrinsics.j(callback, "callback");
        if (!results.isEmpty()) {
            return LocationEngineKt.lastKnownLocationOrNull(this.locationEngine, this.context, new Function1<Point, Unit>() { // from class: com.mapbox.search.ui.adapter.engines.SearchResultsItemsCreator.createForSearchResults.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Point) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@Nullable Point point) {
                    List<SearchResult> list = results;
                    SearchResultsItemsCreator searchResultsItemsCreator = this;
                    ResponseInfo responseInfo2 = responseInfo;
                    ArrayList arrayList = new ArrayList(g.v(list, 10));
                    for (SearchResult searchResult : list) {
                        Double distanceMeters = searchResult.getDistanceMeters();
                        if (distanceMeters == null) {
                            distanceMeters = point == null ? null : Double.valueOf(PointKt.distanceTo(point, searchResult.getCoordinate()));
                        }
                        arrayList.add(new SearchResultAdapterItem.Result(searchResult.getName(), searchResultsItemsCreator.searchEntityPresentation.getDescription(searchResult), distanceMeters, searchResultsItemsCreator.searchEntityPresentation.getDrawableForSearchResult(searchResult), null, false, TuplesKt.a(searchResult, responseInfo2), 48, null));
                    }
                    callback.invoke(CollectionsKt___CollectionsKt.B0(arrayList, new SearchResultAdapterItem.MissingResultFeedback(responseInfo)));
                }
            });
        }
        callback.invoke(createForEmptySearchResults(responseInfo));
        return AsyncOperationTask.INSTANCE.getCompleted();
    }

    @NotNull
    public final List<SearchResultAdapterItem> createForSearchSuggestions(@NotNull List<SearchSuggestion> suggestions, @NotNull ResponseInfo responseInfo) {
        Intrinsics.j(suggestions, "suggestions");
        Intrinsics.j(responseInfo, "responseInfo");
        if (suggestions.isEmpty()) {
            return createForEmptySearchResults(responseInfo);
        }
        List<SearchSuggestion> list = suggestions;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        for (SearchSuggestion searchSuggestion : list) {
            CharSequence title = this.searchEntityPresentation.getTitle(searchSuggestion);
            CharSequence description = this.searchEntityPresentation.getDescription(searchSuggestion);
            Double distanceMeters = searchSuggestion.getDistanceMeters();
            int drawable = this.searchEntityPresentation.getDrawable(searchSuggestion);
            SearchSuggestionType type = searchSuggestion.getType();
            arrayList.add(new SearchResultAdapterItem.Result(title, description, distanceMeters, drawable, Integer.valueOf(ContextKt.resolveAttrOrThrow(this.context, ((type instanceof SearchSuggestionType.Category) || (type instanceof SearchSuggestionType.Brand)) ? R.attr.mapboxSearchSdkPrimaryAccentColor : R.attr.mapboxSearchSdkIconTintColor)), true, TuplesKt.a(searchSuggestion, responseInfo)));
        }
        return CollectionsKt___CollectionsKt.B0(arrayList, new SearchResultAdapterItem.MissingResultFeedback(responseInfo));
    }

    public /* synthetic */ SearchResultsItemsCreator(Context context, SearchEntityPresentation searchEntityPresentation, LocationEngine locationEngine, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i7 & 2) != 0) {
            searchEntityPresentation = new SearchEntityPresentation(context, 0, null, 6, null);
        }
        this(context, searchEntityPresentation, locationEngine);
    }
}
