package com.mapbox.common;

/* JADX INFO: loaded from: classes5.dex */
public interface BillingServiceInterface {
    void beginBillingSession(String str, String str2, SessionSKUIdentifier sessionSKUIdentifier, OnBillingServiceError onBillingServiceError, long j7);

    String getSessionSKUTokenIfValid(SessionSKUIdentifier sessionSKUIdentifier);

    BillingSessionStatus getSessionStatus(SessionSKUIdentifier sessionSKUIdentifier);

    String getUserSKUToken(UserSKUIdentifier userSKUIdentifier);

    void pauseBillingSession(SessionSKUIdentifier sessionSKUIdentifier);

    void resumeBillingSession(SessionSKUIdentifier sessionSKUIdentifier, OnBillingServiceError onBillingServiceError);

    void stopBillingSession(SessionSKUIdentifier sessionSKUIdentifier);

    void triggerMaploadBillingEvent(String str, MaploadSKUIdentifier maploadSKUIdentifier, OnBillingServiceError onBillingServiceError);

    void triggerUserBillingEvent(String str, String str2, UserSKUIdentifier userSKUIdentifier, OnBillingServiceError onBillingServiceError);
}
