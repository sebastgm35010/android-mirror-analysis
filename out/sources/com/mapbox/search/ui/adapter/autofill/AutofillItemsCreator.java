package com.mapbox.search.ui.adapter.autofill;

import android.content.Context;
import androidx.annotation.ColorInt;
import com.google.android.gms.actions.SearchIntents;
import com.mapbox.search.autofill.AddressAutofillSuggestion;
import com.mapbox.search.common.HighlightsCalculator;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.adapter.BaseItemsCreator;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/search/ui/adapter/autofill/AutofillItemsCreator;", "Lcom/mapbox/search/ui/adapter/BaseItemsCreator;", "context", "Landroid/content/Context;", "selectionSpanColor", "", "highlightsCalculator", "Lcom/mapbox/search/common/HighlightsCalculator;", "(Landroid/content/Context;ILcom/mapbox/search/common/HighlightsCalculator;)V", "createForSuggestions", "", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "suggestions", "Lcom/mapbox/search/autofill/AddressAutofillSuggestion;", SearchIntents.EXTRA_QUERY, "", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AutofillItemsCreator extends BaseItemsCreator {

    @NotNull
    private final Context context;
    private final int selectionSpanColor;

    public /* synthetic */ AutofillItemsCreator(Context context, int i7, HighlightsCalculator highlightsCalculator, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? ContextKt.resolveAttrOrThrow(context, R.attr.mapboxSearchSdkPrimaryAccentColor) : i7, (i8 & 4) != 0 ? HighlightsCalculator.INSTANCE.getInstance() : highlightsCalculator);
    }

    @NotNull
    public final List<SearchResultAdapterItem> createForSuggestions(@NotNull List<AddressAutofillSuggestion> suggestions, @NotNull String query) {
        Intrinsics.j(suggestions, "suggestions");
        Intrinsics.j(query, "query");
        if (suggestions.isEmpty()) {
            return e.e(SearchResultAdapterItem.EmptySearchResults.INSTANCE);
        }
        List<AddressAutofillSuggestion> list = suggestions;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        for (AddressAutofillSuggestion addressAutofillSuggestion : list) {
            arrayList.add(new SearchResultAdapterItem.Result(highlight(addressAutofillSuggestion.getFormattedAddress(), query), null, null, R.drawable.mapbox_search_sdk_ic_search_result_address, null, false, addressAutofillSuggestion, 48, null));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutofillItemsCreator(@NotNull Context context, @ColorInt int i7, @NotNull HighlightsCalculator highlightsCalculator) {
        super(context, i7, highlightsCalculator);
        Intrinsics.j(context, "context");
        Intrinsics.j(highlightsCalculator, "highlightsCalculator");
        this.context = context;
        this.selectionSpanColor = i7;
    }
}
