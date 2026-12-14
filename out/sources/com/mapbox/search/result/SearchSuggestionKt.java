package com.mapbox.search.result;

import android.os.Parcelable;
import com.mapbox.search.base.record.BaseIndexableRecord;
import com.mapbox.search.base.result.BaseIndexableRecordSearchSuggestion;
import com.mapbox.search.base.result.BaseSearchResultType;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import com.mapbox.search.base.result.BaseSearchSuggestionType;
import com.mapbox.search.record.IndexableRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0000\u001a\f\u0010\u000b\u001a\u00020\u0002*\u00020\nH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"isIndexableRecordSuggestion", "", "Lcom/mapbox/search/result/SearchSuggestion;", "(Lcom/mapbox/search/result/SearchSuggestion;)Z", "record", "Lcom/mapbox/search/record/IndexableRecord;", "getRecord", "(Lcom/mapbox/search/result/SearchSuggestion;)Lcom/mapbox/search/record/IndexableRecord;", "getSearchSuggestionType", "Lcom/mapbox/search/result/SearchSuggestionType;", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "mapToPlatform", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SearchSuggestionKt {
    @Nullable
    public static final IndexableRecord getRecord(@NotNull SearchSuggestion searchSuggestion) {
        BaseIndexableRecord record;
        Intrinsics.j(searchSuggestion, "<this>");
        BaseSearchSuggestion base$mapbox_search_android_ndk27_release = searchSuggestion.getBase();
        BaseIndexableRecordSearchSuggestion baseIndexableRecordSearchSuggestion = base$mapbox_search_android_ndk27_release instanceof BaseIndexableRecordSearchSuggestion ? (BaseIndexableRecordSearchSuggestion) base$mapbox_search_android_ndk27_release : null;
        Parcelable sdkResolvedRecord = (baseIndexableRecordSearchSuggestion == null || (record = baseIndexableRecordSearchSuggestion.getRecord()) == null) ? null : record.getSdkResolvedRecord();
        if (sdkResolvedRecord instanceof IndexableRecord) {
            return (IndexableRecord) sdkResolvedRecord;
        }
        return null;
    }

    public static final /* synthetic */ SearchSuggestionType getSearchSuggestionType(BaseSearchSuggestion baseSearchSuggestion) {
        SearchSuggestionType indexableRecordItem;
        Intrinsics.j(baseSearchSuggestion, "<this>");
        BaseSearchSuggestionType type = baseSearchSuggestion.getType();
        if (type instanceof BaseSearchSuggestionType.SearchResultSuggestion) {
            List<BaseSearchResultType> types = ((BaseSearchSuggestionType.SearchResultSuggestion) type).getTypes();
            ArrayList arrayList = new ArrayList(g.v(types, 10));
            Iterator<T> it = types.iterator();
            while (it.hasNext()) {
                arrayList.add(SearchResultTypeKt.mapToPlatform((BaseSearchResultType) it.next()));
            }
            return new SearchSuggestionType.SearchResultSuggestion(arrayList);
        }
        if (type instanceof BaseSearchSuggestionType.Category) {
            indexableRecordItem = new SearchSuggestionType.Category(((BaseSearchSuggestionType.Category) type).getCanonicalName());
        } else if (type instanceof BaseSearchSuggestionType.Brand) {
            BaseSearchSuggestionType.Brand brand = (BaseSearchSuggestionType.Brand) type;
            indexableRecordItem = new SearchSuggestionType.Brand(brand.getBrandName(), brand.getBrandId());
        } else {
            if (type instanceof BaseSearchSuggestionType.Query) {
                return SearchSuggestionType.Query.INSTANCE;
            }
            if (!(type instanceof BaseSearchSuggestionType.IndexableRecordItem)) {
                throw new NoWhenBranchMatchedException();
            }
            BaseSearchSuggestionType.IndexableRecordItem indexableRecordItem2 = (BaseSearchSuggestionType.IndexableRecordItem) type;
            indexableRecordItem = new SearchSuggestionType.IndexableRecordItem((IndexableRecord) indexableRecordItem2.getRecord().getSdkResolvedRecord(), indexableRecordItem2.getDataProviderName());
        }
        return indexableRecordItem;
    }

    public static final boolean isIndexableRecordSuggestion(@NotNull SearchSuggestion searchSuggestion) {
        Intrinsics.j(searchSuggestion, "<this>");
        return searchSuggestion.getBase() instanceof BaseIndexableRecordSearchSuggestion;
    }

    public static final /* synthetic */ SearchSuggestion mapToPlatform(BaseSearchSuggestion baseSearchSuggestion) {
        Intrinsics.j(baseSearchSuggestion, "<this>");
        return new SearchSuggestion(baseSearchSuggestion);
    }
}
