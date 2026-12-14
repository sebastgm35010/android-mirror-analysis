package com.mapbox.common;

import com.umeng.commonsdk.statistics.AnalyticsConstants;

/* JADX INFO: loaded from: classes5.dex */
public enum Platform {
    LINUX("Linux"),
    IOS("IOS"),
    ANDROID(AnalyticsConstants.SDK_TYPE),
    MAC_OS("MacOS");

    private String str;

    Platform(String str) {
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
