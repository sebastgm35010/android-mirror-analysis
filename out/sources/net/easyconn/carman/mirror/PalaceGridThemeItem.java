package net.easyconn.carman.mirror;

import android.content.Context;
import android.os.Message;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import com.mapbox.search.result.SearchAddress;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.custom.home.palace_grid.PalaceGridItem;

/* JADX INFO: loaded from: classes7.dex */
public abstract class PalaceGridThemeItem extends PalaceGridItem {
    public static final int MESSAGE_WHAT_THEME_CHANGED = 10960;
    private static final int MIN_CLICK_INTERVAL = 400;
    private static final String TAG = "PalaceGridThemeItem";
    protected static long clickTime;
    private long lastClickTime;

    public PalaceGridThemeItem(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
        this.lastClickTime = 0L;
    }

    private void updateTheme() {
        setTitleColor(getContext().getResources().getColor(R.color.c_t1));
    }

    protected boolean clickEnable() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j7 = jCurrentTimeMillis - this.lastClickTime;
        this.lastClickTime = jCurrentTimeMillis;
        return j7 > 400;
    }

    protected boolean isOverSeaAfterMarket() {
        return SpUtil.getInt(net.easyconn.carman.common.base.x.a(), "sp_flavor", 4) == 4;
    }

    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    @CallSuper
    public void onCreate() {
        super.onCreate();
        L.w(TAG, "onCreate() " + this + SearchAddress.SEPARATOR + this.palaceGrid);
        updateTheme();
    }

    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
        L.w(TAG, "onDestroy() " + this + SearchAddress.SEPARATOR + this.palaceGrid);
    }

    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem
    public void onReceiveMessage(@NonNull Message message) {
        super.onReceiveMessage(message);
    }

    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem
    protected void setTitleColor(int i7) {
        super.setTitleColor(i7);
    }
}
