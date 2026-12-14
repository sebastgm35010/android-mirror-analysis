package com.mapbox.search.ui.adapter.autocomplete;

import android.content.Context;
import androidx.annotation.ColorInt;
import com.google.android.gms.actions.SearchIntents;
import com.mapbox.search.autocomplete.PlaceAutocompleteSuggestion;
import com.mapbox.search.common.HighlightsCalculator;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.adapter.BaseItemsCreator;
import com.mapbox.search.ui.adapter.engines.SearchEntityPresentation;
import com.mapbox.search.ui.utils.extenstion.ContextKt;
import com.mapbox.search.ui.view.SearchResultAdapterItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.e;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/search/ui/adapter/autocomplete/PlaceAutocompleteItemsCreator;", "Lcom/mapbox/search/ui/adapter/BaseItemsCreator;", "context", "Landroid/content/Context;", "searchEntityPresentation", "Lcom/mapbox/search/ui/adapter/engines/SearchEntityPresentation;", "selectionSpanColor", "", "highlightsCalculator", "Lcom/mapbox/search/common/HighlightsCalculator;", "(Landroid/content/Context;Lcom/mapbox/search/ui/adapter/engines/SearchEntityPresentation;ILcom/mapbox/search/common/HighlightsCalculator;)V", "createForSuggestions", "", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "suggestions", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion;", SearchIntents.EXTRA_QUERY, "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PlaceAutocompleteItemsCreator extends BaseItemsCreator {

    @NotNull
    private final Context context;

    @NotNull
    private final SearchEntityPresentation searchEntityPresentation;
    private final int selectionSpanColor;

    public /* synthetic */ PlaceAutocompleteItemsCreator(Context context, SearchEntityPresentation searchEntityPresentation, int i7, HighlightsCalculator highlightsCalculator, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? new SearchEntityPresentation(context, 0, null, 6, null) : searchEntityPresentation, (i8 & 4) != 0 ? ContextKt.resolveAttrOrThrow(context, R.attr.mapboxSearchSdkPrimaryAccentColor) : i7, (i8 & 8) != 0 ? HighlightsCalculator.INSTANCE.getInstance() : highlightsCalculator);
    }

    @NotNull
    public final List<SearchResultAdapterItem> createForSuggestions(@NotNull List<PlaceAutocompleteSuggestion> suggestions, @NotNull String query) {
        Intrinsics.j(suggestions, "suggestions");
        Intrinsics.j(query, "query");
        if (suggestions.isEmpty()) {
            return e.e(SearchResultAdapterItem.EmptySearchResults.INSTANCE);
        }
        List<PlaceAutocompleteSuggestion> list = suggestions;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        for (PlaceAutocompleteSuggestion placeAutocompleteSuggestion : list) {
            arrayList.add(new SearchResultAdapterItem.Result(highlight(placeAutocompleteSuggestion.getName(), query), placeAutocompleteSuggestion.getFormattedAddress(), placeAutocompleteSuggestion.getDistanceMeters(), this.searchEntityPresentation.getDrawable(placeAutocompleteSuggestion), null, true, placeAutocompleteSuggestion, 16, null));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaceAutocompleteItemsCreator(@NotNull Context context, @NotNull SearchEntityPresentation searchEntityPresentation, @ColorInt int i7, @NotNull HighlightsCalculator highlightsCalculator) {
        super(context, i7, highlightsCalculator);
        Intrinsics.j(context, "context");
        Intrinsics.j(searchEntityPresentation, "searchEntityPresentation");
        Intrinsics.j(highlightsCalculator, "highlightsCalculator");
        this.context = context;
        this.searchEntityPresentation = searchEntityPresentation;
        this.selectionSpanColor = i7;
    }
}
