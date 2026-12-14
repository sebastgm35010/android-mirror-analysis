package com.mapbox.navigation.metrics.internal;

import com.mapbox.common.EventsServiceError;
import com.mapbox.common.TelemetryUtils;
import com.mapbox.common.TelemetryUtilsResponseCallback;
import com.mapbox.navigation.metrics.internal.TelemetryUtilsDelegate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/metrics/internal/TelemetryUtilsDelegate;", "", "()V", "getEventsCollectionState", "", "setEventsCollectionState", "", "enableCollection", "libnavigation-metrics_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TelemetryUtilsDelegate {

    @NotNull
    public static final TelemetryUtilsDelegate INSTANCE = new TelemetryUtilsDelegate();

    private TelemetryUtilsDelegate() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setEventsCollectionState$lambda-0, reason: not valid java name */
    public static final void m2060setEventsCollectionState$lambda0(EventsServiceError eventsServiceError) {
    }

    public final boolean getEventsCollectionState() {
        return TelemetryUtils.getEventsCollectionState();
    }

    public final void setEventsCollectionState(boolean enableCollection) {
        TelemetryUtils.setEventsCollectionState(enableCollection, new TelemetryUtilsResponseCallback() { // from class: t.a
            @Override // com.mapbox.common.TelemetryUtilsResponseCallback
            public final void run(EventsServiceError eventsServiceError) {
                TelemetryUtilsDelegate.m2060setEventsCollectionState$lambda0(eventsServiceError);
            }
        });
    }
}
