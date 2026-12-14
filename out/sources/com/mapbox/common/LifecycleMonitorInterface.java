package com.mapbox.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface LifecycleMonitorInterface {
    void getLifecycleState(@NonNull GetLifecycleStateCallback getLifecycleStateCallback);

    void getMonitoringState(@NonNull GetLifecycleMonitoringStateCallback getLifecycleMonitoringStateCallback);

    void registerObserver(@NonNull LifecycleObserver lifecycleObserver);

    void unregisterObserver(@NonNull LifecycleObserver lifecycleObserver);
}
