package net.easyconn.carman.bluetooth.callback;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    void a(BluetoothDevice bluetoothDevice, byte[] bArr);

    void b(int i7);

    void onScanError(String str);

    void onStopScan();
}
