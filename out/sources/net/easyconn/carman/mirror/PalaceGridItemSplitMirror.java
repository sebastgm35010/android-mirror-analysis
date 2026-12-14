package net.easyconn.carman.mirror;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.SPUtils;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.RedDotManager;
import net.easyconn.carman.utils.RedDotStorage;
import net.easyconn.custom.home.palace_grid.PalaceGridItem;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemSplitMirror extends PalaceGridThemeItem {
    public static String KEY_SPLIT_MIRROR = "spiltMirror";
    private static final String TAG = "PalaceGridItemSplitMirror";

    @Nullable
    private RedDotManager.OnRedDotVisibilityListener mRedDotVisibilityListener;

    class a extends MirrorStandardDialog.d {
        a() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onCancelClick() {
            SPUtils.getInstance().put("sp_show_drive_warning_mirror", 0);
            super.onCancelClick();
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onEnterClick() {
            super.onEnterClick();
            SPUtils.getInstance().put("sp_show_drive_warning_mirror", 2);
            OpenMirrorAppBridge.getImpl().openMirror(((PalaceGridItem) PalaceGridItemSplitMirror.this).pageContext);
            RedDotManager.getStorage().dismissMirror();
            net.easyconn.carman.i1.onAction(h2.a.HOME_CARD_CLICK, "镜像");
        }
    }

    class b implements RedDotManager.OnRedDotVisibilityListener {
        b() {
        }

        @Override // net.easyconn.carman.utils.RedDotManager.OnRedDotVisibilityListener
        public void onCheckVisibility(RedDotStorage redDotStorage) {
            if (net.easyconn.carman.common.base.z1.A().p() && redDotStorage.showMirror()) {
                PalaceGridItemSplitMirror.this.setNewSubscript(R.drawable.theme_ivi_home_ic_new_subscript);
            } else {
                PalaceGridItemSplitMirror.this.setNewSubscript((Drawable) null);
                RedDotManager.getInstance().removeOnRedDotVisibilityListener(this);
            }
        }
    }

    public PalaceGridItemSplitMirror(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    private void checkAddRedDotListener() {
        if (RedDotManager.getStorage().showMirror()) {
            this.mRedDotVisibilityListener = new b();
            RedDotManager.getInstance().addOnRedDotVisibilityListener(this.mRedDotVisibilityListener);
        }
    }

    private void checkRemoveRedDotListener() {
        if (this.mRedDotVisibilityListener != null) {
            RedDotManager.getInstance().removeOnRedDotVisibilityListener(this.mRedDotVisibilityListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$0() {
        L.d(TAG, "performClick: palaceGrid.key = " + this.palaceGrid.f58536a);
        if (!clickEnable()) {
            return false;
        }
        performClick();
        return false;
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        checkAddRedDotListener();
        setIconClickListener(new net.easyconn.custom.home.palace_grid.b() { // from class: net.easyconn.carman.mirror.l1
            @Override // net.easyconn.custom.home.palace_grid.b
            public final boolean a() {
                return this.f55939a.lambda$onCreate$0();
            }
        });
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
        checkRemoveRedDotListener();
    }

    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem
    public boolean performClick() {
        L.d(TAG, "openMirror");
        int i7 = SPUtils.getInstance().getInt("sp_show_drive_warning_mirror", 0);
        if (DrivingModeUtils.isDrivingMOde(getContext()) && i7 == 0 && !net.easyconn.carman.common.base.z1.A().p()) {
            SPUtils.getInstance().put("sp_show_drive_warning_mirror", 1);
            MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.a(MirrorStandardDialog.class);
            if (mirrorStandardDialog != null) {
                mirrorStandardDialog.setContent(net.easyconn.carman.common.R.string.drive_shade_tips2);
                mirrorStandardDialog.setEnterText(net.easyconn.carman.common.R.string.dialog_button_agree);
                mirrorStandardDialog.setCanceledOnTouchOutside(false);
                mirrorStandardDialog.setActionListener(new a());
                mirrorStandardDialog.show();
            }
        } else if (i7 != 1) {
            OpenMirrorAppBridge.getImpl().openMirror(this.pageContext);
            RedDotManager.getStorage().dismissMirror();
            net.easyconn.carman.i1.onAction(h2.a.HOME_CARD_CLICK, "镜像");
        }
        return false;
    }
}
