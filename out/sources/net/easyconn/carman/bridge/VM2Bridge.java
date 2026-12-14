package net.easyconn.carman.bridge;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class VM2Bridge implements VM2BridgeInterface {
    public static final String ACTION_BIND_CARBOX_APP_SERVICE = "carbit.service.action.BIND_CARBOX_APP_SERVICE";
    public static final String ACTION_BIND_VM2_BRIDGE_SERVICE = "carbit.service.action.BIND_VM2_BRIDGE_SERVICE";
    public static final String CARBOX_APP_PKG = "com.carbit.carbox";
    public static final String EXTRA_CALLER_PKG = "callerPkg";
    private static final String TAG = "VM2Bridge";
    private static VM2Bridge sInstance;
    private VM2BridgeInterface mImpl;

    public interface ActionCallback {
        void requestCallerAppBackToForeground();

        boolean supportCarInput();
    }

    public static class AppConfig {
        public int appType;
        public String packageName;
        public float screenDpiWt;

        public AppConfig(String str, int i7, float f7) {
            this.packageName = str;
            this.appType = i7;
            this.screenDpiWt = f7;
        }

        public String toString() {
            return "AppConfig{packageName='" + this.packageName + "', appType=" + this.appType + ", screenDpiWt=" + this.screenDpiWt + '}';
        }
    }

    public interface CarboxConnectListener {
        void connected();

        void disconnected();
    }

    public interface IMEListener {
        void onIMEText(String str, int i7, int i8);
    }

    public static class SurfaceInfo {
        public final int densityDpi;
        public final int height;
        public final Surface surface;
        public final int taskId;
        public final int width;

        public SurfaceInfo(int i7, int i8, int i9, int i10, Surface surface) {
            this.width = i7;
            this.height = i8;
            this.densityDpi = i9;
            this.taskId = i10;
            this.surface = surface;
        }
    }

    public interface VmSwitchStatusCallback {
        void refreshSupportVmSwitch();
    }

    private VM2Bridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (VM2BridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static VM2Bridge getImpl() {
        if (sInstance == null) {
            synchronized (VM2Bridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new VM2Bridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void attachBaseContext(Application application) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.attachBaseContext(application);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void checkDeviceLevel(String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.checkDeviceLevel(str);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void checkUpload() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.checkUpload();
        }
    }

    public boolean enableVm() {
        return this.mImpl != null;
    }

    public Intent getCarboxAppService(@NonNull Context context) {
        String packageName = context.getPackageName();
        L.d(TAG, "getCarboxAppService() callerPkg=" + packageName);
        Intent intent = new Intent();
        intent.setPackage(CARBOX_APP_PKG);
        intent.setAction(ACTION_BIND_CARBOX_APP_SERVICE);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.putExtra(EXTRA_CALLER_PKG, packageName);
        return intent;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    @Nullable
    public List<PackageInfo> getInstalledPackageList() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.getInstalledPackageList();
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public int getRunningAppCount() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.getRunningAppCount();
        }
        return 0;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public int getRunningAppIndexByPkgName(String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.getRunningAppIndexByPkgName(str);
        }
        return -1;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public String getRunningAppPkgNameByIndex(int i7) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        return vM2BridgeInterface != null ? vM2BridgeInterface.getRunningAppPkgNameByIndex(i7) : "";
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public List<String> getRunningApps() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.getRunningApps();
        }
        return null;
    }

    public Intent getVM2BridgeService(@NonNull Context context, @NonNull String str) {
        String packageName = context.getPackageName();
        L.d(TAG, "getVM2BridgeService() callerPkg=" + packageName + " ,targetPkg=" + str);
        Intent intent = new Intent();
        intent.setPackage(str);
        intent.setAction(ACTION_BIND_VM2_BRIDGE_SERVICE);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.putExtra(EXTRA_CALLER_PKG, packageName);
        return intent;
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public int getVmDeviceServerLevel() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.getVmDeviceServerLevel();
        }
        return 0;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void hideInSurface() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.hideInSurface();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public InstallRet installApp(@NonNull String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.installApp(str);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void installCarboxApp() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.installCarboxApp();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public boolean isCarboxAppConnected() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.isCarboxAppConnected();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public boolean isCarboxAppHasUpdate() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.isCarboxAppHasUpdate();
        }
        return false;
    }

    public boolean isCarboxAppInstalled(@NonNull Context context) {
        return true;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean isInstallApp(@NonNull String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.isInstallApp(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean isVM2ClientAppProcess(String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.isVM2ClientAppProcess(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void killApp(@Nullable String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.killApp(str);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void killAppBlock(@Nullable String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.killAppBlock(str);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApkByVirtualDisplay(@NonNull String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.launchApkByVirtualDisplay(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApp(@NonNull String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.launchApp(str);
        }
        return false;
    }

    public void launchCarboxApp(@NonNull Context context) {
        L.d(TAG, "launchCarboxApp()");
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setFlags(268435456);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setPackage(CARBOX_APP_PKG);
        intent.putExtra(EXTRA_CALLER_PKG, context.getPackageName());
        context.startActivity(intent);
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void loadSupportVmSwitch(String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.loadSupportVmSwitch(str);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void onCreate(Application application) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.onCreate(application);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void onKeyEvent(KeyEvent keyEvent, int i7, int i8) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.onKeyEvent(keyEvent, i7, i8);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void registerVmSwitchStatusCallback(@NonNull VmSwitchStatusCallback vmSwitchStatusCallback) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.registerVmSwitchStatusCallback(vmSwitchStatusCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void setActionCallback(ActionCallback actionCallback) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.setActionCallback(actionCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void setCarboxConnectListener(CarboxConnectListener carboxConnectListener) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.setCarboxConnectListener(carboxConnectListener);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void setIMEListener(@Nullable IMEListener iMEListener) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.setIMEListener(iMEListener);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void setIMEText(String str, int i7, int i8) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.setIMEText(str, i7, i8);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void showInSurface(SurfaceInfo surfaceInfo) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.showInSurface(surfaceInfo);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void shutdownAll(Application application) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.shutdownAll(application);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public boolean supportVM() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.supportVM();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void touchInSurface(MotionEvent motionEvent) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.touchInSurface(motionEvent);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void uninstallApp(@NonNull String str) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.uninstallApp(str);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void uninstallCarboxApp() {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.uninstallCarboxApp();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2BridgeInterface
    public void unregisterVmSwitchStatusCallback(@NonNull VmSwitchStatusCallback vmSwitchStatusCallback) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            vM2BridgeInterface.unregisterVmSwitchStatusCallback(vmSwitchStatusCallback);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApkByVirtualDisplay(@NonNull String str, AppConfig appConfig) {
        VM2BridgeInterface vM2BridgeInterface = this.mImpl;
        if (vM2BridgeInterface != null) {
            return vM2BridgeInterface.launchApkByVirtualDisplay(str, appConfig);
        }
        return false;
    }

    public static class InstallRet implements Parcelable {
        public static final Parcelable.Creator<InstallRet> CREATOR = new Parcelable.Creator<InstallRet>() { // from class: net.easyconn.carman.bridge.VM2Bridge.InstallRet.1
            @Override // android.os.Parcelable.Creator
            public InstallRet createFromParcel(Parcel parcel) {
                return new InstallRet(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public InstallRet[] newArray(int i7) {
                return new InstallRet[i7];
            }
        };
        public final String msg;
        public final String packageName;
        public final boolean success;

        public InstallRet(String str, boolean z6, String str2) {
            this.packageName = str;
            this.success = z6;
            this.msg = str2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            parcel.writeString(this.packageName);
            parcel.writeBoolean(this.success);
            parcel.writeString(this.msg);
        }

        public InstallRet(Parcel parcel) {
            this.packageName = parcel.readString();
            this.success = parcel.readBoolean();
            this.msg = parcel.readString();
        }
    }
}
