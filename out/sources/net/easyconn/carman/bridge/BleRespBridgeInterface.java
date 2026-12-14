package net.easyconn.carman.bridge;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
public interface BleRespBridgeInterface {
    void disConnected();

    void init(Context context);

    void needVerifyBle(boolean z6);

    void onCharacteristicChanged(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6);

    void onCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic);

    void onFoundBluetoothGatt(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6);

    void sendAltitude(int i7);

    void sendAppMessage(String str, String str2);

    void sendAppMessage(String str, String str2, String str3);

    void sendAppMessage(String str, String str2, String str3, String str4);

    void sendBuildNetRequest();

    void sendCarInfoType(byte[] bArr);

    void sendGPS(double d7, double d8, double d9, String str);

    void sendHotspot2Car(String str, String str2, String str3, String str4);

    void sendHotspot2Car(String str, String str2, String str3, String str4, String str5);

    void sendNaviEnd();

    void sendNaviInfo(int i7, int i8, String str, float f7, int i9, int i10, String str2);

    void sendSyncTimeOld();

    void sendTime();

    void sendTimeOld();

    void sendWeather(String str, int i7, int i8, int i9, int i10, int i11);

    void sendWeatherOld(String str, int i7, int i8, int i9, int i10, int i11);

    void setConnected(BluetoothDevice bluetoothDevice, UUID uuid);

    void setImei(String str);

    void setProtocolMtu(int i7);

    boolean supportBleNet();
}
