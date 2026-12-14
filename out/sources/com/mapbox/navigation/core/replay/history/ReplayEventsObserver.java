package com.mapbox.navigation.core.replay.history;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayEventsObserver;", "", "replayEvents", "", com.umeng.analytics.pro.f.ax, "", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ReplayEventsObserver {
    void replayEvents(@NotNull List<? extends ReplayEventBase> events);
}
