package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.BluetoothAdapter;

/* JADX INFO: loaded from: classes8.dex */
class g extends c {
    g() {
    }

    @Override // no.nordicsemi.android.support.v18.scanner.c
    android.bluetooth.le.ScanSettings j(BluetoothAdapter bluetoothAdapter, ScanSettings scanSettings, boolean z6) {
        android.bluetooth.le.ScanSettings.Builder builder = new android.bluetooth.le.ScanSettings.Builder();
        if (z6 || (bluetoothAdapter.isOffloadedScanBatchingSupported() && scanSettings.k())) {
            builder.setReportDelay(scanSettings.i());
        }
        if (z6 || scanSettings.l()) {
            builder.setCallbackType(scanSettings.b()).setMatchMode(scanSettings.f()).setNumOfMatches(scanSettings.g());
        }
        builder.setScanMode(scanSettings.j());
        return builder.build();
    }
}
