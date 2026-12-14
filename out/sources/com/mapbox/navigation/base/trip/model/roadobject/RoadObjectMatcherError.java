package com.mapbox.navigation.base.trip.model.roadobject;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectMatcherError;", "", "roadObjectId", "", "error", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getRoadObjectId", "equals", "", "other", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadObjectMatcherError {

    @NotNull
    private final String error;

    @NotNull
    private final String roadObjectId;

    public RoadObjectMatcherError(@NotNull String roadObjectId, @NotNull String error) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(error, "error");
        this.roadObjectId = roadObjectId;
        this.error = error;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoadObjectMatcherError.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.roadobject.RoadObjectMatcherError");
        }
        RoadObjectMatcherError roadObjectMatcherError = (RoadObjectMatcherError) other;
        return Intrinsics.e(this.roadObjectId, roadObjectMatcherError.roadObjectId) && Intrinsics.e(this.error, roadObjectMatcherError.error);
    }

    @NotNull
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final String getRoadObjectId() {
        return this.roadObjectId;
    }

    public int hashCode() {
        return (this.roadObjectId.hashCode() * 31) + this.error.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoadObjectMatcherError(roadObjectId='" + this.roadObjectId + "', error='" + this.error + "')";
    }
}
