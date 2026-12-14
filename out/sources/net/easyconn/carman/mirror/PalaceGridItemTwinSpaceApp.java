package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.AppIconLoadListener;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemTwinSpaceApp extends PalaceGridThemeItem {
    public static final int EVENT_APP_DEFAULT = 0;
    public static final int EVENT_APP_DOWN = 2;
    public static final int EVENT_APP_LOADING = 1;
    public static final int EVENT_APP_PAUSE = 3;
    public static final int EVENT_APP_PAUSE_DISCONNECT_INTERNET = 4;
    private static final String IS_FIRST_START_STORE = "IS_FIRST_START_STORE";
    private static final String IS_UPDATE_SKIP = "IS_UPDATE_SKIP";
    public static final String KEY_TWIN_SPACE = "-twin";
    public static final String PHONE_WHITE_PACKAGE = "com.apkpure.aegon";
    private static final String TAG = "PalaceGridItemTwinSpaceApp";
    private VMBridge.InstallAppInfo appInfo;
    private net.easyconn.carman.mirror.vm.m mVmAppListCallback;

    class a implements AppIconLoadListener {
        a() {
        }

        @Override // net.easyconn.carman.utils.AppIconLoadListener
        public void onAppIconLoad(Bitmap bitmap) {
            PalaceGridItemTwinSpaceApp.this.setIcon(bitmap);
            PalaceGridItemTwinSpaceApp.this.setSubscript(R.drawable.theme_ivi_home_ic_virhome_subscript);
        }
    }

    class b extends net.easyconn.carman.mirror.vm.m {
        b() {
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void a(List list, VMBridge.InstallAppInfo installAppInfo, int i7) {
            super.a(list, installAppInfo, i7);
            if (installAppInfo.packageName.equals(PalaceGridItemTwinSpaceApp.this.appInfo.packageName)) {
                L.d(PalaceGridItemTwinSpaceApp.TAG, "onInstallAppStatusChanged appInfo=" + installAppInfo);
                PalaceGridItemTwinSpaceApp.this.setProgressStatus(installAppInfo.vmInstallState);
            }
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void b(List list, VMBridge.InstallAppInfo installAppInfo, int i7) {
            super.b(list, installAppInfo, i7);
            if (installAppInfo.packageName.equals(PalaceGridItemTwinSpaceApp.this.appInfo.packageName)) {
                L.d(PalaceGridItemTwinSpaceApp.TAG, "onUnInstallAppStatusChanged appInfo=" + installAppInfo);
                PalaceGridItemTwinSpaceApp.this.setProgressStatus(installAppInfo.vmInstallState);
            }
        }
    }

    class c extends MirrorStandardDialog.d {
        c() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onCenterEnterClick() {
            super.onCenterEnterClick();
            SpUtil.put(PalaceGridItemTwinSpaceApp.this.getContext(), PalaceGridItemTwinSpaceApp.IS_FIRST_START_STORE, Boolean.FALSE);
        }
    }

    public PalaceGridItemTwinSpaceApp(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
        this.mVmAppListCallback = new b();
    }

    private boolean isOpenState() {
        int i7 = this.appInfo.vmInstallState;
        return i7 == 2 || i7 == 4;
    }

    private boolean isPhoneWhiteApp(String str) {
        return PHONE_WHITE_PACKAGE.equals(str);
    }

    public static boolean isRomUpdateSkip() {
        return SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), IS_UPDATE_SKIP, false);
    }

    private boolean isStartForceUpdate() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setIconEnable$0() {
        openApp();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setIconEnable$1(boolean z6) {
        if (!z6 || isStartForceUpdate()) {
            setIconClickListener(null);
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.WAIT);
        } else {
            setIconClickListener(new net.easyconn.custom.home.palace_grid.b() { // from class: net.easyconn.carman.mirror.n1
                @Override // net.easyconn.custom.home.palace_grid.b
                public final boolean a() {
                    return this.f55953a.lambda$setIconEnable$0();
                }
            });
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.DEFAULT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setProgressStatus$2(int i7) {
        this.appInfo.vmInstallState = i7;
        if (i7 == 8) {
            setTitle(net.easyconn.carman.common.R.string.vm_app_manager_downloading_);
            return;
        }
        if (i7 == 9) {
            setTitle(net.easyconn.carman.common.R.string.vm_app_manager_download_paused_);
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.PAUSE);
            return;
        }
        if (i7 == 1) {
            setIconEnable(false);
            if (TextUtils.isEmpty(VMBridge.getImpl().getInstalledAppPath(this.appInfo.packageName))) {
                setTitle(getContext().getString(net.easyconn.carman.common.R.string.vm_app_manager_importing_));
                return;
            } else {
                setTitle(getContext().getString(net.easyconn.carman.common.R.string.vm_app_manager_updating_));
                return;
            }
        }
        if (i7 == 3) {
            setIconEnable(false);
            setTitle(net.easyconn.carman.common.R.string.vm_app_manager_exporting_);
        } else if (i7 == 6 || i7 == 7 || i7 == 5) {
            setIconEnable(false);
            setTitle(net.easyconn.carman.common.R.string.vm_app_manager_to_import_);
        } else if (isOpenState()) {
            setIconEnable(true);
            setTitle(this.appInfo.appName);
        }
    }

    private void openApp() {
        MirrorStandardDialog mirrorStandardDialog;
        L.d(TAG, "openApp: " + this.appInfo);
        boolean z6 = getContext() instanceof Activity;
        if (z6 && !isPhoneWhiteApp(this.appInfo.packageName)) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.vm_disabled_phone);
            return;
        }
        boolean zJ = x3.a.i().j(this.appInfo.packageName);
        boolean zIsDrivingMOde = DrivingModeUtils.isDrivingMOde(this.pageContext);
        L.d(TAG, "isShowDrivingCover= " + zJ + " ,isDrivingMode=" + zIsDrivingMOde);
        if (zIsDrivingMOde && zJ) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.forbid_in_driving);
            return;
        }
        if (!isOpenState()) {
            L.e(TAG, "this app installState is STATUS_INSTALL_ED or STATUS_HAS_UPDATE");
            return;
        }
        if (!z6 && SpUtil.getBoolean(getContext(), IS_FIRST_START_STORE, true) && isPhoneWhiteApp(this.appInfo.packageName) && (mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardDialog.class)) != null) {
            mirrorStandardDialog.setTitle(net.easyconn.carman.common.R.string.notice_cozy);
            mirrorStandardDialog.setContent(net.easyconn.carman.common.R.string.vm_app_store_prompt, 17);
            mirrorStandardDialog.setCanceledOnTouchOutside(false);
            mirrorStandardDialog.setCenterEnterText(net.easyconn.carman.common.R.string.i_know);
            mirrorStandardDialog.setActionListener(new c());
            mirrorStandardDialog.show();
        }
        net.easyconn.carman.common.base.z1.A().d();
        MirrorVMCard.setToClickApp(this.appInfo.packageName);
        MirrorVMCard.topClick();
    }

    private void setAppIcon() {
        L.d(TAG, this.appInfo.toString());
        if (TextUtils.isEmpty(this.appInfo.packageName)) {
            return;
        }
        AppIconCacheContainer.getInstance().getLocalAppIconWithBitmap(getContext(), this.appInfo.packageName, (AppIconLoadListener) new a(), true, this.appInfo.iconPath);
    }

    private void setIconEnable(final boolean z6) {
        L.d(TAG, this.appInfo.packageName + " setIconEnable " + z6);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.o1
            @Override // java.lang.Runnable
            public final void run() {
                this.f55984b.lambda$setIconEnable$1(z6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgressStatus(final int i7) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.m1
            @Override // java.lang.Runnable
            public final void run() {
                this.f55947b.lambda$setProgressStatus$2(i7);
            }
        });
    }

    public static void setRomUpdateSkip(boolean z6) {
        SpUtil.put(net.easyconn.carman.common.base.x.a(), IS_UPDATE_SKIP, Boolean.valueOf(z6));
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        this.appInfo = (VMBridge.InstallAppInfo) this.palaceGrid.a();
        L.d(TAG, "appInfo:" + this.appInfo);
        setAppIcon();
        setProgressStatus(this.appInfo.vmInstallState);
        net.easyconn.carman.mirror.vm.c0.l0().V0(this.mVmAppListCallback);
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
        net.easyconn.carman.mirror.vm.c0.l0().e1(this.mVmAppListCallback);
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem
    public void onReceiveMessage(@NonNull Message message) {
        super.onReceiveMessage(message);
        L.d(TAG, "onReceiveMessage:" + message.what);
        int i7 = message.what;
        if (i7 == 0) {
            setIconEnable(true);
            return;
        }
        if (i7 == 1) {
            setIconEnable(false);
            return;
        }
        if (i7 == 2) {
            setProgress(message.arg1);
            setProgressStatus(8);
        } else if (i7 == 3) {
            setIconEnable(false);
            setProgressStatus(9);
        } else {
            if (i7 != 4) {
                return;
            }
            setIconEnable(true);
            setProgressStatus(9);
        }
    }
}
