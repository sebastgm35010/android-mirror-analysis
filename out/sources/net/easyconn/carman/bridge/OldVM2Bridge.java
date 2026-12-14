package net.easyconn.carman.bridge;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.view.MotionEvent;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class OldVM2Bridge implements OldVM2BridgeInterface {
    private static final String TAG = "OldVM2Bridge";
    private static OldVM2Bridge sInstance;
    private OldVM2BridgeInterface mImpl;

    public interface IMEListener {
        void onIMEText(String str, int i7, int i8);
    }

    public static class InstallRet {
        public final String msg;
        public final String packageName;
        public final boolean success;

        public InstallRet(String str, boolean z6, String str2) {
            this.packageName = str;
            this.success = z6;
            this.msg = str2;
        }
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

    private OldVM2Bridge() {
        String str = String.format("%sImpl", getClass().getName());
        try {
            this.mImpl = (OldVM2BridgeInterface) Class.forName(str).newInstance();
        } catch (Exception unused) {
            L.e(TAG, String.format("not support %s", str));
        }
    }

    public static OldVM2Bridge getImpl() {
        if (sInstance == null) {
            synchronized (OldVM2Bridge.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OldVM2Bridge();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void attachBaseContext(Context context) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            oldVM2BridgeInterface.attachBaseContext(context);
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    @Nullable
    public List<PackageInfo> getInstalledPackageList() {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.getInstalledPackageList();
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void hideInSurface() {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            oldVM2BridgeInterface.hideInSurface();
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public InstallRet installApp(@NonNull ApplicationInfo applicationInfo) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.installApp(applicationInfo);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean isInstallApp(@NonNull String str) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.isInstallApp(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean launchApkByVirtualDisplay(@NonNull String str) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.launchApkByVirtualDisplay(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean launchApp(@NonNull ApplicationInfo applicationInfo) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.launchApp(applicationInfo);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void onCreate() {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            oldVM2BridgeInterface.onCreate();
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void setIMEListener(@Nullable IMEListener iMEListener) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            oldVM2BridgeInterface.setIMEListener(iMEListener);
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void setIMEText(String str, int i7, int i8) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            oldVM2BridgeInterface.setIMEText(str, i7, i8);
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void showInSurface(SurfaceInfo surfaceInfo) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            oldVM2BridgeInterface.showInSurface(surfaceInfo);
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean supportVM() {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.supportVM();
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void touchInSurface(MotionEvent motionEvent) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            oldVM2BridgeInterface.touchInSurface(motionEvent);
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void uninstallApp(@NonNull String str) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            oldVM2BridgeInterface.uninstallApp(str);
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public InstallRet installApp(@NonNull PackageInfo packageInfo) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.installApp(packageInfo);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean launchApp(@NonNull PackageInfo packageInfo) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.launchApp(packageInfo);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public InstallRet installApp(@NonNull String str) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.installApp(str);
        }
        return null;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean launchApp(@NonNull String str) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.launchApp(str);
        }
        return false;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public InstallRet installApp(@NonNull File file) {
        OldVM2BridgeInterface oldVM2BridgeInterface = this.mImpl;
        if (oldVM2BridgeInterface != null) {
            return oldVM2BridgeInterface.installApp(file);
        }
        return null;
    }
}
