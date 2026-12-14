package com.mapbox.navigation.copilot;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mapbox/navigation/copilot/GoingToForegroundEvent;", "Lcom/mapbox/navigation/copilot/HistoryEvent;", "()V", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GoingToForegroundEvent extends HistoryEvent {

    @NotNull
    public static final GoingToForegroundEvent INSTANCE = new GoingToForegroundEvent();

    private GoingToForegroundEvent() {
        super(HistoryEventsKt.GOING_TO_FOREGROUND_EVENT_NAME, GoingToForeground.INSTANCE, null);
    }
}
