package net.easyconn.carman.bridge;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.easyconn.carman.utils.DeviceUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class VM2BridgeImpl implements VM2BridgeInterface {
    private static final String TAG = "VM2BridgeImpl";
    private VM2Bridge.CarboxConnectListener mCarboxConnectListener;
    private boolean mSupportVm;
    private final List<VM2Bridge.VmSwitchStatusCallback> mVmSwitchStatusCallbackList = new CopyOnWriteArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkDeviceLevel$1(int i7) {
        L.d(TAG, "checkDeviceLevel: onLevelChanged() level=" + i7);
        loadSupportVmSwitch("checkDeviceLevel");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadSupportVmSwitch$0() {
        for (VM2Bridge.VmSwitchStatusCallback vmSwitchStatusCallback : this.mVmSwitchStatusCallbackList) {
            if (vmSwitchStatusCallback != null) {
                L.d(TAG, "loadSupportVmSwitch: refreshSupportVmSwitch: " + vmSwitchStatusCallback);
                vmSwitchStatusCallback.refreshSupportVmSwitch();
            }
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void attachBaseContext(Application application) {
        String strE = f2.a.e(application);
        if (TextUtils.equals(application.getPackageName(), strE) || isVM2ClientAppProcess(strE)) {
            CarboxBridge.getImpl().attachBaseContext(application);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void checkDeviceLevel(String str) {
        L.d(TAG, "checkDeviceLevel: " + str);
        DeviceUtil.checkUpload(new DeviceUtil.LevelCallback() { // from class: net.easyconn.carman.bridge.a0
            @Override // net.easyconn.carman.utils.DeviceUtil.LevelCallback
            public final void onLevelChanged(int i7) {
                this.f54009a.lambda$checkDeviceLevel$1(i7);
            }
        });
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void checkUpload() {
        DeviceUtil.checkUpload();
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    @Nullable
    public List<PackageInfo> getInstalledPackageList() {
        return CarboxBridge.getImpl().getInstalledPackageList();
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public int getRunningAppCount() {
        return 0;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public int getRunningAppIndexByPkgName(String str) {
        return 0;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public String getRunningAppPkgNameByIndex(int i7) {
        return "";
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public List<String> getRunningApps() {
        return Collections.emptyList();
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public int getVmDeviceServerLevel() {
        return DeviceUtil.getVmDeviceLevel();
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void hideInSurface() {
        CarboxBridge.getImpl().hideInSurface();
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    @Nullable
    public VM2Bridge.InstallRet installApp(@NonNull String str) {
        return CarboxBridge.getImpl().installApp(str);
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void installCarboxApp() {
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public boolean isCarboxAppConnected() {
        return true;
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public boolean isCarboxAppHasUpdate() {
        return false;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean isInstallApp(@NonNull String str) {
        return CarboxBridge.getImpl().isInstallApp(str);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean isVM2ClientAppProcess(String str) {
        return CarboxBridge.getImpl().isVM2ClientAppProcess(str);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void killApp(@Nullable String str) {
        CarboxBridge.getImpl().killApp(str);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void killAppBlock(@Nullable String str) {
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApkByVirtualDisplay(@NonNull String str) {
        return CarboxBridge.getImpl().launchApkByVirtualDisplay(str);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApp(@NonNull String str) {
        return CarboxBridge.getImpl().launchApp(str);
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void loadSupportVmSwitch(String str) {
        this.mSupportVm = SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), SPConstant.SP_SHOW_TWIN_SPACE, false);
        L.d(TAG, "loadSupportVmSwitch: mSupportVm=" + this.mSupportVm + ", deviceLevel=" + DeviceUtil.getVmDeviceLevel() + " ,from=" + str);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.bridge.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f54049b.lambda$loadSupportVmSwitch$0();
            }
        });
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void onCreate(Application application) {
        String strE = f2.a.e(application);
        if (TextUtils.equals(application.getPackageName(), strE) || isVM2ClientAppProcess(strE)) {
            CarboxBridge.getImpl().onCreate();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void onKeyEvent(KeyEvent keyEvent, int i7, int i8) {
        CarboxBridge.getImpl().onKeyEvent(keyEvent, i7, i8);
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void registerVmSwitchStatusCallback(@NonNull VM2Bridge.VmSwitchStatusCallback vmSwitchStatusCallback) {
        if (!this.mVmSwitchStatusCallbackList.contains(vmSwitchStatusCallback)) {
            this.mVmSwitchStatusCallbackList.add(vmSwitchStatusCallback);
        }
        L.d(TAG, "registerVmSwitchStatusCallback: " + vmSwitchStatusCallback);
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void setActionCallback(VM2Bridge.ActionCallback actionCallback) {
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void setCarboxConnectListener(VM2Bridge.CarboxConnectListener carboxConnectListener) {
        L.d(TAG, "setCarboxConnectListener: " + carboxConnectListener);
        this.mCarboxConnectListener = carboxConnectListener;
        if (carboxConnectListener != null) {
            carboxConnectListener.connected();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void setIMEListener(@Nullable final VM2Bridge.IMEListener iMEListener) {
        L.d(TAG, "setIMEListener: " + iMEListener);
        if (iMEListener == null) {
            CarboxBridge.getImpl().setIMEListener(null);
        } else {
            CarboxBridge.getImpl().setIMEListener(new VM2Bridge.IMEListener() { // from class: net.easyconn.carman.bridge.VM2BridgeImpl.1
                @Override // net.easyconn.carman.bridge.VM2Bridge.IMEListener
                public void onIMEText(String str, int i7, int i8) {
                    L.d(VM2BridgeImpl.TAG, "onIMEText: param1=" + i7 + " ,param2=" + i8 + " ,text=" + str);
                    iMEListener.onIMEText(str, i7, i8);
                }
            });
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void setIMEText(String str, int i7, int i8) {
        CarboxBridge.getImpl().setIMEText(str, i7, i8);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void showInSurface(VM2Bridge.SurfaceInfo surfaceInfo) {
        L.d(TAG, "showInSurface: " + surfaceInfo);
        CarboxBridge.getImpl().showInSurface(surfaceInfo);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void shutdownAll(Application application) {
        L.w(TAG, "shutdownAll: ");
        CarboxBridge.getImpl().shutdownAll(application);
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public boolean supportVM() {
        int i7 = Build.VERSION.SDK_INT;
        boolean z6 = false;
        if (i7 <= 29) {
            L.d(TAG, "not support vm, SDK_INT = " + i7);
            return false;
        }
        boolean z7 = (BuildConfigBridge.getImpl().isSdk() || f2.b.e().n()) ? true : this.mSupportVm;
        int vmDeviceLevel = DeviceUtil.getVmDeviceLevel();
        if (z7 && vmDeviceLevel >= 1) {
            z6 = true;
        }
        L.d(TAG, "supportVM-> finalSupportVm=" + z6 + " : supportVmSwitch=" + z7 + " ,mSupportVm=" + this.mSupportVm + ", deviceLevel=" + vmDeviceLevel);
        return z6;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void touchInSurface(MotionEvent motionEvent) {
        CarboxBridge.getImpl().touchInSurface(motionEvent);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void uninstallApp(@NonNull String str) {
        CarboxBridge.getImpl().uninstallApp(str);
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void uninstallCarboxApp() {
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void unregisterVmSwitchStatusCallback(@NonNull VM2Bridge.VmSwitchStatusCallback vmSwitchStatusCallback) {
        L.d(TAG, "unregisterVmSwitchStatusCallback: " + vmSwitchStatusCallback + " ,changed=" + this.mVmSwitchStatusCallbackList.remove(vmSwitchStatusCallback));
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApkByVirtualDisplay(@NonNull String str, VM2Bridge.AppConfig appConfig) {
        return CarboxBridge.getImpl().launchApkByVirtualDisplay(str, appConfig);
    }
}
