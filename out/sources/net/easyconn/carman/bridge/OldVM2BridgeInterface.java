package net.easyconn.carman.bridge;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface OldVM2BridgeInterface {
    void attachBaseContext(Context context);

    @Nullable
    List<PackageInfo> getInstalledPackageList();

    void hideInSurface();

    @Nullable
    OldVM2Bridge.InstallRet installApp(@NonNull ApplicationInfo applicationInfo);

    @Nullable
    OldVM2Bridge.InstallRet installApp(@NonNull PackageInfo packageInfo);

    @Nullable
    OldVM2Bridge.InstallRet installApp(@NonNull File file);

    @Nullable
    OldVM2Bridge.InstallRet installApp(@NonNull String str);

    boolean isInstallApp(@NonNull String str);

    boolean launchApkByVirtualDisplay(@NonNull String str);

    boolean launchApp(@NonNull ApplicationInfo applicationInfo);

    boolean launchApp(@NonNull PackageInfo packageInfo);

    boolean launchApp(@NonNull String str);

    void onCreate();

    void setIMEListener(@Nullable OldVM2Bridge.IMEListener iMEListener);

    void setIMEText(String str, int i7, int i8);

    void showInSurface(OldVM2Bridge.SurfaceInfo surfaceInfo);

    boolean supportVM();

    void touchInSurface(MotionEvent motionEvent);

    void uninstallApp(@NonNull String str);
}
