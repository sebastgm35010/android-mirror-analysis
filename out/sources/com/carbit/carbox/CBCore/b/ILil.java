package com.carbit.carbox.CBCore.b;

import android.graphics.Rect;
import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class ILil {
    public abstract String getHostPackageName();

    public String getOwnerPackageName() {
        return getHostPackageName();
    }

    public String getSingleThirdApkName() {
        return null;
    }

    public int getStatusBarHeight() {
        return 0;
    }

    @Nullable
    public Rect getWindowBounds() {
        return null;
    }

    public boolean isCheckInstallWithFile() {
        return false;
    }

    public boolean isEnableDaemonService() {
        return true;
    }

    public boolean isEnableEcMirror() {
        return true;
    }

    public boolean isEnableHookInstallApk() {
        return false;
    }

    public boolean isEnableLauncherActivity() {
        return false;
    }

    public boolean isEnableNotification() {
        return false;
    }

    public boolean requestInstallPackage(File file, int i7) {
        return false;
    }
}
