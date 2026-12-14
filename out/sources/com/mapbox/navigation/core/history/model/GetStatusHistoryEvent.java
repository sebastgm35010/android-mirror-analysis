package com.mapbox.navigation.core.history.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.history.model.HistoryEventGetStatus, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/core/history/model/HistoryEventGetStatus;", "Lcom/mapbox/navigation/core/history/model/HistoryEvent;", "eventTimestamp", "", "elapsedRealtimeNanos", "", "(DJ)V", "getElapsedRealtimeNanos", "()J", "getEventTimestamp", "()D", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GetStatusHistoryEvent implements HistoryEvent {
    private final long elapsedRealtimeNanos;
    private final double eventTimestamp;

    public GetStatusHistoryEvent(double d7, long j7) {
        this.eventTimestamp = d7;
        this.elapsedRealtimeNanos = j7;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(GetStatusHistoryEvent.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return this.elapsedRealtimeNanos == ((GetStatusHistoryEvent) other).elapsedRealtimeNanos;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.history.model.HistoryEventGetStatus");
    }

    public final long getElapsedRealtimeNanos() {
        return this.elapsedRealtimeNanos;
    }

    @Override // com.mapbox.navigation.core.history.model.HistoryEvent
    public double getEventTimestamp() {
        return this.eventTimestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.elapsedRealtimeNanos);
    }

    @NotNull
    public String toString() {
        return "GetStatusHistoryEvent(elapsedRealtimeNanos=" + this.elapsedRealtimeNanos + ')';
    }
}
