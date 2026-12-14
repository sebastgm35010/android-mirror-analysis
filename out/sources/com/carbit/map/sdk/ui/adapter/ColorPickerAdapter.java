package com.carbit.map.sdk.ui.adapter;

import android.graphics.Color;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemColorPickerBinding;
import com.carbit.map.sdk.enums.LayerColorType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/ColorPickerAdapter;", "Lcom/carbit/library/adapter/base/BaseQuickAdapter;", "Lcom/carbit/map/sdk/enums/LayerColorType;", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Lcom/carbit/map/sdk/databinding/ItemColorPickerBinding;", "()V", "selectPosition", "", "getSelectPosition", "()I", "setSelectPosition", "(I)V", "seleted", "getSeleted", "()Lcom/carbit/map/sdk/enums/LayerColorType;", "setSeleted", "(Lcom/carbit/map/sdk/enums/LayerColorType;)V", "convert", "", "holder", "item", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ColorPickerAdapter extends BaseQuickAdapter<LayerColorType, BaseDataBindingHolder<ItemColorPickerBinding>> {
    private int selectPosition;

    @NotNull
    private LayerColorType seleted;

    public ColorPickerAdapter() {
        super(R.layout.item_color_picker, null, 2, null);
        this.seleted = LayerColorType.BLUE;
    }

    public final int getSelectPosition() {
        return this.selectPosition;
    }

    @NotNull
    public final LayerColorType getSeleted() {
        return this.seleted;
    }

    public final void setSelectPosition(int i7) {
        this.selectPosition = i7;
    }

    public final void setSeleted(@NotNull LayerColorType layerColorType) {
        Intrinsics.j(layerColorType, "<set-?>");
        this.seleted = layerColorType;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ItemColorPickerBinding> holder, @NotNull LayerColorType item) {
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        ItemColorPickerBinding itemColorPickerBinding = (ItemColorPickerBinding) holder.getDataBinding();
        if (itemColorPickerBinding != null) {
            itemColorPickerBinding.setColor(Integer.valueOf(Color.parseColor(item.getValue())));
            itemColorPickerBinding.ivSelected.setVisibility(item == this.seleted ? 0 : 8);
            if (item == this.seleted) {
                this.selectPosition = holder.getLayoutPosition();
            }
        }
    }
}
