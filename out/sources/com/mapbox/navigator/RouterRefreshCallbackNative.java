package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class RouterRefreshCallbackNative implements RouterRefreshCallback {
    private long peer;

    private static class RouterRefreshCallbackPeerCleaner implements Runnable {
        private long peer;

        public RouterRefreshCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouterRefreshCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private RouterRefreshCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RouterRefreshCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RouterRefreshCallback
    public native void run(@NonNull Expected<RouterError, String> expected, @NonNull RouterOrigin routerOrigin, @NonNull HashMap<String, String> map);
}
