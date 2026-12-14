package net.easyconn.carman.bridge;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import java.util.UUID;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class BleRespBridgeImpl implements BleRespBridgeInterface {
    private static final String TAG = "BleRespBridgeImpl";

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void disConnected() {
        net.easyconn.carman.h.c().b();
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void init(Context context) {
        net.easyconn.carman.h.c().e(context, new net.easyconn.carman.h.b() { // from class: net.easyconn.carman.bridge.e
            @Override // net.easyconn.carman.h.b
            public final void a(String str) {
                L.cd("ble_protocol", str);
            }
        }, BuildConfigBridge.getImpl().getEnvironment().b(), BuildConfigBridge.getImpl().getEnvironment().a() == f2.d.SANDBOX ? "https://wxlinktest.sinaapp.com" : "https://wxlink.sinaapp.com");
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void needVerifyBle(boolean z6) {
        net.easyconn.carman.h.c().g(z6);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void onCharacteristicChanged(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        net.easyconn.carman.h.c().h(bluetoothGattCharacteristic, z6);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void onCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        net.easyconn.carman.h.c().i(bluetoothGattCharacteristic);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void onFoundBluetoothGatt(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        net.easyconn.carman.h.c().j(bluetoothGatt, bluetoothGattCharacteristic, z6);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendAltitude(int i7) {
        net.easyconn.carman.h.c().k(i7);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendAppMessage(String str, String str2) {
        net.easyconn.carman.h.c().l(str, str2);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendBuildNetRequest() {
        L.d(TAG, "sendBuildNetRequest: ");
        net.easyconn.carman.h.c().n();
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendCarInfoType(byte[] bArr) {
        net.easyconn.carman.h.c().o(bArr);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendGPS(double d7, double d8, double d9, String str) {
        net.easyconn.carman.h.c().p(d7, d8, d9, str);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendHotspot2Car(String str, String str2, String str3, String str4) {
        L.d(TAG, "sendHotspot2Car: ");
        net.easyconn.carman.h.c().q(str, str2, str3, str4);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendNaviEnd() {
        net.easyconn.carman.h.c().s();
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendNaviInfo(int i7, int i8, String str, float f7, int i9, int i10, String str2) {
        q3.k kVar = new q3.k();
        kVar.i(i7);
        kVar.j(i8);
        kVar.n(str);
        kVar.o(f7);
        kVar.l(i9);
        kVar.m(i10);
        kVar.k(str2);
        L.d(TAG, "sendNaviInfo :   naviInfo = " + GsonUtils.toJson(kVar));
        net.easyconn.carman.h.c().t(kVar);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendSyncTimeOld() {
        net.easyconn.carman.h.c().v();
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendTime() {
        net.easyconn.carman.h.c().u();
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendTimeOld() {
        net.easyconn.carman.h.c().v();
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendWeather(String str, int i7, int i8, int i9, int i10, int i11) {
        net.easyconn.carman.h.c().w(str, i7, i8, i9, i10, i11);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendWeatherOld(String str, int i7, int i8, int i9, int i10, int i11) {
        net.easyconn.carman.h.c().x(str, i7, i8, i9, i10, i11);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void setConnected(BluetoothDevice bluetoothDevice, UUID uuid) {
        net.easyconn.carman.h.c().A(bluetoothDevice, uuid);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void setImei(String str) {
        net.easyconn.carman.h.c().B(str);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void setProtocolMtu(int i7) {
        net.easyconn.carman.h.c().C(i7);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public boolean supportBleNet() {
        return true;
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendAppMessage(String str, String str2, String str3) {
        net.easyconn.carman.h.c().m(str, null, str2, str3);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendAppMessage(String str, String str2, String str3, String str4) {
        net.easyconn.carman.h.c().m(str, str2, str3, str4);
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendHotspot2Car(String str, String str2, String str3, String str4, String str5) {
        L.d(TAG, "sendHotspot2Car with ip: " + str5);
        net.easyconn.carman.h.c().r(str, str2, str3, str4, str5);
    }
}
