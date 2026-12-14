package com.mapbox.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface BatteryMonitorObserver {
    void onBatteryChargingStatusChanged(boolean z6);

    void onBatteryStatusError(@NonNull String str);
}
