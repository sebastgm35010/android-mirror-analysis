package net.easyconn.carman.mirror;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import net.easyconn.carman.BackgroundStartActivity;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.utils.AppInfoUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import net.easyconn.carman.utils.SettingsCompat;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorVMCard extends IMirrorCard {
    private static final String TAG = "MirrorVMCard";
    private static String mAppPackageName;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().e1("launchVmApp but VM not install this app!");
        }
    }

    public MirrorVMCard(@NonNull Context context) {
        super(context);
    }

    public static void setToClickApp(String str) {
        mAppPackageName = str;
        L.d(TAG, "setTopClickApp: " + mAppPackageName);
    }

    public static void showVmBackGroundLayer() {
        net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
        boolean zIsScreenOffOrLocked = ScreenBrightnessUtils.isScreenOffOrLocked();
        boolean z6 = !net.easyconn.carman.b.n().q();
        boolean zHasSystemAlertWindowPermission = SettingsCompat.hasSystemAlertWindowPermission(net.easyconn.carman.common.base.x.a());
        L.d(TAG, "showVmBackGroundLayer: isScreenOff = " + zIsScreenOffOrLocked + " ,isBackground=" + z6 + " ,hasSystemAlertWindowPermission=" + zHasSystemAlertWindowPermission + " ,topLayer=" + fVarK);
        if (!zIsScreenOffOrLocked && (!z6 || zHasSystemAlertWindowPermission)) {
            if (z6) {
                L.d(TAG, "showVmBackGroundLayer: switchForegroundIfOnBackground");
                BackgroundStartActivity.a(net.easyconn.carman.b.n().o(), null);
                return;
            }
            return;
        }
        Application applicationA = net.easyconn.carman.common.base.x.a();
        L.d(TAG, "showVmBackGroundLayer: showBackgroundDialog");
        net.easyconn.carman.mirror.vm.q.e().i(TAG, applicationA.getString(R.string.please_keep_app_open).replace(applicationA.getString(R.string.placeholder_app), AppInfoUtil.getSelfAppName(applicationA)));
    }

    public static void topClick() {
        topClick(-1);
    }

    private static void topClickByPackageName() {
        if (TextUtils.isEmpty(mAppPackageName)) {
            return;
        }
        L.d(TAG, "topClickByPackageName: " + mAppPackageName);
        if (VMBridge.getImpl().isRunning()) {
            String str = mAppPackageName;
            L.d(TAG, "topClick: show loading & launchApp");
            net.easyconn.carman.mirror.vm.c0.l0().P0(str);
            net.easyconn.carman.mirror.vm.c0.l0().K0(str, "topClickByPackageName");
            showVmBackGroundLayer();
            return;
        }
        L.d(TAG, "topClickByPackageName: not start vm, show VirtualMachineLayer anyway");
        v3.t0 t0Var = new v3.t0();
        t0Var.T(mAppPackageName);
        net.easyconn.carman.common.base.mirror.h.f().a(t0Var);
        showVmBackGroundLayer();
    }

    private static void topClickDA(int i7) {
        if (i7 > 0) {
            L.d(TAG, "topClickDA: ");
            if (VMBridge.getImpl().isRunning()) {
                String packageName = VMBridge.InstallAppInfo.getPackageName(i7);
                if (!TextUtils.isEmpty(packageName)) {
                    if (TextUtils.isEmpty(VMBridge.getImpl().getInstalledAppPath(packageName))) {
                        L.d(TAG, "topClickDA: not install app, show toast & back to car page");
                        net.easyconn.carman.common.base.mirror.v.e(R.string.vm_not_install_app);
                        net.easyconn.carman.j.i().g(new a(), 5000);
                        return;
                    } else {
                        L.d(TAG, "topClickDA: show loading & launchApp");
                        net.easyconn.carman.mirror.vm.c0.l0().P0(packageName);
                        net.easyconn.carman.mirror.vm.c0.l0().K0(packageName, "topClickDA");
                        showVmBackGroundLayer();
                        return;
                    }
                }
            } else {
                L.d(TAG, "topClickDA: not start vm, show VirtualMachineLayer anyway");
                String packageName2 = VMBridge.InstallAppInfo.getPackageName(i7);
                if (!TextUtils.isEmpty(packageName2)) {
                    v3.t0 t0Var = new v3.t0();
                    t0Var.T(packageName2);
                    net.easyconn.carman.common.base.mirror.h.f().A(t0Var);
                    showVmBackGroundLayer();
                    return;
                }
            }
        }
        L.d(TAG, "topClick: just show layer");
        v3.t0 t0Var2 = new v3.t0();
        setToClickApp("");
        net.easyconn.carman.common.base.mirror.h.f().A(t0Var2);
        showVmBackGroundLayer();
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public i2.c getCardType() {
        return i2.c.VM;
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public void onCreate() {
        super.onCreate();
    }

    public static void topClick(int i7) {
        v3.m0.L(null);
    }
}
