package com.mapbox.common.location;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface LocationServiceObserver {
    void onAccuracyAuthorizationChanged(@NonNull AccuracyAuthorization accuracyAuthorization);

    void onAvailabilityChanged(boolean z6);

    void onPermissionStatusChanged(@NonNull PermissionStatus permissionStatus);
}
