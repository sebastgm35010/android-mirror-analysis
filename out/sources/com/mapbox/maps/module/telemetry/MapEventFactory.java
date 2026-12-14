package com.mapbox.maps.module.telemetry;

import android.os.Bundle;
import com.mapbox.common.TelemetrySystemUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/mapbox/maps/module/telemetry/MapEventFactory;", "", "()V", "buildMapLoadEvent", "Lcom/mapbox/maps/module/telemetry/MapLoadEvent;", "phoneState", "Lcom/mapbox/maps/module/telemetry/PhoneState;", "buildPerformanceEvent", "Lcom/mapbox/maps/module/telemetry/PerformanceEvent;", "sessionId", "", "data", "Landroid/os/Bundle;", "module-telemetry_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapEventFactory {

    @NotNull
    public static final MapEventFactory INSTANCE = new MapEventFactory();

    private MapEventFactory() {
    }

    @NotNull
    public final MapLoadEvent buildMapLoadEvent(@NotNull PhoneState phoneState) {
        Intrinsics.j(phoneState, "phoneState");
        return new MapLoadEvent(TelemetrySystemUtils.obtainUniversalUniqueIdentifier(), phoneState);
    }

    @NotNull
    public final PerformanceEvent buildPerformanceEvent(@NotNull PhoneState phoneState, @NotNull String sessionId, @NotNull Bundle data) {
        Intrinsics.j(phoneState, "phoneState");
        Intrinsics.j(sessionId, "sessionId");
        Intrinsics.j(data, "data");
        return new PerformanceEvent(phoneState, sessionId, data);
    }
}
