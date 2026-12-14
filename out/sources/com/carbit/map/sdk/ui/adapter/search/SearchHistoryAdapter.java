package com.carbit.map.sdk.ui.adapter.search;

import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemSearchHistoryBinding;
import com.carbit.map.sdk.entity.SearchResultItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u001e\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/search/SearchHistoryAdapter;", "Lcom/carbit/library/adapter/base/BaseQuickAdapter;", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Lcom/carbit/map/sdk/databinding/ItemSearchHistoryBinding;", "()V", "TAG", "", "convert", "", "holder", "item", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchHistoryAdapter extends BaseQuickAdapter<SearchResultItem, BaseDataBindingHolder<ItemSearchHistoryBinding>> {

    @NotNull
    private final String TAG;

    public SearchHistoryAdapter() {
        super(R.layout.item_search_history, null, 2, null);
        this.TAG = "SearchHistoryAdapter";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ItemSearchHistoryBinding> holder, @NotNull SearchResultItem item) {
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        ItemSearchHistoryBinding itemSearchHistoryBinding = (ItemSearchHistoryBinding) holder.getDataBinding();
        if (itemSearchHistoryBinding != null) {
            itemSearchHistoryBinding.setItem(item);
            if (item.isHistoryWord()) {
                itemSearchHistoryBinding.ivIcon.setImageResource(R.drawable.ic_search);
            } else {
                itemSearchHistoryBinding.ivIcon.setImageResource(R.drawable.ic_history);
            }
            itemSearchHistoryBinding.executePendingBindings();
        }
    }
}
