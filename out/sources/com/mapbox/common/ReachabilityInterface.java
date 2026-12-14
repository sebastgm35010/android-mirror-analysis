package com.mapbox.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface ReachabilityInterface {
    long addListener(@NonNull ReachabilityChanged reachabilityChanged);

    @NonNull
    NetworkStatus currentNetworkStatus();

    boolean isReachable();

    boolean removeListener(long j7);

    @Deprecated
    void start();

    @Deprecated
    void stop();
}
