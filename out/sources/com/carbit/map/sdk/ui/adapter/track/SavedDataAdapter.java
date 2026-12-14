package com.carbit.map.sdk.ui.adapter.track;

import android.graphics.Bitmap;
import androidx.databinding.ViewDataBinding;
import com.carbit.library.adapter.base.BaseMultiItemQuickAdapter;
import com.carbit.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ItemSavedPointBinding;
import com.carbit.map.sdk.databinding.ItemSavedPointLandBinding;
import com.carbit.map.sdk.databinding.ItemSavedTrackBinding;
import com.carbit.map.sdk.databinding.ItemSavedTrackLandBinding;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.entity.SavedData;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.utils.ImageUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/track/SavedDataAdapter;", "Lcom/carbit/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/carbit/map/sdk/entity/SavedData;", "Lcom/carbit/library/adapter/base/viewholder/BaseDataBindingHolder;", "Landroidx/databinding/ViewDataBinding;", "land", "", "(Z)V", "convert", "", "holder", "item", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SavedDataAdapter extends BaseMultiItemQuickAdapter<SavedData, BaseDataBindingHolder<ViewDataBinding>> {
    private final boolean land;

    @JvmOverloads
    public SavedDataAdapter() {
        this(false, 1, null);
    }

    public /* synthetic */ SavedDataAdapter(boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? true : z6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.carbit.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseDataBindingHolder<ViewDataBinding> holder, @NotNull SavedData item) {
        TrackEntity trackEntity;
        String id;
        String id2;
        WayPointEntity wayPointEntity;
        String id3;
        String id4;
        Intrinsics.j(holder, "holder");
        Intrinsics.j(item, "item");
        int itemViewType = holder.getItemViewType();
        Bitmap bitmapBitmap$default = null;
        if (itemViewType == 1) {
            TrackEntity trackEntity2 = item.getTrackEntity();
            if (trackEntity2 != null && (id2 = trackEntity2.getId()) != null) {
                bitmapBitmap$default = ImageUtil.bitmap$default(ImageUtil.INSTANCE, id2, null, 1, null);
            }
            if (bitmapBitmap$default == null && (trackEntity = item.getTrackEntity()) != null && (id = trackEntity.getId()) != null) {
                EventBus.getDefault().post(new MessageEvent(MessageType.SNAPSHOT_TRACK_IMAGE).put(id));
            }
            if (this.land) {
                ViewDataBinding dataBinding = holder.getDataBinding();
                if (dataBinding == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.databinding.ItemSavedTrackLandBinding");
                }
                ItemSavedTrackLandBinding itemSavedTrackLandBinding = (ItemSavedTrackLandBinding) dataBinding;
                itemSavedTrackLandBinding.setItem(item.getTrackEntity());
                itemSavedTrackLandBinding.ivSnapshot.setImageBitmap(bitmapBitmap$default);
                itemSavedTrackLandBinding.executePendingBindings();
                return;
            }
            ViewDataBinding dataBinding2 = holder.getDataBinding();
            if (dataBinding2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.databinding.ItemSavedTrackBinding");
            }
            ItemSavedTrackBinding itemSavedTrackBinding = (ItemSavedTrackBinding) dataBinding2;
            itemSavedTrackBinding.setItem(item.getTrackEntity());
            itemSavedTrackBinding.ivSnapshot.setImageBitmap(bitmapBitmap$default);
            itemSavedTrackBinding.executePendingBindings();
            return;
        }
        if (itemViewType != 2) {
            return;
        }
        WayPointEntity wayPointEntity2 = item.getWayPointEntity();
        if (wayPointEntity2 != null && (id4 = wayPointEntity2.getId()) != null) {
            bitmapBitmap$default = ImageUtil.bitmap$default(ImageUtil.INSTANCE, id4, null, 1, null);
        }
        if (bitmapBitmap$default == null && (wayPointEntity = item.getWayPointEntity()) != null && (id3 = wayPointEntity.getId()) != null) {
            EventBus.getDefault().post(new MessageEvent(MessageType.SNAPSHOT_WAY_POINT_IMAGE).put(id3));
        }
        if (this.land) {
            ViewDataBinding dataBinding3 = holder.getDataBinding();
            if (dataBinding3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.databinding.ItemSavedPointLandBinding");
            }
            ItemSavedPointLandBinding itemSavedPointLandBinding = (ItemSavedPointLandBinding) dataBinding3;
            itemSavedPointLandBinding.setItem(item.getWayPointEntity());
            itemSavedPointLandBinding.ivSnapshot.setImageBitmap(bitmapBitmap$default);
            itemSavedPointLandBinding.executePendingBindings();
            return;
        }
        ViewDataBinding dataBinding4 = holder.getDataBinding();
        if (dataBinding4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.carbit.map.sdk.databinding.ItemSavedPointBinding");
        }
        ItemSavedPointBinding itemSavedPointBinding = (ItemSavedPointBinding) dataBinding4;
        itemSavedPointBinding.setItem(item.getWayPointEntity());
        itemSavedPointBinding.ivSnapshot.setImageBitmap(bitmapBitmap$default);
        itemSavedPointBinding.executePendingBindings();
    }

    @JvmOverloads
    public SavedDataAdapter(boolean z6) {
        super(null, 1, null);
        this.land = z6;
        addItemType(1, z6 ? R.layout.item_saved_track_land : R.layout.item_saved_track);
        addItemType(2, z6 ? R.layout.item_saved_point_land : R.layout.item_saved_point);
    }
}
