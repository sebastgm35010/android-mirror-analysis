package com.mapbox.maps.module;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.mapbox.common.TelemetryUtils;

/* JADX INFO: loaded from: classes6.dex */
public interface MapTelemetry {
    void disableTelemetrySession();

    default boolean getUserTelemetryRequestState() {
        return TelemetryUtils.getEventsCollectionState();
    }

    void onAppUserTurnstileEvent();

    void onPerformanceEvent(@Nullable Bundle bundle);

    @Deprecated
    void setDebugLoggingEnabled(boolean z6);

    @Deprecated
    boolean setSessionIdRotationInterval(int i7);

    void setUserTelemetryRequestState(boolean z6);
}
