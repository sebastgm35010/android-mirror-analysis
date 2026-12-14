package com.carbit.map.sdk.entity;

import com.carbit.library.adapter.base.entity.MultiItemEntity;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/carbit/map/sdk/entity/SavedData;", "Lcom/carbit/library/adapter/base/entity/MultiItemEntity;", "itemType", "", "trackEntity", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "wayPointEntity", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "(ILcom/carbit/map/sdk/db/entity/TrackEntity;Lcom/carbit/map/sdk/db/entity/WayPointEntity;)V", "getItemType", "()I", "getTrackEntity", "()Lcom/carbit/map/sdk/db/entity/TrackEntity;", "setTrackEntity", "(Lcom/carbit/map/sdk/db/entity/TrackEntity;)V", "getWayPointEntity", "()Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "setWayPointEntity", "(Lcom/carbit/map/sdk/db/entity/WayPointEntity;)V", "getTime", "", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SavedData implements MultiItemEntity {
    public static final int TYPE_POINT = 2;
    public static final int TYPE_TRACK = 1;
    private final int itemType;

    @Nullable
    private TrackEntity trackEntity;

    @Nullable
    private WayPointEntity wayPointEntity;

    public SavedData(int i7, @Nullable TrackEntity trackEntity, @Nullable WayPointEntity wayPointEntity) {
        this.itemType = i7;
        this.trackEntity = trackEntity;
        this.wayPointEntity = wayPointEntity;
    }

    @Override // com.carbit.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public final long getTime() {
        if (getItemType() == 1) {
            TrackEntity trackEntity = this.trackEntity;
            Intrinsics.g(trackEntity);
            return trackEntity.getTime();
        }
        WayPointEntity wayPointEntity = this.wayPointEntity;
        Intrinsics.g(wayPointEntity);
        return wayPointEntity.getTime();
    }

    @Nullable
    public final TrackEntity getTrackEntity() {
        return this.trackEntity;
    }

    @Nullable
    public final WayPointEntity getWayPointEntity() {
        return this.wayPointEntity;
    }

    public final void setTrackEntity(@Nullable TrackEntity trackEntity) {
        this.trackEntity = trackEntity;
    }

    public final void setWayPointEntity(@Nullable WayPointEntity wayPointEntity) {
        this.wayPointEntity = wayPointEntity;
    }

    public /* synthetic */ SavedData(int i7, TrackEntity trackEntity, WayPointEntity wayPointEntity, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, (i8 & 2) != 0 ? null : trackEntity, (i8 & 4) != 0 ? null : wayPointEntity);
    }
}
