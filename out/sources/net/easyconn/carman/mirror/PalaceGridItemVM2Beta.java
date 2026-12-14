package net.easyconn.carman.mirror;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.mirror.vm.VM2AppApi;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemVM2Beta extends PalaceGridItemLocal {
    public static final String KEY = "vm2_beta";
    public static final int MAX = 9;
    private static final String TAG = "PalaceGridItemVM2Beta";
    private final List<Drawable> drawables;
    private int mCount;
    private final int mMax;

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public PalaceGridItemVM2Beta(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
        this.drawables = new ArrayList();
        this.mMax = Math.min(9, VM2AppApi.f56023d.f().size());
    }

    private void setImageViews() {
    }

    @Override // net.easyconn.carman.mirror.PalaceGridItemLocal, net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        List listG = VM2AppApi.f56023d.g();
        L.d(TAG, "list: " + listG.size() + ", mMax: " + this.mMax);
        for (int i7 = 0; i7 < this.mMax; i7++) {
            WhiteAndBlackAppListResponse.AppListBean appListBean = (WhiteAndBlackAppListResponse.AppListBean) listG.get(i7);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new BitmapDrawable(getContext().getResources(), AppIconCacheContainer.getInstance().getLocalAppIconWithBitmap(getContext(), appListBean.getPackageName(), true, appListBean.getIconPath())), ContextCompat.getDrawable(getContext(), R.drawable.theme_ivi_home_ic_beta_subscript)});
            layerDrawable.setLayerSize(1, 10, 10);
            layerDrawable.setLayerGravity(1, 85);
            this.drawables.add(layerDrawable);
        }
    }

    @Override // net.easyconn.carman.mirror.PalaceGridItemLocal, net.easyconn.custom.home.palace_grid.PalaceGridItem
    public boolean performClick() {
        L.d(TAG, "performClick");
        net.easyconn.carman.common.base.mirror.h.f().E(new v3.y0(), 1);
        return false;
    }
}
