package n1;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bluetooth.bean.IErrorEvent;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    void onDeviceConnected(IDevice iDevice);

    void onDeviceDisconnected(IDevice iDevice, int i7);

    void onError(IErrorEvent iErrorEvent);

    void onReadDeviceInfo(IDevice iDevice);

    void onScanDevice(IDevice iDevice, boolean z6);

    void onScanError(String str);

    void onStartScan();

    void onStopScan();

    default void onReceiveBleConnected(boolean z6) {
    }

    default void onFoundBluetoothGatt(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
    }
}
