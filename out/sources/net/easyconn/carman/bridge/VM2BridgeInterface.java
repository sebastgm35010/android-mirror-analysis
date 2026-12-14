package net.easyconn.carman.bridge;

import android.app.Application;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public interface VM2BridgeInterface extends VM2CommonBridgeInterface {
    void attachBaseContext(Application application);

    void checkDeviceLevel(String str);

    void checkUpload();

    int getVmDeviceServerLevel();

    void installCarboxApp();

    boolean isCarboxAppConnected();

    boolean isCarboxAppHasUpdate();

    void loadSupportVmSwitch(String str);

    void onCreate(Application application);

    void registerVmSwitchStatusCallback(@NonNull VM2Bridge.VmSwitchStatusCallback vmSwitchStatusCallback);

    void setActionCallback(VM2Bridge.ActionCallback actionCallback);

    void setCarboxConnectListener(VM2Bridge.CarboxConnectListener carboxConnectListener);

    boolean supportVM();

    void uninstallCarboxApp();

    void unregisterVmSwitchStatusCallback(@NonNull VM2Bridge.VmSwitchStatusCallback vmSwitchStatusCallback);
}
