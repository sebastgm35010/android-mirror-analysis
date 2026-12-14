package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface BLEService {
    int registerScanResultCallback(@NonNull ScanResultCallback scanResultCallback);

    void unregisterCallback(int i7);
}
