package net.easyconn.carman.bridge;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.os.RemoteException;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.b.ILil;
import com.carbit.carbox.CBCore.p.InterfaceC0440il;
import com.carbit.carbox.CBCore.p.L11I;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.x.llliI;
import com.carbit.carboxcore.IL1Iii;
import com.carbit.carboxcore.core.system.pm.FSurfaceInfo;
import com.carbit.carboxcore.entity.pm.InstallResult;
import java.util.Collections;
import java.util.List;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.common.view.BaseCoverLayout;

/* JADX INFO: loaded from: classes7.dex */
public class CarboxBridgeImpl implements CarboxBridgeInterface {
    private static final String TAG = "CarboxBridgeImpl";
    private static final int USER_ID = 0;

    @Override // net.easyconn.carman.bridge.CarboxBridgeInterface
    public void attachBaseContext(final Context context) {
        LlLLL.m693O8oO888(TAG, "attachBaseContext");
        IL1Iii.m801O8().m811O8oO888(context, new ILil() { // from class: net.easyconn.carman.bridge.CarboxBridgeImpl.1
            @Override // com.carbit.carbox.CBCore.b.ILil
            public String getHostPackageName() {
                return context.getPackageName();
            }

            @Override // com.carbit.carbox.CBCore.b.ILil
            public int getStatusBarHeight() {
                return 1;
            }

            @Override // com.carbit.carbox.CBCore.b.ILil
            public boolean isEnableNotification() {
                return true;
            }
        });
    }

