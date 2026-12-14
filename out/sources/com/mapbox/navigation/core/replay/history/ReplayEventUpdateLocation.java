package com.mapbox.navigation.core.replay.history;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayEventUpdateLocation;", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "eventTimestamp", "", EasyDriveProp.LOC, "Lcom/mapbox/navigation/core/replay/history/ReplayEventLocation;", "(DLcom/mapbox/navigation/core/replay/history/ReplayEventLocation;)V", "getEventTimestamp", "()D", "getLocation", "()Lcom/mapbox/navigation/core/replay/history/ReplayEventLocation;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ReplayEventUpdateLocation implements ReplayEventBase {

    @SerializedName("event_timestamp")
    private final double eventTimestamp;

    @SerializedName(EasyDriveProp.LOC)
    @NotNull
    private final ReplayEventLocation location;

    public ReplayEventUpdateLocation(double d7, @NotNull ReplayEventLocation location) {
        Intrinsics.j(location, "location");
        this.eventTimestamp = d7;
        this.location = location;
    }

    public static /* synthetic */ ReplayEventUpdateLocation copy$default(ReplayEventUpdateLocation replayEventUpdateLocation, double d7, ReplayEventLocation replayEventLocation, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = replayEventUpdateLocation.getEventTimestamp();
        }
        if ((i7 & 2) != 0) {
            replayEventLocation = replayEventUpdateLocation.location;
        }
        return replayEventUpdateLocation.copy(d7, replayEventLocation);
    }

    public final double component1() {
        return getEventTimestamp();
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReplayEventLocation getLocation() {
        return this.location;
    }

    @NotNull
    public final ReplayEventUpdateLocation copy(double eventTimestamp, @NotNull ReplayEventLocation location) {
        Intrinsics.j(location, "location");
        return new ReplayEventUpdateLocation(eventTimestamp, location);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplayEventUpdateLocation)) {
            return false;
        }
        ReplayEventUpdateLocation replayEventUpdateLocation = (ReplayEventUpdateLocation) other;
        return Intrinsics.e(Double.valueOf(getEventTimestamp()), Double.valueOf(replayEventUpdateLocation.getEventTimestamp())) && Intrinsics.e(this.location, replayEventUpdateLocation.location);
    }

    @Override // com.mapbox.navigation.core.replay.history.ReplayEventBase
    public double getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    public final ReplayEventLocation getLocation() {
        return this.location;
    }

    public int hashCode() {
        return (Double.hashCode(getEventTimestamp()) * 31) + this.location.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReplayEventUpdateLocation(eventTimestamp=" + getEventTimestamp() + ", location=" + this.location + ')';
    }
}
