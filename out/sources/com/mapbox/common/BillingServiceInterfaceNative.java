package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class BillingServiceInterfaceNative implements BillingServiceInterface {
    protected long peer;

    private static class BillingServiceInterfacePeerCleaner implements Runnable {
        private long peer;

        public BillingServiceInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            BillingServiceInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public BillingServiceInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new BillingServiceInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.BillingServiceInterface
    public native void beginBillingSession(String str, String str2, SessionSKUIdentifier sessionSKUIdentifier, OnBillingServiceError onBillingServiceError, long j7);

    @Override // com.mapbox.common.BillingServiceInterface
    public native String getSessionSKUTokenIfValid(SessionSKUIdentifier sessionSKUIdentifier);

    @Override // com.mapbox.common.BillingServiceInterface
    public native BillingSessionStatus getSessionStatus(SessionSKUIdentifier sessionSKUIdentifier);

    @Override // com.mapbox.common.BillingServiceInterface
    public native String getUserSKUToken(UserSKUIdentifier userSKUIdentifier);

    @Override // com.mapbox.common.BillingServiceInterface
    public native void pauseBillingSession(SessionSKUIdentifier sessionSKUIdentifier);

    @Override // com.mapbox.common.BillingServiceInterface
    public native void resumeBillingSession(SessionSKUIdentifier sessionSKUIdentifier, OnBillingServiceError onBillingServiceError);

    @Override // com.mapbox.common.BillingServiceInterface
    public native void stopBillingSession(SessionSKUIdentifier sessionSKUIdentifier);

    @Override // com.mapbox.common.BillingServiceInterface
    public native void triggerMaploadBillingEvent(String str, MaploadSKUIdentifier maploadSKUIdentifier, OnBillingServiceError onBillingServiceError);

    @Override // com.mapbox.common.BillingServiceInterface
    public native void triggerUserBillingEvent(String str, String str2, UserSKUIdentifier userSKUIdentifier, OnBillingServiceError onBillingServiceError);
}
