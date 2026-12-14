package com.mapbox.search.offline;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.navigation.base.trip.model.eh.EHorizonResultType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0015B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/mapbox/search/offline/OfflineIndexChangeEvent;", "", "type", "Lcom/mapbox/search/offline/OfflineIndexChangeEvent$EventType;", "regionId", "", "dataset", WiseOpenHianalyticsData.UNION_VERSION, "(Lcom/mapbox/search/offline/OfflineIndexChangeEvent$EventType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDataset", "()Ljava/lang/String;", "getRegionId", "getType", "()Lcom/mapbox/search/offline/OfflineIndexChangeEvent$EventType;", "getVersion", "equals", "", "other", "hashCode", "", "toString", "EventType", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineIndexChangeEvent {

    @NotNull
    private final String dataset;

    @NotNull
    private final String regionId;

    @NotNull
    private final EventType type;

    @NotNull
    private final String version;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mapbox/search/offline/OfflineIndexChangeEvent$EventType;", "", "(Ljava/lang/String;I)V", "ADD", EHorizonResultType.UPDATE, "REMOVE", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum EventType {
        ADD,
        UPDATE,
        REMOVE
    }

    public OfflineIndexChangeEvent(@NotNull EventType type, @NotNull String regionId, @NotNull String dataset, @NotNull String version) {
        Intrinsics.j(type, "type");
        Intrinsics.j(regionId, "regionId");
        Intrinsics.j(dataset, "dataset");
        Intrinsics.j(version, "version");
        this.type = type;
        this.regionId = regionId;
        this.dataset = dataset;
        this.version = version;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(OfflineIndexChangeEvent.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.offline.OfflineIndexChangeEvent");
        }
        OfflineIndexChangeEvent offlineIndexChangeEvent = (OfflineIndexChangeEvent) other;
        return this.type == offlineIndexChangeEvent.type && Intrinsics.e(this.regionId, offlineIndexChangeEvent.regionId) && Intrinsics.e(this.dataset, offlineIndexChangeEvent.dataset) && Intrinsics.e(this.version, offlineIndexChangeEvent.version);
    }

    @NotNull
    public final String getDataset() {
        return this.dataset;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final EventType getType() {
        return this.type;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((this.type.hashCode() * 31) + this.regionId.hashCode()) * 31) + this.dataset.hashCode()) * 31) + this.version.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfflineIndexChangeEvent(type=" + this.type + ", regionId='" + this.regionId + "', dataset='" + this.dataset + "', version='" + this.version + "')";
    }
}
