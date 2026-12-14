package com.carbit.group.bean.http;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/carbit/group/bean/http/LocationSharingRequest;", "", "locationSharing", "", "roomId", "", "(IJ)V", "getLocationSharing", "()I", "getRoomId", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "module_group_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class LocationSharingRequest {
    private final int locationSharing;
    private final long roomId;

    public LocationSharingRequest(int i7, long j7) {
        this.locationSharing = i7;
        this.roomId = j7;
    }

    public static /* synthetic */ LocationSharingRequest copy$default(LocationSharingRequest locationSharingRequest, int i7, long j7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = locationSharingRequest.locationSharing;
        }
        if ((i8 & 2) != 0) {
            j7 = locationSharingRequest.roomId;
        }
        return locationSharingRequest.copy(i7, j7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLocationSharing() {
        return this.locationSharing;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRoomId() {
        return this.roomId;
    }

    @NotNull
    public final LocationSharingRequest copy(int locationSharing, long roomId) {
        return new LocationSharingRequest(locationSharing, roomId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationSharingRequest)) {
            return false;
        }
        LocationSharingRequest locationSharingRequest = (LocationSharingRequest) other;
        return this.locationSharing == locationSharingRequest.locationSharing && this.roomId == locationSharingRequest.roomId;
    }

    public final int getLocationSharing() {
        return this.locationSharing;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.locationSharing) * 31) + Long.hashCode(this.roomId);
    }

    @NotNull
    public String toString() {
        return "LocationSharingRequest(locationSharing=" + this.locationSharing + ", roomId=" + this.roomId + ')';
    }
}
