package com.mapbox.navigation.core.telemetry.events;

import androidx.core.app.NotificationCompat;
import com.mapbox.common.TurnstileEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationAppUserTurnstileEvent;", "", NotificationCompat.CATEGORY_EVENT, "Lcom/mapbox/common/TurnstileEvent;", "(Lcom/mapbox/common/TurnstileEvent;)V", "getEvent$libnavigation_core_release", "()Lcom/mapbox/common/TurnstileEvent;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationAppUserTurnstileEvent {

    @NotNull
    private final TurnstileEvent event;

    public NavigationAppUserTurnstileEvent(@NotNull TurnstileEvent event) {
        Intrinsics.j(event, "event");
        this.event = event;
    }

    @NotNull
    /* JADX INFO: renamed from: getEvent$libnavigation_core_release, reason: from getter */
    public final TurnstileEvent getEvent() {
        return this.event;
    }
}
