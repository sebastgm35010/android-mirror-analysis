package net.easyconn.carman.utils;

import android.app.Application;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.carbit.map.sdk.business.NavigationPresenter;
import com.carbit.map.sdk.listen.OnStartNavigation;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.dialog.CommonDialog;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.fragment.MapboxFragment;

/* JADX INFO: loaded from: classes8.dex */
public class MapboxUtils {
    private static final String TAG = "MapboxUtils";

    @Nullable
    private static CommonDialog mSpliteConfirmDialog;

    @Nullable
    private static Display getDisplay(Context context, Surface surface) {
        net.easyconn.carman.sdk.a aVarG;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null || (aVarG = f4.a.h().g()) == null) {
            return null;
        }
        return displayManager.createVirtualDisplay("third-display", aVarG.c(), aVarG.b(), aVarG.a(), surface, 2).getDisplay();
    }

    @NonNull
    public static Fragment getMapboxFragment() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        L.d(TAG, "get fragment show mapbox presentation");
        initToken(applicationA);
        showMapboxPresentation(applicationA);
        return new MapboxFragment();
    }

    public static void initToken(Context context) {
    }

    public static void setOnStartNavigationListener() {
        NavigationPresenter.INSTANCE.setOnStartNavigationListener(new OnStartNavigation() { // from class: net.easyconn.carman.utils.MapboxUtils.1
            @Override // com.carbit.map.sdk.listen.OnStartNavigation
            public void startNavigation() {
                L.d(MapboxUtils.TAG, "start navigation");
                net.easyconn.carman.i1.onAction(NewMotion.MAPBOX_NAVIGATION_START.value, "");
                if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
                    f3.b.j().E();
                }
            }

            @Override // com.carbit.map.sdk.listen.OnStartNavigation
            public void stopNavigation() {
            }
        });
    }

    public static void showMapboxPresentation(Context context) {
        if (!net.easyconn.carman.common.base.o0.I()) {
            L.d(TAG, "app is not mirroring, not to show presentation");
            return;
        }
        f4.a aVarH = f4.a.h();
        if (aVarH.q()) {
            L.d(TAG, "third app already show");
            return;
        }
        aVarH.k();
        final Display display = getDisplay(context, aVarH.i());
        if (display == null) {
            return;
        }
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.utils.n0
            @Override // java.lang.Runnable
            public final void run() {
                MapboxUtils.showMapboxPresentationInUiThread(display);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showMapboxPresentationInUiThread(@NonNull Display display) {
        if (net.easyconn.carman.b.n().o() instanceof BaseActivity) {
            return;
        }
        L.d(TAG, "activity is null");
    }

    public static void showSplitScreenConfirmDialog(final Context context) {
        CommonDialog commonDialog = mSpliteConfirmDialog;
        if (commonDialog == null || !commonDialog.isShowing()) {
            CommonDialog commonDialog2 = (CommonDialog) net.easyconn.carman.common.dialog.c.a(CommonDialog.class);
            mSpliteConfirmDialog = commonDialog2;
            if (commonDialog2 != null) {
                commonDialog2.setContent(context.getString(net.easyconn.carman.common.R.string.attemp_split_screen), null);
                mSpliteConfirmDialog.setButton(context.getString(net.easyconn.carman.common.R.string.ec_usb_cancel), context.getString(net.easyconn.carman.common.R.string.button_confirm));
                mSpliteConfirmDialog.setCancelable(true);
                mSpliteConfirmDialog.setCanceledOnTouchOutside(false);
                mSpliteConfirmDialog.setOnActionListener(new CommonDialog.d() { // from class: net.easyconn.carman.utils.MapboxUtils.2
                    @Override // net.easyconn.carman.common.dialog.CommonDialog.d
                    public /* bridge */ /* synthetic */ void onCancel() {
                        super.onCancel();
                    }

                    @Override // net.easyconn.carman.common.dialog.CommonDialog.d
                    public void onConfirm() {
                        L.d(MapboxUtils.TAG, "click confirm button show mapbox presentation");
                        MapboxUtils.initToken(context);
                        MapboxUtils.showMapboxPresentation(context);
                    }
                });
                mSpliteConfirmDialog.show();
            }
        }
    }
}
