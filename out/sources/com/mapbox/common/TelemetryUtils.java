package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;

/* JADX INFO: loaded from: classes5.dex */
public final class TelemetryUtils {
    protected long peer;

    private static class TelemetryUtilsPeerCleaner implements Runnable {
        private long peer;

        public TelemetryUtilsPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            TelemetryUtils.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TelemetryUtils() {
        initialize();
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native TelemetryCollectionState getClientServerEventsCollectionState(@NonNull EventsServerOptions eventsServerOptions);

    public static native boolean getEventsCollectionState();

    @NonNull
    public static native String getUserID();

    private native void initialize();

    public static native void setEventsCollectionState(boolean z6, @Nullable TelemetryUtilsResponseCallback telemetryUtilsResponseCallback);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new TelemetryUtilsPeerCleaner(j7));
    }

    @NonNull
    public native TelemetryCollectionState getClientServerEventsCollectionState();

    @NonNull
    public native Expected<EventsServiceError, None> registerTelemetryCollectionStateObserver(@NonNull TelemetryCollectionStateObserver telemetryCollectionStateObserver);

    public native void setToken(@NonNull String str);

    public native void unregisterTelemetryCollectionStateObserver(@NonNull TelemetryCollectionStateObserver telemetryCollectionStateObserver);

    protected TelemetryUtils(long j7) {
        setPeer(j7);
    }
}
