package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public class AdasisConfigBuilder implements AdasisConfigBuilderInterface {
    protected long peer;

    private static class AdasisConfigBuilderPeerCleaner implements Runnable {
        private long peer;

        public AdasisConfigBuilderPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdasisConfigBuilder.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected AdasisConfigBuilder(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native AdasisConfig defaultOptions();

    @NonNull
    public static native AdasisConfig fromJson(@NonNull String str);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new AdasisConfigBuilderPeerCleaner(j7));
    }
}
