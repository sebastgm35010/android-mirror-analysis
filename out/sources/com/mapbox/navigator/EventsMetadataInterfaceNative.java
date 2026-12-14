package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class EventsMetadataInterfaceNative implements EventsMetadataInterface {
    protected long peer;

    private static class EventsMetadataInterfacePeerCleaner implements Runnable {
        private long peer;

        public EventsMetadataInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            EventsMetadataInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public EventsMetadataInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new EventsMetadataInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.EventsMetadataInterface
    @NonNull
    public native EventsMetadata provideEventsMetadata();

    @Override // com.mapbox.navigator.EventsMetadataInterface
    public native void screenshot(@NonNull ScreenshotCallback screenshotCallback);
}
