package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
public interface BatteryChargingStatusCallback {
    void run(@NonNull Expected<String, Boolean> expected);
}
