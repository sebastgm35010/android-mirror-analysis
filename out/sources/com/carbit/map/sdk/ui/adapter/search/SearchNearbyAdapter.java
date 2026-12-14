package com.carbit.map.sdk.ui.adapter.search;

import androidx.databinding.ViewDataBinding;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemSearchNearbyBinding;
import com.carbit.map.sdk.databinding.ItemSearchNearbyLandBinding;
import com.carbit.map.sdk.entity.SearchNearbyItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u000f\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/search/SearchNearbyAdapter;", "Lcom/carbit/library/adapter/base/BaseQuickAdapter;", "Lcom/carbit/map/sdk/entity/SearchNearbyItem;", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Landroidx/databinding/ViewDataBinding;", "land", "", "(Z)V", "TAG", "", "convert", "", "holder", "item", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchNearbyAdapter extends BaseQuickAdapter<SearchNearbyItem, BaseDataBindingHolder<ViewDataBinding>> {

    @NotNull
    private final String TAG;
    private final boolean land;

    public SearchNearbyAdapter() {
        this(false, 1, null);
    }

    public /* synthetic */ SearchNearbyAdapter(boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? true : z6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ViewDataBinding> holder, @NotNull SearchNearbyItem item) {
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        if (this.land) {
            ViewDataBinding dataBinding = holder.getDataBinding();
            if (dataBinding == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.databinding.ItemSearchNearbyLandBinding");
            }
            ItemSearchNearbyLandBinding itemSearchNearbyLandBinding = (ItemSearchNearbyLandBinding) dataBinding;
            itemSearchNearbyLandBinding.setItem(item);
            itemSearchNearbyLandBinding.ivCategoryIcon.setImageResource(item.getResId());
            itemSearchNearbyLandBinding.executePendingBindings();
            return;
        }
        ViewDataBinding dataBinding2 = holder.getDataBinding();
        if (dataBinding2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.databinding.ItemSearchNearbyBinding");
        }
        ItemSearchNearbyBinding itemSearchNearbyBinding = (ItemSearchNearbyBinding) dataBinding2;
        itemSearchNearbyBinding.setItem(item);
        itemSearchNearbyBinding.ivCategoryIcon.setImageResource(item.getResId());
        itemSearchNearbyBinding.executePendingBindings();
    }

    public SearchNearbyAdapter(boolean z6) {
        super(z6 ? R.layout.item_search_nearby_land : R.layout.item_search_nearby, null, 2, null);
        this.land = z6;
        this.TAG = "SearchNearbyAdapter";
    }
}
