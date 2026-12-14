package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
public final class UploadServiceFactory {
    protected long peer;

    private static class UploadServiceFactoryPeerCleaner implements Runnable {
        private long peer;

        public UploadServiceFactoryPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            UploadServiceFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected UploadServiceFactory(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native UploadServiceInterface getInstance();

    public static native void reset();

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new UploadServiceFactoryPeerCleaner(j7));
    }

    public static native void setUserDefined(@NonNull UploadServiceInterface uploadServiceInterface);
}
