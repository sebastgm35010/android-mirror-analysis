package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.carbit.map.sdk.business.NavigationPresenter;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.bridge.MapBoxNaviBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.ec.EcBaseActivity;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.LocationPermissionCallback;
import net.easyconn.carman.utils.LocationPermissionManager;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class PalaceGridItemGoogleMap extends PalaceGridItemLocal {
    public static final String KEY_GOOGLE_MAP = "googleMap";
    private static final String TAG = "PalaceGridItemGoogleMap";
    private static Context mContext;

    class a extends i2.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f55643a;

        a(Context context) {
            this.f55643a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(Context context) {
            PalaceGridItemGoogleMap.showGoogleMapLayer(context);
            if (MapBoxNaviBridge.getInstance().enableMapBox()) {
                NavigationPresenter.INSTANCE.stopNavi(true);
            }
        }

        @Override // i2.h
        public void onEnterClick() {
            super.onCancelClick();
            final Context context = this.f55643a;
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.mirror.h1
                @Override // java.lang.Runnable
                public final void run() {
                    PalaceGridItemGoogleMap.a.b(context);
                }
            }, 150L);
        }
    }

    public PalaceGridItemGoogleMap(@NonNull Context context, @NonNull net.easyconn.custom.home.palace_grid.g gVar) {
        super(context, gVar);
    }

    public static boolean isShowGoogleMaps() {
        if (!GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            return false;
        }
        if (Config.isSdk()) {
            return m2.e.h().F();
        }
        if (SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "SP_SUPPORT_GOOGLE_MAP", false)) {
            return true;
        }
        if (!HttpConstants.getLanguageSuffix(net.easyconn.carman.common.base.x.a()).equals("ja") && ChannelUtil.isLinked(net.easyconn.carman.common.base.x.a())) {
            return !net.easyconn.carman.sdk_communication.b0.f0();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showGoogleMapLayer$0(Context context) {
        if (!f3.b.j().n()) {
            if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof e) {
                return;
            }
            net.easyconn.carman.i1.onAction(NewMotion.GOOGLE_CARD_CLICK.value, "");
            net.easyconn.carman.common.base.mirror.h.f().A(new e());
            return;
        }
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(context).m();
        if (((b0VarM.n() && b0VarM.k0()) || q2.h0.F().M0()) && (context instanceof EcBaseActivity) && f3.b.j().n()) {
            if (!f3.b.f47492o) {
                net.easyconn.carman.common.base.mirror.y.f(net.easyconn.carman.common.base.x.a());
            }
            ((EcBaseActivity) context).e1();
        } else {
            if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof g) {
                return;
            }
            net.easyconn.carman.common.base.mirror.h.f().A(new g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showGoogleMapLayer$1(Runnable runnable, boolean z6, boolean z7) {
        if (z6 && z7) {
            h3.d.b().d();
            h3.d.b().e();
        }
        runnable.run();
    }

    public static void onCardClick(Context context) {
        if (Config.isSdk() && !m2.e.h().H()) {
            toGoogleMapsLayer(context);
            return;
        }
        if (!Accounts.isLogin(context)) {
            v4.i.N(context, 5);
        } else if (y3.b.f()) {
            toGoogleMapsLayer(context);
        } else {
            net.easyconn.carman.i1.onAction(NewMotion.GOOGLE_MAP_CLICK.value, "");
            v4.i.G("googlemap");
        }
        y3.b.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showGoogleMapLayer(final Context context) {
        final Runnable runnable = new Runnable() { // from class: net.easyconn.carman.mirror.f1
            @Override // java.lang.Runnable
            public final void run() {
                PalaceGridItemGoogleMap.lambda$showGoogleMapLayer$0(context);
            }
        };
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO != null) {
            LocationPermissionManager.INSTANCE.requestLocationPermissionByMapCard(activityO, new LocationPermissionCallback() { // from class: net.easyconn.carman.mirror.g1
                @Override // net.easyconn.carman.utils.LocationPermissionCallback
                public final void onRequestPermissionResult(boolean z6, boolean z7) {
                    PalaceGridItemGoogleMap.lambda$showGoogleMapLayer$1(runnable, z6, z7);
                }
            });
        } else {
            runnable.run();
        }
    }

    private static void showMap(Context context) {
        if (MapHelper.isGoogleMap() || m2.e.h().m() != net.easyconn.carman.common.base.h1.VIRTUAL_MAP.f()) {
            showGoogleMapLayer(context);
            return;
        }
        if (!MirrorPalaceGridView.d0()) {
            showGoogleMapLayer(context);
            return;
        }
        MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardDialog.class);
        if (mirrorStandardDialog != null) {
            mirrorStandardDialog.setCancelText(R.string.auto_dialog_cancel);
            mirrorStandardDialog.setEnterText(R.string.auto_dialog_ok);
            mirrorStandardDialog.setTitle((String) null);
            mirrorStandardDialog.setContent(R.string.change_google_map);
            mirrorStandardDialog.setActionListener(new a(context));
            mirrorStandardDialog.show();
        }
    }

    public static void toGoogleMapsLayer(Context context) {
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            showMap(context);
        }
    }

    @Override // net.easyconn.carman.mirror.PalaceGridItemLocal, net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onCreate() {
        super.onCreate();
    }

    @Override // net.easyconn.carman.mirror.PalaceGridItemLocal, net.easyconn.carman.mirror.PalaceGridThemeItem, net.easyconn.custom.home.palace_grid.PalaceGridItem, net.easyconn.custom.home.palace_grid.j
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // net.easyconn.carman.mirror.PalaceGridItemLocal, net.easyconn.custom.home.palace_grid.PalaceGridItem
    public boolean performClick() {
        super.performClick();
        onCardClick(getContext());
        return false;
    }
}
