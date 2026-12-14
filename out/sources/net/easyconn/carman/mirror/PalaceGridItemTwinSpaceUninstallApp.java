package net.easyconn.carman.mirror;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.mirror.MirrorStandardNoTitleDialog;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.AppIconLoadListener;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemTwinSpaceUninstallApp extends PalaceGridThemeItem {
    public static final String KEY_TWIN_SPACE = "-twin";
    private static final String TAG = "PalaceGridItemTwinSpaceUninstallApp";
    private VMBridge.InstallAppInfo appInfo;
    private final net.easyconn.carman.mirror.vm.m mVmAppListCallback;

    class a implements AppIconLoadListener {
        a() {
        }

        @Override // net.easyconn.carman.utils.AppIconLoadListener
        public void onAppIconLoad(Bitmap bitmap) {
            PalaceGridItemTwinSpaceUninstallApp.this.setIcon(bitmap);
            PalaceGridItemTwinSpaceUninstallApp.this.setSubscript(R.drawable.theme_ivi_third_ic_delete);
        }
    }

    class b extends MirrorStandardDialog.d {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            net.easyconn.carman.mirror.vm.c0.l0().c1(PalaceGridItemTwinSpaceUninstallApp.this.appInfo.packageName);
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onEnterClick() {
            L.d(PalaceGridItemTwinSpaceUninstallApp.TAG, PalaceGridItemTwinSpaceUninstallApp.this.appInfo.appName + " uninstall");
            net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.mirror.y1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56244b.b();
                }
            });
        }
    }

    class c extends net.easyconn.carman.mirror.vm.m {
        c() {
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void a(List list, VMBridge.InstallAppInfo installAppInfo, int i7) {
            super.a(list, installAppInfo, i7);
            L.d(PalaceGridItemTwinSpaceUninstallApp.TAG, "onInstallAppStatusChanged:" + installAppInfo + "  installStatus=" + i7);
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void b(List list, VMBridge.InstallAppInfo installAppInfo, int i7) {
            super.b(list, installAppInfo, i7);
            L.d(PalaceGridItemTwinSpaceUninstallApp.TAG, "onUnInstallAppStatusChanged:" + installAppInfo + "  installStatus=" + i7);
            if (installAppInfo.packageName.equals(PalaceGridItemTwinSpaceUninstallApp.this.appInfo.packageName)) {
                int i8 = installAppInfo.vmInstallState;
                if (i8 == 3) {
                    PalaceGridItemTwinSpaceUninstallApp.this.setIconEnable(false);
                    PalaceGridItemTwinSpaceUninstallApp.this.setTitle(net.easyconn.carman.common.R.string.vm_app_manager_exporting_);
                } else if (i8 == 0 || i8 == 5) {
                    PalaceGridItemTwinSpaceUninstallApp.this.getHolder().removePalaceGrid(installAppInfo.packageName + "-twin");
                }
            }
        }

        @Override // net.easyconn.carman.mirror.vm.m
        public void c(List list) {
            super.c(list);
            L.d(PalaceGridItemTwinSpaceUninstallApp.TAG, "onVmListInited: ");
        }
    }

    public PalaceGridItemTwinSpaceUninstallApp(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
        this.mVmAppListCallback = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$0() {
        if (!clickEnable()) {
            return true;
        }
        openApp();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setIconEnable$1() {
        openApp();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setIconEnable$2(boolean z6) {
        if (z6) {
            setIconClickListener(new net.easyconn.custom.home.palace_grid.b() { // from class: net.easyconn.carman.mirror.v1
                @Override // net.easyconn.custom.home.palace_grid.b
                public final boolean a() {
                    return this.f56019a.lambda$setIconEnable$1();
                }
            });
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.DEFAULT);
        } else {
            setIconClickListener(null);
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.WAIT);
        }
    }

    private void openApp() {
        L.d(TAG, "openApp: " + this.appInfo);
        MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog = (MirrorStandardNoTitleDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardNoTitleDialog.class);
        if (mirrorStandardNoTitleDialog != null) {
            mirrorStandardNoTitleDialog.setContent(net.easyconn.carman.common.R.string.vm_uninstall_label);
            mirrorStandardNoTitleDialog.setCanceledOnTouchOutside(false);
            mirrorStandardNoTitleDialog.setEnterText(net.easyconn.carman.common.R.string.vm_uninstall_ok);
            mirrorStandardNoTitleDialog.setActionListener(new b());
            mirrorStandardNoTitleDialog.show();
        }
    }

    private void setAppIcon() {
        L.d(TAG, this.appInfo.toString());
        if (TextUtils.isEmpty(this.appInfo.packageName)) {
            return;
        }
        AppIconCacheContainer.getInstance().getLocalAppIconWithBitmap(getContext(), this.appInfo.packageName, (AppIconLoadListener) new a(), true, this.appInfo.iconPath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIconEnable(final boolean z6) {
        L.d(TAG, this.appInfo.packageName + " setIconEnable " + z6);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.w1
            @Override // java.lang.Runnable
            public final void run() {
                this.f56237b.lambda$setIconEnable$2(z6);
            }
        });
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        this.appInfo = (VMBridge.InstallAppInfo) this.palaceGrid.a();
        L.d(TAG, "appInfo:" + this.appInfo);
        setIconClickListener(new net.easyconn.custom.home.palace_grid.b() { // from class: net.easyconn.carman.mirror.x1
            @Override // net.easyconn.custom.home.palace_grid.b
            public final boolean a() {
                return this.f56241a.lambda$onCreate$0();
            }
        });
        setAppIcon();
        net.easyconn.carman.mirror.vm.c0.l0().V0(this.mVmAppListCallback);
        setSubscriptTop();
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
        net.easyconn.carman.mirror.vm.c0.l0().e1(this.mVmAppListCallback);
    }
}
