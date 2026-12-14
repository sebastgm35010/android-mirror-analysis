package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
public final class ConfigurationService {
    protected long peer;

    private static class ConfigurationServicePeerCleaner implements Runnable {
        private long peer;

        public ConfigurationServicePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ConfigurationService.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected ConfigurationService(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native ConfigurationService getOrCreate(@NonNull EventsServerOptions eventsServerOptions);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new ConfigurationServicePeerCleaner(j7));
    }

    public native void getConfig(@NonNull ConfigurationServiceGetConfigCallback configurationServiceGetConfigCallback);

    public native void registerObserver(@NonNull ConfigurationServiceObserver configurationServiceObserver);

    public native void unregisterObserver(@NonNull ConfigurationServiceObserver configurationServiceObserver);
}
