package com.mapbox.common;

import com.mapbox.navigation.core.routerefresh.RouteRefreshExtra;

/* JADX INFO: loaded from: classes5.dex */
public enum LifecycleMonitoringState {
    STOPPED("STOPPED"),
    STARTED(RouteRefreshExtra.REFRESH_STATE_STARTED);

    private String str;

    LifecycleMonitoringState(String str) {
        this.str = str;
    }

    private int getValue() {
        return ordinal();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
