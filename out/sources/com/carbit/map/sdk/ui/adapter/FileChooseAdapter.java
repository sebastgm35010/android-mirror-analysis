package com.carbit.map.sdk.ui.adapter;

import com.blankj.utilcode.util.TimeUtils;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.library.adapter.base.BaseQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemUsbFileListBinding;
import com.carbit.map.sdk.utils.MbtilesFileUtilKt;
import com.carbit.map.server.MapResourceUtilKt;
import com.carbit.map.server.MbtilesInfo;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¨\u0006\n"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/FileChooseAdapter;", "Lcom/carbit/library/adapter/base/BaseQuickAdapter;", "Ljava/io/File;", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Lcom/carbit/map/sdk/databinding/ItemUsbFileListBinding;", "()V", "convert", "", "holder", "item", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FileChooseAdapter extends BaseQuickAdapter<File, BaseDataBindingHolder<ItemUsbFileListBinding>> {
    public FileChooseAdapter() {
        super(R.layout.item_usb_file_list, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ItemUsbFileListBinding> holder, @NotNull File item) throws Throwable {
        String area;
        String mapType;
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        ItemUsbFileListBinding itemUsbFileListBinding = (ItemUsbFileListBinding) holder.getDataBinding();
        if (itemUsbFileListBinding != null) {
            StringBuilder sb = new StringBuilder();
            MbtilesInfo info = MapResourceUtilKt.getInfo(item);
            sb.append((Object) ((info == null || (area = info.getArea()) == null) ? null : MbtilesFileUtilKt.fullName(area)));
            sb.append("   ");
            MbtilesInfo info2 = MapResourceUtilKt.getInfo(item);
            sb.append((Object) ((info2 == null || (mapType = info2.getMapType()) == null) ? null : MbtilesFileUtilKt.conversion(mapType)));
            itemUsbFileListBinding.setFileName(sb.toString());
        }
        ItemUsbFileListBinding itemUsbFileListBinding2 = (ItemUsbFileListBinding) holder.getDataBinding();
        if (itemUsbFileListBinding2 != null) {
            MbtilesInfo info3 = MapResourceUtilKt.getInfo(item);
            itemUsbFileListBinding2.setMapInfo(Intrinsics.s("v. ", info3 != null ? info3.getVersion() : null));
        }
        ItemUsbFileListBinding itemUsbFileListBinding3 = (ItemUsbFileListBinding) holder.getDataBinding();
        if (itemUsbFileListBinding3 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) item.getAbsolutePath());
            sb2.append(' ');
            sb2.append((Object) TimeUtils.millis2String(item.lastModified(), "yyyy-MM-dd HH:mm"));
            itemUsbFileListBinding3.setFileInfo(sb2.toString());
        }
        ItemUsbFileListBinding itemUsbFileListBinding4 = (ItemUsbFileListBinding) holder.getDataBinding();
        if (itemUsbFileListBinding4 == null) {
            return;
        }
        itemUsbFileListBinding4.setFileSize(NumberUtilsKt.fileSize(item.length()));
    }
}
