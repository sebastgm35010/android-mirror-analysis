package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.util.AttributeSet;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewTrackDetailBinding;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.ui.view.CustomView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/TrackDetailView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewTrackDetailBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "entity", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/carbit/map/sdk/db/entity/TrackEntity;)V", "getEntity", "()Lcom/carbit/map/sdk/db/entity/TrackEntity;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TrackDetailView extends CustomView<ViewTrackDetailBinding> {

    @NotNull
    private final TrackEntity entity;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TrackDetailView(@NotNull Context context, @NotNull TrackEntity entity) {
        this(context, null, entity, 2, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(entity, "entity");
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @NotNull
    public final TrackEntity getEntity() {
        return this.entity;
    }

    public /* synthetic */ TrackDetailView(Context context, AttributeSet attributeSet, TrackEntity trackEntity, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, trackEntity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TrackDetailView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull TrackEntity entity) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(entity, "entity");
        this.entity = entity;
        inflate(R.layout.view_track_detail);
        getMBinding().setEntity(entity);
    }
}
