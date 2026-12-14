package com.mapbox.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface BatteryMonitorInterface {
    void getBatteryChargingStatus(@NonNull BatteryChargingStatusCallback batteryChargingStatusCallback);

    void registerObserver(@NonNull BatteryMonitorObserver batteryMonitorObserver);

    void unregisterObserver(@NonNull BatteryMonitorObserver batteryMonitorObserver);
}
