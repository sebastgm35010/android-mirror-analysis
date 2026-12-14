package com.mapbox.search.ui.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.annotation.ColorInt;
import com.google.android.gms.actions.SearchIntents;
import com.mapbox.search.common.HighlightsCalculator;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.extenstion.ContextKt;
import com.mapbox.search.ui.view.SearchResultAdapterItem;
import com.mapbox.search.ui.view.UiError;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mapbox/search/ui/adapter/BaseItemsCreator;", "", "context", "Landroid/content/Context;", "selectionSpanColor", "", "highlightsCalculator", "Lcom/mapbox/search/common/HighlightsCalculator;", "(Landroid/content/Context;ILcom/mapbox/search/common/HighlightsCalculator;)V", "createForError", "", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem;", "uiError", "Lcom/mapbox/search/ui/view/UiError;", "createForLoading", "highlight", "", "name", "", SearchIntents.EXTRA_QUERY, "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class BaseItemsCreator {

    @NotNull
    private final Context context;

    @NotNull
    private final HighlightsCalculator highlightsCalculator;
    private final int selectionSpanColor;

    public BaseItemsCreator(@NotNull Context context, @ColorInt int i7, @NotNull HighlightsCalculator highlightsCalculator) {
        Intrinsics.j(context, "context");
        Intrinsics.j(highlightsCalculator, "highlightsCalculator");
        this.context = context;
        this.selectionSpanColor = i7;
        this.highlightsCalculator = highlightsCalculator;
    }

    @NotNull
    public List<SearchResultAdapterItem> createForError(@NotNull UiError uiError) {
        Intrinsics.j(uiError, "uiError");
        return e.e(new SearchResultAdapterItem.Error(uiError));
    }

    @NotNull
    public List<SearchResultAdapterItem> createForLoading() {
        return e.e(SearchResultAdapterItem.Loading.INSTANCE);
    }

    @NotNull
    public CharSequence highlight(@NotNull String name, @NotNull String query) {
        Intrinsics.j(name, "name");
        Intrinsics.j(query, "query");
        List<Pair<Integer, Integer>> listHighlights = this.highlightsCalculator.highlights(name, query);
        SpannableString spannableString = new SpannableString(name);
        Iterator<T> it = listHighlights.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            spannableString.setSpan(new ForegroundColorSpan(this.selectionSpanColor), ((Number) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).intValue(), ((Number) pair.getSecond()).intValue(), 17);
        }
        return spannableString;
    }

    public /* synthetic */ BaseItemsCreator(Context context, int i7, HighlightsCalculator highlightsCalculator, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? ContextKt.resolveAttrOrThrow(context, R.attr.mapboxSearchSdkPrimaryAccentColor) : i7, (i8 & 4) != 0 ? HighlightsCalculator.INSTANCE.getInstance() : highlightsCalculator);
    }
}
