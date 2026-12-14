package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class UploadServiceInterfaceNative implements UploadServiceInterface {
    protected long peer;

    private static class UploadServiceInterfacePeerCleaner implements Runnable {
        private long peer;

        public UploadServiceInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            UploadServiceInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public UploadServiceInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new UploadServiceInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.UploadServiceInterface
    public native void cancelUpload(long j7, @NonNull ResultCallback resultCallback);

    @Override // com.mapbox.common.UploadServiceInterface
    public native long upload(@NonNull UploadOptions uploadOptions, @NonNull UploadStatusCallback uploadStatusCallback);
}
