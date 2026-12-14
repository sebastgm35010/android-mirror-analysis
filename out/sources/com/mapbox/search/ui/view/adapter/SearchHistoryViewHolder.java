package com.mapbox.search.ui.view.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.adapter.engines.SearchEntityPresentation;
import com.mapbox.search.ui.utils.adapter.BaseViewHolder;
import com.mapbox.search.ui.utils.extenstion.TextViewKt;
import com.mapbox.search.ui.view.SearchResultAdapterItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/search/ui/view/adapter/SearchHistoryViewHolder;", "Lcom/mapbox/search/ui/utils/adapter/BaseViewHolder;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem$History;", "parent", "Landroid/view/ViewGroup;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/search/ui/view/adapter/SearchViewResultsAdapter$Listener;", "(Landroid/view/ViewGroup;Lcom/mapbox/search/ui/view/adapter/SearchViewResultsAdapter$Listener;)V", "address", "Landroid/widget/TextView;", BannerComponents.ICON, "Landroid/widget/ImageView;", "name", "searchEntityPresentation", "Lcom/mapbox/search/ui/adapter/engines/SearchEntityPresentation;", "bind", "", "item", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchHistoryViewHolder extends BaseViewHolder<SearchResultAdapterItem.History> {

    @NotNull
    private final TextView address;

    @NotNull
    private final ImageView icon;

    @NotNull
    private final SearchViewResultsAdapter.Listener listener;

    @NotNull
    private final TextView name;

    @NotNull
    private final SearchEntityPresentation searchEntityPresentation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHistoryViewHolder(@NotNull ViewGroup parent, @NotNull SearchViewResultsAdapter.Listener listener) {
        super(parent, R.layout.mapbox_search_sdk_history_item_layout);
        Intrinsics.j(parent, "parent");
        Intrinsics.j(listener, "listener");
        this.listener = listener;
        this.icon = (ImageView) findViewById(R.id.icon);
        this.name = (TextView) findViewById(R.id.history_name);
        this.address = (TextView) findViewById(R.id.history_address);
        this.searchEntityPresentation = new SearchEntityPresentation(getContext(), 0, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bind$lambda-0, reason: not valid java name */
    public static final void m2431bind$lambda0(SearchHistoryViewHolder this$0, SearchResultAdapterItem.History item, View view) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(item, "$item");
        this$0.listener.onHistoryItemClick(item);
    }

    @Override // com.mapbox.search.ui.utils.adapter.BaseViewHolder
    public void bind(@NotNull final SearchResultAdapterItem.History item) {
        Intrinsics.j(item, "item");
        this.icon.setImageResource(item.getIsFavorite() ? R.drawable.mapbox_search_sdk_ic_favorite_uncategorized : R.drawable.mapbox_search_sdk_ic_history);
        this.name.setText(item.getRecord().getName());
        TextViewKt.setTextAndHideIfBlank(this.address, this.searchEntityPresentation.getAddressOrResultType(item.getRecord()));
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.search.ui.view.adapter.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchHistoryViewHolder.m2431bind$lambda0(this.f45746b, item, view);
            }
        });
    }
}
