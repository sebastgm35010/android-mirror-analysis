package net.easyconn.carman.mirror;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.mapbox.search.result.SearchAddress;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemCarDesktop extends PalaceGridThemeItem {
    public static final String KEY_CAR_DESKTOP = "carDesktop";
    public static final int MESSAGE_REFRESH_ICON = 10962;
    private static final String TAG = "PalaceGridItemCarDesktop";

    public PalaceGridItemCarDesktop(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    private void exitEasyconn(boolean z6) {
        j4.i0 i0Var = new j4.i0(getContext());
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
        b0VarM.e(i0Var);
        if (z6) {
            b0VarM.e(new j4.f0(getContext()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadBitmap$1(String str, int i7, boolean z6) {
        try {
            Bitmap bitmap = Glide.with(net.easyconn.carman.common.base.x.a()).asBitmap().load(str).apply((BaseRequestOptions<?>) new RequestOptions().diskCacheStrategy(DiskCacheStrategy.ALL).override(i7, i7)).submit().get(5L, TimeUnit.SECONDS);
            if (bitmap != null) {
                setLogoIcon(bitmap, z6);
            } else {
                setDefaultIcon();
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
            setDefaultIcon();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$0() {
        if (!clickEnable()) {
            return true;
        }
        exitEasyconn(false);
        net.easyconn.carman.i1.onAction(h2.a.HOME_CARD_CLICK, "退出亿连");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDefaultIcon$2() {
        setIconBackgroundColor(0);
        Drawable drawable = AppCompatResources.getDrawable(getContext(), R.drawable.theme_ivi_home_ic_central);
        if (drawable != null) {
            setIcon(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLogoIcon$3(boolean z6, Bitmap bitmap) {
        setIconBackgroundColor(z6 ? -1 : 0);
        setIcon(bitmap);
    }

    private void loadBitmap(@NonNull final String str, final boolean z6) {
        final int iDp2PixelSize = DimenUtil.dp2PixelSize(getContext(), 200.0f);
        net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.mirror.d1
            @Override // java.lang.Runnable
            public final void run() {
                this.f55867b.lambda$loadBitmap$1(str, iDp2PixelSize, z6);
            }
        });
    }

    private void refreshIcon() {
        String desktopIconText = OverSeaHelper.getDesktopIconText(getContext());
        String desktopIconUrl = OverSeaHelper.getDesktopIconUrl(getContext());
        L.d(TAG, "refreshIcon: " + desktopIconText + SearchAddress.SEPARATOR + desktopIconUrl);
        if (TextUtils.isEmpty(desktopIconUrl)) {
            setDefaultIcon();
        } else {
            loadBitmap(desktopIconUrl, false);
        }
        if (TextUtils.isEmpty(desktopIconText)) {
            setTitle(net.easyconn.carman.common.R.string.car_system);
        } else {
            setTitle(desktopIconText);
        }
    }

    private void setDefaultIcon() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.c1
            @Override // java.lang.Runnable
            public final void run() {
                this.f55854b.lambda$setDefaultIcon$2();
            }
        });
    }

    private void setLogoIcon(@NonNull final Bitmap bitmap, final boolean z6) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.b1
            @Override // java.lang.Runnable
            public final void run() {
                this.f55845b.lambda$setLogoIcon$3(z6, bitmap);
            }
        });
    }

    @Override // net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
        refreshIcon();
        setIconClickListener(new net.easyconn.custom.home.palace_grid.b() { // from class: net.easyconn.carman.mirror.a1
            @Override // net.easyconn.custom.home.palace_grid.b
            public final boolean a() {
                return this.f55836a.lambda$onCreate$0();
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
        if (message.what != 10962) {
            return;
        }
        refreshIcon();
    }
}
