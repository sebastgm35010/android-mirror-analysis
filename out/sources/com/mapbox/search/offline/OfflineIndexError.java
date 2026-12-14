package com.mapbox.search.offline;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.search.offline.OfflineIndexErrorEvent, reason: from toString */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/offline/OfflineIndexErrorEvent;", "", "regionId", "", "dataset", WiseOpenHianalyticsData.UNION_VERSION, "tile", CrashHianalyticsData.MESSAGE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDataset", "()Ljava/lang/String;", "getMessage", "getRegionId", "getTile", "getVersion", "equals", "", "other", "hashCode", "", "toString", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineIndexError {

    @NotNull
    private final String dataset;

    @NotNull
    private final String message;

    @NotNull
    private final String regionId;

    @NotNull
    private final String tile;

    @NotNull
    private final String version;

    public OfflineIndexError(@NotNull String regionId, @NotNull String dataset, @NotNull String version, @NotNull String tile, @NotNull String message) {
        Intrinsics.j(regionId, "regionId");
        Intrinsics.j(dataset, "dataset");
        Intrinsics.j(version, "version");
        Intrinsics.j(tile, "tile");
        Intrinsics.j(message, "message");
        this.regionId = regionId;
        this.dataset = dataset;
        this.version = version;
        this.tile = tile;
        this.message = message;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(OfflineIndexError.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.offline.OfflineIndexErrorEvent");
        }
        OfflineIndexError offlineIndexError = (OfflineIndexError) other;
        return Intrinsics.e(this.regionId, offlineIndexError.regionId) && Intrinsics.e(this.dataset, offlineIndexError.dataset) && Intrinsics.e(this.version, offlineIndexError.version) && Intrinsics.e(this.tile, offlineIndexError.tile) && Intrinsics.e(this.message, offlineIndexError.message);
    }

    @NotNull
    public final String getDataset() {
        return this.dataset;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final String getTile() {
        return this.tile;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((((this.regionId.hashCode() * 31) + this.dataset.hashCode()) * 31) + this.version.hashCode()) * 31) + this.tile.hashCode()) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfflineIndexError(regionId='" + this.regionId + "', dataset='" + this.dataset + "', version='" + this.version + "', tile='" + this.tile + "', message='" + this.message + "')";
    }
}
