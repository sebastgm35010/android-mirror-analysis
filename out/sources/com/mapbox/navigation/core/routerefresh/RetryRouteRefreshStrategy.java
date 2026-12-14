package com.mapbox.navigation.core.routerefresh;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/RetryRouteRefreshStrategy;", "", "maxAttemptsCount", "", "(I)V", "attemptNumber", "onNextAttempt", "", "reset", "shouldRetry", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RetryRouteRefreshStrategy {
    private int attemptNumber;
    private final int maxAttemptsCount;

    public RetryRouteRefreshStrategy(int i7) {
        this.maxAttemptsCount = i7;
    }

    public final void onNextAttempt() {
        this.attemptNumber++;
    }

    public final void reset() {
        this.attemptNumber = 0;
    }

    public final boolean shouldRetry() {
        return this.attemptNumber < this.maxAttemptsCount;
    }
}
