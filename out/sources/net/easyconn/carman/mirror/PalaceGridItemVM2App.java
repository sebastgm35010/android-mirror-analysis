package net.easyconn.carman.mirror;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.mirror.vm.VM2AppApi;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.AppIconLoadListener;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemVM2App extends PalaceGridThemeItem {
    public static final String KEY_TWIN_SPACE = "-vm2";
    private static final String TAG = "PalaceGridItemVM2App";

    @Nullable
    protected WhiteAndBlackAppListResponse.AppListBean appInfo;

    class a implements AppIconLoadListener {
        a() {
        }

        @Override // net.easyconn.carman.utils.AppIconLoadListener
        public void onAppIconLoad(Bitmap bitmap) {
            PalaceGridItemVM2App.this.setIcon(bitmap);
        }
    }

    public PalaceGridItemVM2App(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setIconEnable$0() {
        openApp();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setIconEnable$1(boolean z6) {
        if (z6) {
            setIconClickListener(new net.easyconn.custom.home.palace_grid.b() { // from class: net.easyconn.carman.mirror.z1
                @Override // net.easyconn.custom.home.palace_grid.b
                public final boolean a() {
                    return this.f56247a.lambda$setIconEnable$0();
                }
            });
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.DEFAULT);
        } else {
            setIconClickListener(null);
            setProgressStatus(net.easyconn.custom.home.palace_grid.n.WAIT);
        }
    }

    private void setAppIcon() {
        if (this.appInfo != null) {
            AppIconCacheContainer.getInstance().getLocalAppIconWithBitmap(getContext(), this.appInfo.getPackageName(), (AppIconLoadListener) new a(), true, this.appInfo.getIconPath());
        }
    }

    private void setIconEnable(final boolean z6) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.a2
            @Override // java.lang.Runnable
            public final void run() {
                this.f55837b.lambda$setIconEnable$1(z6);
            }
        });
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        this.appInfo = (WhiteAndBlackAppListResponse.AppListBean) this.palaceGrid.a();
        L.d(TAG, "appInfo:" + this.appInfo);
        setAppIcon();
        setIconEnable(true);
    }

    protected void openApp() {
        if (this.appInfo == null) {
            return;
        }
        L.d(TAG, "openApp: " + this.appInfo.getAppName());
        if (!VM2AppApi.i(this.appInfo.getPackageName())) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.install_app_on_phone);
            return;
        }
        boolean zJ = x3.a.i().j(this.appInfo.getPackageName());
        boolean zIsDrivingMOde = DrivingModeUtils.isDrivingMOde(net.easyconn.carman.common.base.x.a());
        L.d(TAG, "isShowDrivingCover= " + zJ + " ,isDrivingMode=" + zIsDrivingMOde);
        if (zIsDrivingMOde && zJ) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.forbid_in_driving);
        } else {
            v3.x.J0(this.appInfo.getPackageName());
        }
    }
}
