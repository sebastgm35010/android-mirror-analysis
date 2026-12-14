package com.carbit.map.sdk.ui.adapter;

import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.carbit.base.ui.binding_adapter.TextViewBindingAdapter;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemIconPickerBinding;
import com.carbit.map.sdk.enums.LayerIconType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/IconPickerAdapter;", "Lcom/carbit/library/adapter/base/BaseQuickAdapter;", "Lcom/carbit/map/sdk/enums/LayerIconType;", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Lcom/carbit/map/sdk/databinding/ItemIconPickerBinding;", "()V", "selectPosition", "", "getSelectPosition", "()I", "setSelectPosition", "(I)V", "seleted", "getSeleted", "()Lcom/carbit/map/sdk/enums/LayerIconType;", "setSeleted", "(Lcom/carbit/map/sdk/enums/LayerIconType;)V", "convert", "", "holder", "item", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IconPickerAdapter extends BaseQuickAdapter<LayerIconType, BaseDataBindingHolder<ItemIconPickerBinding>> {
    private int selectPosition;

    @NotNull
    private LayerIconType seleted;

    public IconPickerAdapter() {
        super(R.layout.item_icon_picker, null, 2, null);
        this.seleted = LayerIconType.CAMPSITE;
    }

    public final int getSelectPosition() {
        return this.selectPosition;
    }

    @NotNull
    public final LayerIconType getSeleted() {
        return this.seleted;
    }

    public final void setSelectPosition(int i7) {
        this.selectPosition = i7;
    }

    public final void setSeleted(@NotNull LayerIconType layerIconType) {
        Intrinsics.j(layerIconType, "<set-?>");
        this.seleted = layerIconType;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ItemIconPickerBinding> holder, @NotNull LayerIconType item) {
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        ItemIconPickerBinding itemIconPickerBinding = (ItemIconPickerBinding) holder.getDataBinding();
        if (itemIconPickerBinding != null) {
            itemIconPickerBinding.tvIcon.setText(getContext().getResources().getString(item.getStrId()));
            VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(getContext().getResources(), item.getResId(), null);
            if (item == this.seleted) {
                this.selectPosition = holder.getLayoutPosition();
                if (vectorDrawableCompatCreate != null) {
                    vectorDrawableCompatCreate.setTint(getContext().getResources().getColor(R.color.tab_selected_text));
                }
            } else if (vectorDrawableCompatCreate != null) {
                vectorDrawableCompatCreate.setTint(getContext().getResources().getColor(R.color.text_1_color));
            }
            int dimension = (int) getContext().getResources().getDimension(R.dimen.dp_32);
            itemIconPickerBinding.tvIcon.setCompoundDrawables(null, TextViewBindingAdapter.INSTANCE.reSize(vectorDrawableCompatCreate, Integer.valueOf(dimension), Integer.valueOf(dimension)), null, null);
            itemIconPickerBinding.tvIcon.setSelected(item == this.seleted);
        }
    }
}
