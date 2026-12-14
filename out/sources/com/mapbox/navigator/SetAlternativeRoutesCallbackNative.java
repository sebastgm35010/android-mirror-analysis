package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class SetAlternativeRoutesCallbackNative implements SetAlternativeRoutesCallback {
    private long peer;

    private static class SetAlternativeRoutesCallbackPeerCleaner implements Runnable {
        private long peer;

        public SetAlternativeRoutesCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            SetAlternativeRoutesCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private SetAlternativeRoutesCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new SetAlternativeRoutesCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.SetAlternativeRoutesCallback
    public native void run(@NonNull Expected<String, List<RouteAlternative>> expected);
}
