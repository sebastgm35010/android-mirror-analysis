package com.mapbox.navigation.core.replay.history;

import androidx.core.app.NotificationCompat;
import com.mapbox.navigation.core.history.model.HistoryEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayHistoryEventMapper;", "Event", "Lcom/mapbox/navigation/core/history/model/HistoryEvent;", "", "map", "Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", NotificationCompat.CATEGORY_EVENT, "(Lcom/mapbox/navigation/core/history/model/HistoryEvent;)Lcom/mapbox/navigation/core/replay/history/ReplayEventBase;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ReplayHistoryEventMapper<Event extends HistoryEvent> {
    @Nullable
    ReplayEventBase map(@NotNull Event event);
}
