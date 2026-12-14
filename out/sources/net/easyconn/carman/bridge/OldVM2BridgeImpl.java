package net.easyconn.carman.bridge;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.RemoteException;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.b.ILil;
import com.carbit.carbox.CBCore.p.InterfaceC0440il;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carboxcore.IL1Iii;
import com.carbit.carboxcore.core.system.pm.FSurfaceInfo;
import com.carbit.carboxcore.entity.pm.InstallResult;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class OldVM2BridgeImpl implements OldVM2BridgeInterface {
    private static final String TAG = "VM2BridgeImpl";
    private static final int USER_ID = 0;

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void attachBaseContext(final Context context) {
        IL1Iii.m801O8().m811O8oO888(context, new ILil() { // from class: net.easyconn.carman.bridge.OldVM2BridgeImpl.1
            @Override // com.carbit.carbox.CBCore.b.ILil
            public String getHostPackageName() {
                return context.getPackageName();
            }

            @Override // com.carbit.carbox.CBCore.b.ILil
            public boolean isEnableNotification() {
                return true;
            }
        });
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    @Nullable
    public List<PackageInfo> getInstalledPackageList() {
        return IL1Iii.m801O8().m810O8oO888(0, 0);
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void hideInSurface() {
        try {
            LlLLL.m693O8oO888(TAG, "hideInSurface()");
            IL1Iii.m795OO8().m50400oOOo();
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public OldVM2Bridge.InstallRet installApp(@NonNull ApplicationInfo applicationInfo) {
        InstallResult installResultM821Ooo = IL1Iii.m801O8().m821Ooo(applicationInfo.packageName, 0);
        return new OldVM2Bridge.InstallRet(installResultM821Ooo.f1213Ooo, installResultM821Ooo.f1211O8oO888, installResultM821Ooo.f1212O8);
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean isInstallApp(@NonNull String str) {
        return IL1Iii.m801O8().m819O8(str, 0);
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean launchApkByVirtualDisplay(@NonNull String str) {
        return IL1Iii.m801O8().m825Ooo(str, 0, 0);
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean launchApp(@NonNull ApplicationInfo applicationInfo) {
        return IL1Iii.m801O8().m812O8oO888(applicationInfo.packageName, 0, 0);
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void onCreate() {
        IL1Iii.m801O8().m822Ooo();
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void setIMEListener(@Nullable OldVM2Bridge.IMEListener iMEListener) {
        if (iMEListener == null) {
            try {
                IL1Iii.m795OO8().m481O8oO888((InterfaceC0440il) null);
            } catch (RemoteException e7) {
                e7.printStackTrace();
            }
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void setIMEText(String str, int i7, int i8) {
        try {
            IL1Iii.m795OO8().m529o0o0(str, i7, i8);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void showInSurface(OldVM2Bridge.SurfaceInfo surfaceInfo) {
        try {
            FSurfaceInfo fSurfaceInfoOo0 = FSurfaceInfo.Oo0();
            fSurfaceInfoOo0.m1012o0o0(surfaceInfo.width);
            fSurfaceInfoOo0.m1010Ooo(surfaceInfo.height);
            fSurfaceInfoOo0.m1005O8oO888(surfaceInfo.densityDpi);
            fSurfaceInfoOo0.m1008O8(surfaceInfo.taskId);
            fSurfaceInfoOo0.m1006O8oO888(surfaceInfo.surface);
            LlLLL.m693O8oO888(TAG, "showInSurface() " + fSurfaceInfoOo0.m1013oO() + "x" + fSurfaceInfoOo0.m1009Ooo() + " dpi:" + fSurfaceInfoOo0.m1004O8oO888() + " taskId:" + fSurfaceInfoOo0.m1007O8() + " surface:" + fSurfaceInfoOo0.m1011o0o0());
            IL1Iii.m795OO8().m484O8oO888(fSurfaceInfoOo0);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean supportVM() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void touchInSurface(MotionEvent motionEvent) {
        try {
            LlLLL.m693O8oO888(TAG, "touchInSurface() " + motionEvent);
            IL1Iii.m795OO8().m522Ooo(motionEvent, 0, 0);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public void uninstallApp(@NonNull String str) {
        IL1Iii.m801O8().m829o0o0(str, 0);
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public OldVM2Bridge.InstallRet installApp(@NonNull PackageInfo packageInfo) {
        InstallResult installResultM821Ooo = IL1Iii.m801O8().m821Ooo(packageInfo.packageName, 0);
        return new OldVM2Bridge.InstallRet(installResultM821Ooo.f1213Ooo, installResultM821Ooo.f1211O8oO888, installResultM821Ooo.f1212O8);
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean launchApp(@NonNull PackageInfo packageInfo) {
        return IL1Iii.m801O8().m812O8oO888(packageInfo.packageName, 0, 0);
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public OldVM2Bridge.InstallRet installApp(@NonNull File file) {
        InstallResult installResultM809O8oO888 = IL1Iii.m801O8().m809O8oO888(file, 0);
        return new OldVM2Bridge.InstallRet(installResultM809O8oO888.f1213Ooo, installResultM809O8oO888.f1211O8oO888, installResultM809O8oO888.f1212O8);
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public boolean launchApp(@NonNull String str) {
        return IL1Iii.m801O8().m812O8oO888(str, 0, 0);
    }

    @Override // net.easyconn.carman.bridge.OldVM2BridgeInterface
    public OldVM2Bridge.InstallRet installApp(@NonNull String str) {
        InstallResult installResultM821Ooo = IL1Iii.m801O8().m821Ooo(str, 0);
        return new OldVM2Bridge.InstallRet(installResultM821Ooo.f1213Ooo, installResultM821Ooo.f1211O8oO888, installResultM821Ooo.f1212O8);
    }
}
