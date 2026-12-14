package net.easyconn.carman;

import android.accessibilityservice.AccessibilityService;
import android.app.Dialog;
import android.app.NotificationManager;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.SPUtils;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.broadcast.ConfigBroadcastReceiver;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.utils.TrackUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.api.directions.v5.models.StepManeuver;
import com.mapbox.search.result.SearchAddress;
import com.smarx.notchlib.NotchScreenManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.easyconn.carman.accessibility.AccessibilityResultService;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bridge.GoogleMapSdkBridge;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.bridge.PermissionBridge;
import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.ForegroundService;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.dialog.VirtualBaseDialog;
import net.easyconn.carman.common.entity.AppInfo;
import net.easyconn.carman.common.inter.CoverInputView;
import net.easyconn.carman.common.receiver.LocaleLanguageChangeReceiver;
import net.easyconn.carman.common.stats.StatsUtils;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.common.view.CoverStateView;
import net.easyconn.carman.common.view.MirrorSafeDriveDialog;
import net.easyconn.carman.ec.EcBaseActivity;
import net.easyconn.carman.fragment.MapboxFragment;
import net.easyconn.carman.mirror.MirrorManagerAppCard;
import net.easyconn.carman.mirror.MirrorMapBoxCard;
import net.easyconn.carman.mirror.PalaceGridItemGoogleMap;
import net.easyconn.carman.mirror.PalaceGridItemSpotify;
import net.easyconn.carman.mirror.n3;
import net.easyconn.carman.mirror.vm.VM2RomPresenter;
import net.easyconn.carman.mirror.vm.VmFlowManager;
import net.easyconn.carman.music.CustomAudioManager;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.music.MusicPlayingManager;
import net.easyconn.carman.music.MusicServiceManager;
import net.easyconn.carman.music.constant.MusicConstant;
import net.easyconn.carman.music.layer.SpotifyMusicListLayer;
import net.easyconn.carman.music.utils.MusicUtils;
import net.easyconn.carman.music.utils.ScanUtils;
import net.easyconn.carman.system.fragment.DebugFragment;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.BleConnectPresenter;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.BroadcastReceiverUtils;
import net.easyconn.carman.utils.ChannelAndConfig;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.ConfigUtils;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.ECUtils;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.KeyboardStatus;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocationPermissionCallback;
import net.easyconn.carman.utils.LocationPermissionManager;
import net.easyconn.carman.utils.MapThemeModeUtils;
import net.easyconn.carman.utils.MapboxDataHelper;
import net.easyconn.carman.utils.MapboxUtils;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.SpeechUtils;
import net.easyconn.carman.utils.SystemWindowManager;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.carman.utils.VoiceBridgeUtils;
import net.easyconn.carman.view.HomeTitleView;
import net.easyconn.carman.view.PhonePalaceGridRootView;
import net.easyconn.server.PackageService;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes7.dex */
public class HomeActivity extends EcBaseActivity implements i2.d {
    public static boolean D1 = false;
    public static boolean E1 = false;
    public boolean N0;
    protected z0 O0;
    private boolean Q0;
    private Intent R0;
    n S0;
    private InstallAppBroadcastReceiver T0;
    private ConfigBroadcastReceiver U0;
    private a1 W0;
    private PhonePalaceGridRootView X0;
    private net.easyconn.carman.speech.v Y0;
    private w2 Z0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private l2.v f53648g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private long f53649h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private a3.a f53650i1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private KeyboardStatus f53656o1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private LocaleLanguageChangeReceiver f53660s1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private PackageService f53662u1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private long f53665x1;
    private boolean P0 = false;
    private boolean V0 = false;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private final AtomicBoolean f53642a1 = new AtomicBoolean(true);

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    List f53643b1 = null;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    List f53644c1 = null;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f53645d1 = 1000;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private Handler f53646e1 = new Handler(new e());

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private final q2.i0 f53647f1 = new f();

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private final Runnable f53651j1 = new Runnable() { // from class: net.easyconn.carman.r0
        @Override // java.lang.Runnable
        public final void run() {
            this.f56792b.n2();
        }
    };

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private final e2 f53652k1 = new e2(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private final e2 f53653l1 = new e2(2);

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private final Runnable f53654m1 = new Runnable() { // from class: net.easyconn.carman.s0
        @Override // java.lang.Runnable
        public final void run() {
            this.f56814b.f2();
        }
    };

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private final Runnable f53655n1 = new Runnable() { // from class: net.easyconn.carman.t0
        @Override // java.lang.Runnable
        public final void run() {
            this.f57490b.g2();
        }
    };

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final d2 f53657p1 = new d2();

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private final f2 f53658q1 = new f2();

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private final LocaleLanguageChangeReceiver.a f53659r1 = new k();

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    BroadcastReceiver f53661t1 = new l();

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private ServiceConnection f53663v1 = new a();

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private ServiceConnection f53664w1 = new b();

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final Runnable f53666y1 = new c();

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.u0 f53667z1 = new d();
    private boolean A1 = false;
    private final net.easyconn.carman.common.ftp.p.m B1 = new net.easyconn.carman.common.ftp.p.m() { // from class: net.easyconn.carman.u0
        @Override // net.easyconn.carman.common.ftp.p.m
        public final void a(List list, List list2) {
            this.f57697a.i2(list, list2);
        }
    };
    private final net.easyconn.carman.common.ftp.p.l C1 = new net.easyconn.carman.common.ftp.p.l() { // from class: net.easyconn.carman.y
        @Override // net.easyconn.carman.common.ftp.p.l
        public final void a() {
            HomeActivity.m2();
        }
    };

    /* JADX INFO: renamed from: net.easyconn.carman.HomeActivity$4, reason: invalid class name */
    class AnonymousClass4 implements Function1 {
        AnonymousClass4() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(final ArrayList arrayList) {
            HomeActivity.this.runOnUiThread(new Runnable() { // from class: net.easyconn.carman.HomeActivity.4.1
                @Override // java.lang.Runnable
                public void run() {
                    MusicServiceManager.get().bindService(HomeActivity.this.getApplicationContext());
                    MusicServiceManager.get().setBindListener(new MusicServiceManager.BindListener() { // from class: net.easyconn.carman.HomeActivity.4.1.1
                        @Override // net.easyconn.carman.music.MusicServiceManager.BindListener
                        public void bindSuccess() {
                            CustomAudioManager.get().initContext(HomeActivity.this);
                            MusicPlayingManager.get().initContext(HomeActivity.this);
                            MusicPlayingManager.get().getLocalMusicPlaying().setPlayingList(arrayList);
                        }
                    });
                }
            });
            ScanUtils.INSTANCE.get().init(HomeActivity.this);
            return null;
        }
    }

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                HomeActivity.this.f53662u1 = ((PackageService.j) iBinder).a();
            } catch (Throwable unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    class b implements ServiceConnection {

        class a extends Thread {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ SocketService f53673b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, SocketService socketService) {
                super(str);
                this.f53673b = socketService;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                SocketService socketService;
                if (HomeActivity.this.w() && (socketService = this.f53673b) != null) {
                    socketService.s();
                }
            }
        }

        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                SocketService socketServiceA = ((SocketService.h) iBinder).a();
                socketServiceA.r(HomeActivity.this);
                new a("easyserver connected", socketServiceA).start();
            } catch (Exception e7) {
                L.e("HomeActivity", e7);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HomeActivity.this.X0 != null) {
                HomeActivity.this.X0.m0();
            }
        }
    }

    class d extends net.easyconn.carman.sdk_communication.u0 {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            if (HomeActivity.this.Y1()) {
                return;
            }
            HomeActivity.this.B0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            HomeActivity.this.H(new Runnable() { // from class: net.easyconn.carman.w0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58413b.d();
                }
            });
        }

        @Override // net.easyconn.carman.sdk_communication.u0
        public boolean a() {
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeActivity.this.s0();
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(HomeActivity.this).m();
            boolean zN = b0VarM.n();
            L.d("HomeActivity", "onPXCConnectStateChange isConnect = " + zN);
            if (!zN) {
                HomeActivity.this.sendBroadcast(new Intent("easyconn_version_update_last_change"));
                PermissionBridge.getImpl().breakPermissionRequest();
                net.easyconn.carman.common.bluetoothpair.p.N().o0();
                net.easyconn.carman.common.base.o0.z().o0();
                MusicPlayingManager.get().getMusicPlaying().pause(MusicPlayerStatusManager.STATUS_CHANGE_PXC_DISCONNECT);
                k2.b.q(200, HomeActivity.this);
                ECUtils.onConnectEnd();
                MirrorSafeDriveDialog.onEasyDisconnected();
                HomeActivity.this.A1 = false;
                return;
            }
            if (Config.isSdk() && (m2.e.b().f() || m2.e.h().q())) {
                q2.h0.F().A0();
            }
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.v0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57806b.e();
                }
            });
            ECUtils.uploadStats(HomeActivity.this);
            ECUtils.onConnectBegin();
            HomeActivity.this.f53646e1.sendEmptyMessageDelayed(1999, HomeActivity.this.f53645d1);
            net.easyconn.carman.common.base.u2.x(HomeActivity.this).m(false);
            net.easyconn.carman.common.base.u2.x(HomeActivity.this).u();
            net.easyconn.carman.common.base.u2.x(HomeActivity.this).D();
            net.easyconn.carman.common.base.u2.x(HomeActivity.this).F();
            SPUtils.getInstance().put("sp_show_drive_warning_mirror", 0);
            SPUtils.getInstance().put("sp_cancel_driving_shade", false);
            if (b0VarM.a0()) {
                net.easyconn.carman.common.base.mirror.d.l(HomeActivity.this);
                PermissionBridge.getImpl().onFinish();
            }
            if (HomeActivity.this.X0 != null) {
                HomeActivity.this.X0.P();
            }
        }
    }

    class e implements Handler.Callback {
        e() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            L.d("HomeActivity", "handleMessage: " + message.what);
            int i7 = message.what;
            if (i7 == 1999) {
                h4.f.a drivingMode = DrivingModeUtils.getDrivingMode(HomeActivity.this);
                L.d("HomeActivity", "====PXCService======" + drivingMode + " isShowing: " + HomeActivity.this.N0);
                HomeActivity homeActivity = HomeActivity.this;
                if (homeActivity.N0) {
                    homeActivity.H2();
                }
                net.easyconn.carman.common.base.mirror.l0.d().c();
                net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
                if (fVarK instanceof n3) {
                    ((n3) fVarK).Q(drivingMode == h4.f.a.OPen);
                }
                if (l2.z.k()) {
                    HomeActivity.this.K2();
                } else {
                    HomeActivity.this.I2();
                }
                l2.z.f();
                net.easyconn.carman.common.base.o0.z().q0(net.easyconn.carman.common.base.o0.z().T());
                if (!HomeActivity.this.isFinishing() && !HomeActivity.this.isDestroyed()) {
                    HomeActivity.this.f53646e1.removeMessages(1999);
                    HomeActivity.this.f53646e1.sendEmptyMessageDelayed(1999, HomeActivity.this.f53645d1);
                }
            } else if (i7 == 2003) {
                HomeActivity.this.L1(0L);
            }
            return false;
        }
    }

    class f implements q2.i0 {
        f() {
        }

        @Override // q2.i0
        public void onStatusChanged(int i7) {
            if (i7 == 3) {
                HomeActivity.this.p(true);
            } else if (i7 == 4) {
                HomeActivity.this.p(false);
            }
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            net.easyconn.server.k.d(HomeActivity.this);
            net.easyconn.server.j.c(HomeActivity.this);
        }
    }

    class h extends u2 {
        h() {
        }

        @Override // net.easyconn.carman.common.base.g2
        public void i(boolean z6) {
            HomeActivity.this.w2(z6);
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeActivity.this.U(true);
        }
    }

    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeActivity.this.getSupportFragmentManager().getBackStackEntryCount();
            HomeActivity.this.B0();
        }
    }

    class k implements LocaleLanguageChangeReceiver.a {
        k() {
        }

        @Override // net.easyconn.carman.common.receiver.LocaleLanguageChangeReceiver.a
        public void languageChanged() {
            L.d("HomeActivity", "languageChanged");
            HomeActivity.this.finish();
        }
    }

    class l extends BroadcastReceiver {
        l() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("net.easyconn.carman.speech".equalsIgnoreCase(action)) {
                HomeActivity.this.K0(false);
            }
            if (Config.get().isSandbox()) {
                HomeActivity homeActivity = HomeActivity.this;
                if (homeActivity.f53644c1 == null) {
                    homeActivity.f53644c1 = new ArrayList();
                }
                if (HomeActivity.this.f53644c1.isEmpty()) {
                    HomeActivity.this.f53644c1.add("aaaaa");
                }
                if ("net.easyconn.drivemode.opened".equalsIgnoreCase(action)) {
                    PackageService.M0(h4.f.a.OPen);
                }
                if ("net.easyconn.drivemode.closed".equalsIgnoreCase(action)) {
                    PackageService.M0(h4.f.a.Close);
                }
                if ("net.easyconn.drivemode.undefine".equalsIgnoreCase(action)) {
                    PackageService.M0(h4.f.a.Undefine);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class m implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f53685b;

        public m(int i7) {
            this.f53685b = i7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            HomeActivity.this.I0(this.f53685b);
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenAndSafeDriveAppState.getInstance().runOnEasyConnect(new Runnable() { // from class: net.easyconn.carman.x0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58438b.b();
                }
            }, true);
        }
    }

    class n extends BroadcastReceiver {
        n() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getExtras().getBoolean("connected")) {
                HomeActivity.this.P1();
            }
        }
    }

    private void A2(Intent intent) {
        Uri data = intent.getData();
        if (data == null || !data.getScheme().equals("geo")) {
            return;
        }
        try {
            GeneralUtil.getThirdGeoPoint(data);
        } catch (Exception e7) {
            L.e("HomeActivity", e7);
        }
    }

    private void B2() {
        if (this.T0 == null) {
            this.T0 = new InstallAppBroadcastReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addDataScheme(WiseOpenHianalyticsData.UNION_PACKAGE);
            registerReceiver(this.T0, intentFilter);
        }
    }

    private void C2() {
        if (this.f53660s1 == null) {
            this.f53660s1 = new LocaleLanguageChangeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
            registerReceiver(this.f53660s1, intentFilter);
        }
    }

    private void D2(ArrayList arrayList) {
        BaseCoverLayout baseCoverLayout = this.f54142p0;
        if (baseCoverLayout == null || !(baseCoverLayout.getTopView() instanceof CoverInputView)) {
            return;
        }
        this.f54142p0.sendDatas(arrayList);
    }

    private void E2() {
        BaseCoverLayout baseCoverLayout = this.f54142p0;
        if (baseCoverLayout == null || !(baseCoverLayout.getTopView() instanceof CoverInputView)) {
            return;
        }
        this.f54142p0.sendDatas(null);
    }

    private void F2() {
        net.easyconn.carman.common.i.a().b(this, false);
    }

    public static void G2(Context context) {
        AppInfo appInfo;
        if (D1 || (appInfo = (AppInfo) GsonUtils.fromJson(SpUtil.getString(context, "system_auto_launch_app", ""), AppInfo.class)) == null) {
            return;
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(appInfo.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268435456);
            context.startActivity(launchIntentForPackage);
            D1 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H2() {
        net.easyconn.carman.j jVarI = net.easyconn.carman.j.i();
        if (net.easyconn.carman.j.j()) {
            return;
        }
        if (!net.easyconn.carman.common.base.x0.i().j()) {
            if ((net.easyconn.carman.common.base.z1.A() instanceof net.easyconn.carman.common.base.z1) && net.easyconn.carman.common.base.z1.A().b()) {
                L.d("HomeActivity", "stopScreenOverlay() SplitMirrorManager isCapturedContentVisible false");
                return;
            } else if (net.easyconn.carman.common.base.o0.z().T()) {
                L.d("HomeActivity", "stopScreenOverlay()  MediaProjectImageAvailableListener isCapturedContentVisible false");
                h1.e().k();
                return;
            }
        }
        jVarI.f(this.f53653l1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I2() {
        net.easyconn.carman.j jVarI = net.easyconn.carman.j.i();
        if (net.easyconn.carman.j.j()) {
            return;
        }
        if (!net.easyconn.carman.common.base.x0.i().j()) {
            if ((net.easyconn.carman.common.base.z1.A() instanceof net.easyconn.carman.common.base.z1) && net.easyconn.carman.common.base.z1.A().b()) {
                L.d("HomeActivity", "stopScreenOverlay() SplitMirrorManager isCapturedContentVisible false");
                return;
            } else if (net.easyconn.carman.common.base.o0.z().T()) {
                L.d("HomeActivity", "stopScreenOverlay()  MediaProjectImageAvailableListener isCapturedContentVisible false");
                h1.e().k();
                return;
            }
        }
        jVarI.f(this.f53652k1);
    }

    private void J2() {
        LocaleLanguageChangeReceiver localeLanguageChangeReceiver = this.f53660s1;
        if (localeLanguageChangeReceiver != null) {
            unregisterReceiver(localeLanguageChangeReceiver);
            this.f53660s1 = null;
        }
    }

    private void M1() {
        Intent intent = new Intent(this, (Class<?>) SocketService.class);
        this.R0 = intent;
        bindService(intent, this.f53664w1, 1);
        Intent intent2 = new Intent();
        intent2.setAction("net.easyconn.server.PackageService");
        intent2.setPackage(getPackageName());
        try {
            getApplication().startService(intent2);
        } catch (Exception e7) {
            L.e("HomeActivity", e7);
        }
        Intent intent3 = new Intent();
        intent3.setAction("net.easyconn.server.FromActivity");
        intent3.putExtra("AIDL", false);
        intent3.setPackage(getPackageName());
        bindService(intent3, this.f53663v1, 1);
    }

    private void O1() {
        l2.v vVarM = l2.v.m(this);
        this.f53648g1 = vVarM;
        vVarM.i(this);
        this.f53648g1.v();
        PermissionCheck.checkEasyConnPermissions(net.easyconn.carman.permission.f.d(this, 19), new PermissionCheck.RequestResultListener() { // from class: net.easyconn.carman.f0
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                L.d("HomeActivity", "setSkipNotification");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P1() {
        if ("_AE".equals(ConfigUtils.getInstance().getBuildFlavor()) || "_WE".equals(ConfigUtils.getInstance().getBuildFlavor()) || "_WE_EWM".equals(ConfigUtils.getInstance().getBuildFlavor()) || "_QE".equals(ConfigUtils.getInstance().getBuildFlavor()) || "_Test008".equals(ConfigUtils.getInstance().getBuildFlavor())) {
            boolean z6 = SpUtil.getBoolean(this, "SP_USB_DEBUG_DIALOG", false);
            if (l2.g0.a(this) || !l2.g0.b(this) || z6) {
                return;
            }
            ECUtils.showUsbDialog(this);
        }
    }

    private void R1() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (Config.isSdk()) {
            this.f53665x1 = jUptimeMillis;
            finish();
            return;
        }
        if (net.easyconn.carman.sdk_communication.h0.k(this).m().n()) {
            L.w("HomeActivity", "onBackPressed() PXCForCar.isConnecting() moveTaskToBack(true)");
            moveTaskToBack(true);
            return;
        }
        if (jUptimeMillis - this.f53665x1 >= 2000) {
            l2.i0.b(this, net.easyconn.carman.common.R.string.again_click_exit);
            this.f53665x1 = jUptimeMillis;
        } else if (net.easyconn.carman.sdk_communication.h0.k(this).m().n() || w()) {
            moveTaskToBack(true);
            net.easyconn.carman.sdk_communication.h0.k(this).m().e(new j4.f0(this));
        } else {
            l2.z.o();
            l2.z.m();
            E1 = true;
            finish();
        }
    }

    private String S1() {
        return getIntent().getStringExtra("direct_start");
    }

    private void T1() {
        net.easyconn.carman.j.i().f(new Runnable() { // from class: net.easyconn.carman.c0
            @Override // java.lang.Runnable
            public final void run() {
                HomeActivity.b2();
            }
        });
    }

    private void V1() {
        a3.a aVar = new a3.a();
        this.f53650i1 = aVar;
        aVar.b();
    }

    private boolean X1() {
        String stringExtra = getIntent().getStringExtra("direct_start");
        return i2.c.MUSIC.g().equals(stringExtra) || i2.c.PHONE.g().equals(stringExtra) || i2.c.YOUTOBE.g().equals(stringExtra) || i2.c.SPOTIFY.g().equals(stringExtra) || i2.c.SETTING.g().equals(stringExtra) || i2.c.MEMBER_CENTER.g().equals(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a2() {
        VirtualBaseDialog virtualBaseDialog = this.f54133g0;
        if (virtualBaseDialog != null && virtualBaseDialog.isShowing() && this.f54133g0.dismissOnPxcDisconnect()) {
            this.f54133g0.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b2() {
        OverSeaHelper.getInstance().getOverSeaResponse();
        OverSeaHelper.getInstance().getCustommadeResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c2() {
        MirrorMapBoxCard.toMapLayer(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d2() {
        PalaceGridItemGoogleMap.toGoogleMapsLayer(getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e2() {
        if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof v4.l) {
            L.w("HomeActivity", "return because topLayer is OtaLayer");
        } else {
            net.easyconn.carman.common.base.mirror.h.f().a(new v4.l());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f2() {
        L.d("HomeActivity", "mOTAUpdateRunnable run() " + this.A1);
        if (this.A1) {
            this.A1 = false;
            net.easyconn.carman.common.ftp.p.E().i0(new Runnable() { // from class: net.easyconn.carman.d0
                @Override // java.lang.Runnable
                public final void run() {
                    HomeActivity.e2();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g2() {
        L.d("HomeActivity", "SwitchMirrorRunnable() ->>>> ,isTrueMirror =" + net.easyconn.carman.common.base.o0.z().T());
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (net.easyconn.carman.common.base.o0.z().T() && this.N0) {
            if (!net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().g0() && !OpenMirrorAppBridge.getImpl().isFloatMirror() && !Config.isOnlySupportMirror()) {
                if (!net.easyconn.carman.common.base.x0.i().j()) {
                    h1.e().l();
                }
                net.easyconn.carman.common.base.o0.z().C0(false);
                return;
            }
            if (net.easyconn.carman.common.base.x0.i().j()) {
                if (b0VarM.d0()) {
                    L.e("HomeActivity", "isEcTrueMirror check ota runnable");
                    net.easyconn.carman.j.p(this.f53654m1);
                    return;
                }
                return;
            }
            if (OpenMirrorAppBridge.getImpl().isFloatMirror()) {
                TrueMirrorService.v(17);
                b0VarM.W();
                OpenMirrorAppBridge.getImpl().openFloatMirror(this);
            } else if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().d0()) {
                TrueMirrorService.v(17);
                b0VarM.W();
                OpenMirrorAppBridge.getImpl().openMirror(this);
            }
            L.d("HomeActivity", "stopMediaProjection when resume");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h2(List list, List list2) {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        if (net.easyconn.carman.common.base.o0.z().N() || b0VarM.d0()) {
            if (list != null && list.size() > 0) {
                net.easyconn.carman.common.ftp.p.E().k0(getApplicationContext(), list);
                return;
            }
            if (list2 == null || list2.size() <= 0) {
                return;
            }
            L.d("HomeActivity", "should show ota update dialog: " + b0VarM.g0());
            this.A1 = true;
            if (net.easyconn.carman.common.base.o0.z().N()) {
                net.easyconn.carman.j.p(this.f53654m1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i2(final List list, final List list2) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55534b.h2(list, list2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j2() {
        net.easyconn.carman.common.base.mirror.h.f().q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k2() {
        net.easyconn.carman.common.base.mirror.h.f().q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l2() {
        if (net.easyconn.carman.common.base.o0.z().N() || net.easyconn.carman.common.base.o0.z().L()) {
            net.easyconn.carman.common.ftp.p.E().j0(new Runnable() { // from class: net.easyconn.carman.l0
                @Override // java.lang.Runnable
                public final void run() {
                    HomeActivity.j2();
                }
            });
            return;
        }
        if (net.easyconn.carman.common.base.o0.z().R()) {
            boolean zI = net.easyconn.carman.common.base.o0.I();
            L.d("HomeActivity", "OTA transfer finish isDataReceiving: " + zI);
            if (zI) {
                net.easyconn.carman.common.ftp.p.E().g0(new Runnable() { // from class: net.easyconn.carman.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        HomeActivity.k2();
                    }
                });
            } else {
                MirrorBasePresentation.o(2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m2() {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.j0
            @Override // java.lang.Runnable
            public final void run() {
                HomeActivity.l2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n2() {
        L.d("HomeActivity", "onPXCConnectStateChange() removeCover");
        if (t() == null || !t().isShowing()) {
            return;
        }
        t().onHide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WindowInsets o2(View view, WindowInsets windowInsets) {
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        View view2 = this.f54139m0;
        view2.setPadding(view2.getPaddingLeft(), this.f54139m0.getPaddingTop(), this.f54139m0.getPaddingRight(), systemWindowInsetBottom);
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p2(String str) {
        L.d("HomeActivity", "onReceiveCarHuid: " + str + " showCover");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q2(boolean z6) {
        if (z6 && net.easyconn.carman.sdk_communication.h0.k(this).m().n()) {
            d1(BaseCoverLayout.ADD_COVER_FROM_NAVI_STATE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r2(boolean z6) {
        if (z6) {
            net.easyconn.carman.common.base.a3.e(this);
        }
        q2.h0.F().h0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s2() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.e0(b0VarM.n());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t2(boolean z6, boolean z7) {
        O1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u2() {
        g2.a aVarC = q2.h0.F().C();
        BaseCoverLayout baseCoverLayout = this.f54142p0;
        if (baseCoverLayout == null || aVarC == null) {
            return;
        }
        baseCoverLayout.addToInput((i2.a) aVarC.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v2() {
        if (VM2Bridge.getImpl().enableVm()) {
            VM2Bridge.getImpl().loadSupportVmSwitch("updateHomeStatus");
        }
        g5.f.D().l0();
        EventBus.getDefault().post(new g2.a(2013));
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.c0();
        }
    }

    private void x2() {
        if (q2.h0.F().T()) {
            LocationPermissionManager.INSTANCE.requestLocationPermissionByMapCard(this, new LocationPermissionCallback() { // from class: net.easyconn.carman.e0
                @Override // net.easyconn.carman.utils.LocationPermissionCallback
                public final void onRequestPermissionResult(boolean z6, boolean z7) {
                    this.f55191a.t2(z6, z7);
                }
            });
        } else {
            O1();
        }
    }

    private void y2() {
        int backStackEntryCount = getSupportFragmentManager().getBackStackEntryCount();
        g0();
        D0(backStackEntryCount < 1);
    }

    private void z2(Intent intent, boolean z6) {
        if (intent != null) {
            intent.getScheme();
            intent.getData();
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            if (!action.equals("net.easyconn.carman.action.home")) {
                if (action.equals("android.intent.action.VIEW") || action.equals("net.easyconn.carman.navi")) {
                    A2(intent);
                    return;
                }
                if (action.equals("show_cover_input")) {
                    L.p("HomeActivity", "onNewIntent()->>>action:show_cover_input");
                    net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.b0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f53906b.u2();
                        }
                    }, 500L);
                    return;
                } else {
                    if (action.equals("net.easyconn.carman.speech")) {
                        K0(false);
                        return;
                    }
                    return;
                }
            }
            int intExtra = intent.getIntExtra("action_code", -1);
            int intExtra2 = intent.getIntExtra("ori_guid_code", -1);
            if (intExtra == -95) {
                l2.z.q();
                sendBroadcast(new Intent("action_click_center_key"));
                return;
            }
            if (intExtra2 == 10000) {
                if (z6) {
                    L1(0L);
                    return;
                }
                return;
            }
            L.p("HomeActivity", "onNewIntent()->>>address:" + intent.getStringExtra("address") + ",isFromNewIntent:" + z6);
        }
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void C0() {
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.l0();
        }
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void F0() {
        net.easyconn.carman.j.o(this.f53666y1);
        net.easyconn.carman.j.q(this.f53666y1, 200L);
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void I0(int i7) {
        L.d("HomeActivity", "shortCutStartFragment() type:" + i7);
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        L.d("HomeActivity", "isCoverConnecting = " + W1() + ",this = " + this);
        if ((!b0VarM.c0() || !b0VarM.n()) && !W1()) {
            if (!b0VarM.n() || net.easyconn.carman.common.base.o0.I() || b0VarM.h0()) {
                return;
            }
            b0VarM.f1(" shortCutStartFragment " + i7 + ",not mirroring");
            net.easyconn.carman.j.i().g(new m(i7), 500);
            return;
        }
        MirrorBasePresentation mirrorBasePresentationU = u();
        L.d("HomeActivity", "presentation = " + mirrorBasePresentationU);
        if (mirrorBasePresentationU != null) {
            L.d("HomeActivity", "presentation isShowing: " + mirrorBasePresentationU.isShowing());
        }
        if (mirrorBasePresentationU == null || !mirrorBasePresentationU.r(i7)) {
            if (i7 == 7) {
                b0VarM.g1("shortCutStartFragment:SlaverPage.PAGE_HOME");
                return;
            }
            if (!b0VarM.n()) {
                L.d("HomeActivity", "pxcForCar is not Connecting");
                return;
            }
            b0VarM.f1("shortCutStartFragment: " + i7);
            net.easyconn.carman.j.i().g(new m(i7), 500);
        }
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void J0(int i7) {
        if (i7 == 7) {
            k();
        }
    }

    @Override // net.easyconn.carman.common.base.BaseProjectableActivity
    public void K() {
        if (this.N0) {
            return;
        }
        BackgroundStartActivity.a(this, null);
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void K0(boolean z6) {
        if (ChannelAndConfig.tryParseInt(SpUtil.getChannel(this))) {
            net.easyconn.carman.speech.t.e().h(this);
        } else {
            l2.e.c(this, GeneralUtil.getFormatString(getString(net.easyconn.carman.common.R.string.ec_phone_connect_notice)));
        }
    }

    public void K1(Boolean bool) {
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.L(bool);
        }
    }

    public void K2() {
        q2.h0.F().Q0();
    }

    public void L1(long j7) {
        if (!l2.g.m(this)) {
            startActivity(new Intent(this, (Class<?>) HomeActivity.class));
        }
        Dialog dialog = this.f54132f0;
        if (dialog != null && dialog.isShowing()) {
            this.f54132f0.dismiss();
        }
        this.f53646e1.post(new j());
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void N0(int i7, Bundle bundle) {
        if (!Accounts.isLogin(this)) {
            L.d("HomeActivity", "not login");
        } else if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof v4.i) {
            L.d("HomeActivity", "already in MemberCenterLayer");
        } else {
            v4.i.E();
            L.d("HomeActivity", "toMemberCenterLayer");
        }
    }

    public void N1() {
        if (q2.h0.K() && this.f53642a1.get() && !net.easyconn.carman.j.j() && !isFinishing()) {
            StringBuilder sb = new StringBuilder();
            sb.append("isNavigation: ");
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            sb.append(carbitMapSDK.isNavigation());
            L.d("HomeActivity", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("isTracking: ");
            TrackUtil trackUtil = TrackUtil.INSTANCE;
            sb2.append(trackUtil.isTracking());
            L.d("HomeActivity", sb2.toString());
            if (carbitMapSDK.isNavigation() || trackUtil.isTracking()) {
                if (VoiceBridgeUtils.getImpl().isCalling()) {
                    L.d("HomeActivity", "isCalling, do not play TTS");
                } else {
                    this.f53642a1.set(false);
                    net.easyconn.carman.speech.x.f().l(getString(net.easyconn.carman.common.R.string.background_location_hint), null, true);
                }
            }
        }
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void O() {
        R(new DebugFragment(), false);
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void O0() {
        HomeTitleView.toQrScanView(this);
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void P() {
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void P0() {
        v3.q.V(this);
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void Q0(String str) {
        if (!SpUtil.getChannel(this).equalsIgnoreCase(str)) {
            SpUtil.put(this, "canNotScreenThrowing", "");
            SpUtil.put(this, "canControlAndScreenThrowing", "");
            this.f53643b1 = null;
            this.f53644c1 = null;
        }
        ChannelAndConfig.initChannel(this, str);
        T1();
    }

    public void Q1() {
        runOnUiThread(new Runnable() { // from class: net.easyconn.carman.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55485b.a2();
            }
        });
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void R0() {
        super.R0();
        runOnUiThread(new Runnable() { // from class: net.easyconn.carman.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f53793b.v2();
            }
        });
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void S0() {
        super.S0();
        this.f53646e1.sendEmptyMessage(1999);
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void T0() {
        super.T0();
        K2();
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void U(boolean z6) {
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void U0() {
        super.U0();
        I2();
    }

    public void U1(int i7) {
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    v4.i.E();
                } else if (i7 != 4) {
                    if (i7 == 5) {
                        if (y3.b.f()) {
                            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.i0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f55514b.d2();
                                }
                            }, 500L);
                        } else {
                            v4.i.G("googlemap");
                        }
                    }
                } else if (!y3.b.h()) {
                    v4.i.G("twinspace");
                } else if (Config.isSdk()) {
                    v3.q.V(this);
                } else {
                    v3.m0.L(null);
                }
            } else if (y3.b.g()) {
                net.easyconn.carman.common.base.mirror.h.f().a(new SpotifyMusicListLayer());
            } else {
                v4.i.G(PalaceGridItemSpotify.KEY_SPOTIFY);
            }
        } else if (y3.b.f()) {
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58437b.c2();
                }
            }, 500L);
        } else {
            v4.i.G("mapbox");
        }
        z2.l.f60872a = 0;
    }

    public boolean W1() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        if (b0VarM.a0()) {
            return net.easyconn.carman.common.base.o0.z().O() || b0VarM.n();
        }
        return false;
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public x1.e X() {
        return new v(this);
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public int Y() {
        return net.easyconn.carman.ec.R.id.fl_container;
    }

    public boolean Y1() {
        return q2.h0.F().Q();
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public Handler Z() {
        return this.O0.f();
    }

    @Override // net.easyconn.carman.ec.EcBaseActivity
    public void b1() {
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.R();
        }
    }

    @Override // net.easyconn.carman.ec.EcBaseActivity
    public void c1() {
        if (!TextUtils.isEmpty(S1())) {
            R1();
            return;
        }
        L.ps("HomeActivity", "removeCover()->>>>>>");
        Z().removeCallbacks(this.f53651j1);
        Z().post(this.f53651j1);
    }

    @Override // x1.a
    public void f(int i7, boolean z6) {
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // x1.d
    public synchronized void g(e2.a aVar) {
    }

    @Override // i2.d
    public void h(String str) {
        z();
        MusicPlayerStatusManager.getInstance(this).pausePlayByPHONE();
        if (this.P0) {
            return;
        }
        this.Q0 = true;
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.g0();
        }
        net.easyconn.carman.common.base.mirror.l0.d().n();
    }

    @Override // i2.d
    public void i(String str) {
        MusicPlayerStatusManager.getInstance(this).pausePlayByPHONE();
        L.i("HomeActivity", "onPhoneAnswer: " + System.currentTimeMillis());
        if (this.P0) {
            return;
        }
        this.P0 = true;
        e4.b.a().b();
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.g0();
        }
        net.easyconn.carman.common.base.mirror.l0.d().n();
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void i0() {
        View currentFocus = getCurrentFocus();
        if (currentFocus == null || currentFocus.getWindowToken() == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    @Override // x1.c
    public void j(String str, int i7) {
    }

    @Override // x1.a
    public void k() {
        z0 z0Var = this.O0;
        if (z0Var != null) {
            z0Var.i(new Runnable() { // from class: net.easyconn.carman.q0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56785b.B0();
                }
            }, 0);
        }
    }

    @Override // x1.a
    public int l() {
        return net.easyconn.carman.ec.R.id.fl_container;
    }

    @Override // i2.d
    public void m() {
        MusicPlayerStatusManager.getInstance(this).resumePlayByPHONE();
        this.Q0 = false;
        this.P0 = false;
        e4.b.a().b();
        new Intent().putExtra("type", TtmlNode.END);
        B();
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void o0(IDevice iDevice) {
    }

    @Override // net.easyconn.carman.common.base.BaseProjectableActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        PhonePalaceGridRootView phonePalaceGridRootView;
        L.d("HomeActivity", "onActivityResult: " + i7 + SearchAddress.SEPARATOR + i8);
        super.onActivityResult(i7, i8, intent);
        if (i7 == 31) {
            return;
        }
        if (i7 == 10001 || i7 == 10008) {
            net.easyconn.carman.common.bluetoothpair.p.N().l0(i7, i8);
            return;
        }
        if (i7 == 3) {
            L.d("HomeActivity", "onActivityResult = requestCode = 3");
            h1.b.a(this);
            return;
        }
        if (i7 != 123) {
            if (i7 == 100001 && i8 == -1 && (phonePalaceGridRootView = this.X0) != null) {
                phonePalaceGridRootView.Q();
                return;
            }
            return;
        }
        B();
        L.d("HomeActivity", "onActivityResult, handle google sign in result, resultCode: " + i8);
        z2.l.g(GoogleSignIn.getSignedInAccountFromIntent(intent));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        L.p("HomeActivity", "onBackPressed");
        Dialog dialog = this.f54132f0;
        if (dialog != null && dialog.isShowing()) {
            this.f54132f0.dismiss();
            return;
        }
        Fragment fragmentG0 = g0();
        if (this.f54142p0.isShowing() && fragmentG0 == null && this.f54142p0.onBackPressed()) {
            return;
        }
        VirtualBaseDialog virtualBaseDialog = this.f54133g0;
        if (virtualBaseDialog != null && virtualBaseDialog.isShowing()) {
            this.f54133g0.dismiss(2);
            return;
        }
        i0();
        if (fragmentG0 != null) {
            if (!(fragmentG0 instanceof BaseFragment)) {
                super.onBackPressed();
                return;
            } else {
                if (((BaseFragment) fragmentG0).onBackPressed()) {
                    return;
                }
                y2();
                return;
            }
        }
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView == null || phonePalaceGridRootView.b0()) {
            return;
        }
        if (q2.h0.F().T()) {
            EventBus.getDefault().post(new g2.a(1800));
            this.X0.M();
        }
        R1();
    }

    @Override // net.easyconn.carman.common.base.BaseActivity, net.easyconn.carman.common.base.BaseProjectableActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        SystemWindowManager.INSTANCE.applyNavigationBarBackground(this, net.easyconn.carman.theme.dark.R.color.c_dock);
        getWindow().setSoftInputMode(32);
        super.onCreate(bundle);
        VoiceBridgeUtils.getImpl().addListener(getApplicationContext());
        net.easyconn.carman.common.l.d(this);
        l2.g.t(this);
        MirrorManagerAppCard.loadCardShowConfig();
        if (Config.isStandard()) {
            NotchScreenManager.getInstance().setDisplayInNotch(this);
        }
        this.f53649h1 = SystemClock.currentThreadTimeMillis();
        net.easyconn.carman.mirror.vm.a.c();
        String stringExtra = getIntent().getStringExtra("startMode");
        if (!TextUtils.isEmpty(stringExtra) && !stringExtra.equalsIgnoreCase("0")) {
            moveTaskToBack(true);
            try {
                Thread.sleep(8000L);
            } catch (InterruptedException e7) {
                L.e("HomeActivity", e7);
            }
        }
        PhonePalaceGridRootView phonePalaceGridRootView = new PhonePalaceGridRootView(this);
        this.X0 = phonePalaceGridRootView;
        this.f54139m0 = phonePalaceGridRootView;
        setContentView(phonePalaceGridRootView);
        getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: net.easyconn.carman.n0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return this.f56360a.o2(view, windowInsets);
            }
        });
        TranslucentStatusUtil.setTransparent(this);
        if (q2.h0.F().T()) {
            TranslucentStatusUtil.setTextDark(this, !MapThemeModeUtils.get().isNight());
        } else {
            TranslucentStatusUtil.setTextDark((Context) this, false);
        }
        this.f54142p0 = (BaseCoverLayout) findViewById(net.easyconn.carman.ec.R.id.layout_cover);
        SpeechUtils.getInstance().init(this);
        KeyboardStatus keyboardStatus = new KeyboardStatus(this);
        this.f53656o1 = keyboardStatus;
        keyboardStatus.init();
        z2(getIntent(), false);
        x2();
        if (q2.h0.K()) {
            EventBus.getDefault().register(this);
        }
        this.f53646e1.postDelayed(new g(), 3000L);
        this.S0 = new n();
        registerReceiver(this.S0, new IntentFilter("android.hardware.usb.action.USB_STATE"));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("net.easyconn.carman.speech");
        if (Config.get().isSandbox()) {
            intentFilter.addAction("net.easyconn.drivemode.opened");
            intentFilter.addAction("net.easyconn.drivemode.closed");
            intentFilter.addAction("net.easyconn.drivemode.undefine");
        }
        BroadcastReceiverUtils.registerReceiver(this, this.f53661t1, intentFilter);
        C2();
        B2();
        LocaleLanguageChangeReceiver.b(this.f53659r1);
        if (!TextUtils.isEmpty(getIntent().getStringExtra(TypedValues.TransitionType.S_FROM))) {
            G2(this);
        }
        T1();
        SpUtil.put(this, "which_music", MusicConstant.LOCAL_MUSIC);
        MusicUtils.INSTANCE.refreshMusicList(this, new AnonymousClass4());
        this.O0 = new z0(this);
        AccessoryManager.f().g(this, getIntent(), true);
        net.easyconn.carman.sdk_communication.h0.k(this).m().b(this.f53667z1);
        net.easyconn.carman.sdk_communication.h0.k(this).m().d(this.f53667z1);
        if (Build.VERSION.SDK_INT > 28) {
            h1.a.b(this);
        }
        f4.a.h().j(new g2(this));
        this.W0 = new a1(this);
        z2.t.l();
        y3.b.j();
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        if (b0VarM.n()) {
            if (!Config.isSdk() || !q2.h0.F().T() || !b0VarM.k0()) {
                L.d("HomeActivity", "onCreate pxc isConnecting, showCover");
                d1(BaseCoverLayout.ADD_COVER_FROM_ON_CREATE);
            } else if (!X1()) {
                d1(BaseCoverLayout.ADD_COVER_FROM_CARD_VIEW);
            }
        }
        net.easyconn.carman.speech.z.m(this);
        net.easyconn.carman.speech.x.f();
        net.easyconn.carman.speech.v vVar = new net.easyconn.carman.speech.v(this);
        this.Y0 = vVar;
        vVar.a();
        if (!SpUtil.getBoolean(this, "first_start", false)) {
            SpUtil.put(this, "first_start", Boolean.TRUE);
            i1.onAction(NewMotion.APP_FIRST_START.value, "");
        }
        if (q2.h0.K()) {
            if (this.U0 == null) {
                this.U0 = new ConfigBroadcastReceiver();
            }
            BroadcastReceiverUtils.registerReceiver(this, this.U0, new IntentFilter(ConfigBroadcastReceiver.BROADCAST_ACTION));
        }
        q2.h0.F().L(null);
        q2.h0.F().G0(new q2.u() { // from class: net.easyconn.carman.o0
            @Override // q2.u
            public final void a(String str) {
                HomeActivity.p2(str);
            }
        });
        q2.h0.F().q(this.f53647f1);
        q2.h0.F().N0();
        w2 w2Var = new w2(this);
        this.Z0 = w2Var;
        w2Var.l(new h());
        this.Z0.j();
        MapboxDataHelper.getInstance().init(new MapboxDataHelper.NaviStateChangeListener() { // from class: net.easyconn.carman.p0
            @Override // net.easyconn.carman.utils.MapboxDataHelper.NaviStateChangeListener
            public final void onChange(boolean z6) {
                this.f56395a.q2(z6);
            }
        });
        if (GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            V1();
        }
        b4.c.f().i(this);
        if (Config.isSdk()) {
            return;
        }
        VmFlowManager.K().D();
    }

    @Override // net.easyconn.carman.common.base.BaseActivity, net.easyconn.carman.common.base.BaseProjectableActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        ConfigBroadcastReceiver configBroadcastReceiver;
        L.e("HomeActivity", "destroy cost : " + (SystemClock.uptimeMillis() - this.f53665x1) + "ms");
        L.p("HomeActivity", "onDestroy()");
        l2.g.t(null);
        if (!Config.isSdk() && GoogleMapSdkBridge.getInstance().enableGoogleMap()) {
            ((NotificationManager) getSystemService(StepManeuver.NOTIFICATION)).cancelAll();
        }
        final boolean zN = net.easyconn.carman.sdk_communication.h0.k(this).m().n();
        q2.h0.F().z0(this.f53647f1);
        net.easyconn.carman.common.ftp.p.E().e0(null);
        net.easyconn.carman.common.ftp.p.E().m0(this.B1);
        boolean z6 = net.easyconn.carman.b.n().o() instanceof HomeActivity;
        L.d("HomeActivity", "isTopActivityHome = " + z6);
        if (q2.h0.K() && (configBroadcastReceiver = this.U0) != null) {
            unregisterReceiver(configBroadcastReceiver);
        }
        VMBridge.getImpl().releaseView();
        VMBridge.getImpl().shutdown();
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.onDestroy();
        }
        f4.a.h().release();
        net.easyconn.carman.speech.z.p(this);
        net.easyconn.carman.speech.v vVar = this.Y0;
        if (vVar != null) {
            vVar.b();
        }
        a1 a1Var = this.W0;
        if (a1Var != null) {
            a1Var.b();
        }
        net.easyconn.carman.sdk_communication.h0.k(this).m().y(this.f53667z1);
        net.easyconn.carman.sdk_communication.h0.k(this).m().A(this.f53667z1);
        a3.a aVar = this.f53650i1;
        if (aVar != null) {
            aVar.a();
        }
        ScanUtils.INSTANCE.get().destroy(this);
        L.p("HomeActivity", "homeActivity -----------------onDestroy--------");
        ForegroundService.J(this);
        n nVar = this.S0;
        if (nVar != null) {
            unregisterReceiver(nVar);
        }
        InstallAppBroadcastReceiver installAppBroadcastReceiver = this.T0;
        if (installAppBroadcastReceiver != null) {
            unregisterReceiver(installAppBroadcastReceiver);
            this.T0 = null;
        }
        KeyboardStatus keyboardStatus = this.f53656o1;
        if (keyboardStatus != null) {
            keyboardStatus.destroy();
        }
        unbindService(this.f53663v1);
        BroadcastReceiver broadcastReceiver = this.f53661t1;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        J2();
        LocaleLanguageChangeReceiver.c(this.f53659r1);
        this.f53646e1.removeCallbacksAndMessages(null);
        l2.i0.a();
        if (!z6) {
            i1.destroy();
            AccessibilityService accessibilityServiceA = AccessibilityResultService.a();
            if (h1.a.d(this) && accessibilityServiceA != null) {
                accessibilityServiceA.disableSelf();
            }
            k2.b.q(200, getApplicationContext());
            stopService(new Intent(this, (Class<?>) PackageService.class));
            if (this.R0 != null) {
                unbindService(this.f53664w1);
                stopService(new Intent(this, (Class<?>) SocketService.class));
                this.R0 = null;
            }
            i1.onKillProcess(this);
        }
        net.easyconn.carman.common.dialog.c.b();
        net.easyconn.carman.common.dialog.e.b();
        if (q2.h0.K()) {
            EventBus.getDefault().unregister(this);
        }
        super.onDestroy();
        MusicPlayerStatusManager.getInstance(this).abandonAudioFocusBySelf(1, null);
        w2 w2Var = this.Z0;
        if (w2Var != null) {
            w2Var.k();
        }
        VmFlowManager.K().p0("onDestroy");
        VM2RomPresenter.f56034i.m(getApplication());
        if (Config.isSdk()) {
            return;
        }
        b4.c.f().d();
        net.easyconn.carman.sdk_communication.h0.k(this).r();
        net.easyconn.carman.j.i().f(new Runnable() { // from class: net.easyconn.carman.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f58446b.r2(zN);
            }
        });
        JAdbd.getInstance().releaseJAdbd();
        System.exit(0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) {
        if (aVar != null && aVar.b() == 1010) {
            BaseCoverLayout baseCoverLayout = this.f54142p0;
            if (baseCoverLayout != null) {
                baseCoverLayout.addToInput((i2.a) aVar.a());
                return;
            }
            return;
        }
        if (aVar != null && aVar.b() == 1012) {
            if (net.easyconn.carman.common.base.o0.z().O() && this.f54142p0.getTopPageType() == BaseCoverLayout.a.PAGE_INPUT) {
                this.f54142p0.addToCover(BaseCoverLayout.ADD_COVER_FROM_HIDE_INPUT);
                return;
            } else {
                this.f54142p0.showSoftInput();
                return;
            }
        }
        if (aVar != null && aVar.b() == 1014) {
            E2();
        } else {
            if (aVar == null || aVar.b() != 1013 || aVar.a() == null) {
                return;
            }
            D2((ArrayList) aVar.a());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        L.e("HomeActivity", "=======onLowMemory=======");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        L.p("HomeActivity", "onNewIntent()->>>intent:" + intent);
        this.N0 = true;
        z2(intent, true);
        AccessoryManager.f().g(this, intent, false);
    }

    @Override // net.easyconn.carman.common.base.BaseActivity, net.easyconn.carman.common.base.BaseProjectableActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        L.p("HomeActivity", "onPause()---------------------");
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.f0();
        }
        z0 z0Var = this.O0;
        if (z0Var != null) {
            z0Var.j();
        }
        if (!E1) {
            KeyboardStatus.hideKeyboard(this);
        }
        this.N0 = false;
        this.f53646e1.sendEmptyMessage(1999);
        net.easyconn.carman.j.i().n(this.f53655n1);
        net.easyconn.carman.common.base.o0.z().q0(net.easyconn.carman.common.base.o0.z().T());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        net.easyconn.carman.common.ftp.p.E().e0(this.C1);
        net.easyconn.carman.common.ftp.p.E().c0(this.B1);
        net.easyconn.carman.common.ftp.p.E().n0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i7, strArr, iArr);
        L.d("HomeActivity", "requestCode = " + i7 + ", permissions = " + Arrays.asList(strArr) + ", grantResults = " + Arrays.asList(iArr));
        if (i7 == 10025) {
            net.easyconn.carman.common.bluetoothpair.p.N().r0(i7, iArr);
            return;
        }
        if (i7 != 10024 && i7 == 10029) {
            l2.v vVarM = l2.v.m(this);
            this.f53648g1 = vVarM;
            vVarM.i(this);
            this.f53648g1.v();
        }
    }

    @Override // net.easyconn.carman.common.base.BaseActivity, net.easyconn.carman.common.base.BaseProjectableActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        L.p("HomeActivity", "onResume()---------------------");
        l2.a.a().c(getLocalClassName());
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.i0();
        }
        if (this.X0 != null) {
            L.d("HomeActivity", "getDirectStartType():" + S1());
            this.X0.o0(S1());
        }
        this.N0 = true;
        k2.b.q(200, getApplicationContext());
        this.O0.i(this.f53655n1, 1000);
        F2();
        L.p("HomeActivity", "thread:" + Thread.currentThread().getName() + " HomeActivity:onCreate()->HomeActivity:onResume()---time:" + (SystemClock.currentThreadTimeMillis() - this.f53649h1));
        I2();
        M1();
        if (this.L0.isEmpty()) {
            return;
        }
        for (int i7 = 0; i7 < this.L0.size(); i7++) {
            try {
                ((Callable) this.L0.get(i7)).call();
            } catch (Exception e7) {
                L.e("HomeActivity", e7);
            }
        }
        this.L0.clear();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        OpenAndSafeDriveAppState.getInstance().onActivityStart(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        l2.a.a().d();
        L.i("HomeActivity", "onStop");
        if (Config.isSdk()) {
            return;
        }
        N1();
    }

    @Override // net.easyconn.carman.common.base.BaseProjectableActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i7) {
        super.onTrimMemory(i7);
        L.e("HomeActivity", "=======onTrimMemory=======");
    }

    @Override // net.easyconn.carman.common.base.BaseActivity, net.easyconn.carman.common.base.BaseProjectableActivity
    public void p(boolean z6) {
        boolean z7;
        boolean z8;
        L.d("HomeActivity", "OnEasyConnect: " + z6);
        super.p(z6);
        PhonePalaceGridRootView phonePalaceGridRootView = this.X0;
        if (phonePalaceGridRootView != null) {
            phonePalaceGridRootView.h0(z6);
        }
        CoverStateView topView = t().getTopView();
        if (topView != null) {
            topView.onEasyConnect(z6);
        }
        f4.a.h().p(z6);
        sendBroadcast(new Intent("easyconn_version_update_last_change"));
        boolean z9 = false;
        if (z6) {
            if (!Config.isStandard()) {
                ECUtils.checkSplitMapScreen(this);
            } else if (g0() instanceof MapboxFragment) {
                MapboxUtils.showMapboxPresentation(this);
            }
            B();
            HashMap map = new HashMap();
            map.put("channel-name", StatsUtils.getChannelName(this));
            map.put("connect-flavor", net.easyconn.carman.sdk_communication.b0.f0() ? "前装" : "后装");
            L.d("HomeActivity", "OnEasyConnect: statsMap: " + map);
            i1.onAction(NewMotion.HOME_CAR_MACHINE_CONNECT.value, map);
            if (OverSeaHelper.getInstance().noWhiteAndBlack(this)) {
                h1.b.a(this);
            } else {
                runOnUiThread(new i());
            }
            if (this.N0) {
                net.easyconn.carman.common.base.o0.z().q0(net.easyconn.carman.common.base.o0.z().T());
            }
            try {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                if (defaultAdapter != null) {
                    if (defaultAdapter.isEnabled()) {
                        z8 = defaultAdapter.getProfileConnectionState(1) == 2;
                        z7 = defaultAdapter.getProfileConnectionState(2) == 2;
                    } else {
                        z7 = false;
                        z8 = false;
                    }
                    NewMotion newMotion = NewMotion.GLOBAL_STATUS;
                    i1.onAction(newMotion.value, "A2DP_" + z7);
                    i1.onAction(newMotion.value, "HEADSET_" + z8);
                }
            } catch (Throwable th) {
                L.e("HomeActivity", th);
            }
            l2.s.c().h();
            z2.b.f().c();
            boolean zG0 = net.easyconn.carman.sdk_communication.h0.k(this).m().g0();
            if (BluetoothUtil.isBlueToothHeadsetConnected() || BluetoothUtil.isBlueToothA2DPConnected()) {
                L.d("HomeActivity", "bluetooth is connected");
                if (zG0) {
                    moveTaskToBack(true);
                }
            } else {
                net.easyconn.carman.common.bluetoothpair.p.N().p0(null, -1, false);
                if (zG0) {
                    moveTaskToBack(true);
                    if (Build.VERSION.SDK_INT >= 30) {
                        Toast.makeText(this, net.easyconn.carman.common.R.string.not_connect_bt_hint, 1).show();
                    } else {
                        l2.e.g(this, getString(net.easyconn.carman.common.R.string.not_connect_bt_hint));
                    }
                }
            }
        } else {
            net.easyconn.carman.common.base.o0.z().m("HomeActivity OnEasyDisconnect");
            i1.onAction(NewMotion.HOME_CAR_MACHINE_DISCONNECT.value, StatsUtils.getChannelName(this));
            net.easyconn.carman.j.i().f(this.f53652k1);
            l2.s.c().g();
        }
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        boolean z10 = b0VarM.n() && !z6;
        if (!b0VarM.n() && z6) {
            z9 = true;
        }
        L.d("HomeActivity", "isPxcDataDisconnect: " + z10 + ", isRVDataConnect: " + z9);
        if (z9) {
            d1(BaseCoverLayout.ADD_COVER_FROM_PXC_CONNECT);
        } else if (z6 || b0VarM.n()) {
            L.d("HomeActivity", "PXCForRV isConnecting or pxcForCar is connecting");
        } else {
            c1();
        }
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void p0(IDevice iDevice, int i7) {
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void r0() {
        F0();
        BleConnectPresenter.getInstance().clearPairInfo();
    }

    @Override // net.easyconn.carman.ec.EcBaseActivity, net.easyconn.carman.common.base.BaseActivity
    public void s0() {
        net.easyconn.carman.common.base.mirror.f fVarK;
        super.s0();
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55317b.s2();
            }
        });
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(this).m();
        if (!net.easyconn.carman.common.base.a3.f54188b) {
            b0VarM.n();
        }
        if (!net.easyconn.carman.sdk_communication.h0.k(this).m().n()) {
            this.V0 = false;
            Q1();
            net.easyconn.carman.common.base.o0.z().j0();
            net.easyconn.carman.common.base.mirror.l0.d().q();
        }
        if (b0VarM.n()) {
            if (ECUtils.checkHUID(this)) {
                L.d("HomeActivity", "onPXCConnectStateChange showCover");
                d1(BaseCoverLayout.ADD_COVER_FROM_PXC_CONNECT);
            }
            if (b0VarM.k0()) {
                if (q2.h0.F().T()) {
                    this.X0.n0(Boolean.TRUE);
                } else if ((net.easyconn.carman.common.base.mirror.h.f().k() instanceof net.easyconn.carman.mirror.l0) && (fVarK = net.easyconn.carman.common.base.mirror.h.f().k()) != null) {
                    ((net.easyconn.carman.mirror.l0) fVarK).S(true);
                }
            }
        } else {
            if (q2.h0.F().T()) {
                this.X0.n0(Boolean.FALSE);
            }
            c1();
        }
        List<Fragment> listF0 = f0();
        if (listF0 == null || listF0.isEmpty()) {
            return;
        }
        for (Fragment fragment : listF0) {
            if (fragment instanceof BaseFragment) {
                ((BaseFragment) fragment).onPXCConnectStateChange(b0VarM.n());
            }
        }
    }

    @Override // net.easyconn.carman.common.base.BaseActivity
    public void u0(net.easyconn.carman.common.base.h1 h1Var) {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (net.easyconn.carman.sdk_communication.h0.k(this).m().d0()) {
            if (h1Var == net.easyconn.carman.common.base.h1.TRUE_MIRROR) {
                c1();
            } else if (h1Var == net.easyconn.carman.common.base.h1.SPLIT_SCREEN) {
                d1("onProjectionTypeChanged");
            }
        } else if (b0VarM.U0()) {
            if (h1Var == net.easyconn.carman.common.base.h1.SPLIT_SCREEN) {
                d1("supportFloatingMirror change SPLIT_SCREEN");
            } else if (h1Var == net.easyconn.carman.common.base.h1.TRUE_MIRROR && net.easyconn.carman.common.base.o0.z().l() && (OpenMirrorAppBridge.getImpl().isFloatMirror() || b0VarM.d0())) {
                c1();
                L.d("HomeActivity", "supportFloatingMirror or trueMirror removeCover");
            }
        }
        F0();
    }

    public void w2(boolean z6) {
        VirtualBaseDialog virtualBaseDialog;
        List<Fragment> listF0 = f0();
        if (listF0 != null && !listF0.isEmpty()) {
            for (Fragment fragment : listF0) {
                if (fragment instanceof BaseFragment) {
                    ((BaseFragment) fragment).onWifiDirectChange(z6);
                }
            }
        }
        if (z6 && (virtualBaseDialog = this.f54133g0) != null && virtualBaseDialog.isShowing()) {
            this.f54133g0.dismiss();
            L.i("HomeActivity", "dismiss wifi direct dialog when wifi direct connected");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageEvent messageEvent) {
        L.d("HomeActivity", "type: " + messageEvent.getType());
        if (messageEvent.getType() == MessageType.STOP_NAVIGATION) {
            net.easyconn.carman.speech.x.f().j();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (TextUtils.equals(str, "http_login_success_vip_info")) {
            U1(z2.l.f60872a);
        }
    }
}
