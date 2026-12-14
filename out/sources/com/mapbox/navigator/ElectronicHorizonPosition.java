package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public class ElectronicHorizonPosition implements ElectronicHorizonPositionInterface {
    protected long peer;

    private static class ElectronicHorizonPositionPeerCleaner implements Runnable {
        private long peer;

        public ElectronicHorizonPositionPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ElectronicHorizonPosition.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected ElectronicHorizonPosition(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new ElectronicHorizonPositionPeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.ElectronicHorizonPositionInterface
    @NonNull
    public native GraphPosition position();

    @Override // com.mapbox.navigator.ElectronicHorizonPositionInterface
    @NonNull
    public native ElectronicHorizon tree();

    @Override // com.mapbox.navigator.ElectronicHorizonPositionInterface
    @NonNull
    public native ElectronicHorizonResultType type();
}
