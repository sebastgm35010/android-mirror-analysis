package net.easyconn.carman.bridge;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class CarboxBridge implements CarboxBridgeInterface {
    private static final String TAG = "CarboxBridge";
    private static CarboxBridge sInstance;
    private CarboxBridgeInterface mImpl;

    private CarboxBridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (CarboxBridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static CarboxBridge getImpl() {
        if (sInstance == null) {
            synchronized (CarboxBridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new CarboxBridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.CarboxBridgeInterface
    public void attachBaseContext(Context context) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.attachBaseContext(context);
        }
    }

    @Override // net.easyconn.carman.bridge.CarboxBridgeInterface
    public void checkAddFloatView(Context context, String str, int i7) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.checkAddFloatView(context, str, i7);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    @Nullable
    public List<PackageInfo> getInstalledPackageList() {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            return carboxBridgeInterface.getInstalledPackageList();
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public int getRunningAppCount() {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            return carboxBridgeInterface.getRunningAppCount();
        }
        return 0;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public int getRunningAppIndexByPkgName(String str) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            return carboxBridgeInterface.getRunningAppIndexByPkgName(str);
        }
        return -1;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public String getRunningAppPkgNameByIndex(int i7) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        return carboxBridgeInterface != null ? carboxBridgeInterface.getRunningAppPkgNameByIndex(i7) : "";
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public List<String> getRunningApps() {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            return carboxBridgeInterface.getRunningApps();
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void hideInSurface() {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.hideInSurface();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public VM2Bridge.InstallRet installApp(@NonNull String str) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            return carboxBridgeInterface.installApp(str);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean isInstallApp(@NonNull String str) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            return carboxBridgeInterface.isInstallApp(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean isVM2ClientAppProcess(String str) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            return carboxBridgeInterface.isVM2ClientAppProcess(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void killApp(@Nullable String str) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.killApp(str);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void killAppBlock(@Nullable String str) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.killAppBlock(str);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApkByVirtualDisplay(@NonNull String str) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            return carboxBridgeInterface.launchApkByVirtualDisplay(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApp(@NonNull String str) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            return carboxBridgeInterface.launchApp(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.CarboxBridgeInterface
    public void onCreate() {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.onCreate();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void onKeyEvent(KeyEvent keyEvent, int i7, int i8) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.onKeyEvent(keyEvent, i7, i8);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void setIMEListener(@Nullable VM2Bridge.IMEListener iMEListener) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.setIMEListener(iMEListener);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void setIMEText(String str, int i7, int i8) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.setIMEText(str, i7, i8);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void showInSurface(VM2Bridge.SurfaceInfo surfaceInfo) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.showInSurface(surfaceInfo);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void shutdownAll(Application application) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.shutdownAll(application);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void touchInSurface(MotionEvent motionEvent) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.touchInSurface(motionEvent);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void uninstallApp(@NonNull String str) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            carboxBridgeInterface.uninstallApp(str);
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApkByVirtualDisplay(@NonNull String str, VM2Bridge.AppConfig appConfig) {
        CarboxBridgeInterface carboxBridgeInterface = this.mImpl;
        if (carboxBridgeInterface != null) {
            return carboxBridgeInterface.launchApkByVirtualDisplay(str, appConfig);
        }
        return false;
    }
}
