package net.easyconn.carman.bridge;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface VM2CommonBridgeInterface {
    @Nullable
    List<PackageInfo> getInstalledPackageList();

    int getRunningAppCount();

    int getRunningAppIndexByPkgName(String str);

    String getRunningAppPkgNameByIndex(int i7);

    List<String> getRunningApps();

    void hideInSurface();

    @Nullable
    VM2Bridge.InstallRet installApp(@NonNull String str);

    boolean isInstallApp(@NonNull String str);

    boolean isVM2ClientAppProcess(String str);

    void killApp(@Nullable String str);

    void killAppBlock(@Nullable String str);

    boolean launchApkByVirtualDisplay(@NonNull String str);

    boolean launchApkByVirtualDisplay(@NonNull String str, VM2Bridge.AppConfig appConfig);

    boolean launchApp(@NonNull String str);

    void onKeyEvent(KeyEvent keyEvent, int i7, int i8);

    void setIMEListener(@Nullable VM2Bridge.IMEListener iMEListener);

    void setIMEText(String str, int i7, int i8);

    void showInSurface(VM2Bridge.SurfaceInfo surfaceInfo);

    void shutdownAll(Application application);

    void touchInSurface(MotionEvent motionEvent);

    void uninstallApp(@NonNull String str);
}
