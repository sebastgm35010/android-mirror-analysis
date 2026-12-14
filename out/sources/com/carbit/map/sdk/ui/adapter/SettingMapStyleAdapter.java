package com.carbit.map.sdk.ui.adapter;

import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemSettingMapStyleBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001e\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0014R\u000e\u0010\b\u001a\u00020\u0002X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/SettingMapStyleAdapter;", "Lcom/carbit/library/adapter/base/BaseQuickAdapter;", "", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Lcom/carbit/map/sdk/databinding/ItemSettingMapStyleBinding;", "data", "", "(Ljava/util/List;)V", "TAG", "selectIndex", "", "getSelectIndex", "()I", "setSelectIndex", "(I)V", "convert", "", "holder", "item", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SettingMapStyleAdapter extends BaseQuickAdapter<String, BaseDataBindingHolder<ItemSettingMapStyleBinding>> {

    @NotNull
    private final String TAG;
    private int selectIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingMapStyleAdapter(@NotNull List<String> data) {
        super(R.layout.item_setting_map_style, data);
        Intrinsics.j(data, "data");
        this.TAG = "SettingMapStyleAdapter";
        this.selectIndex = -1;
    }

    public final int getSelectIndex() {
        return this.selectIndex;
    }

    public final void setSelectIndex(int i7) {
        this.selectIndex = i7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ItemSettingMapStyleBinding> holder, @NotNull String item) {
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        ItemSettingMapStyleBinding itemSettingMapStyleBinding = (ItemSettingMapStyleBinding) holder.getDataBinding();
        if (itemSettingMapStyleBinding != null) {
            itemSettingMapStyleBinding.setItem(item);
            itemSettingMapStyleBinding.tvName.setSelected(holder.getAdapterPosition() == this.selectIndex);
            itemSettingMapStyleBinding.executePendingBindings();
        }
    }
}
