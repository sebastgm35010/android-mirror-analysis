package com.mapbox.navigation.ui.maneuver.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0017B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0005H\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;", "", "isActive", "", "drivingSide", "", "directions", "", "activeDirection", "(ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getActiveDirection", "()Ljava/lang/String;", "getDirections", "()Ljava/util/List;", "getDrivingSide", "()Z", "equals", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator$Builder;", "toString", "Builder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaneIndicator {

    @Nullable
    private final String activeDirection;

    @NotNull
    private final List<String> directions;

    @NotNull
    private final String drivingSide;
    private final boolean isActive;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\u0005\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator$Builder;", "", "()V", "activeDirection", "", "directions", "", "drivingSide", "isActive", "", "build", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private String activeDirection;

        @NotNull
        private List<String> directions = f.k();

        @NotNull
        private String drivingSide = "";
        private boolean isActive;

        @NotNull
        public final Builder activeDirection(@Nullable String activeDirection) {
            this.activeDirection = activeDirection;
            return this;
        }

        @NotNull
        public final LaneIndicator build() {
            return new LaneIndicator(this.isActive, this.drivingSide, this.directions, this.activeDirection, null);
        }

        @NotNull
        public final Builder directions(@NotNull List<String> directions) {
            Intrinsics.j(directions, "directions");
            this.directions = directions;
            return this;
        }

        @NotNull
        public final Builder drivingSide(@NotNull String drivingSide) {
            Intrinsics.j(drivingSide, "drivingSide");
            this.drivingSide = drivingSide;
            return this;
        }

        @NotNull
        public final Builder isActive(boolean isActive) {
            this.isActive = isActive;
            return this;
        }
    }

    public /* synthetic */ LaneIndicator(boolean z6, String str, List list, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, str, list, str2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(LaneIndicator.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.LaneIndicator");
        }
        LaneIndicator laneIndicator = (LaneIndicator) other;
        return this.isActive == laneIndicator.isActive && Intrinsics.e(this.directions, laneIndicator.directions) && Intrinsics.e(this.drivingSide, laneIndicator.drivingSide) && Intrinsics.e(this.activeDirection, laneIndicator.activeDirection);
    }

    @Nullable
    public final String getActiveDirection() {
        return this.activeDirection;
    }

    @NotNull
    public final List<String> getDirections() {
        return this.directions;
    }

    @NotNull
    public final String getDrivingSide() {
        return this.drivingSide;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.isActive) * 31) + this.directions.hashCode()) * 31) + this.drivingSide.hashCode()) * 31;
        String str = this.activeDirection;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isActive, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().isActive(this.isActive).directions(this.directions).drivingSide(this.drivingSide).activeDirection(this.activeDirection);
    }

    @NotNull
    public String toString() {
        return "LaneIndicator(isActive=" + this.isActive + ", directions=" + this.directions + ", drivingSide=" + this.drivingSide + ", activeDirection=" + ((Object) this.activeDirection) + ')';
    }

    private LaneIndicator(boolean z6, String str, List<String> list, String str2) {
        this.isActive = z6;
        this.drivingSide = str;
        this.directions = list;
        this.activeDirection = str2;
    }

    /* synthetic */ LaneIndicator(boolean z6, String str, List list, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, str, list, (i7 & 8) != 0 ? null : str2);
    }
}
