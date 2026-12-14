package net.easyconn.carman.bridge;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import java.util.UUID;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class BleRespBridge implements BleRespBridgeInterface {
    private static final String TAG = "BleRespBridge";
    private static BleRespBridgeInterface sInstance;
    private BleRespBridgeInterface mImpl;

    protected BleRespBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (BleRespBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static BleRespBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (BleBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BleRespBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void disConnected() {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.disConnected();
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void init(Context context) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.init(context);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void needVerifyBle(boolean z6) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.needVerifyBle(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void onCharacteristicChanged(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.onCharacteristicChanged(bluetoothGattCharacteristic, z6);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void onCharacteristicWrite(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.onCharacteristicWrite(bluetoothGattCharacteristic);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void onFoundBluetoothGatt(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.onFoundBluetoothGatt(bluetoothGatt, bluetoothGattCharacteristic, z6);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendAltitude(int i7) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendAltitude(i7);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendAppMessage(String str, String str2) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendAppMessage(str, str2);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendBuildNetRequest() {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendBuildNetRequest();
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendCarInfoType(byte[] bArr) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendCarInfoType(bArr);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendGPS(double d7, double d8, double d9, String str) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendGPS(d7, d8, d9, str);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendHotspot2Car(String str, String str2, String str3, String str4) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendHotspot2Car(str, str2, str3, str4);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendNaviEnd() {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendNaviEnd();
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendNaviInfo(int i7, int i8, String str, float f7, int i9, int i10, String str2) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendNaviInfo(i7, i8, str, f7, i9, i10, str2);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendSyncTimeOld() {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendSyncTimeOld();
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendTime() {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendTime();
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendTimeOld() {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendTimeOld();
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendWeather(String str, int i7, int i8, int i9, int i10, int i11) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendWeather(str, i7, i8, i9, i10, i11);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendWeatherOld(String str, int i7, int i8, int i9, int i10, int i11) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendWeatherOld(str, i7, i8, i9, i10, i11);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void setConnected(BluetoothDevice bluetoothDevice, UUID uuid) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.setConnected(bluetoothDevice, uuid);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void setImei(String str) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.setImei(str);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void setProtocolMtu(int i7) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.setProtocolMtu(i7);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public boolean supportBleNet() {
        return this.mImpl != null;
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendAppMessage(String str, String str2, String str3) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendAppMessage(str, str2, str3);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendHotspot2Car(String str, String str2, String str3, String str4, String str5) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendHotspot2Car(str, str2, str3, str4, str5);
        }
    }

    @Override // net.easyconn.carman.bridge.BleRespBridgeInterface
    public void sendAppMessage(String str, String str2, String str3, String str4) {
        BleRespBridgeInterface bleRespBridgeInterface = this.mImpl;
        if (bleRespBridgeInterface != null) {
            bleRespBridgeInterface.sendAppMessage(str, str2, str3, str4);
        }
    }
}
