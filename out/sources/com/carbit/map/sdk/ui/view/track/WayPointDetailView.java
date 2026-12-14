package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.util.AttributeSet;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewWayPointDetailBinding;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.ui.view.CustomView;
import com.mapbox.geojson.Feature;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/WayPointDetailView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewWayPointDetailBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "entity", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/carbit/map/sdk/db/entity/WayPointEntity;)V", "getEntity", "()Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "feature", "Lcom/mapbox/geojson/Feature;", "getFeature", "()Lcom/mapbox/geojson/Feature;", "setFeature", "(Lcom/mapbox/geojson/Feature;)V", "wayPointEntity", "getWayPointEntity", "setWayPointEntity", "(Lcom/carbit/map/sdk/db/entity/WayPointEntity;)V", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class WayPointDetailView extends CustomView<ViewWayPointDetailBinding> {

    @NotNull
    private final WayPointEntity entity;
    public Feature feature;
    public WayPointEntity wayPointEntity;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WayPointDetailView(@NotNull Context context, @NotNull WayPointEntity entity) {
        this(context, null, entity, 2, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(entity, "entity");
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    @NotNull
    public final WayPointEntity getEntity() {
        return this.entity;
    }

    @NotNull
    public final Feature getFeature() {
        Feature feature = this.feature;
        if (feature != null) {
            return feature;
        }
        Intrinsics.B("feature");
        return null;
    }

    @NotNull
    public final WayPointEntity getWayPointEntity() {
        WayPointEntity wayPointEntity = this.wayPointEntity;
        if (wayPointEntity != null) {
            return wayPointEntity;
        }
        Intrinsics.B("wayPointEntity");
        return null;
    }

    public final void setFeature(@NotNull Feature feature) {
        Intrinsics.j(feature, "<set-?>");
        this.feature = feature;
    }

    public final void setWayPointEntity(@NotNull WayPointEntity wayPointEntity) {
        Intrinsics.j(wayPointEntity, "<set-?>");
        this.wayPointEntity = wayPointEntity;
    }

    public /* synthetic */ WayPointDetailView(Context context, AttributeSet attributeSet, WayPointEntity wayPointEntity, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, wayPointEntity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WayPointDetailView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull WayPointEntity entity) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(entity, "entity");
        this.entity = entity;
        inflate(R.layout.view_way_point_detail);
        getMBinding().setName(entity.getName());
        getMBinding().setLatitude(NumberUtilsKt.digits$default(entity.getPoint().latitude(), 5, 0, 2, (Object) null));
        getMBinding().setLongitude(NumberUtilsKt.digits$default(entity.getPoint().longitude(), 5, 0, 2, (Object) null));
        getMBinding().btnIcon.setImageDrawable(WayPointEntity.getDrawable$default(entity, context, 0, 2, null));
    }
}
