package net.easyconn.carman.bridge;

import net.easyconn.carman.common.base.h1;

/* JADX INFO: loaded from: classes7.dex */
public interface BuildConfigBridgeInterface {
    String getBuildFlavor();

    String getBuildHash();

    @Deprecated
    String getBuildType();

    f2.c getEnvironment();

    default int getProjectionType() {
        return h1.SPLIT_SCREEN.f();
    }

    int getSdkSpeechEngine();

    int getSdkSupportConnect(int i7);

    int getSdkSupportFunction(int i7);

    boolean getSdkSupportThirdApp();

    String getXProject();

    boolean isCPlus();

    boolean isEasyRide();

    boolean isFord();

    boolean isLHU();

    boolean isMotoOrEasyRide();

    boolean isMotoTool();

    boolean isMotorGy();

    boolean isNeutral();

    boolean isOnlySupportMirror();

    boolean isPipeSdk();

    boolean isPxcFloatMirror();

    boolean isSdk();

    boolean isSdkSupportStandardBluetoothEc();

    boolean isStand();

    boolean isVivo();

    boolean locationNeedAddress();

    void runOnConnectDevicePermissionGrant(Runnable runnable);

    default void runOnP2PScanPermissionGrant(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    boolean support5_0EC();

    boolean supportBlueToothVoice();

    boolean supportCircleSlideSpeech();

    boolean supportFrontMirror();

    boolean supportTrueMirrorMode();

    boolean supportVerifyADB();

    boolean supportVirtualLauncher();

    boolean supportVmMainIcon();

    boolean supportVmSystemNaviBar();

    boolean verifyFlavor(Integer num, String str);

    boolean verifyFlavorByServer();
}
