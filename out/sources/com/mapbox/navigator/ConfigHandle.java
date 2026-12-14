package com.mapbox.navigator;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public class ConfigHandle implements ConfigHandleInterface {
    protected long peer;

    private static class ConfigHandlePeerCleaner implements Runnable {
        private long peer;

        public ConfigHandlePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ConfigHandle.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected ConfigHandle(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new ConfigHandlePeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.ConfigHandleInterface
    @Nullable
    public native Float avoidManeuverSeconds();

    @Override // com.mapbox.navigator.ConfigHandleInterface
    public native void setAvoidManeuverSeconds(@Nullable Float f7);
}
