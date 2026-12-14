package net.easyconn.carman.mirror;

import android.content.Context;
import android.os.Message;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.custom.home.palace_grid.PalaceGridItem;

/* JADX INFO: loaded from: classes7.dex */
public abstract class PalaceGridVIPItem extends PalaceGridThemeItem {
    public static final int MESSAGE_REFRESH_VIP = 10961;
    private static final String TAG = "PalaceGridVIPItem";

    class a implements net.easyconn.custom.home.palace_grid.b {
        a() {
        }

        @Override // net.easyconn.custom.home.palace_grid.b
        public boolean a() {
            L.ps(PalaceGridVIPItem.TAG, "performClick: palaceGrid.key = " + ((PalaceGridItem) PalaceGridVIPItem.this).palaceGrid.f58536a);
            if (!PalaceGridVIPItem.this.clickEnable()) {
                return false;
            }
            PalaceGridVIPItem.this.performClick();
            return false;
        }
    }

    public PalaceGridVIPItem(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    private void refreshVIP() {
        if (isVIP()) {
            setSubscript(R.drawable.theme_ivi_home_ic_vip_subscript);
        } else {
            setSubscript(R.drawable.transparent);
        }
    }

    protected boolean isVIP() {
        return (Config.isSdk() || net.easyconn.carman.sdk_communication.b0.f0()) ? false : true;
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    @CallSuper
    public void onCreate() {
        super.onCreate();
        refreshVIP();
        setIconClickListener(new a());
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem
    public void onReceiveMessage(@NonNull Message message) {
        super.onReceiveMessage(message);
        L.d(TAG, "onReceiveMessage() key:" + this.palaceGrid.f58536a + ", message:" + message);
        if (message.what == 10961) {
            refreshVIP();
        }
    }
}
