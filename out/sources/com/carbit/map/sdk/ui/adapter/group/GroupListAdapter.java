package com.carbit.map.sdk.ui.adapter.group;

import com.carbit.group.bean.Group;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemGroupListBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \n2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¨\u0006\u000b"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/group/GroupListAdapter;", "Lcom/carbit/library/adapter/base/BaseQuickAdapter;", "Lcom/carbit/group/bean/Group;", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Lcom/carbit/map/sdk/databinding/ItemGroupListBinding;", "()V", "convert", "", "holder", "item", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupListAdapter extends BaseQuickAdapter<Group, BaseDataBindingHolder<ItemGroupListBinding>> {

    @NotNull
    private static final String TAG = "GroupListAdapter";

    public GroupListAdapter() {
        super(R.layout.item_group_list, null, 2, null);
        addChildClickViewIds(R.id.btn_setting);
        addChildClickViewIds(R.id.vg_group_info);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ItemGroupListBinding> holder, @NotNull Group item) {
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        ItemGroupListBinding itemGroupListBinding = (ItemGroupListBinding) holder.getDataBinding();
        if (itemGroupListBinding != null) {
            itemGroupListBinding.setItem(item);
            itemGroupListBinding.executePendingBindings();
        }
    }
}
