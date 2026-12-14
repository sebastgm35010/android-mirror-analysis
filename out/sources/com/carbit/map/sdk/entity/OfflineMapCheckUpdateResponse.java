package com.carbit.map.sdk.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/carbit/map/sdk/entity/OfflineMapCheckUpdateResponse;", "", "osm", "Lcom/carbit/map/sdk/entity/OfflineMap;", "contours", "trial", "(Lcom/carbit/map/sdk/entity/OfflineMap;Lcom/carbit/map/sdk/entity/OfflineMap;Lcom/carbit/map/sdk/entity/OfflineMap;)V", "getContours", "()Lcom/carbit/map/sdk/entity/OfflineMap;", "setContours", "(Lcom/carbit/map/sdk/entity/OfflineMap;)V", "getOsm", "setOsm", "getTrial", "setTrial", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class OfflineMapCheckUpdateResponse {

    @SerializedName("contours")
    @Nullable
    private OfflineMap contours;

    @SerializedName("offline_map")
    @Nullable
    private OfflineMap osm;

    @SerializedName("trial")
    @Nullable
    private OfflineMap trial;

    public OfflineMapCheckUpdateResponse(@Nullable OfflineMap offlineMap, @Nullable OfflineMap offlineMap2, @Nullable OfflineMap offlineMap3) {
        this.osm = offlineMap;
        this.contours = offlineMap2;
        this.trial = offlineMap3;
    }

    public static /* synthetic */ OfflineMapCheckUpdateResponse copy$default(OfflineMapCheckUpdateResponse offlineMapCheckUpdateResponse, OfflineMap offlineMap, OfflineMap offlineMap2, OfflineMap offlineMap3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            offlineMap = offlineMapCheckUpdateResponse.osm;
        }
        if ((i7 & 2) != 0) {
            offlineMap2 = offlineMapCheckUpdateResponse.contours;
        }
        if ((i7 & 4) != 0) {
            offlineMap3 = offlineMapCheckUpdateResponse.trial;
        }
        return offlineMapCheckUpdateResponse.copy(offlineMap, offlineMap2, offlineMap3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OfflineMap getOsm() {
        return this.osm;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OfflineMap getContours() {
        return this.contours;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OfflineMap getTrial() {
        return this.trial;
    }

    @NotNull
    public final OfflineMapCheckUpdateResponse copy(@Nullable OfflineMap osm, @Nullable OfflineMap contours, @Nullable OfflineMap trial) {
        return new OfflineMapCheckUpdateResponse(osm, contours, trial);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineMapCheckUpdateResponse)) {
            return false;
        }
        OfflineMapCheckUpdateResponse offlineMapCheckUpdateResponse = (OfflineMapCheckUpdateResponse) other;
        return Intrinsics.e(this.osm, offlineMapCheckUpdateResponse.osm) && Intrinsics.e(this.contours, offlineMapCheckUpdateResponse.contours) && Intrinsics.e(this.trial, offlineMapCheckUpdateResponse.trial);
    }

    @Nullable
    public final OfflineMap getContours() {
        return this.contours;
    }

    @Nullable
    public final OfflineMap getOsm() {
        return this.osm;
    }

    @Nullable
    public final OfflineMap getTrial() {
        return this.trial;
    }

    public int hashCode() {
        OfflineMap offlineMap = this.osm;
        int iHashCode = (offlineMap == null ? 0 : offlineMap.hashCode()) * 31;
        OfflineMap offlineMap2 = this.contours;
        int iHashCode2 = (iHashCode + (offlineMap2 == null ? 0 : offlineMap2.hashCode())) * 31;
        OfflineMap offlineMap3 = this.trial;
        return iHashCode2 + (offlineMap3 != null ? offlineMap3.hashCode() : 0);
    }

    public final void setContours(@Nullable OfflineMap offlineMap) {
        this.contours = offlineMap;
    }

    public final void setOsm(@Nullable OfflineMap offlineMap) {
        this.osm = offlineMap;
    }

    public final void setTrial(@Nullable OfflineMap offlineMap) {
        this.trial = offlineMap;
    }

    @NotNull
    public String toString() {
        return "OfflineMapCheckUpdateResponse(osm=" + this.osm + ", contours=" + this.contours + ", trial=" + this.trial + ')';
    }
}
