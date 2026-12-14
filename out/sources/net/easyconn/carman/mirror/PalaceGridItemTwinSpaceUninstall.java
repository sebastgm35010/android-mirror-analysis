package net.easyconn.carman.mirror;

import android.content.Context;
import androidx.annotation.NonNull;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemTwinSpaceUninstall extends PalaceGridThemeItem {
    public static final String KEY_TWIN_SPACE = "twinSpace_uninstall";
    private static final String TAG = "PalaceGridItemTwinSpaceUninstall";

    public PalaceGridItemTwinSpaceUninstall(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$0() {
        if (!clickEnable()) {
            return true;
        }
        performClick();
        return true;
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        setIconClickListener(new net.easyconn.custom.home.palace_grid.b() { // from class: net.easyconn.carman.mirror.u1
            @Override // net.easyconn.custom.home.palace_grid.b
            public final boolean a() {
                return this.f56013a.lambda$onCreate$0();
            }
        });
    }

    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem
    public boolean performClick() {
        L.d(TAG, "performClick");
        net.easyconn.carman.common.base.z1.A().d();
        net.easyconn.carman.common.base.mirror.h.f().a(new v3.s());
        MirrorVMCard.showVmBackGroundLayer();
        return false;
    }
}
