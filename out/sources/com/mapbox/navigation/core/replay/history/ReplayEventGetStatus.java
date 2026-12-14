package com.mapbox.navigation.core.replay.history;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayEventGetStatus;", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "eventTimestamp", "", "(D)V", "getEventTimestamp", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ReplayEventGetStatus implements ReplayEventBase {

    @SerializedName("event_timestamp")
    private final double eventTimestamp;

    public ReplayEventGetStatus(double d7) {
        this.eventTimestamp = d7;
    }

    public static /* synthetic */ ReplayEventGetStatus copy$default(ReplayEventGetStatus replayEventGetStatus, double d7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = replayEventGetStatus.getEventTimestamp();
        }
        return replayEventGetStatus.copy(d7);
    }

    public final double component1() {
        return getEventTimestamp();
    }

    @NotNull
    public final ReplayEventGetStatus copy(double eventTimestamp) {
        return new ReplayEventGetStatus(eventTimestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReplayEventGetStatus) && Intrinsics.e(Double.valueOf(getEventTimestamp()), Double.valueOf(((ReplayEventGetStatus) other).getEventTimestamp()));
    }

    @Override // com.mapbox.navigation.core.replay.history.ReplayEventBase
    public double getEventTimestamp() {
        return this.eventTimestamp;
    }

    public int hashCode() {
        return Double.hashCode(getEventTimestamp());
    }

    @NotNull
    public String toString() {
        return "ReplayEventGetStatus(eventTimestamp=" + getEventTimestamp() + ')';
    }
}
