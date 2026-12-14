package com.mapbox.navigation.metrics.internal;

import com.mapbox.common.EventsServerOptions;
import com.mapbox.common.EventsService;
import com.mapbox.common.EventsServiceInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/metrics/internal/EventsServiceProvider;", "", "()V", "provideEventsService", "Lcom/mapbox/common/EventsServiceInterface;", "eventsServerOptions", "Lcom/mapbox/common/EventsServerOptions;", "libnavigation-metrics_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EventsServiceProvider {

    @NotNull
    public static final EventsServiceProvider INSTANCE = new EventsServiceProvider();

    private EventsServiceProvider() {
    }

    @NotNull
    public final EventsServiceInterface provideEventsService(@NotNull EventsServerOptions eventsServerOptions) {
        Intrinsics.j(eventsServerOptions, "eventsServerOptions");
        EventsService orCreate = EventsService.getOrCreate(eventsServerOptions);
        Intrinsics.i(orCreate, "getOrCreate(eventsServerOptions)");
        return orCreate;
    }
}
