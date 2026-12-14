package com.mapbox.navigation.base.trip.model.roadobject;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectEnterExitInfo;", "", "roadObjectId", "", "enterFromStartOrExitFromEnd", "", "type", "", "(Ljava/lang/String;ZI)V", "getEnterFromStartOrExitFromEnd", "()Z", "getRoadObjectId", "()Ljava/lang/String;", "getType", "()I", "equals", "other", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadObjectEnterExitInfo {
    private final boolean enterFromStartOrExitFromEnd;

    @NotNull
    private final String roadObjectId;
    private final int type;

    public RoadObjectEnterExitInfo(@NotNull String roadObjectId, boolean z6, @RoadObjectType.Type int i7) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        this.roadObjectId = roadObjectId;
        this.enterFromStartOrExitFromEnd = z6;
        this.type = i7;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoadObjectEnterExitInfo.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.RoadObjectEnterExitInfo");
        }
        RoadObjectEnterExitInfo roadObjectEnterExitInfo = (RoadObjectEnterExitInfo) other;
        return Intrinsics.e(this.roadObjectId, roadObjectEnterExitInfo.roadObjectId) && this.enterFromStartOrExitFromEnd == roadObjectEnterExitInfo.enterFromStartOrExitFromEnd && this.type == roadObjectEnterExitInfo.type;
    }

    public final boolean getEnterFromStartOrExitFromEnd() {
        return this.enterFromStartOrExitFromEnd;
    }

    @NotNull
    public final String getRoadObjectId() {
        return this.roadObjectId;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.roadObjectId.hashCode() * 31) + Boolean.hashCode(this.enterFromStartOrExitFromEnd)) * 31) + Integer.hashCode(this.type);
    }

    @NotNull
    public String toString() {
        return "RoadObjectEnterExitInfo(roadObjectId='" + this.roadObjectId + "', enterFromStartOrExitFromEnd=" + this.enterFromStartOrExitFromEnd + ", type=" + this.type + ')';
    }
}
