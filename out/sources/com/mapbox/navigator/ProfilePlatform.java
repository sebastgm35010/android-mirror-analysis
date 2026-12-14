package com.mapbox.navigator;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.umeng.commonsdk.statistics.AnalyticsConstants;

/* JADX INFO: loaded from: classes5.dex */
public enum ProfilePlatform {
    CUSTOM(TypedValues.Custom.NAME),
    IOS("IOS"),
    ANDROID(AnalyticsConstants.SDK_TYPE);

    private String str;

    ProfilePlatform(String str) {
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
