package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public class RoutingProfileConverter implements RoutingProfileConverterInterface {
    protected long peer;

    private static class RoutingProfileConverterPeerCleaner implements Runnable {
        private long peer;

        public RoutingProfileConverterPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RoutingProfileConverter.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected RoutingProfileConverter(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new RoutingProfileConverterPeerCleaner(j7));
    }

    @NonNull
    public static native RoutingProfile toRoutingProfile(@NonNull String str);

    @NonNull
    public static native RoutingProfile toRoutingProfile(@NonNull String str, @NonNull String str2);

    @NonNull
    public static native String toString(@NonNull RoutingProfile routingProfile);
}
