package com.mapbox.navigator;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class UpdateExternalSensorDataCallbackNative implements UpdateExternalSensorDataCallback {
    private long peer;

    private static class UpdateExternalSensorDataCallbackPeerCleaner implements Runnable {
        private long peer;

        public UpdateExternalSensorDataCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            UpdateExternalSensorDataCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private UpdateExternalSensorDataCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new UpdateExternalSensorDataCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.UpdateExternalSensorDataCallback
    public native void run(boolean z6);
}
