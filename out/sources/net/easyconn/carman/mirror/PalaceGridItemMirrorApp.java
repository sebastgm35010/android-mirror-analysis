package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.AppIconLoadListener;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemMirrorApp extends PalaceGridThemeItem {
    public static final String KEY_MIRROR_APP = "-mirror";
    public static final int MESSAGE_DRIVING_MODE = 20001;
    private static final String TAG = "PalaceGridItemMirrorApp";
    private AppInfo appInfo;

    class a implements AppIconLoadListener {
        a() {
        }

        @Override // net.easyconn.carman.utils.AppIconLoadListener
        public void onAppIconLoad(Bitmap bitmap) {
            PalaceGridItemMirrorApp.this.setIcon(bitmap);
            PalaceGridItemMirrorApp.this.checkIconEnableState();
        }
    }

    public PalaceGridItemMirrorApp(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIconEnableState() {
        boolean z6;
        if ((this.pageContext instanceof Activity) || net.easyconn.carman.common.base.z1.A().p() || this.appInfo == null) {
            return;
        }
        ArrayList canControlAndThrowing = OverSeaHelper.getInstance().getCanControlAndThrowing(this.pageContext);
        if (!DrivingModeUtils.isDrivingMOde(this.pageContext)) {
            z6 = true;
        } else if (canControlAndThrowing == null || !canControlAndThrowing.contains(this.appInfo.getPackage_name())) {
            z6 = false;
        } else {
            L.d(TAG, "app in white list: " + this.appInfo.getName());
            z6 = true;
        }
        setIconEnable(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$0() {
        OpenMirrorAppBridge.getImpl().openMirrorApp(this.pageContext, this.appInfo.getPackage_name(), null, null);
        OpenMirrorAppBridge.getImpl().status(this.appInfo.getPackage_name());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setIconEnable$1(boolean z6) {
        setProgressStatus(z6 ? net.easyconn.custom.home.palace_grid.n.DEFAULT : net.easyconn.custom.home.palace_grid.n.WAIT);
    }

    private void setAppIcon() {
        AppIconCacheContainer.getInstance().getLocalAppIconWithBitmap(getContext(), this.appInfo.getPackage_name(), (AppIconLoadListener) new a(), false, (String) null);
    }

    private void setIconEnable(final boolean z6) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.j1
            @Override // java.lang.Runnable
            public final void run() {
                this.f55913b.lambda$setIconEnable$1(z6);
            }
        });
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        this.appInfo = (AppInfo) this.palaceGrid.a();
        setAppIcon();
        setSubscript(R.drawable.theme_ivi_home_ic_mirror_subscript);
        setIconClickListener(new net.easyconn.custom.home.palace_grid.b() { // from class: net.easyconn.carman.mirror.k1
            @Override // net.easyconn.custom.home.palace_grid.b
            public final boolean a() {
                return this.f55919a.lambda$onCreate$0();
            }
        });
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem
    public void onReceiveMessage(@NonNull Message message) {
        super.onReceiveMessage(message);
        if (message.what != 20001) {
            return;
        }
        L.d(TAG, "onReceiveMessage() key:" + this.palaceGrid.f58536a + ", message:" + message.what);
        checkIconEnableState();
    }
}
