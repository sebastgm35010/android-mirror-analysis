package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
public final class BillingServiceFactory {
    protected long peer;

    private static class BillingServiceFactoryPeerCleaner implements Runnable {
        private long peer;

        public BillingServiceFactoryPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            BillingServiceFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected BillingServiceFactory(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    public static native BillingServiceInterface getInstance();

    public static native void reset();

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new BillingServiceFactoryPeerCleaner(j7));
    }
}