    @Override // net.easyconn.carman.bridge.CarboxBridgeInterface
    public void checkAddFloatView(Context context, String str, int i7) {
        llliI.m725O8oO888().m727O8oO888(context, str, i7);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    @Nullable
    public List<PackageInfo> getInstalledPackageList() {
        return IL1Iii.m801O8().m810O8oO888(0, 0);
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

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void hideInSurface() {
        try {
            LlLLL.m693O8oO888(TAG, "hideInSurface()");
            IL1Iii.m795OO8().m50400oOOo();
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public VM2Bridge.InstallRet installApp(@NonNull String str) {
        InstallResult installResultM821Ooo = IL1Iii.m801O8().m821Ooo(str, 0);
        LlLLL.m693O8oO888(TAG, "installApp: " + str + " ,installResult=" + installResultM821Ooo);
        return new VM2Bridge.InstallRet(installResultM821Ooo.f1213Ooo, installResultM821Ooo.f1211O8oO888, installResultM821Ooo.f1212O8);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean isInstallApp(@NonNull String str) {
        boolean zM819O8 = IL1Iii.m801O8().m819O8(str, 0);
        LlLLL.m693O8oO888(TAG, "isInstallApp: " + str + " ,result=" + zM819O8);
        return zM819O8;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean isVM2ClientAppProcess(String str) {
        boolean z6 = str.endsWith(":pvdip") || str.endsWith(":carbox") || str.matches(".*:p\\d+$");
        LlLLL.m693O8oO888(TAG, "isVM2ClientAppProcess: processName=" + str + " result=" + z6);
        return z6;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void killApp(@Nullable String str) {
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void killAppBlock(@Nullable String str) {
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApkByVirtualDisplay(@NonNull String str, VM2Bridge.AppConfig appConfig) {
        return false;
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApp(@NonNull String str) {
        LlLLL.m693O8oO888(TAG, "launchApp: " + str);
        return IL1Iii.m801O8().m812O8oO888(str, 0, 0);
    }

    @Override // net.easyconn.carman.bridge.CarboxBridgeInterface
    public void onCreate() {
        LlLLL.m693O8oO888(TAG, BaseCoverLayout.ADD_COVER_FROM_ON_CREATE);
        IL1Iii.m801O8().m822Ooo();
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void onKeyEvent(KeyEvent keyEvent, int i7, int i8) {
        try {
            LlLLL.m693O8oO888(TAG, "onKeyEvent() " + keyEvent);
            IL1Iii.m795OO8().m521Ooo(keyEvent, i7, i8);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void setIMEListener(@Nullable final VM2Bridge.IMEListener iMEListener) {
        try {
            LlLLL.m693O8oO888(TAG, "setIMEListener() imeListener=" + iMEListener);
            if (iMEListener == null) {
                IL1Iii.m795OO8().m481O8oO888((InterfaceC0440il) null);
            } else {
                IL1Iii.m795OO8().m481O8oO888(new InterfaceC0440il() { // from class: net.easyconn.carman.bridge.CarboxBridgeImpl.2
                    @Override // com.carbit.carbox.CBCore.p.InterfaceC0440il
                    public void onStartVDIPIME(String str, int i7, int i8) {
                        LlLLL.m693O8oO888(CarboxBridgeImpl.TAG, "setIMEListener: onStartVDIPIME() _str=" + str + " _param1=" + i7 + " _param2=" + i8);
                        iMEListener.onIMEText(str, i7, i8);
                    }

                    @Override // com.carbit.carbox.CBCore.p.InterfaceC0440il
                    public void onVDIPSysEvent(int i7, int i8, int i9, Object obj) {
                        LlLLL.m695O8(CarboxBridgeImpl.TAG, "FAN:VS:[onBind][unregStation_pid:onStationEvent][_event=" + i7 + "][002]");
                        if (i7 != 11002) {
                            return;
                        }
                        LlLLL.m695O8(CarboxBridgeImpl.TAG, "FAN:VS:[onBind][unregStation_pid:onStationEvent][_event=" + i7 + "][003]");
                        iMEListener.onIMEText("", -90001, i8);
                    }

                    @Override // com.carbit.carbox.CBCore.p.InterfaceC0440il
                    public void showOrCancelToast(boolean z6, String str, int i7) {
                        VM2Bridge.IMEListener iMEListener2;
                        int i8;
                        LlLLL.m693O8oO888(CarboxBridgeImpl.TAG, "showOrCancelToast: show=" + z6 + " text=" + str + ", duration=" + i7);
                        if (z6) {
                            iMEListener2 = iMEListener;
                            i8 = -10;
                        } else {
                            iMEListener2 = iMEListener;
                            i8 = -11;
                        }
                        iMEListener2.onIMEText(str, i8, i7);
                    }
                });
            }
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void setIMEText(String str, int i7, int i8) {
        try {
            LlLLL.m693O8oO888(TAG, "setIMEText() s=" + str + " i=" + i7 + " i1=" + i8);
            IL1Iii.m795OO8().m529o0o0(str, i7, i8);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void showInSurface(VM2Bridge.SurfaceInfo surfaceInfo) {
        try {
            FSurfaceInfo fSurfaceInfoOo0 = FSurfaceInfo.Oo0();
            fSurfaceInfoOo0.m1012o0o0(surfaceInfo.width);
            fSurfaceInfoOo0.m1010Ooo(surfaceInfo.height);
            fSurfaceInfoOo0.m1005O8oO888(surfaceInfo.densityDpi);
            fSurfaceInfoOo0.m1008O8(surfaceInfo.taskId);
            fSurfaceInfoOo0.m1006O8oO888(surfaceInfo.surface);
            int i7 = surfaceInfo.width;
            int i8 = surfaceInfo.height;
            LlLLL.m693O8oO888(TAG, "showInSurface() " + fSurfaceInfoOo0.m1013oO() + "x" + fSurfaceInfoOo0.m1009Ooo() + " dpi:" + fSurfaceInfoOo0.m1004O8oO888() + " taskId:" + fSurfaceInfoOo0.m1007O8() + " surface:" + fSurfaceInfoOo0.m1011o0o0() + ", device_inch=" + (((float) Math.sqrt((i7 * i7) + (i8 * i8))) / surfaceInfo.densityDpi) + ", displayMinDp=" + ((int) ((Math.min(surfaceInfo.width, surfaceInfo.height) * 160.0f) / surfaceInfo.densityDpi)));
            IL1Iii.m795OO8().m484O8oO888(fSurfaceInfoOo0);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void shutdownAll(Application application) {
        LlLLL.Oo0(TAG, "shutdownAll: ");
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) application.getSystemService(EasyDriveProp.ACTIVITY)).getRunningAppProcesses()) {
            if (isVM2ClientAppProcess(runningAppProcessInfo.processName)) {
                LlLLL.Oo0(TAG, "shutdownAll: Process.killProcess: processName=" + runningAppProcessInfo.processName + ", pid=" + runningAppProcessInfo.pid);
                Process.killProcess(runningAppProcessInfo.pid);
            }
        }
        L11I.m457oo0OOO8().m523Ooo(false);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void touchInSurface(MotionEvent motionEvent) {
        try {
            LlLLL.m693O8oO888(TAG, "touchInSurface() " + motionEvent);
            IL1Iii.m795OO8().m522Ooo(motionEvent, 0, 0);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public void uninstallApp(@NonNull String str) {
        LlLLL.m693O8oO888(TAG, "uninstallApp: " + str);
        IL1Iii.m801O8().m829o0o0(str, 0);
    }

    @Override // net.easyconn.carman.bridge.VM2CommonBridgeInterface
    public boolean launchApkByVirtualDisplay(@NonNull String str) {
        LlLLL.m693O8oO888(TAG, "launchApkByVirtualDisplay: packageName=" + str);
        return IL1Iii.m801O8().m825Ooo(str, 0, 0);
    }
}
