package net.easyconn.carman.bridge;

import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public interface BleProtocolBridgeInterface {
    default String getBleChannel() {
        return "";
    }

    void init();

    void onBleHandShakeResponse(String str, boolean z6);

    void onBuildNetAuthFail(String str);

    void onBuildNetAuthPending(String str);

    void onBuildNetNeedPhoneBuild(String str);

    void onBuildNetSucceed(String str);

    void onBuildNetUsePhoneAp();

    void onBuildNetUsePhoneAp(int i7);

    void onDeviceConnected();

    void onDeviceDisconnected();

    void onReceiveAppMessageConfig(boolean z6, boolean z7, boolean z8, boolean z9);

    void onReceiveCallConfig(boolean z6);

    void onReceiveConsumeOilHistory(String str);

    default void onReceiveCreateVirtualView(String str) {
    }

    default void onReceiveDestroyVirtualView() {
    }

    void onReceiveEcBtpNotifyCarNetInfo(String str);

    void onReceiveLocation();

    void onReceiveNaviHud(boolean z6, int i7, int i8);

    void onReceiveQueryAltitude();

    void onReceiveQueryGps();

    void onReceiveQueryTime();

    void onReceiveQueryWeather();

    void onReceiveQueryWeatherNew();

    void onReceiveSyncTime();

    void onReceiveVan(HashMap<Byte, Integer> map);

    void onReceiveVanReportSupportMode();

    void verifyResult(boolean z6, String str);
}
