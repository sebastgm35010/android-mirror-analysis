package com.carbit.map.sdk.ui.adapter.search;

import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemSearchRouteBinding;
import com.carbit.map.sdk.entity.SearchRouteItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u001e\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/search/SearchRouteAdapter;", "Lcom/carbit/library/adapter/base/BaseQuickAdapter;", "Lcom/carbit/map/sdk/entity/SearchRouteItem;", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Lcom/carbit/map/sdk/databinding/ItemSearchRouteBinding;", "()V", "selectIndex", "", "getSelectIndex", "()I", "setSelectIndex", "(I)V", "convert", "", "holder", "item", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchRouteAdapter extends BaseQuickAdapter<SearchRouteItem, BaseDataBindingHolder<ItemSearchRouteBinding>> {
    private int selectIndex;

    public SearchRouteAdapter() {
        super(R.layout.item_search_route, null, 2, null);
    }

    public final int getSelectIndex() {
        return this.selectIndex;
    }

    public final void setSelectIndex(int i7) {
        this.selectIndex = i7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ItemSearchRouteBinding> holder, @NotNull SearchRouteItem item) {
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        ItemSearchRouteBinding itemSearchRouteBinding = (ItemSearchRouteBinding) holder.getDataBinding();
        if (itemSearchRouteBinding != null) {
            itemSearchRouteBinding.setItem(item);
            itemSearchRouteBinding.setSelect(Boolean.valueOf(getItemPosition(item) == this.selectIndex));
            itemSearchRouteBinding.executePendingBindings();
            itemSearchRouteBinding.setTheLast(Boolean.valueOf(getItemPosition(item) != getData().size() - 1));
        }
    }
}
