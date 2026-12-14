package com.mapbox.search.ui.view.adapter;

import android.view.ViewGroup;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.adapter.BaseViewHolder;
import com.mapbox.search.ui.view.SearchResultAdapterItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/mapbox/search/ui/view/adapter/RecentSearchesHeaderViewHolder;", "Lcom/mapbox/search/ui/utils/adapter/BaseViewHolder;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem$RecentSearchesHeader;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "bind", "", "item", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RecentSearchesHeaderViewHolder extends BaseViewHolder<SearchResultAdapterItem.RecentSearchesHeader> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSearchesHeaderViewHolder(@NotNull ViewGroup parent) {
        super(parent, R.layout.mapbox_search_sdk_history_header_layout);
        Intrinsics.j(parent, "parent");
    }

    @Override // com.mapbox.search.ui.utils.adapter.BaseViewHolder
    public void bind(@NotNull SearchResultAdapterItem.RecentSearchesHeader item) {
        Intrinsics.j(item, "item");
    }
}
