package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class ADASISv2MessageCallbackNative implements ADASISv2MessageCallback {
    private long peer;

    private static class ADASISv2MessageCallbackPeerCleaner implements Runnable {
        private long peer;

        public ADASISv2MessageCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ADASISv2MessageCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private ADASISv2MessageCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new ADASISv2MessageCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.ADASISv2MessageCallback
    public native void run(@NonNull List<Byte> list);
}
