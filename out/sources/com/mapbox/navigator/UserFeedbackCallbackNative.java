package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Point;

/* JADX INFO: loaded from: classes5.dex */
final class UserFeedbackCallbackNative implements UserFeedbackCallback {
    private long peer;

    private static class UserFeedbackCallbackPeerCleaner implements Runnable {
        private long peer;

        public UserFeedbackCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserFeedbackCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private UserFeedbackCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new UserFeedbackCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.UserFeedbackCallback
    public native void run(@NonNull Expected<String, Point> expected);
}
