package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public class MatchedPointLocation implements MatchedPointLocationInterface {
    protected long peer;

    private static class MatchedPointLocationPeerCleaner implements Runnable {
        private long peer;

        public MatchedPointLocationPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MatchedPointLocation.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected MatchedPointLocation(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new MatchedPointLocationPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.MatchedPointLocationInterface
    @NonNull
    public native Position getPosition();
}
