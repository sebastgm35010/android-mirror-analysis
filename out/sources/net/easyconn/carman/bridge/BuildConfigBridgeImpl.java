package net.easyconn.carman.bridge;

import android.app.Application;
import androidx.annotation.NonNull;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.PermissionCheck;

/* JADX INFO: loaded from: classes7.dex */
public class BuildConfigBridgeImpl implements BuildConfigBridgeInterface {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$runOnConnectDevicePermissionGrant$0(Runnable runnable, boolean z6) {
        if (!z6 || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$runOnConnectDevicePermissionGrant$1(final Runnable runnable) {
        PermissionCheck.startCheckPermission(12, new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.bridge.f
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                BuildConfigBridgeImpl.lambda$runOnConnectDevicePermissionGrant$0(runnable, z6);
            }
        });
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public String getBuildFlavor() {
        return Config.getBuildFlavor();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public String getBuildHash() {
        return Config.getBuildHash();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    @Deprecated
    public String getBuildType() {
        return "";
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    @NonNull
    public f2.c getEnvironment() {
        return null;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public int getProjectionType() {
        return super.getProjectionType();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public int getSdkSpeechEngine() {
        return -1;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public int getSdkSupportConnect(int i7) {
        return m2.e.h().B(i7);
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public int getSdkSupportFunction(int i7) {
        return m2.e.h().D(i7);
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean getSdkSupportThirdApp() {
        return m2.e.h().Q();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public String getXProject() {
        return null;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isCPlus() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isEasyRide() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isFord() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isLHU() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isMotoOrEasyRide() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isMotoTool() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isMotorGy() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isNeutral() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isOnlySupportMirror() {
        return Config.isOnlySupportMirror();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isPipeSdk() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isPxcFloatMirror() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isSdk() {
        return Config.isSdk();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isSdkSupportStandardBluetoothEc() {
        return m2.e.h().P();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isStand() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean isVivo() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean locationNeedAddress() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public void runOnConnectDevicePermissionGrant(final Runnable runnable) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (PermissionCheck.checkAnyPermissionsGrant(applicationA, PermissionCheck.getRequestPermissions(12))) {
            if (runnable != null) {
                runnable.run();
            }
        } else {
            Runnable runnable2 = new Runnable() { // from class: net.easyconn.carman.bridge.g
                @Override // java.lang.Runnable
                public final void run() {
                    BuildConfigBridgeImpl.lambda$runOnConnectDevicePermissionGrant$1(runnable);
                }
            };
            if (h0.k(applicationA).m().c0()) {
                runnable2.run();
            } else {
                net.easyconn.carman.j.i().g(runnable2, 1000);
            }
        }
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean support5_0EC() {
        return Config.isStandWws();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportBlueToothVoice() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportCircleSlideSpeech() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportFrontMirror() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportTrueMirrorMode() {
        return m2.e.h().S();
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportVerifyADB() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportVirtualLauncher() {
        return true;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportVmMainIcon() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean supportVmSystemNaviBar() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean verifyFlavor(Integer num, String str) {
        return m2.e.h().V(num.intValue(), str);
    }

    @Override // net.easyconn.carman.bridge.BuildConfigBridgeInterface
    public boolean verifyFlavorByServer() {
        return m2.e.h().W();
    }
}
