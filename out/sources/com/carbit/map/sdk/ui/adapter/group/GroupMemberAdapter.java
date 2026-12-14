package com.carbit.map.sdk.ui.adapter.group;

import com.bumptech.glide.Glide;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemGroupMemberBinding;
import com.carbit.map.sdk.entity.GroupMember;
import com.carbit.map.sdk.utils.GroupUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0005J\u001e\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/group/GroupMemberAdapter;", "Lcom/carbit/library/adapter/base/BaseQuickAdapter;", "Lcom/carbit/map/sdk/entity/GroupMember;", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Lcom/carbit/map/sdk/databinding/ItemGroupMemberBinding;", "()V", "locationBearing", "", "getLocationBearing", "()D", "setLocationBearing", "(D)V", "convert", "", "holder", "item", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupMemberAdapter extends BaseQuickAdapter<GroupMember, BaseDataBindingHolder<ItemGroupMemberBinding>> {

    @NotNull
    private static final String TAG = "GroupMemberAdapter";
    private double locationBearing;

    public GroupMemberAdapter() {
        super(R.layout.item_group_member, null, 2, null);
    }

    public final double getLocationBearing() {
        return this.locationBearing;
    }

    public final void setLocationBearing(double d7) {
        this.locationBearing = d7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ItemGroupMemberBinding> holder, @NotNull GroupMember item) {
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        ItemGroupMemberBinding itemGroupMemberBinding = (ItemGroupMemberBinding) holder.getDataBinding();
        if (itemGroupMemberBinding != null) {
            item.getUserId();
            GroupUtil groupUtil = GroupUtil.INSTANCE;
            groupUtil.getUserId();
            String avatar = item.getAvatar();
            if (avatar != null) {
                Glide.with(getContext()).load(avatar).placeholder(R.drawable.ic_avatar_default).circleCrop().into(itemGroupMemberBinding.ivAvatar);
            }
            itemGroupMemberBinding.setMe(Boolean.valueOf(item.getUserId() == groupUtil.getUserId()));
            itemGroupMemberBinding.setSelected(Boolean.valueOf(item.getSelect()));
            itemGroupMemberBinding.setNoGps(Boolean.valueOf(item.getPoint() == null));
            itemGroupMemberBinding.setNickName(item.getNickName());
        }
    }
}
