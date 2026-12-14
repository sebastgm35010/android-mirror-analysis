package net.easyconn.carman.bridge;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import androidx.annotation.NonNull;
import java.util.UUID;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapboxDataHelper;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class BleBridgeImpl implements BleBridgeInterface {
    private static final String TAG = "BleBridgeImpl";
    private MirrorStandardDialog dialog;
    private int showCloseWifiTimes = 1;
    private int showOpenWifiTimes = 1;
    boolean needScanWhenDisconnectEC = true;

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void clearCache() {
        clearShowCloseWifiTimes();
        clearShowOpenWifiTimes();
        SpUtil.remove(net.easyconn.carman.common.base.x.a(), SPConstant.KEY_BLE_DEVICES_STATUS_DEFAULT_SHOW);
    }

    public void clearShowCloseWifiTimes() {
        this.showCloseWifiTimes = 1;
    }

    public void clearShowOpenWifiTimes() {
        this.showOpenWifiTimes = 1;
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void destroy() {
        k1.b.c0().a0();
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public boolean getNeedScanWhenDisconnectEC() {
        L.d(TAG, "getNeedScanWhenDisconnectEC() : " + this.needScanWhenDisconnectEC);
        return this.needScanWhenDisconnectEC;
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void hideDialog() {
        MirrorStandardDialog mirrorStandardDialog = this.dialog;
        if (mirrorStandardDialog == null || !mirrorStandardDialog.isShowing()) {
            return;
        }
        this.dialog.dismiss();
        this.dialog = null;
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void init(@NonNull Context context) {
        k1.b.c0().g0(context, net.easyconn.carman.bluetooth.b.a.HUD);
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void initByBleNet(Context context) {
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public boolean isAutoSendBuildNetByBle() {
        return true;
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public boolean isBleNet() {
        return k1.b.c0().h0();
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public boolean isBleNetPhoneAP() {
        return k1.b.c0().i0();
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void onBleSdkReceive(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        net.easyconn.carman.h.c().h(bluetoothGattCharacteristic, z6);
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void onCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        net.easyconn.carman.h.c().i(bluetoothGattCharacteristic);
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void onCreteGroupSuccess() {
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void onDeviceConnected(BluetoothDevice bluetoothDevice, UUID uuid) {
        BleProtocolBridge.getImpl().onDeviceConnected();
        net.easyconn.carman.ble_net.a.n().C();
        net.easyconn.carman.h.c().A(bluetoothDevice, uuid);
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void onDeviceDisconnected() {
        BleProtocolBridge.getImpl().onDeviceDisconnected();
        net.easyconn.carman.ble_net.a.n().D();
        MapboxDataHelper.getInstance().resetBleMaxIcon();
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void onFoundBluetoothGatt(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        net.easyconn.carman.h.c().j(bluetoothGatt, bluetoothGattCharacteristic, z6);
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void saveConsumeOilHistory(String str) {
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void sendAltitude(boolean z6) {
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void sendHotspot2Car(String str, String str2, String str3, String str4) {
        BleRespBridge.getImpl().sendHotspot2Car(str, str2, str3, str4);
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void sendLocation() {
        L.d(TAG, "sendLocation: ");
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void sendSyncTimeOld() {
        BleRespBridge.getImpl().sendSyncTimeOld();
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void sendVanReportSupportMode(byte[] bArr) {
        net.easyconn.carman.h.c().o(bArr);
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void sendWeatherLive() {
        L.d(TAG, "sendWeatherLive()");
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void setNeedScanWhenDisconnectEC(boolean z6) {
        L.d(TAG, "setNeedScanWhenDisconnectEC() : " + z6);
        this.needScanWhenDisconnectEC = z6;
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void setNeedVerifyBle(boolean z6) {
        net.easyconn.carman.h.c().g(z6);
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void showCloseWifiDialog() {
        L.d(TAG, "showCloseWifiDialog()");
        L.d(TAG, "showCloseWifiTimes == " + this.showCloseWifiTimes);
        if (this.showCloseWifiTimes <= 1 || Config.isMotoSeries()) {
            if (this.showCloseWifiTimes == 0 && !Config.isMotoSeries()) {
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.dialog_close_wifi_to_connect_hint);
                this.showCloseWifiTimes = 2;
            } else {
                if (!Config.isMotoSeries()) {
                    this.showCloseWifiTimes++;
                }
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.dialog_close_wifi_to_connect_hint);
            }
        }
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void showOpenWifiDialog() {
        L.d(TAG, "showOpenWifiDialog()");
        if (this.showOpenWifiTimes <= 1 || Config.isMotoSeries()) {
            if (this.showOpenWifiTimes == 0 && !Config.isMotoSeries()) {
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.cannot_open_wifi);
                this.showOpenWifiTimes--;
            } else {
                if (!Config.isMotoSeries()) {
                    this.showOpenWifiTimes++;
                }
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.cannot_open_wifi);
            }
        }
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void startWaitApConnectTimer() {
        L.d(TAG, "startWaitApConnectTimer: ");
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void stopWaitApConnectTimer() {
        L.d(TAG, "stopWaitApConnectTimer: ");
    }

    @Override // net.easyconn.carman.bridge.BleBridgeInterface
    public void sendHotspot2Car(String str, String str2, String str3, String str4, String str5) {
        net.easyconn.carman.h.c().r(str, str2, str3, str4, str5);
    }
}
