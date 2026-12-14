package com.mapbox.navigation.copilot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/copilot/NavFeedbackSubmittedEvent;", "Lcom/mapbox/navigation/copilot/HistoryEvent;", "navFeedbackSubmitted", "Lcom/mapbox/navigation/copilot/NavFeedbackSubmitted;", "(Lcom/mapbox/navigation/copilot/NavFeedbackSubmitted;)V", "getNavFeedbackSubmitted", "()Lcom/mapbox/navigation/copilot/NavFeedbackSubmitted;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class NavFeedbackSubmittedEvent extends HistoryEvent {

    @NotNull
    private final NavFeedbackSubmitted navFeedbackSubmitted;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavFeedbackSubmittedEvent(@NotNull NavFeedbackSubmitted navFeedbackSubmitted) {
        super(HistoryEventsKt.NAV_FEEDBACK_SUBMITTED_EVENT_NAME, navFeedbackSubmitted, null);
        Intrinsics.j(navFeedbackSubmitted, "navFeedbackSubmitted");
        this.navFeedbackSubmitted = navFeedbackSubmitted;
    }

    public static /* synthetic */ NavFeedbackSubmittedEvent copy$default(NavFeedbackSubmittedEvent navFeedbackSubmittedEvent, NavFeedbackSubmitted navFeedbackSubmitted, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            navFeedbackSubmitted = navFeedbackSubmittedEvent.navFeedbackSubmitted;
        }
        return navFeedbackSubmittedEvent.copy(navFeedbackSubmitted);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NavFeedbackSubmitted getNavFeedbackSubmitted() {
        return this.navFeedbackSubmitted;
    }

    @NotNull
    public final NavFeedbackSubmittedEvent copy(@NotNull NavFeedbackSubmitted navFeedbackSubmitted) {
        Intrinsics.j(navFeedbackSubmitted, "navFeedbackSubmitted");
        return new NavFeedbackSubmittedEvent(navFeedbackSubmitted);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NavFeedbackSubmittedEvent) && Intrinsics.e(this.navFeedbackSubmitted, ((NavFeedbackSubmittedEvent) other).navFeedbackSubmitted);
    }

    @NotNull
    public final NavFeedbackSubmitted getNavFeedbackSubmitted() {
        return this.navFeedbackSubmitted;
    }

    public int hashCode() {
        return this.navFeedbackSubmitted.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavFeedbackSubmittedEvent(navFeedbackSubmitted=" + this.navFeedbackSubmitted + ')';
    }
}
