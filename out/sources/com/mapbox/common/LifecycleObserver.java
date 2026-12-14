package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface LifecycleObserver {
    void onLifecycleStateChanged(@NonNull LifecycleState lifecycleState);

    void onMonitoringStateChanged(@NonNull LifecycleMonitoringState lifecycleMonitoringState, @Nullable String str);
}
