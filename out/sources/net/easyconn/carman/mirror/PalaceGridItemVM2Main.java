package net.easyconn.carman.mirror;

import android.content.Context;
import androidx.annotation.NonNull;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemVM2Main extends PalaceGridVIPItem {
    public static final String KEY_TWIN_SPACE = "vm2_main";
    private static final String TAG = "PalaceGridItemVM2Main";

    public PalaceGridItemVM2Main(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    private void toVM2LauncherLayer() {
        L.d(TAG, "toVM2LauncherLayer");
        v3.m0.L(null);
    }

    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem
    public boolean performClick() {
        L.d(TAG, "performClick");
        toVM2LauncherLayer();
        return false;
    }
}
