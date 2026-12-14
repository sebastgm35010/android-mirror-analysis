package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.RedDotManager;
import net.easyconn.carman.utils.RedDotStorage;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemLocal extends PalaceGridThemeItem {
    public static final String KEY_BROWSE = "browse";
    public static final String KEY_LOCAL_MUSIC = "localMusic";
    public static final String KEY_PHONE = "phone";
    public static final String KEY_PHONE_MIRROR_MANAGER = "phoneMirrorManager";
    public static final String KEY_SETTING = "setting";
    public static final String KEY_THIRD_APP = "thirdApp";
    private static final String TAG = "PalaceGridItemLocal";

    @Nullable
    private RedDotManager.OnRedDotVisibilityListener mRedDotVisibilityListener;

    class a implements RedDotManager.OnRedDotVisibilityListener {
        a() {
        }

        @Override // net.easyconn.carman.utils.RedDotManager.OnRedDotVisibilityListener
        public void onCheckVisibility(RedDotStorage redDotStorage) {
            if (redDotStorage.showBrowse()) {
                PalaceGridItemLocal.this.setNewSubscript(R.drawable.theme_ivi_home_ic_new_subscript);
            } else {
                PalaceGridItemLocal.this.setNewSubscript((Drawable) null);
                RedDotManager.getInstance().removeOnRedDotVisibilityListener(this);
            }
        }
    }

    class b implements RedDotManager.OnRedDotVisibilityListener {
        b() {
        }

        @Override // net.easyconn.carman.utils.RedDotManager.OnRedDotVisibilityListener
        public void onCheckVisibility(RedDotStorage redDotStorage) {
            if (redDotStorage.showTwinSpace()) {
                PalaceGridItemLocal.this.setHintPoint((Drawable) null);
            } else {
                PalaceGridItemLocal.this.setHintPoint((Drawable) null);
                RedDotManager.getInstance().removeOnRedDotVisibilityListener(this);
            }
        }
    }

    class c implements RedDotManager.OnRedDotVisibilityListener {
        c() {
        }

        @Override // net.easyconn.carman.utils.RedDotManager.OnRedDotVisibilityListener
        public void onCheckVisibility(RedDotStorage redDotStorage) {
            if (redDotStorage.showGoogleMap()) {
                PalaceGridItemLocal.this.setNewSubscript(R.drawable.theme_ivi_home_ic_new_subscript);
            } else {
                PalaceGridItemLocal.this.setNewSubscript((Drawable) null);
                RedDotManager.getInstance().removeOnRedDotVisibilityListener(this);
            }
        }
    }

    public PalaceGridItemLocal(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    private void checkAddRedDotListener() {
        if (KEY_BROWSE.equals(this.palaceGrid.f58536a)) {
            Object objA = this.palaceGrid.a();
            boolean zBooleanValue = objA instanceof Boolean ? ((Boolean) objA).booleanValue() : false;
            if (RedDotManager.getStorage().showBrowse() && zBooleanValue) {
                this.mRedDotVisibilityListener = new a();
                RedDotManager.getInstance().addOnRedDotVisibilityListener(this.mRedDotVisibilityListener);
                return;
            }
            return;
        }
        if (KEY_SETTING.equals(this.palaceGrid.f58536a)) {
            if (!(getContext() instanceof Activity) && RedDotManager.getStorage().showTwinSpace() && net.easyconn.carman.sdk_communication.b0.f0()) {
                this.mRedDotVisibilityListener = new b();
                RedDotManager.getInstance().addOnRedDotVisibilityListener(this.mRedDotVisibilityListener);
                return;
            }
            return;
        }
        if (PalaceGridItemGoogleMap.KEY_GOOGLE_MAP.equals(this.palaceGrid.f58536a)) {
            if (RedDotManager.getStorage().showGoogleMap() && PalaceGridItemGoogleMap.isShowGoogleMaps()) {
                this.mRedDotVisibilityListener = new c();
                RedDotManager.getInstance().addOnRedDotVisibilityListener(this.mRedDotVisibilityListener);
            }
            if (isOverSeaAfterMarket() && PalaceGridItemGoogleMap.isShowGoogleMaps() && !Config.isSdk()) {
                setSubscript(R.drawable.theme_ivi_home_ic_vip_subscript);
            }
        }
    }

    private void checkRemoveRedDotListener() {
        if (this.mRedDotVisibilityListener != null) {
            RedDotManager.getInstance().removeOnRedDotVisibilityListener(this.mRedDotVisibilityListener);
        }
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
        checkAddRedDotListener();
        setIconClickListener(new net.easyconn.custom.home.palace_grid.b() { // from class: net.easyconn.carman.mirror.i1
            @Override // net.easyconn.custom.home.palace_grid.b
            public final boolean a() {
                return this.f55908a.lambda$onCreate$0();
            }
        });
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
        checkRemoveRedDotListener();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // net.easyconn.custom.home.palace_grid.PalaceGridItem
    public boolean performClick() {
        L.d(TAG, "performClick: palaceGrid.key = " + this.palaceGrid.f58536a);
        String str = this.palaceGrid.f58536a;
        str.hashCode();
        switch (str) {
            case "browse":
                net.easyconn.carman.i1.onAction(NewMotion.BROWSE_CARD_CLICK.value, "");
                net.easyconn.carman.common.base.mirror.h.f().A(new v3.c());
                RedDotManager.getStorage().dismissBrowse();
                return false;
            case "phone":
                MirrorPhoneCard.performIconClick(getContext());
                return false;
            case "thirdApp":
                MirrorManagerAppCard.topClick();
                return false;
            case "localMusic":
                MirrorLocalMusicCard.performIconClick(getContext());
                return false;
            case "googleMap":
                RedDotManager.getStorage().dismissGoogleMap();
                return false;
            case "phoneMirrorManager":
                net.easyconn.carman.common.base.mirror.h.f().a(new v3.n());
                return false;
            case "setting":
                MirrorSettingCard.performIconClick(getContext());
                return false;
            default:
                return false;
        }
    }
}
