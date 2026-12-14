package com.mapbox.search.ui.view.adapter;

import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.utils.adapter.BaseViewHolder;
import com.mapbox.search.ui.view.SearchResultAdapterItem;
import com.mapbox.search.ui.view.common.MapboxSdkUiErrorView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/search/ui/view/adapter/SearchErrorViewHolder;", "Lcom/mapbox/search/ui/utils/adapter/BaseViewHolder;", "Lcom/mapbox/search/ui/view/SearchResultAdapterItem$Error;", "parent", "Landroid/view/ViewGroup;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/search/ui/view/adapter/SearchViewResultsAdapter$Listener;", "(Landroid/view/ViewGroup;Lcom/mapbox/search/ui/view/adapter/SearchViewResultsAdapter$Listener;)V", "uiErrorView", "Lcom/mapbox/search/ui/view/common/MapboxSdkUiErrorView;", "bind", "", "item", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchErrorViewHolder extends BaseViewHolder<SearchResultAdapterItem.Error> {

    @NotNull
    private final SearchViewResultsAdapter.Listener listener;

    @NotNull
    private final MapboxSdkUiErrorView uiErrorView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchErrorViewHolder(@NotNull ViewGroup parent, @NotNull SearchViewResultsAdapter.Listener listener) {
        super(parent, R.layout.mapbox_search_sdk_error_item_layout);
        Intrinsics.j(parent, "parent");
        Intrinsics.j(listener, "listener");
        this.listener = listener;
        this.uiErrorView = (MapboxSdkUiErrorView) this.itemView;
    }

    @Override // com.mapbox.search.ui.utils.adapter.BaseViewHolder
    public void bind(@NotNull final SearchResultAdapterItem.Error item) {
        Intrinsics.j(item, "item");
        this.uiErrorView.setUiError(item.getUiError());
        this.uiErrorView.setOnRetryClickListener(new Function0<Unit>() { // from class: com.mapbox.search.ui.view.adapter.SearchErrorViewHolder.bind.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m2430invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m2430invoke() {
                SearchErrorViewHolder.this.listener.onErrorItemClick(item);
            }
        });
    }
}
