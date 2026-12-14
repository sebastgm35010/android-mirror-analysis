package net.easyconn.carman.mirror;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.enums.ShowTrackMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.bridge.MapBoxNaviBridge;
import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.common.view.PalaceGridIndicatorView;
import net.easyconn.carman.mirror.vm.VM2AppApi;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.PalaceGridSizeUtil;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.custom.home.palace_grid.OnPageChangeAdapter;
import net.easyconn.custom.home.palace_grid.PalaceGridHolder;
import net.easyconn.custom.home.palace_grid.PalaceGridLayout;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorPalaceGridView extends ConstraintLayout implements x3.c.d, x3.e.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PalaceGridHolder f55624b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private List f55625f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private PalaceGridIndicatorView f55626g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private x3.c f55627h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private x3.e f55628i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final MirrorMapBoxCard.d f55629j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private MirrorMapBoxCard.d f55630k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final VM2Bridge.VmSwitchStatusCallback f55631l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final Handler f55632m0;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            L.d("MirrorPalaceGridView", "handleMessage()");
            if (message.what != 0) {
                return false;
            }
            for (int size = MirrorPalaceGridView.this.f55624b.getPalaceGridList().size() - 1; size >= 0; size--) {
                MirrorPalaceGridView.this.f55624b.removePalaceGrid(size);
            }
            MirrorPalaceGridView.this.F();
            return false;
        }
    }

    class b extends OnPageChangeAdapter {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i7) {
            MirrorPalaceGridView.this.f55626g0.onPageSelected(i7);
        }

        @Override // net.easyconn.custom.home.palace_grid.OnPageChangeAdapter, net.easyconn.custom.home.palace_grid.e
        public void onPageSelected(final int i7) {
            L.d("MirrorPalaceGridView", "onPageSelected() position:" + i7);
            if (MirrorPalaceGridView.this.f55626g0 != null) {
                MirrorPalaceGridView.this.f55626g0.postDelayed(new Runnable() { // from class: net.easyconn.carman.mirror.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56242b.b(i7);
                    }
                }, 50L);
            }
        }
    }

    public MirrorPalaceGridView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void B() {
        if (!MirrorManagerAppCard.isShowCard()) {
            L.d("MirrorPalaceGridView", "MirrorManagerAppCard.isShowCard() is false");
        } else if (g5.f.D().M()) {
            J();
        } else {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.s0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56005b.L();
                }
            });
        }
    }

    private String D(int i7) {
        return getContext().getString(i7);
    }

    private void E() {
        if ((getContext() instanceof Activity) || !net.easyconn.carman.sdk_communication.b0.f0() || m2.e.h().F()) {
            return;
        }
        boolean z6 = SpUtil.getBoolean(getContext(), "sp_auto_add_google_map", false);
        L.d("MirrorPalaceGridView", "handleGoogleMaps: " + z6);
        if (z6) {
            return;
        }
        SpUtil.put(getContext(), "sp_auto_add_google_map", Boolean.TRUE);
        try {
            PackageManager packageManager = getContext().getPackageManager();
            String string = packageManager.getApplicationLabel(packageManager.getApplicationInfo(MirrorGoogleCard.PACKAGE_NAME, 128)).toString();
            AppInfo appInfo = new AppInfo();
            appInfo.setName(string);
            appInfo.setPackage_name(MirrorGoogleCard.PACKAGE_NAME);
            boolean zIsForceLandscape = OverSeaHelper.isForceLandscape(getContext());
            L.d("MirrorPalaceGridView", "set google map land: " + zIsForceLandscape);
            appInfo.setIs_landscape_srceen(zIsForceLandscape ? 2 : 1);
            g5.f fVarD = g5.f.D();
            if (fVarD.B(MirrorGoogleCard.PACKAGE_NAME) == null) {
                fVarD.b(0, appInfo, new g5.f.h() { // from class: net.easyconn.carman.mirror.w0
                    @Override // g5.f.h
                    public final void a() {
                        L.d("MirrorPalaceGridView", "add default google map success");
                    }
                });
            }
        } catch (PackageManager.NameNotFoundException unused) {
            L.d("MirrorPalaceGridView", "google map not exit");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        ArrayList arrayList = new ArrayList();
        boolean z6 = getContext() instanceof Activity;
        boolean zU0 = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().U0();
        if (!z6 && net.easyconn.carman.sdk_communication.h0.k(getContext()).m().Q0()) {
            arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemCarDesktop.KEY_CAR_DESKTOP, D(R.string.car_system), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_central, PalaceGridItemCarDesktop.class));
        }
        if (!z6) {
            arrayList.add(net.easyconn.carman.common.base.z1.A().p() ? new net.easyconn.custom.home.palace_grid.g(PalaceGridItemSplitMirror.KEY_SPLIT_MIRROR, D(R.string.split_mirror_projection), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_img_overlay_mirror_off, PalaceGridItemSplitMirror.class) : new net.easyconn.custom.home.palace_grid.g(PalaceGridItemSplitMirror.KEY_SPLIT_MIRROR, D(R.string.phone_mirror_projection), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_phone_mirror, PalaceGridItemSplitMirror.class));
        }
        if (zU0 && !z6) {
            arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemFloatingMirror.KEY_FLOATING_MIRROR, D(R.string.phone_mirror_floating), net.easyconn.carman.ec.R.drawable.theme_ivi_home_ic_float_mirror, PalaceGridItemFloatingMirror.class));
        }
        if (!z6 && b0()) {
            net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(PalaceGridItemLocal.KEY_BROWSE, D(R.string.title_browse), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_web, PalaceGridItemLocal.class);
            gVar.c(Boolean.TRUE);
            arrayList.add(gVar);
        }
        if (g0() && !z6) {
            arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemVM2Main.KEY_TWIN_SPACE, D(R.string.title_vm_home), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_virhome, PalaceGridItemVM2Main.class));
        }
        boolean zT = q2.h0.F().T();
        if (PalaceGridItemGoogleMap.isShowGoogleMaps()) {
            arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemGoogleMap.KEY_GOOGLE_MAP, D(R.string.google_maps), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_google_map, PalaceGridItemGoogleMap.class));
        }
        if (d0()) {
            net.easyconn.custom.home.palace_grid.g gVar2 = new net.easyconn.custom.home.palace_grid.g("mapbox", D(R.string.title_navi), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_mapbox, PalaceGridItemMapbox.class);
            gVar2.c(new PalaceGridItemMapbox.b(0, zT ? this.f55629j0 : null));
            arrayList.add(gVar2);
        }
        if (d0() && CarbitMapSDK.INSTANCE.getShowTrackMode() == ShowTrackMode.ONLINE) {
            net.easyconn.custom.home.palace_grid.g gVar3 = new net.easyconn.custom.home.palace_grid.g(PalaceGridItemMapbox.KEY_MAPBOX_TRACK, D(R.string.title_mapbox_track), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_off_road, PalaceGridItemMapbox.class);
            gVar3.c(new PalaceGridItemMapbox.b(1, zT ? this.f55629j0 : null));
            arrayList.add(gVar3);
        }
        if (d0() && CarbitMapSDK.INSTANCE.getGroupEnable()) {
            net.easyconn.custom.home.palace_grid.g gVar4 = new net.easyconn.custom.home.palace_grid.g(PalaceGridItemMapbox.KEY_MAPBOX_GROUP, D(R.string.title_mapbox_group), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_team, PalaceGridItemMapbox.class);
            gVar4.c(new PalaceGridItemMapbox.b(2, zT ? this.f55629j0 : null));
            arrayList.add(gVar4);
        }
        if (f0(getContext())) {
            arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemSpotify.KEY_SPOTIFY, D(R.string.title_spotify), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_spotify, PalaceGridItemSpotify.class));
        }
        arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemLocal.KEY_PHONE, D(R.string.phonename), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_phone, PalaceGridItemLocal.class));
        if (c0()) {
            arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemLocal.KEY_LOCAL_MUSIC, D(R.string.local_music), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_local_music, PalaceGridItemLocal.class));
        }
        if (e0()) {
            arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemLocal.KEY_SETTING, D(R.string.title_setting), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_setting, PalaceGridItemLocal.class));
        }
        this.f55624b.addPalaceGridList(arrayList);
        K();
        B();
        VM2Bridge.getImpl().registerVmSwitchStatusCallback(this.f55631l0);
        L.d("MirrorPalaceGridView", "addPalaceGridList: isGoogleVip = " + PalaceGridItemGoogleMap.isShowGoogleMaps());
    }

    private void G() {
        PalaceGridIndicatorView palaceGridIndicatorView = (PalaceGridIndicatorView) findViewById(net.easyconn.carman.ec.R.id.indicator_view);
        this.f55626g0 = palaceGridIndicatorView;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.setOnSelectedIndexChanged(new PalaceGridIndicatorView.a() { // from class: net.easyconn.carman.mirror.v0
            });
        }
    }

    private void H() {
    }

    private void I() {
        this.f55625f0 = p2.a.c(getContext()).d();
        this.f55624b = ((PalaceGridLayout) findViewById(net.easyconn.carman.ec.R.id.view_pager)).getHolder();
        PalaceGridSizeUtil.PalaceItemSize homePalaceGridSize = PalaceGridSizeUtil.getHomePalaceGridSize(getContext());
        this.f55624b.setItemSize(homePalaceGridSize.palaceItemWidth, homePalaceGridSize.palaceItemHeight, homePalaceGridSize.palaceMinColSpace, homePalaceGridSize.palaceMinRowSpace);
        this.f55624b.setHorizontalMinPageOffset(0.01f);
        this.f55624b.setOnLayoutChangedListener(new net.easyconn.custom.home.palace_grid.d() { // from class: net.easyconn.carman.mirror.x0
            @Override // net.easyconn.custom.home.palace_grid.d
            public final void a(int i7, int i8) {
                this.f56240a.O(i7, i8);
            }
        });
        this.f55624b.setOnPageChangeListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        ArrayList arrayList = new ArrayList();
        List<net.easyconn.custom.home.palace_grid.g> appInfoPalaceGridList = getAppInfoPalaceGridList();
        if (appInfoPalaceGridList == null || appInfoPalaceGridList.size() <= 0) {
            L.w("MirrorPalaceGridView", "third app is empty");
        } else {
            arrayList.addAll(appInfoPalaceGridList);
            L.d("MirrorPalaceGridView", "addThirdAppCard(): " + arrayList.size());
        }
        arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemLocal.KEY_THIRD_APP, D(R.string.phone_app_manager), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_addapp, PalaceGridItemLocal.class));
        this.f55624b.addPalaceGridList(arrayList);
    }

    private void K() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.mirror.n0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55952b.P();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        g5.f.D().J(new g5.f.o() { // from class: net.easyconn.carman.mirror.t0
            @Override // g5.f.o
            public final void onRefreshThirdApp() {
                this.f56008b.J();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(int i7, int i8) {
        this.f55626g0.createIndicators(i7, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(final int i7, final int i8) {
        L.d("MirrorPalaceGridView", "onLayoutChanged() pageCount:" + i7 + " currentItem:" + i8);
        PalaceGridIndicatorView palaceGridIndicatorView = this.f55626g0;
        if (palaceGridIndicatorView != null) {
            palaceGridIndicatorView.post(new Runnable() { // from class: net.easyconn.carman.mirror.o0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55981b.N(i7, i8);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        if ((getContext() instanceof Activity) || !g0()) {
            return;
        }
        List<net.easyconn.custom.home.palace_grid.g> listD = p2.a.c(getContext()).d();
        this.f55625f0 = listD;
        this.f55624b.addPalaceGridList(listD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        L.d("MirrorPalaceGridView", "refreshSupportVmSwitch:");
        Y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(int i7) {
        MirrorMapBoxCard.d dVar = this.f55630k0;
        if (dVar != null) {
            dVar.a(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        SpUtil.put(getContext(), "KEY_GOOGLE_MAPS_TIPS_DIALOG", Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        net.easyconn.carman.google.map.dialog.a.b bVar = new net.easyconn.carman.google.map.dialog.a.b() { // from class: net.easyconn.carman.mirror.u0
            @Override // net.easyconn.carman.google.map.dialog.a.b
            public final void a() {
                this.f56012a.S();
            }
        };
        net.easyconn.carman.google.map.dialog.a aVar = new net.easyconn.carman.google.map.dialog.a();
        aVar.E(bVar);
        net.easyconn.carman.common.base.mirror.h.f().a(aVar);
    }

    public static boolean b0() {
        return m2.e.b().i();
    }

    private boolean c0() {
        if (Config.isSdk()) {
            return m2.e.h().G();
        }
        return true;
    }

    public static boolean d0() {
        if (MapBoxNaviBridge.getInstance().enableMapBox()) {
            return Config.isSdk() ? m2.e.h().I() : z2.m.c();
        }
        return false;
    }

    private boolean e0() {
        if (Config.isSdk()) {
            return getContext() instanceof Activity;
        }
        return true;
    }

    public static boolean f0(Context context) {
        return Config.isSdk() ? m2.e.h().O() : OverSeaHelper.isSpotifyOpen(context);
    }

    public static boolean g0() {
        return y3.c.b();
    }

    @Nullable
    private List<net.easyconn.custom.home.palace_grid.g> getAppInfoPalaceGridList() {
        List<AppInfo> listY = g5.f.D().y();
        if (listY == null || listY.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AppInfo appInfo : listY) {
            if (!"blank".equals(appInfo.getPackage_name())) {
                String package_name = appInfo.getPackage_name();
                net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(package_name + PalaceGridItemMirrorApp.KEY_MIRROR_APP, appInfo.getName(), PalaceGridItemMirrorApp.class);
                gVar.c(appInfo);
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    public void C() {
        Message messageObtain = Message.obtain();
        messageObtain.what = PalaceGridItemMirrorApp.MESSAGE_DRIVING_MODE;
        this.f55624b.sendMessage2AllItem(messageObtain);
    }

    public void T() {
        if (getContext() instanceof Activity) {
            return;
        }
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
        L.d("MirrorPalaceGridView", "onCustomMadeResponse, isFactoryInstall: " + net.easyconn.carman.sdk_communication.b0.f0());
        Message messageObtain = Message.obtain();
        messageObtain.what = PalaceGridItemCarDesktop.MESSAGE_REFRESH_ICON;
        this.f55624b.sendMessage2Item(PalaceGridItemCarDesktop.KEY_CAR_DESKTOP, messageObtain);
        if (net.easyconn.carman.sdk_communication.b0.f0()) {
            this.f55624b.removePalaceGrid(PalaceGridItemLocal.KEY_BROWSE);
            this.f55624b.removePalaceGrid(PalaceGridItemVM2Main.KEY_TWIN_SPACE);
            this.f55624b.removePalaceGrid("mapbox");
            this.f55624b.removePalaceGrid(PalaceGridItemMapbox.KEY_MAPBOX_TRACK);
            this.f55624b.removePalaceGrid(PalaceGridItemMapbox.KEY_MAPBOX_GROUP);
            this.f55624b.removePalaceGrid(PalaceGridItemSpotify.KEY_SPOTIFY);
            this.f55624b.removePalaceGrid(PalaceGridItemGoogleMap.KEY_GOOGLE_MAP);
            ArrayList arrayList = new ArrayList();
            if (b0()) {
                net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(PalaceGridItemLocal.KEY_BROWSE, D(R.string.title_browse), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_web, PalaceGridItemLocal.class);
                gVar.c(Boolean.TRUE);
                arrayList.add(gVar);
            }
            if (g0()) {
                arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemVM2Main.KEY_TWIN_SPACE, D(R.string.title_vm_home), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_virhome, PalaceGridItemVM2Main.class));
            }
            if (PalaceGridItemGoogleMap.isShowGoogleMaps()) {
                arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemGoogleMap.KEY_GOOGLE_MAP, D(R.string.google_maps), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_google_map, PalaceGridItemGoogleMap.class));
            }
            if (d0()) {
                net.easyconn.custom.home.palace_grid.g gVar2 = new net.easyconn.custom.home.palace_grid.g("mapbox", D(R.string.title_navi), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_mapbox, PalaceGridItemMapbox.class);
                gVar2.c(new PalaceGridItemMapbox.b(0, q2.h0.F().T() ? this.f55629j0 : null));
                arrayList.add(gVar2);
            }
            boolean zT = q2.h0.F().T();
            if (d0() && CarbitMapSDK.INSTANCE.getShowTrackMode() == ShowTrackMode.ONLINE) {
                net.easyconn.custom.home.palace_grid.g gVar3 = new net.easyconn.custom.home.palace_grid.g(PalaceGridItemMapbox.KEY_MAPBOX_TRACK, D(R.string.title_mapbox_track), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_off_road, PalaceGridItemMapbox.class);
                gVar3.c(new PalaceGridItemMapbox.b(1, zT ? this.f55629j0 : null));
                arrayList.add(gVar3);
            }
            if (d0() && CarbitMapSDK.INSTANCE.getGroupEnable()) {
                net.easyconn.custom.home.palace_grid.g gVar4 = new net.easyconn.custom.home.palace_grid.g(PalaceGridItemMapbox.KEY_MAPBOX_GROUP, D(R.string.title_mapbox_group), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_team, PalaceGridItemMapbox.class);
                gVar4.c(new PalaceGridItemMapbox.b(2, zT ? this.f55629j0 : null));
                arrayList.add(gVar4);
            }
            if (f0(getContext())) {
                arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemSpotify.KEY_SPOTIFY, D(R.string.title_spotify), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_spotify, PalaceGridItemSpotify.class));
            }
            this.f55624b.addPalaceGridList((b0VarM.U0() ? this.f55624b.findPositionWithPalaceGrid(PalaceGridItemFloatingMirror.KEY_FLOATING_MIRROR) : this.f55624b.findPositionWithPalaceGrid(PalaceGridItemSplitMirror.KEY_SPLIT_MIRROR)) + 1, arrayList);
        }
    }

    public void U() {
        L.d("MirrorPalaceGridView", "onPause()");
    }

    public void V(boolean z6) {
        L.d("MirrorPalaceGridView", "onProjectionStatusChanged: " + z6);
        if (getContext() instanceof Activity) {
            this.f55624b.removePalaceGrid(PalaceGridItemVM2Main.KEY_TWIN_SPACE);
            this.f55624b.removePalaceGrid("mapbox");
            this.f55624b.removePalaceGrid(PalaceGridItemMapbox.KEY_MAPBOX_TRACK);
            this.f55624b.removePalaceGrid(PalaceGridItemMapbox.KEY_MAPBOX_GROUP);
            this.f55624b.removePalaceGrid(PalaceGridItemSpotify.KEY_SPOTIFY);
            this.f55624b.removePalaceGrid(PalaceGridItemGoogleMap.KEY_GOOGLE_MAP);
            ArrayList arrayList = new ArrayList();
            if (PalaceGridItemGoogleMap.isShowGoogleMaps()) {
                arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemGoogleMap.KEY_GOOGLE_MAP, D(R.string.google_maps), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_google_map, PalaceGridItemGoogleMap.class));
            }
            if (d0()) {
                net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g("mapbox", D(R.string.title_navi), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_mapbox, PalaceGridItemMapbox.class);
                gVar.c(new PalaceGridItemMapbox.b(0, q2.h0.F().T() ? this.f55629j0 : null));
                arrayList.add(gVar);
            }
            boolean zT = q2.h0.F().T();
            if (d0() && CarbitMapSDK.INSTANCE.getShowTrackMode() == ShowTrackMode.ONLINE) {
                net.easyconn.custom.home.palace_grid.g gVar2 = new net.easyconn.custom.home.palace_grid.g(PalaceGridItemMapbox.KEY_MAPBOX_TRACK, D(R.string.title_mapbox_track), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_off_road, PalaceGridItemMapbox.class);
                gVar2.c(new PalaceGridItemMapbox.b(1, zT ? this.f55629j0 : null));
                arrayList.add(gVar2);
            }
            if (d0() && CarbitMapSDK.INSTANCE.getGroupEnable()) {
                net.easyconn.custom.home.palace_grid.g gVar3 = new net.easyconn.custom.home.palace_grid.g(PalaceGridItemMapbox.KEY_MAPBOX_GROUP, D(R.string.title_mapbox_group), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_team, PalaceGridItemMapbox.class);
                gVar3.c(new PalaceGridItemMapbox.b(2, zT ? this.f55629j0 : null));
                arrayList.add(gVar3);
            }
            if (f0(getContext())) {
                arrayList.add(new net.easyconn.custom.home.palace_grid.g(PalaceGridItemSpotify.KEY_SPOTIFY, D(R.string.title_spotify), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_spotify, PalaceGridItemSpotify.class));
            }
            this.f55624b.addPalaceGridList(0, arrayList);
            int iFindPositionWithPalaceGrid = this.f55624b.findPositionWithPalaceGrid(PalaceGridItemLocal.KEY_SETTING);
            int iFindPositionWithPalaceGrid2 = this.f55624b.findPositionWithPalaceGrid(PalaceGridItemLocal.KEY_THIRD_APP);
            if (iFindPositionWithPalaceGrid2 > iFindPositionWithPalaceGrid) {
                while (iFindPositionWithPalaceGrid2 > iFindPositionWithPalaceGrid) {
                    this.f55624b.removePalaceGrid(iFindPositionWithPalaceGrid2);
                    iFindPositionWithPalaceGrid2--;
                }
            }
            K();
            B();
        }
        X();
    }

    public void W() {
        L.d("MirrorPalaceGridView", "onResume()");
    }

    public void X() {
        Message messageObtain = Message.obtain();
        messageObtain.what = PalaceGridVIPItem.MESSAGE_REFRESH_VIP;
        this.f55624b.sendMessage2Item("mapbox", messageObtain);
        this.f55624b.sendMessage2Item(PalaceGridItemMapbox.KEY_MAPBOX_TRACK, messageObtain);
        this.f55624b.sendMessage2Item(PalaceGridItemMapbox.KEY_MAPBOX_GROUP, messageObtain);
        this.f55624b.sendMessage2Item(PalaceGridItemSpotify.KEY_SPOTIFY, messageObtain);
        this.f55624b.sendMessage2Item(PalaceGridItemVM2Main.KEY_TWIN_SPACE, messageObtain);
    }

    public void Y() {
        boolean zG0 = g0();
        L.d("MirrorPalaceGridView", "supportVM=" + zG0);
        if (zG0) {
            VM2AppApi.f56023d.d();
        }
        if (!zG0 || (getContext() instanceof Activity)) {
            this.f55624b.removePalaceGrid(PalaceGridItemVM2Main.KEY_TWIN_SPACE);
            return;
        }
        if (this.f55624b.findPositionWithPalaceGrid(PalaceGridItemVM2Main.KEY_TWIN_SPACE) > 0) {
            L.d("MirrorPalaceGridView", "PalaceGridItemTwinSpaceHome icon state is show");
            return;
        }
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(getContext()).m();
        net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(PalaceGridItemVM2Main.KEY_TWIN_SPACE, D(R.string.title_vm_home), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_home_ic_virhome, PalaceGridItemVM2Main.class);
        int iFindPositionWithPalaceGrid = this.f55624b.findPositionWithPalaceGrid(PalaceGridItemCarDesktop.KEY_CAR_DESKTOP);
        if (iFindPositionWithPalaceGrid < 0) {
            iFindPositionWithPalaceGrid = b0VarM.U0() ? this.f55624b.findPositionWithPalaceGrid(PalaceGridItemFloatingMirror.KEY_FLOATING_MIRROR) : this.f55624b.findPositionWithPalaceGrid(PalaceGridItemSplitMirror.KEY_SPLIT_MIRROR);
        }
        if (iFindPositionWithPalaceGrid < 0) {
            iFindPositionWithPalaceGrid = this.f55624b.findPositionWithPalaceGrid(PalaceGridItemLocal.KEY_BROWSE);
        }
        this.f55624b.addPalaceGrid(iFindPositionWithPalaceGrid + 1, gVar);
    }

    public void Z() {
        X();
    }

    @Override // x3.e.b
    public void c(String str) {
        PalaceGridHolder palaceGridHolder = this.f55624b;
        if (palaceGridHolder != null) {
            int iFindPositionWithPalaceGrid = palaceGridHolder.findPositionWithPalaceGrid(PalaceGridItemLocal.KEY_PHONE);
            L.d("MirrorPalaceGridView", "onInsertAppInfo() position:" + iFindPositionWithPalaceGrid + "  packageName:" + str);
            p2.a.c(getContext()).a(str);
            for (WhiteAndBlackAppListResponse.AppListBean appListBean : VM2AppApi.f56023d.f()) {
                if (appListBean.getPackageName().equals(str)) {
                    net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(str + "-vm2", appListBean.getAppName(), PalaceGridItemVM2LauncherApp.class);
                    gVar.c(appListBean);
                    this.f55625f0.add(gVar);
                }
            }
            if (e0()) {
                iFindPositionWithPalaceGrid++;
            }
            if (c0()) {
                iFindPositionWithPalaceGrid++;
            }
            if ((getContext() instanceof Activity) || !g0()) {
                return;
            }
            this.f55624b.addPalaceGridList(iFindPositionWithPalaceGrid + this.f55625f0.size(), this.f55625f0);
            net.easyconn.carman.common.base.mirror.v.h(getContext(), getContext().getString(R.string.vm2_added));
        }
    }

    @Override // x3.c.d
    public void f(List list) {
        if (this.f55624b != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppInfo appInfo = (AppInfo) it.next();
                L.d("MirrorPalaceGridView", "onDeleteAppInfo: " + appInfo.getName());
                this.f55624b.removePalaceGrid(appInfo.getPackage_name() + PalaceGridItemMirrorApp.KEY_MIRROR_APP);
            }
        }
    }

    public void h0() {
        net.easyconn.carman.common.base.mirror.h.f().q();
        if (this.f55624b.getCurrentItem() != 0) {
            this.f55624b.setCurrentItem(0);
        }
    }

    @Override // x3.c.d
    public void l(List list) {
        PalaceGridHolder palaceGridHolder = this.f55624b;
        if (palaceGridHolder != null) {
            int iFindPositionWithPalaceGrid = palaceGridHolder.findPositionWithPalaceGrid(PalaceGridItemLocal.KEY_THIRD_APP);
            L.d("MirrorPalaceGridView", "onInsertAppInfo() position:" + iFindPositionWithPalaceGrid);
            if (iFindPositionWithPalaceGrid > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AppInfo appInfo = (AppInfo) it.next();
                    String package_name = appInfo.getPackage_name();
                    net.easyconn.custom.home.palace_grid.g gVar = new net.easyconn.custom.home.palace_grid.g(package_name + PalaceGridItemMirrorApp.KEY_MIRROR_APP, appInfo.getName(), PalaceGridItemMirrorApp.class);
                    gVar.c(appInfo);
                    arrayList.add(gVar);
                    L.d("MirrorPalaceGridView", "onInsertAppInfo(): " + appInfo.getName());
                }
                this.f55624b.addPalaceGridList(iFindPositionWithPalaceGrid, arrayList);
            }
        }
    }

    @Override // x3.e.b
    public void n(String str) {
        L.d("MirrorPalaceGridView", "onDeleteVm2AppInfo()  packageName:" + str);
        if (this.f55624b == null || str == null) {
            return;
        }
        p2.a.c(getContext()).b(str);
        for (net.easyconn.custom.home.palace_grid.g gVar : this.f55624b.getPalaceGridList()) {
            if (gVar.f58536a.equals(str + "-vm2")) {
                this.f55625f0.remove(gVar);
                this.f55624b.removePalaceGrid(str + "-vm2");
                net.easyconn.carman.common.base.mirror.v.h(getContext(), getContext().getString(R.string.vm2_removed));
            }
        }
    }

    public void onDestroy() {
        L.d("MirrorPalaceGridView", "onDestroy()");
        VM2Bridge.getImpl().unregisterVmSwitchStatusCallback(this.f55631l0);
        this.f55624b.setOnPageChangeListener(null);
        this.f55624b.setOnLayoutChangedListener(null);
        this.f55624b.setOnLayerActionListener(null);
        this.f55624b.release();
        x3.c cVar = this.f55627h0;
        if (cVar != null) {
            cVar.g();
            this.f55627h0 = null;
        }
        x3.e eVar = this.f55628i0;
        if (eVar != null) {
            eVar.c();
            this.f55628i0 = null;
        }
    }

    public void setOnMapClickListener(@Nullable MirrorMapBoxCard.d dVar) {
        this.f55630k0 = dVar;
    }

    public MirrorPalaceGridView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55631l0 = new VM2Bridge.VmSwitchStatusCallback() { // from class: net.easyconn.carman.mirror.p0
            @Override // net.easyconn.carman.bridge.VM2Bridge.VmSwitchStatusCallback
            public final void refreshSupportVmSwitch() {
                this.f55988a.Q();
            }
        };
        this.f55632m0 = new Handler(new a());
        View.inflate(context, net.easyconn.carman.ec.R.layout.view_phone_palace_grid, this);
        this.f55629j0 = new MirrorMapBoxCard.d() { // from class: net.easyconn.carman.mirror.q0
            @Override // net.easyconn.carman.mirror.MirrorMapBoxCard.d
            public final void a(int i8) {
                this.f55995a.R(i8);
            }
        };
        I();
        G();
        H();
        F();
        x3.c cVar = new x3.c(getContext(), 2);
        this.f55627h0 = cVar;
        cVar.f(this);
        if (!(getContext() instanceof Activity)) {
            x3.e eVar = new x3.e(getContext());
            this.f55628i0 = eVar;
            eVar.b(this);
        }
        E();
        if ((getContext() instanceof Activity) || SpUtil.getBoolean(getContext(), "KEY_GOOGLE_MAPS_TIPS_DIALOG", false) || !PalaceGridItemGoogleMap.isShowGoogleMaps() || Config.isSdk()) {
            return;
        }
        net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.mirror.r0
            @Override // java.lang.Runnable
            public final void run() {
                this.f56000b.a0();
            }
        }, 500L);
    }
}
