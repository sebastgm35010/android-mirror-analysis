package com.mapbox.navigation.core.replay.history;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayEvents;", "", com.umeng.analytics.pro.f.ax, "", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "(Ljava/util/List;)V", "getEvents", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ReplayEvents {

    @NotNull
    private final List<ReplayEventBase> events;

    public ReplayEvents(@NotNull List<ReplayEventBase> events) {
        Intrinsics.j(events, "events");
        this.events = events;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReplayEvents copy$default(ReplayEvents replayEvents, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = replayEvents.events;
        }
        return replayEvents.copy(list);
    }

    @NotNull
    public final List<ReplayEventBase> component1() {
        return this.events;
    }

    @NotNull
    public final ReplayEvents copy(@NotNull List<ReplayEventBase> events) {
        Intrinsics.j(events, "events");
        return new ReplayEvents(events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReplayEvents) && Intrinsics.e(this.events, ((ReplayEvents) other).events);
    }

    @NotNull
    public final List<ReplayEventBase> getEvents() {
        return this.events;
    }

    public int hashCode() {
        return this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReplayEvents(events=" + this.events + ')';
    }
}
