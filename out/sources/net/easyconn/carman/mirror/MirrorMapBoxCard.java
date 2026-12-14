package net.easyconn.carman.mirror;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.carbit.map.sdk.CarbitMapSDK;
import com.google.android.material.imageview.ShapeableImageView;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.httpapi.HttpPsnActivateFunctionApi;
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.common.httpapi.response.OrderListResponse;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.common.view.IMirrorCard;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocationPermissionCallback;
import net.easyconn.carman.utils.LocationPermissionManager;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.MapboxUtils;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorMapBoxCard extends IMirrorCard {
    private d onMapClickListener;
    public int startType;
    private ShapeableImageView vIcon;
    private TextView vTitle;
    private ImageView vVipIcon;

    class a implements net.easyconn.carman.common.g {

        /* JADX INFO: renamed from: net.easyconn.carman.mirror.MirrorMapBoxCard$a$a, reason: collision with other inner class name */
        class RunnableC0287a implements Runnable {
            RunnableC0287a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MirrorMapBoxCard.this.onLoadMapApp();
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MirrorMapBoxCard.this.onLoadMapApp();
            }
        }

        a() {
        }

        @Override // net.easyconn.carman.common.g
        public void a(int i7, String str) {
            if (q2.h0.F().E() != null) {
                q2.h0.F().E().g().a(i7, str);
            }
        }

        @Override // net.easyconn.carman.common.g
        public void b(OrderListResponse orderListResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void c(GetDeviceFunctionResponse getDeviceFunctionResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void d(AcquireRightResponse acquireRightResponse, String str) {
        }

        @Override // net.easyconn.carman.common.g
        public void f(AcquireRightResponse acquireRightResponse, String str) {
            if (q2.h0.F().E() != null) {
                q2.h0.F().E().g().f(acquireRightResponse, str);
            }
            net.easyconn.carman.j.p(new b());
        }

        @Override // net.easyconn.carman.common.g
        public void onError(int i7, String str) {
            if (i7 == 0) {
                net.easyconn.carman.j.p(new RunnableC0287a());
            }
            if (q2.h0.F().E() != null) {
                q2.h0.F().E().g().onError(i7, str);
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ net.easyconn.carman.common.g f55619b;

        b(net.easyconn.carman.common.g gVar) {
            this.f55619b = gVar;
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (Config.isSdk() && m2.e.b().f()) {
                if (!SpUtil.contains(net.easyconn.carman.common.base.x.a(), "token_psn")) {
                    if (q2.h0.F().E() != null) {
                        q2.h0.F().E().g().onError(101811, "Please bind the vehicle");
                        return;
                    }
                    return;
                } else {
                    if (SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), MirrorMapBoxCard.getMapType(0), true)) {
                        new HttpPsnActivateFunctionApi(this.f55619b).activateFunction(new String[]{MirrorMapBoxCard.getMapType(0)});
                        return;
                    }
                    q2.h0.F().o(new String[]{MirrorMapBoxCard.getMapType(0)});
                }
            }
            MirrorMapBoxCard.this.onLoadMapApp();
        }
    }

    class c extends i2.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f55621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f55622b;

        c(Context context, int i7) {
            this.f55621a = context;
            this.f55622b = i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(Context context, int i7) {
            MirrorMapBoxCard.showMapLayer(context, i7);
            if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
                f3.b.j().E();
            }
        }

        @Override // i2.h
        public void onEnterClick() {
            super.onCancelClick();
            final Context context = this.f55621a;
            final int i7 = this.f55622b;
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.mirror.c0
                @Override // java.lang.Runnable
                public final void run() {
                    MirrorMapBoxCard.c.b(context, i7);
                }
            }, 200L);
        }
    }

    public interface d {
        void a(int i7);
    }

    public MirrorMapBoxCard(@NonNull Context context, int i7) {
        super(context);
        this.startType = i7;
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getMapType(int i7) {
        if (i7 == 0) {
            return m5.b.MAPBOX_MAP.value;
        }
        if (i7 == 1) {
            return m5.b.MAPBOX_TRACK.value;
        }
        if (i7 != 2) {
            return null;
        }
        return m5.b.MAPBOX_GROUP.value;
    }

    private void initView() {
        a aVar = new a();
        int i7 = this.startType;
        if (i7 == 1) {
            this.vIcon.setImageResource(R.drawable.theme_ivi_cardhome_ic_mapbox_track);
            this.vTitle.setText(net.easyconn.carman.common.R.string.title_mapbox_track);
        } else if (i7 != 2) {
            this.vIcon.setImageResource(R.drawable.theme_ivi_cardhome_ic_mapbox);
            this.vTitle.setText(net.easyconn.carman.common.R.string.title_navi);
        } else {
            this.vIcon.setImageResource(R.drawable.theme_ivi_cardhome_ic_mapbox_group);
            this.vTitle.setText(net.easyconn.carman.common.R.string.title_mapbox_group);
        }
        this.vIcon.setOnClickListener(new b(aVar));
        refreshVipIcon();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showMapLayer$0(Context context, int i7) {
        if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof l0) {
            return;
        }
        MapboxUtils.initToken(context);
        net.easyconn.carman.common.base.mirror.h.f().A(new l0(i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoadMapApp() {
        d dVar = this.onMapClickListener;
        if (dVar != null) {
            dVar.a(this.startType);
            return;
        }
        performCardClick(getContext(), this.startType);
        if (this.vVipIcon.getVisibility() == 0) {
            net.easyconn.carman.i1.onAction(NewMotion.MAPBOX_CARD_CLICK.value, "vip_visible");
        } else {
            net.easyconn.carman.i1.onAction(NewMotion.MAPBOX_CARD_CLICK.value, "vip_invisible");
        }
    }

    public static void performCardClick(Context context) {
        performCardClick(context, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showMapLayer(final Context context, final int i7) {
        if (i7 == 1 && CarbitMapSDK.INSTANCE.isNavigation()) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.please_stop_navigation_tips);
            return;
        }
        final Runnable runnable = new Runnable() { // from class: net.easyconn.carman.mirror.a0
            @Override // java.lang.Runnable
            public final void run() {
                MirrorMapBoxCard.lambda$showMapLayer$0(context, i7);
            }
        };
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof FragmentActivity) {
            LocationPermissionManager.INSTANCE.requestLocationPermissionByMapCard((FragmentActivity) activityO, new LocationPermissionCallback() { // from class: net.easyconn.carman.mirror.b0
                @Override // net.easyconn.carman.utils.LocationPermissionCallback
                public final void onRequestPermissionResult(boolean z6, boolean z7) {
                    runnable.run();
                }
            });
        } else {
            runnable.run();
        }
    }

    public static void toMapLayer(Context context, int i7) {
        if (!GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            showMapLayer(context, i7);
            return;
        }
        if (!MapHelper.isGoogleMap() || m2.e.h().m() != net.easyconn.carman.common.base.h1.VIRTUAL_MAP.f() || !PalaceGridItemGoogleMap.isShowGoogleMaps()) {
            showMapLayer(context, i7);
            return;
        }
        MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardDialog.class);
        if (mirrorStandardDialog != null) {
            mirrorStandardDialog.setCancelText(net.easyconn.carman.common.R.string.auto_dialog_cancel);
            mirrorStandardDialog.setEnterText(net.easyconn.carman.common.R.string.auto_dialog_ok);
            mirrorStandardDialog.setTitle((String) null);
            mirrorStandardDialog.setContent(net.easyconn.carman.common.R.string.change_mapbox_map);
            mirrorStandardDialog.setActionListener(new c(context, i7));
            mirrorStandardDialog.show();
        }
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public i2.c getCardType() {
        return i2.c.MAPBOX;
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    @SuppressLint({"RestrictedApi"})
    public void onCreate() {
        super.onCreate();
        if (OrientationManager.get().isLand(getContext())) {
            View.inflate(getContext(), net.easyconn.carman.ec.R.layout.mirror_full_fill_card_land, this);
        } else {
            View.inflate(getContext(), net.easyconn.carman.ec.R.layout.mirror_full_fill_card_port, this);
        }
        this.vVipIcon = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_vip);
        this.vIcon = (ShapeableImageView) findViewById(net.easyconn.carman.ec.R.id.iv_icon);
        this.vTitle = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_title);
    }

    @Override // net.easyconn.carman.common.view.IMirrorCard
    public void onDestroy() {
        super.onDestroy();
    }

    public void refreshVipIcon() {
        if (Config.isSdk()) {
            this.vVipIcon.setVisibility(8);
        } else {
            this.vVipIcon.setVisibility(net.easyconn.carman.sdk_communication.b0.f0() ? 8 : 0);
        }
        L.d("MirrorMapBoxCard", "isFactoryInstall: " + net.easyconn.carman.sdk_communication.b0.f0());
    }

    public void setOnMapClickListener(d dVar) {
        this.onMapClickListener = dVar;
    }

    public static void performCardClick(Context context, int i7) {
        if (Config.isSdk() && !m2.e.h().H()) {
            toMapLayer(context, i7);
            return;
        }
        if (!Accounts.isLogin(context)) {
            v4.i.N(context, 1);
        } else if (y3.b.f()) {
            toMapLayer(context, i7);
        } else {
            v4.i.G("mapbox");
        }
        y3.b.j();
        IMirrorCard.uploadStats(context, "MAP-BOX");
    }
}
