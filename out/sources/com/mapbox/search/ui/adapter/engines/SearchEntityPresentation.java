package com.mapbox.search.ui.adapter.engines;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.google.android.gms.actions.SearchIntents;
import com.mapbox.search.autocomplete.PlaceAutocompleteSuggestion;
import com.mapbox.search.common.HighlightsCalculator;
import com.mapbox.search.offline.OfflineSearchAddress;
import com.mapbox.search.offline.OfflineSearchResult;
import com.mapbox.search.record.FavoriteRecord;
import com.mapbox.search.record.HistoryRecord;
import com.mapbox.search.record.IndexableRecord;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.search.result.SearchResult;
import com.mapbox.search.result.SearchResultType;
import com.mapbox.search.result.SearchSuggestion;
import com.mapbox.search.result.SearchSuggestionType;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.extenstion.ContextKt;
import com.mapbox.search.ui.utils.maki.MakiToDrawableIdMapper;
import com.mapbox.search.ui.utils.offline.OfflineSearchAddressKt;
import com.mapbox.search.ui.utils.offline.OfflineSearchResultTypeKt;
import com.mapbox.search.ui.view.category.Category;
import com.mapbox.search.ui.view.place.SearchPlace;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0019J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001dH\u0007J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0003J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0019H\u0007J0\u0010!\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\fH\u0003J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0003J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020%H\u0003J\u0016\u0010'\u001a\u00020\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020%0\fH\u0002J \u0010'\u001a\u00020\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020%0\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u001a\u0010*\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,H\u0002J\u0016\u0010-\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010-\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bJ,\u0010.\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\b\b\u0001\u00100\u001a\u00020\u0005H\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/mapbox/search/ui/adapter/engines/SearchEntityPresentation;", "", "context", "Landroid/content/Context;", "selectionSpanColor", "", "highlightsCalculator", "Lcom/mapbox/search/common/HighlightsCalculator;", "(Landroid/content/Context;ILcom/mapbox/search/common/HighlightsCalculator;)V", "firstCategoryName", "", "categories", "", "formattedResultName", "", "name", SearchIntents.EXTRA_QUERY, "getAddressOrResultType", "record", "Lcom/mapbox/search/record/IndexableRecord;", "searchPlace", "Lcom/mapbox/search/ui/view/place/SearchPlace;", "getDescription", "searchResult", "Lcom/mapbox/search/offline/OfflineSearchResult;", "Lcom/mapbox/search/result/SearchResult;", "suggestion", "Lcom/mapbox/search/result/SearchSuggestion;", "getDrawable", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion;", "getDrawableForDataProvider", "indexableRecordItem", "Lcom/mapbox/search/result/SearchSuggestionType$IndexableRecordItem;", "getDrawableForSearchResult", "result", "maki", "types", "Lcom/mapbox/search/result/SearchResultType;", "getRecordTypeName", "getResultTypeName", "resultType", "resultTypes", "getSearchSuggestionTypeName", "suggestionType", "Lcom/mapbox/search/result/SearchSuggestionType;", "getTitle", "pickEntityDrawable", "makiIcon", "fallback", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchEntityPresentation {

    @NotNull
    private final Context context;

    @NotNull
    private final HighlightsCalculator highlightsCalculator;
    private final int selectionSpanColor;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SearchResultType.values().length];
            iArr[SearchResultType.ADDRESS.ordinal()] = 1;
            iArr[SearchResultType.COUNTRY.ordinal()] = 2;
            iArr[SearchResultType.REGION.ordinal()] = 3;
            iArr[SearchResultType.PLACE.ordinal()] = 4;
            iArr[SearchResultType.DISTRICT.ordinal()] = 5;
            iArr[SearchResultType.LOCALITY.ordinal()] = 6;
            iArr[SearchResultType.NEIGHBORHOOD.ordinal()] = 7;
            iArr[SearchResultType.STREET.ordinal()] = 8;
            iArr[SearchResultType.POSTCODE.ordinal()] = 9;
            iArr[SearchResultType.BLOCK.ordinal()] = 10;
            iArr[SearchResultType.POI.ordinal()] = 11;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SearchEntityPresentation(@NotNull Context context, @ColorInt int i7, @NotNull HighlightsCalculator highlightsCalculator) {
        Intrinsics.j(context, "context");
        Intrinsics.j(highlightsCalculator, "highlightsCalculator");
        this.context = context;
        this.selectionSpanColor = i7;
        this.highlightsCalculator = highlightsCalculator;
    }

    private final CharSequence formattedResultName(String name, String query) {
        List<Pair<Integer, Integer>> listHighlights = this.highlightsCalculator.highlights(name, query);
        SpannableString spannableString = new SpannableString(name);
        Iterator<T> it = listHighlights.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            spannableString.setSpan(new ForegroundColorSpan(this.selectionSpanColor), ((Number) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).intValue(), ((Number) pair.getSecond()).intValue(), 17);
        }
        return spannableString;
    }

    @DrawableRes
    private final int getDrawableForDataProvider(SearchSuggestionType.IndexableRecordItem indexableRecordItem) {
        if (indexableRecordItem.isHistoryRecord()) {
            return R.drawable.mapbox_search_sdk_ic_history;
        }
        return indexableRecordItem.isFavoriteRecord() ? R.drawable.mapbox_search_sdk_ic_favorite_uncategorized : R.drawable.mapbox_search_sdk_ic_search_result_place;
    }

    @StringRes
    private final int getRecordTypeName(SearchSuggestionType.IndexableRecordItem indexableRecordItem) {
        if (indexableRecordItem.isHistoryRecord()) {
            return R.string.mapbox_search_sdk_search_result_type_history;
        }
        return indexableRecordItem.isFavoriteRecord() ? R.string.mapbox_search_sdk_search_result_type_favorite : R.string.mapbox_search_sdk_search_result_type_place;
    }

    private final String getResultTypeName(List<? extends SearchResultType> resultTypes, IndexableRecord record) {
        if (record instanceof FavoriteRecord) {
            String string = this.context.getString(R.string.mapbox_search_sdk_search_result_type_favorite);
            Intrinsics.i(string, "context.getString(R.stri…rch_result_type_favorite)");
            return string;
        }
        if (!(record instanceof HistoryRecord)) {
            return getResultTypeName(resultTypes);
        }
        String string2 = this.context.getString(R.string.mapbox_search_sdk_search_result_type_history);
        Intrinsics.i(string2, "context.getString(R.stri…arch_result_type_history)");
        return string2;
    }

    private final String getSearchSuggestionTypeName(Context context, SearchSuggestionType suggestionType) {
        if (suggestionType instanceof SearchSuggestionType.IndexableRecordItem) {
            return context.getString(getRecordTypeName((SearchSuggestionType.IndexableRecordItem) suggestionType));
        }
        if (suggestionType instanceof SearchSuggestionType.SearchResultSuggestion) {
            return getResultTypeName(((SearchSuggestionType.SearchResultSuggestion) suggestionType).getTypes());
        }
        if ((suggestionType instanceof SearchSuggestionType.Category) || (suggestionType instanceof SearchSuggestionType.Query) || (suggestionType instanceof SearchSuggestionType.Brand)) {
            return null;
        }
        throw new IllegalStateException(("Unknown SearchSuggestionType type: " + suggestionType + '.').toString());
    }

    @DrawableRes
    private final int pickEntityDrawable(String makiIcon, List<String> categories, @DrawableRes int fallback) {
        Sequence sequenceW;
        Sequence sequenceB;
        Category.CategoryPresentation categoryPresentation;
        Integer drawableIdByMaki = MakiToDrawableIdMapper.INSTANCE.getDrawableIdByMaki(makiIcon);
        if (drawableIdByMaki == null) {
            return (categories == null || (sequenceW = CollectionsKt___CollectionsKt.W(categories)) == null || (sequenceB = SequencesKt___SequencesKt.B(sequenceW, new Function1<String, Category.CategoryPresentation>() { // from class: com.mapbox.search.ui.adapter.engines.SearchEntityPresentation.pickEntityDrawable.1
                @Override // kotlin.jvm.functions.Function1
                @Nullable
                public final Category.CategoryPresentation invoke(@NotNull String it) {
                    Intrinsics.j(it, "it");
                    Category categoryFindByCanonicalName = Category.INSTANCE.findByCanonicalName(it);
                    if (categoryFindByCanonicalName == null) {
                        return null;
                    }
                    return categoryFindByCanonicalName.getPresentation();
                }
            })) == null || (categoryPresentation = (Category.CategoryPresentation) SequencesKt___SequencesKt.s(sequenceB)) == null) ? fallback : categoryPresentation.getIcon();
        }
        return drawableIdByMaki.intValue();
    }

    @Nullable
    public final String firstCategoryName(@NotNull Context context, @Nullable List<String> categories) {
        Sequence sequenceW;
        Sequence sequenceZ;
        Object next;
        String strValueOf;
        Intrinsics.j(context, "context");
        if (categories == null || (sequenceW = CollectionsKt___CollectionsKt.W(categories)) == null || (sequenceZ = SequencesKt___SequencesKt.z(sequenceW, new Function1<String, Category>() { // from class: com.mapbox.search.ui.adapter.engines.SearchEntityPresentation.firstCategoryName.1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Category invoke(@NotNull String it) {
                Intrinsics.j(it, "it");
                return Category.INSTANCE.findByCanonicalName(it);
            }
        })) == null) {
            return null;
        }
        Iterator f52632a = sequenceZ.getF52632a();
        do {
            if (!f52632a.hasNext()) {
                next = null;
                break;
            }
            next = f52632a.next();
        } while (((Category) next) == null);
        Category category = (Category) next;
        if (category == null) {
            return null;
        }
        String string = context.getString(category.getPresentation().getDisplayName());
        Intrinsics.i(string, "context.getString(it.presentation.displayName)");
        if (string.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = string.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                Locale locale = Locale.getDefault();
                Intrinsics.i(locale, "getDefault()");
                strValueOf = kotlin.text.a.d(cCharAt, locale);
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb.append(strValueOf.toString());
            String strSubstring = string.substring(1);
            Intrinsics.i(strSubstring, "(this as java.lang.String).substring(startIndex)");
            sb.append(strSubstring);
            string = sb.toString();
        }
        return string;
    }

    @NotNull
    public final String getAddressOrResultType(@NotNull SearchPlace searchPlace) {
        Intrinsics.j(searchPlace, "searchPlace");
        String descriptionText = searchPlace.getDescriptionText();
        SearchAddress address = searchPlace.getAddress();
        String str = address != null ? SearchAddress.formattedAddress$default(address, null, 1, null) : null;
        if (descriptionText == null || StringsKt__StringsKt.c0(descriptionText)) {
            return (str == null || StringsKt__StringsKt.c0(str)) ? getResultTypeName(searchPlace.getResultTypes(), searchPlace.getRecord()) : str;
        }
        return descriptionText;
    }

    @Nullable
    public final CharSequence getDescription(@NotNull SearchSuggestion suggestion) {
        String searchSuggestionTypeName;
        Intrinsics.j(suggestion, "suggestion");
        String str = null;
        if (suggestion.getType() instanceof SearchSuggestionType.Category) {
            return null;
        }
        String fullAddress = suggestion.getFullAddress();
        if (fullAddress == null) {
            SearchAddress address = suggestion.getAddress();
            if (address != null) {
                str = SearchAddress.formattedAddress$default(address, null, 1, null);
            }
        } else {
            str = fullAddress;
        }
        String descriptionText = suggestion.getDescriptionText();
        if (descriptionText != null && !StringsKt__StringsKt.c0(descriptionText)) {
            searchSuggestionTypeName = suggestion.getDescriptionText();
        } else {
            if (str != null && !StringsKt__StringsKt.c0(str)) {
                return str;
            }
            searchSuggestionTypeName = getSearchSuggestionTypeName(this.context, suggestion.getType());
        }
        return searchSuggestionTypeName;
    }

    @DrawableRes
    public final int getDrawable(@NotNull SearchSuggestion suggestion) {
        Intrinsics.j(suggestion, "suggestion");
        SearchSuggestionType type = suggestion.getType();
        if (type instanceof SearchSuggestionType.SearchResultSuggestion) {
            return getDrawableForSearchResult(suggestion.getMakiIcon(), suggestion.getCategories(), ((SearchSuggestionType.SearchResultSuggestion) type).getTypes());
        }
        if (type instanceof SearchSuggestionType.IndexableRecordItem) {
            return getDrawableForDataProvider((SearchSuggestionType.IndexableRecordItem) type);
        }
        if (type instanceof SearchSuggestionType.Query) {
            return pickEntityDrawable(suggestion.getMakiIcon(), f.k(), R.drawable.mapbox_search_sdk_ic_mdi_search);
        }
        if ((type instanceof SearchSuggestionType.Category) || (type instanceof SearchSuggestionType.Brand)) {
            return R.drawable.mapbox_search_sdk_ic_mdi_search;
        }
        throw new IllegalStateException(("Unknown SearchSuggestionType type: " + type + '.').toString());
    }

    @DrawableRes
    public final int getDrawableForSearchResult(@NotNull SearchResult result) {
        Intrinsics.j(result, "result");
        return getDrawableForSearchResult(result.getMakiIcon(), result.getCategories(), result.getTypes());
    }

    @NotNull
    public final CharSequence getTitle(@NotNull SearchSuggestion suggestion) {
        Intrinsics.j(suggestion, "suggestion");
        return formattedResultName(suggestion.getName(), suggestion.getRequestOptions().getQuery());
    }

    @DrawableRes
    private final int getDrawableForSearchResult(String maki, List<String> categories, List<? extends SearchResultType> types) {
        switch (WhenMappings.$EnumSwitchMapping$0[((SearchResultType) CollectionsKt___CollectionsKt.g0(types)).ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return R.drawable.mapbox_search_sdk_ic_search_result_address;
            case 11:
                return pickEntityDrawable(maki, categories, R.drawable.mapbox_search_sdk_ic_mdi_search);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public final CharSequence getTitle(@NotNull OfflineSearchResult searchResult, @NotNull String query) {
        Intrinsics.j(searchResult, "searchResult");
        Intrinsics.j(query, "query");
        return formattedResultName(searchResult.getName(), query);
    }

    private final String getResultTypeName(List<? extends SearchResultType> resultTypes) {
        return CollectionsKt___CollectionsKt.p0(resultTypes, null, null, null, 0, null, new Function1<SearchResultType, CharSequence>() { // from class: com.mapbox.search.ui.adapter.engines.SearchEntityPresentation.getResultTypeName.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull SearchResultType type) {
                Intrinsics.j(type, "type");
                String string = SearchEntityPresentation.this.context.getString(SearchEntityPresentation.this.getResultTypeName(type));
                Intrinsics.i(string, "context.getString(getResultTypeName(type))");
                return string;
            }
        }, 31, null);
    }

    public /* synthetic */ SearchEntityPresentation(Context context, int i7, HighlightsCalculator highlightsCalculator, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? ContextKt.resolveAttrOrThrow(context, R.attr.mapboxSearchSdkPrimaryAccentColor) : i7, (i8 & 4) != 0 ? HighlightsCalculator.INSTANCE.getInstance() : highlightsCalculator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @StringRes
    public final int getResultTypeName(SearchResultType resultType) {
        switch (WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()]) {
            case 1:
                return R.string.mapbox_search_sdk_search_result_type_address;
            case 2:
                return R.string.mapbox_search_sdk_search_result_type_country;
            case 3:
                return R.string.mapbox_search_sdk_search_result_type_region;
            case 4:
                return R.string.mapbox_search_sdk_search_result_type_place;
            case 5:
                return R.string.mapbox_search_sdk_search_result_type_district;
            case 6:
                return R.string.mapbox_search_sdk_search_result_type_locality;
            case 7:
                return R.string.mapbox_search_sdk_search_result_type_neighborhood;
            case 8:
                return R.string.mapbox_search_sdk_search_result_type_street;
            case 9:
                return R.string.mapbox_search_sdk_search_result_type_postcode;
            case 10:
                return R.string.mapbox_search_sdk_search_result_type_block;
            case 11:
                return R.string.mapbox_search_sdk_search_result_type_poi;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public final String getAddressOrResultType(@NotNull IndexableRecord record) {
        Intrinsics.j(record, "record");
        String descriptionText = record.getDescriptionText();
        SearchAddress address = record.getAddress();
        String str = address != null ? SearchAddress.formattedAddress$default(address, null, 1, null) : null;
        if (descriptionText == null || StringsKt__StringsKt.c0(descriptionText)) {
            return (str == null || StringsKt__StringsKt.c0(str)) ? getResultTypeName(e.e(record.getType()), record) : str;
        }
        return descriptionText;
    }

    @NotNull
    public final String getDescription(@NotNull SearchResult searchResult) {
        Intrinsics.j(searchResult, "searchResult");
        String descriptionText = searchResult.getDescriptionText();
        String fullAddress = searchResult.getFullAddress();
        if (fullAddress == null) {
            SearchAddress address = searchResult.getAddress();
            fullAddress = address == null ? null : SearchAddress.formattedAddress$default(address, null, 1, null);
        }
        if (descriptionText != null && !StringsKt__StringsKt.c0(descriptionText)) {
            return descriptionText;
        }
        if (fullAddress == null || StringsKt__StringsKt.c0(fullAddress)) {
            return searchResult.getIndexableRecord() != null ? getResultTypeName(searchResult.getTypes(), searchResult.getIndexableRecord()) : getResultTypeName(searchResult.getTypes());
        }
        return fullAddress;
    }

    @NotNull
    public final String getDescription(@NotNull OfflineSearchResult searchResult) {
        SearchAddress searchAddressMapToSdkSearchResultType;
        Intrinsics.j(searchResult, "searchResult");
        String descriptionText = searchResult.getDescriptionText();
        OfflineSearchAddress address = searchResult.getAddress();
        String str = null;
        if (address != null && (searchAddressMapToSdkSearchResultType = OfflineSearchAddressKt.mapToSdkSearchResultType(address)) != null) {
            str = SearchAddress.formattedAddress$default(searchAddressMapToSdkSearchResultType, null, 1, null);
        }
        if (descriptionText == null || StringsKt__StringsKt.c0(descriptionText)) {
            return (str == null || StringsKt__StringsKt.c0(str)) ? getResultTypeName(e.e(OfflineSearchResultTypeKt.mapToSdkSearchResultType(searchResult.getOfflineType()))) : str;
        }
        return descriptionText;
    }

    @DrawableRes
    public final int getDrawable(@NotNull PlaceAutocompleteSuggestion suggestion) {
        Intrinsics.j(suggestion, "suggestion");
        return pickEntityDrawable(suggestion.getMakiIcon(), f.k(), R.drawable.mapbox_search_sdk_ic_search_result_address);
    }
}
