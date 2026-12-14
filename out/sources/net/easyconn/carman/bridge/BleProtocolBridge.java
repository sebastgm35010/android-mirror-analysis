package net.easyconn.carman.bridge;

import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class BleProtocolBridge implements BleProtocolBridgeInterface {
    private static final String TAG = "BleNewBridge";
    private static BleProtocolBridgeInterface sInstance;
    private BleProtocolBridgeInterface mImpl;

    protected BleProtocolBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (BleProtocolBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            Log.e(TAG, String.format("not support %s", str));
        }
    }

    public static BleProtocolBridgeInterface getImpl() {
        if (sInstance == null) {
            synchronized (BleProtocolBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BleProtocolBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public String getBleChannel() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface == null) {
            return "";
        }
        bleProtocolBridgeInterface.getBleChannel();
        return "";
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void init() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.init();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBleHandShakeResponse(String str, boolean z6) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onBleHandShakeResponse(str, z6);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetAuthFail(String str) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onBuildNetAuthFail(str);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetAuthPending(String str) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onBuildNetAuthPending(str);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetNeedPhoneBuild(String str) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onBuildNetUsePhoneAp();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetSucceed(String str) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onBuildNetSucceed(str);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetUsePhoneAp() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onBuildNetUsePhoneAp();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onDeviceConnected() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onDeviceConnected();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onDeviceDisconnected() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onDeviceDisconnected();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveAppMessageConfig(boolean z6, boolean z7, boolean z8, boolean z9) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveAppMessageConfig(z6, z7, z8, z9);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveCallConfig(boolean z6) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveCallConfig(z6);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveConsumeOilHistory(String str) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveConsumeOilHistory(str);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveCreateVirtualView(String str) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveCreateVirtualView(str);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveDestroyVirtualView() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveDestroyVirtualView();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveEcBtpNotifyCarNetInfo(String str) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveEcBtpNotifyCarNetInfo(str);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveLocation() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveLocation();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveNaviHud(boolean z6, int i7, int i8) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveNaviHud(z6, i7, i8);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveQueryAltitude() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveQueryAltitude();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveQueryGps() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveQueryGps();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveQueryTime() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveQueryTime();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveQueryWeather() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveQueryWeather();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveQueryWeatherNew() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveQueryWeatherNew();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveSyncTime() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveSyncTime();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveVan(HashMap<Byte, Integer> map) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveVan(map);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onReceiveVanReportSupportMode() {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onReceiveVanReportSupportMode();
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void verifyResult(boolean z6, String str) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.verifyResult(z6, str);
        }
    }

    @Override // net.easyconn.carman.bridge.BleProtocolBridgeInterface
    public void onBuildNetUsePhoneAp(int i7) {
        BleProtocolBridgeInterface bleProtocolBridgeInterface = this.mImpl;
        if (bleProtocolBridgeInterface != null) {
            bleProtocolBridgeInterface.onBuildNetUsePhoneAp(i7);
        }
    }
}
