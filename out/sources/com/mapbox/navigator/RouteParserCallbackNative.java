package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class RouteParserCallbackNative implements RouteParserCallback {
    private long peer;

    private static class RouteParserCallbackPeerCleaner implements Runnable {
        private long peer;

        public RouteParserCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouteParserCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private RouteParserCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RouteParserCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RouteParserCallback
    public native void run(@NonNull Expected<String, List<RouteInterface>> expected);
}
