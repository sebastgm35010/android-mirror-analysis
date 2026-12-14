package net.easyconn.carman.mirror;

import android.content.Context;
import androidx.annotation.NonNull;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemFloatingMirror extends PalaceGridThemeItem {
    public static String KEY_FLOATING_MIRROR = "key_floating_mirror";
    private static final String TAG = "PalaceGridItemFloatingMirror";

    public PalaceGridItemFloatingMirror(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$0() {
        L.d(TAG, "openFloatingMirror");
        if (!clickEnable()) {
            return true;
        }
        OpenMirrorAppBridge.getImpl().openFloatMirror(this.pageContext);
        net.easyconn.carman.i1.onAction(h2.a.HOME_CARD_CLICK, "镜像");
        return true;
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        setIconClickListener(new net.easyconn.custom.home.palace_grid.b() { // from class: net.easyconn.carman.mirror.e1
            @Override // net.easyconn.custom.home.palace_grid.b
            public final boolean a() {
                return this.f55880a.lambda$onCreate$0();
            }
        });
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
    }
}
