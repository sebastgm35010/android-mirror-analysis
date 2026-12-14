package q2;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.projection.MediaProjection;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.SPUtils;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.enums.ShowGroupMode;
import com.carbit.map.sdk.enums.ShowTrackMode;
import com.carbit.map.sdk.utils.CarbitMapModeManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import me.weishu.reflection.Reflection;
import me.weishu.reflection.ReflectionU;
import net.easyconn.carman.HomeActivity;
import net.easyconn.carman.NetworkReceiver;
import net.easyconn.carman.TrueMirrorService;
import net.easyconn.carman.bridge.MapBoxNaviBridge;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.bridge.VmFloatBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.common.base.l2;
import net.easyconn.carman.common.base.mirror.MirrorStandardNoTitleDialog;
import net.easyconn.carman.common.base.y2;
import net.easyconn.carman.common.base.z0;
import net.easyconn.carman.common.httpapi.HttpPsnActivateFunctionApi;
import net.easyconn.carman.common.httpapi.HttpPsnDeviceApiBase;
import net.easyconn.carman.common.httpapi.model.AcquireRightModel;
import net.easyconn.carman.common.httpapi.response.AcquireRightResponse;
import net.easyconn.carman.common.httpapi.response.GetDeviceFunctionResponse;
import net.easyconn.carman.common.httpapi.response.OrderListResponse;
import net.easyconn.carman.h1;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.music.SpotifyMusicManager;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.BleConnectPresenter;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.MapThemeModeUtils;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.GoogleThirdView;
import net.easyconn.carman.view.MirrorMapBoxView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.wlf.filedownloader.FileDownloadConfiguration;
import org.wlf.filedownloader.FileDownloader;
import org.wlf.filedownloader.base.WLFLog;

/* JADX INFO: loaded from: classes7.dex */
public class h0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static h0 f59889v;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f59897h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private u f59901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private m2.d f59902m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private net.easyconn.carman.common.g f59905p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private GoogleThirdView f59908s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MirrorMapBoxView f59909t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g2.a f59910u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f59891b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f59892c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f59893d = 250;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f59894e = 280;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f59895f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f59896g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f59898i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f59899j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f59900k = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final s2.a f59903n = new s2.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final r2.d f59904o = new r2.d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m2.d f59906q = new d();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicBoolean f59907r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f59890a = true;

    class a extends i2.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f59911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f59912b;

        a(Function0 function0, Function0 function1) {
            this.f59911a = function0;
            this.f59912b = function1;
        }

        @Override // i2.h
        public void onCancelClick() {
            Function0 function0 = this.f59912b;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // i2.h
        public void onEnterClick() {
            Function0 function0 = this.f59911a;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    class b extends i2.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f59914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MirrorStandardNoTitleDialog f59915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0 f59916c;

        b(Function1 function1, MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog, Function0 function0) {
            this.f59914a = function1;
            this.f59915b = mirrorStandardNoTitleDialog;
            this.f59916c = function0;
        }

        @Override // i2.h
        public void onCancelClick() {
            Function0 function0 = this.f59916c;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // i2.h
        public void onEnterClick() {
            Function1 function1 = this.f59914a;
            if (function1 != null) {
                function1.invoke(Float.valueOf(this.f59915b.getRatingValue()));
            }
        }
    }

    class c implements WLFLog.LogCallback {
        c() {
        }

        @Override // org.wlf.filedownloader.base.WLFLog.LogCallback
        public void log(int i7, String str, String str2) {
            L.log(i7, str, str2);
        }

        @Override // org.wlf.filedownloader.base.WLFLog.LogCallback
        public void logStack(String str, String str2) {
            L.ps(str, str2);
        }

        @Override // org.wlf.filedownloader.base.WLFLog.LogCallback
        public void log(String str, Throwable th) {
            L.e(str, th);
        }
    }

    class d extends m2.d {
        d() {
        }

        @Override // m2.d
        public void h(n5.a aVar, String str) {
            L.d("EcManager", str);
        }

        @Override // m2.d
        public void i(int i7, String str) {
            L.d("EcManager", "onError: " + i7 + " , " + str);
        }

        @Override // m2.d
        public void j(n5.b bVar, String str) {
            L.d("EcManager", str);
        }

        @Override // m2.d
        public void k(n5.c cVar, String str) {
            L.d("EcManager", str);
        }

        @Override // m2.d
        public void l(n5.a aVar, String str) {
            L.d("EcManager", str);
        }

        @Override // m2.d
        public void m(int i7, String str) {
            L.d("EcManager", "onSuccess: " + i7 + " , " + str);
        }
    }

    class e implements Function1 {
        e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(String str) {
            net.easyconn.carman.speech.x.f().l(str, null, true);
            return null;
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f59927b;

        g(Function0 function0) {
            this.f59927b = function0;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f59927b.invoke();
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f59929b;

        h(Function0 function0) {
            this.f59929b = function0;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f59929b.invoke();
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f59931b;

        i(Function0 function0) {
            this.f59931b = function0;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f59931b.invoke();
        }
    }

    class k implements Function1 {
        k() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(String str) {
            net.easyconn.carman.common.base.mirror.v.j(str);
            return null;
        }
    }

    class l implements Function1 {
        l() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(String str) {
            net.easyconn.carman.common.base.mirror.y.e(null);
            return null;
        }
    }

    class m implements Function0 {
        m() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke() {
            net.easyconn.carman.common.base.mirror.y.b();
            return null;
        }
    }

    private h0() {
    }

    private void C0() {
        net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().C0("start true mirror", MusicPlayerStatusManager.isOriginalPlaying());
    }

    private void D0() {
        j4.z zVar = new j4.z(net.easyconn.carman.common.base.x.a());
        zVar.b(101, 1, 2048);
        net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().e(zVar);
    }

    public static h0 F() {
        if (f59889v == null) {
            synchronized (h0.class) {
                try {
                    if (f59889v == null) {
                        f59889v = new h0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f59889v;
    }

    private void F0() {
        L.d("EcManager", "setCarbitMapViewDialogStyle " + U());
        if (!K() || U()) {
            s();
            return;
        }
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        carbitMapSDK.setShowToastCallback(new k());
        carbitMapSDK.setShowLoadingCallback(new l());
        carbitMapSDK.setDismissLoadingCallback(new m());
        carbitMapSDK.setShowConfirmDialog(new Function6() { // from class: q2.b0
            @Override // kotlin.jvm.functions.Function6
            public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return this.f59872b.e0((CharSequence) obj, (CharSequence) obj2, (CharSequence) obj3, (CharSequence) obj4, (Function0) obj5, (Function0) obj6);
            }
        });
        carbitMapSDK.setShowRatingBarConfirmDialog(new Function5() { // from class: q2.c0
            @Override // kotlin.jvm.functions.Function5
            public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return this.f59874b.f0((CharSequence) obj, (CharSequence) obj2, (CharSequence) obj3, (Function1) obj4, (Function0) obj5);
            }
        });
    }

    private void J() {
        int iV = net.easyconn.carman.sdk_communication.b0.V();
        Application applicationA = net.easyconn.carman.common.base.x.a();
        L.d("EcManager", "handleWifiDirectWhenPXCDisconnect, transportType:" + iV + ", mWifiDirectConnected = " + a3.f54188b);
        a3.e(applicationA);
        a3.f54188b = false;
        if (!net.easyconn.carman.b.n().q()) {
            L.d("EcManager", "app is background");
        } else {
            y2.q(applicationA).j();
            l2.j(applicationA).F(false);
        }
    }

    public static boolean K() {
        return MapBoxNaviBridge.getInstance().enableMapBox();
    }

    private void M(Context context) {
        if (this.f59890a) {
            WLFLog.setLogCallback(new c());
            FileDownloadConfiguration.Builder builder = new FileDownloadConfiguration.Builder(context);
            builder.configFileDownloadDir(l2.w.a(context, "download"));
            builder.configDownloadTaskSize(3);
            builder.configRetryDownloadTimes(0);
            builder.configDebugMode(false);
            FileDownloader.init(builder.build());
        }
    }

    private void N(Application application, String str) {
        if (this.f59890a && K()) {
            CarbitMapModeManager.isFullView = true;
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            carbitMapSDK.initializeMapbox(application, str, true);
            carbitMapSDK.setOfflineEnable(false);
            MapThemeModeUtils.get().setOutMode(MapThemeModeUtils.get().getOutMode());
            MapThemeModeUtils.get().setMode(carbitMapSDK.isDarkMode());
            carbitMapSDK.setSkinChangedListeners(new Function1() { // from class: q2.y
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.f60002b.Y((Boolean) obj);
                }
            });
            carbitMapSDK.setRightLimit(false);
            carbitMapSDK.setGroupEnable(false);
            if (Config.isSdk() && !m2.e.h().M()) {
                carbitMapSDK.setRouteTypeEnable(false);
            }
            carbitMapSDK.setNavigationSpeechCallback(new e());
            carbitMapSDK.setShowTrackMode(ShowTrackMode.NONE);
            carbitMapSDK.setVerifyStoragePermissionBlock(new Function1() { // from class: q2.z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return h0.a0((Function0) obj);
                }
            });
            carbitMapSDK.setVerifyTrackPermissionBlock(new Function2() { // from class: q2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return this.f59870b.b0((Integer) obj, (Function0) obj2);
                }
            });
            carbitMapSDK.setVerifyGroupPermissionBlock(new j());
        }
    }

    private void O(String str, String str2) {
        if (this.f59890a) {
            SpotifyMusicManager.CLIENT_ID = str;
            SpotifyMusicManager.REDIRECT_URI = str2;
        }
    }

    private void O0() {
        r rVar = this.f59897h;
        if (rVar != null) {
            rVar.P(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void V(Context context) {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(context).m();
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = b0VarM.M();
        if (ecp_c2p_client_infoM != null) {
            ClientVerify.addRefuseList(ecp_c2p_client_infoM.w());
            net.easyconn.carman.sdk_communication.s.D().s(b0VarM.l());
        }
        L.d("EcManager", "close pxc connections");
        b0VarM.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit W(Boolean bool) {
        L.d("EcManager", "init: dispatchCallback " + bool);
        BleConnectPresenter.getInstance().init();
        BleConnectPresenter.getInstance().preInit();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(Boolean bool) {
        MapThemeModeUtils.get().setMode(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit Y(final Boolean bool) {
        L.d("EcManager", "setSkinChangedListeners: aBoolean = " + bool);
        if (MapThemeModeUtils.get().isNight() == bool.booleanValue()) {
            return null;
        }
        net.easyconn.carman.j.p(new Runnable() { // from class: q2.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f59881b.X(bool);
            }
        });
        EventBus.getDefault().post(new g2.a(1703));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Z(Function0 function0, boolean z6) {
        if (z6) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit a0(final Function0 function0) {
        PermissionCheck.startCheckPermission(7, new PermissionCheck.RequestResultListener() { // from class: q2.d0
            @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
            public final void onResult(boolean z6) {
                h0.Z(function0, z6);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit b0(Integer num, Function0 function0) {
        net.easyconn.carman.b.n().o();
        int i7 = num.intValue() == 2 ? 200 : 0;
        f fVar = new f(function0, i7);
        this.f59905p = fVar;
        if (!Config.isSdk() || !m2.e.b().f()) {
            net.easyconn.carman.j.q(new i(function0), i7);
        } else if (num.intValue() == 1) {
            net.easyconn.carman.j.q(new h(function0), i7);
        } else {
            if (!SpUtil.contains(net.easyconn.carman.common.base.x.a(), "token_psn")) {
                if (F().E() != null) {
                    F().E().g().onError(101811, "Please bind the vehicle");
                }
                return null;
            }
            Application applicationA = net.easyconn.carman.common.base.x.a();
            m5.b bVar = m5.b.MAPBOX_MAP;
            if (SpUtil.getBoolean(applicationA, bVar.value, true)) {
                p(new String[]{bVar.value}, fVar);
                return null;
            }
            Application applicationA2 = net.easyconn.carman.common.base.x.a();
            m5.b bVar2 = m5.b.MAPBOX_TRACK;
            if (SpUtil.getBoolean(applicationA2, bVar2.value, true)) {
                p(new String[]{bVar2.value}, fVar);
                return null;
            }
            net.easyconn.carman.j.q(new g(function0), i7);
            o(new String[]{bVar2.value});
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(final FragmentActivity fragmentActivity) {
        if (net.easyconn.carman.common.base.o0.z().l()) {
            net.easyconn.carman.common.base.o0.z().C0(true);
        } else {
            if (this.f59907r.get()) {
                return;
            }
            this.f59907r.set(true);
            TrueMirrorService.n(fragmentActivity, new z0() { // from class: q2.g0
                @Override // net.easyconn.carman.common.base.z0
                public final void a(MediaProjection mediaProjection, int i7) {
                    this.f59887a.d0(fragmentActivity, mediaProjection, i7);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(FragmentActivity fragmentActivity, MediaProjection mediaProjection, int i7) {
        this.f59907r.set(false);
        if (mediaProjection == null) {
            y0();
            return;
        }
        net.easyconn.carman.common.base.o0.z().C0(true);
        D0();
        if (net.easyconn.carman.common.base.o0.z().O()) {
            return;
        }
        net.easyconn.carman.sdk_communication.h0.k(fragmentActivity.getApplicationContext()).m().f1(" requestMirrorProjection() onResult");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit e0(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function0 function0, Function0 function1) {
        MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog = (MirrorStandardNoTitleDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardNoTitleDialog.class);
        if (mirrorStandardNoTitleDialog == null) {
            return null;
        }
        mirrorStandardNoTitleDialog.setContent(String.valueOf(charSequence2));
        mirrorStandardNoTitleDialog.setCanceledOnTouchOutside(false);
        mirrorStandardNoTitleDialog.setEnterText(String.valueOf(charSequence3));
        mirrorStandardNoTitleDialog.setCancelText(String.valueOf(charSequence4));
        mirrorStandardNoTitleDialog.setActionListener(new a(function0, function1));
        mirrorStandardNoTitleDialog.show();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit f0(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1 function1, Function0 function0) {
        MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog = (MirrorStandardNoTitleDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardNoTitleDialog.class);
        if (mirrorStandardNoTitleDialog == null) {
            return null;
        }
        mirrorStandardNoTitleDialog.setCanceledOnTouchOutside(false);
        mirrorStandardNoTitleDialog.setTitle(String.valueOf(charSequence));
        mirrorStandardNoTitleDialog.setEnterText(String.valueOf(charSequence2));
        mirrorStandardNoTitleDialog.setCancelText(String.valueOf(charSequence3));
        mirrorStandardNoTitleDialog.showRatingBar();
        mirrorStandardNoTitleDialog.setActionListener(new b(function1, mirrorStandardNoTitleDialog, function0));
        mirrorStandardNoTitleDialog.show();
        return null;
    }

    private void i0() {
        Iterator it = this.f59900k.iterator();
        while (it.hasNext()) {
            ((i0) it.next()).onStatusChanged(3);
        }
        OpenMirrorAppBridge.getImpl().setShowMirrorControlToast(true);
        F0();
    }

    private void j0() {
        h1.e().i();
        Iterator it = this.f59900k.iterator();
        while (it.hasNext()) {
            ((i0) it.next()).onStatusChanged(4);
        }
    }

    private void l0() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        if (OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.U0()) {
            OpenMirrorAppBridge.getImpl().setFloatMirror(true);
            j4.z zVar = new j4.z(net.easyconn.carman.common.base.x.a());
            zVar.a(21, 1);
            b0VarM.e(zVar);
        }
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO != null && net.easyconn.carman.sdk_communication.h0.k(activityO).m().g0()) {
            activityO.moveTaskToBack(true);
        }
        C0();
        OpenMirrorAppBridge.getImpl().checkShowMirrorControlToast();
    }

    private void m0() {
        this.f59899j.set(true);
        Iterator it = this.f59900k.iterator();
        while (it.hasNext()) {
            ((i0) it.next()).onStatusChanged(1);
        }
        o0();
    }

    private void n0() {
        this.f59899j.set(false);
        Iterator it = this.f59900k.iterator();
        while (it.hasNext()) {
            ((i0) it.next()).onStatusChanged(2);
        }
        p0();
        s();
    }

    private void o0() {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(applicationA).m();
        ClientVerify.saveWifiDirectAddress(net.easyconn.carman.common.base.x.a());
        l2.j(applicationA).z();
        net.easyconn.carman.common.base.o0.z().q0(net.easyconn.carman.common.base.o0.z().T());
        if (b0VarM.d0() && b0VarM.U0()) {
            OpenMirrorAppBridge.getImpl().setFloatMirror(true);
        }
    }

    private void p0() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
        net.easyconn.carman.common.bluetoothpair.p.N().o0();
        OpenMirrorAppBridge.getImpl().setFloatMirror(false);
        b0VarM.E0(false);
        b0VarM.I0(true);
        b0VarM.B0();
        J();
        if (VmFloatBridge.getImpl().isFloatMirror()) {
            if (net.easyconn.carman.common.base.mirror.h.f().k() instanceof v3.x) {
                net.easyconn.carman.common.base.mirror.h.f().p();
            }
            VmFloatBridge.getImpl().setFloatMirror(false);
        }
    }

    private void q0(String str) {
        u uVar = this.f59901l;
        if (uVar != null) {
            uVar.a(str);
        }
    }

    private void s() {
        if (K()) {
            L.d("EcManager", "cancelCarbitMapViewDialogStyle");
            if (EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().unregister(this);
            }
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            carbitMapSDK.setShowToastCallback(null);
            carbitMapSDK.setShowLoadingCallback(null);
            carbitMapSDK.setDismissLoadingCallback(null);
            carbitMapSDK.setShowConfirmDialog(null);
            carbitMapSDK.setShowRatingBarConfirmDialog(null);
        }
    }

    private void u0(Application application, String str, String str2, String str3, m2.a aVar) {
        if (this.f59890a) {
            if (TextUtils.isEmpty(str3) && Config.isSdk()) {
                throw new RuntimeException("int key is empty");
            }
            String strE = f2.a.e(application);
            x0(application, str, str2, str3, aVar);
            L.e("EcManager", "preInit() currentProcessName: " + strE);
            if (strE.equalsIgnoreCase(application.getPackageName())) {
                k0.c(application);
                net.easyconn.carman.b.n().w(application);
                l2.j(application).B(application);
            }
            if (!Config.isSdk() && (application.getApplicationInfo().flags & 2) == 0) {
                f2.b.e0();
            }
            try {
                if (aVar == null) {
                    L.e("EcManager", "preInit config == null");
                } else if (aVar.a() != null) {
                    N(application, aVar.a().a());
                    O(aVar.a().c(), aVar.a().b());
                } else {
                    L.e("EcManager", "preInit getThirdKeyConfig == null");
                }
            } catch (Exception e7) {
                L.e("EcManager", "preInit fail " + e7);
            }
            M(application);
        }
    }

    private void v0(Application application, String str, String str2, String str3, m2.b bVar) {
        u0(application, str, str2, str3, null);
    }

    private void w0(Application application, String str, String str2, m2.i iVar) {
        u0(application, str, str2, null, new m2.a.C0265a().b(iVar).a());
    }

    private void x0(Application application, String str, String str2, String str3, m2.a aVar) {
        if (this.f59890a) {
            if (this.f59898i.get()) {
                L.e("EcManager", "skip init");
                return;
            }
            this.f59898i.set(true);
            ReflectionU.a(application);
            net.easyconn.carman.common.base.x.b(application);
            Config.preInit(application, str, str2);
            k3.c cVar = new k3.c();
            cVar.g(f2.a.g(application));
            j3.d.f48427a.b(cVar);
            Config.preInit(application, str, str2);
            m2.e.b().g(str3, aVar);
            BleConnectPresenter.getInstance().preInit();
            if (Config.isSdk()) {
                VMBridge.getImpl().loadSupportVmSwitch("preInit");
            } else {
                VM2Bridge.getImpl().loadSupportVmSwitch("preInit");
            }
        }
    }

    public static r2.e y() {
        return F().f59904o;
    }

    public static s2.b z() {
        return F().f59903n;
    }

    public r A() {
        return this.f59897h;
    }

    public void A0() {
        if (this.f59890a) {
            new HttpPsnDeviceApiBase(E().g()).requestAcquireRight();
        }
    }

    public v B() {
        return null;
    }

    public void B0(final FragmentActivity fragmentActivity) {
        if (this.f59890a) {
            net.easyconn.carman.j.p(new Runnable() { // from class: q2.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59999b.c0(fragmentActivity);
                }
            });
        }
    }

    public g2.a C() {
        return this.f59910u;
    }

    public GoogleThirdView D() {
        return this.f59908s;
    }

    public m2.d E() {
        if (!this.f59890a) {
            return null;
        }
        m2.d dVar = this.f59902m;
        return dVar == null ? this.f59906q : dVar;
    }

    public void E0(Application application) {
        net.easyconn.carman.common.base.x.b(application);
    }

    public MirrorMapBoxView G() {
        return this.f59909t;
    }

    public void G0(u uVar) {
        if (this.f59890a) {
            this.f59901l = uVar;
        }
    }

    public boolean H() {
        return SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), m5.b.MAPBOX_MAP.value, true);
    }

    public void H0(GoogleThirdView googleThirdView) {
        this.f59908s = googleThirdView;
    }

    public boolean I() {
        return SpUtil.contains(net.easyconn.carman.common.base.x.a(), "token_psn");
    }

    public void I0(boolean z6) {
        this.f59896g = z6;
    }

    public void J0(MirrorMapBoxView mirrorMapBoxView) {
        this.f59909t = mirrorMapBoxView;
    }

    public boolean K0(boolean z6) {
        if (!this.f59890a || !K()) {
            return false;
        }
        if (!m2.e.h().s()) {
            L.e("EcManager", "sdk dispatcher not support function");
            return false;
        }
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        carbitMapSDK.setShowTrackMode(z6 ? ShowTrackMode.ONLINE : ShowTrackMode.NONE);
        carbitMapSDK.setShowGroupMode(z6 ? ShowGroupMode.ONLINE : ShowGroupMode.NONE);
        carbitMapSDK.setGroupEnable(z6);
        return true;
    }

    public void L(m2.g gVar) {
        if (this.f59890a) {
            m2.c.f53529g.b(new Function1() { // from class: q2.f0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return h0.W((Boolean) obj);
                }
            });
            m2.e.b().c(null);
            p0.e(net.easyconn.carman.common.base.x.a());
            NetworkReceiver.a().d(net.easyconn.carman.common.base.x.a());
            SpUtil.put(net.easyconn.carman.common.base.x.a(), SPConstant.SP_ACCESSIBILITY_CONTROL, Boolean.TRUE);
            if (this.f59897h == null) {
                this.f59897h = new r();
            }
        }
    }

    public void L0(g2.a aVar) {
        if (l2.z.k()) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.not_support_operation_unlock_screen);
            return;
        }
        Activity activityO = net.easyconn.carman.b.n().o();
        if (!(activityO instanceof HomeActivity) && this.f59909t == null && this.f59908s == null) {
            this.f59910u = aVar;
            Intent intent = new Intent();
            intent.setAction("show_cover_input");
            intent.setComponent(l2.g.c(activityO));
            activityO.startActivity(intent);
        }
    }

    public boolean M0() {
        return this.f59895f && this.f59896g;
    }

    public void N0() {
        r rVar;
        if (this.f59890a && (rVar = this.f59897h) != null) {
            rVar.P(true);
        }
    }

    public boolean P() {
        return m2.e.b().f() || m2.e.b().e();
    }

    public void P0() {
        r rVar;
        if (this.f59890a && (rVar = this.f59897h) != null) {
            rVar.S();
        }
    }

    public boolean Q() {
        r rVar = this.f59897h;
        if (rVar != null) {
            return rVar.D();
        }
        return false;
    }

    public void Q0() {
        r rVar = this.f59897h;
        if (rVar != null) {
            rVar.V();
        }
    }

    public boolean R() {
        return MapHelper.isOpenGoogleTime;
    }

    public boolean S() {
        return this.f59899j.get();
    }

    public boolean T() {
        return SPUtils.getInstance().getBoolean("SUPPORT_HOME_MAP", false);
    }

    public boolean U() {
        r rVar = this.f59897h;
        if (rVar != null) {
            return rVar.E();
        }
        return false;
    }

    public void h0() {
        net.easyconn.carman.speech.x.f().i();
        l2.v.m(net.easyconn.carman.common.base.x.a()).w();
        this.f59900k.clear();
        P0();
        p0.d(net.easyconn.carman.common.base.x.a());
        NetworkReceiver.a().e(net.easyconn.carman.common.base.x.a());
        r rVar = this.f59897h;
        if (rVar != null) {
            rVar.J();
            this.f59897h = null;
        }
        AppIconCacheContainer.getInstance().release();
    }

    public void k0() {
        AppIconCacheContainer.getInstance().onLowMemory();
    }

    public void o(String[] strArr) {
        if (this.f59890a) {
            new HttpPsnActivateFunctionApi(E().g()).activateFunction(strArr);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) {
        if (aVar == null || aVar.b() != 1010) {
            return;
        }
        F().L0(aVar);
    }

    public void p(String[] strArr, net.easyconn.carman.common.g gVar) {
        if (this.f59890a) {
            new HttpPsnActivateFunctionApi(gVar).activateFunction(strArr);
        }
    }

    public void q(i0 i0Var) {
        if (this.f59890a && i0Var != null) {
            this.f59900k.add(i0Var);
        }
    }

    public void r(Context context) {
        Reflection.a(context);
    }

    public void s0(int i7) {
        AppIconCacheContainer.getInstance().onTrimMemory(i7);
    }

    public void t() {
        u(false);
    }

    public void u(boolean z6) {
        if (this.f59890a) {
            final Application applicationA = net.easyconn.carman.common.base.x.a();
            a3.f54192f = false;
            if (z6) {
                a3.h(applicationA);
            }
            net.easyconn.carman.j.i().f(new Runnable() { // from class: q2.x
                @Override // java.lang.Runnable
                public final void run() {
                    h0.V(applicationA);
                }
            });
        }
    }

    public boolean v() {
        return SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), "KEY_SUPPORT_SHOW_BLE_MAP", true);
    }

    public int w() {
        return this.f59892c;
    }

    public int x() {
        return this.f59893d;
    }

    public void y0() {
        j4.z zVar = new j4.z(net.easyconn.carman.common.base.x.a());
        zVar.a(101, 16384);
        net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().e(zVar);
    }

    public void z0(i0 i0Var) {
        if (this.f59890a && i0Var != null) {
            this.f59900k.remove(i0Var);
        }
    }

    private void t0() {
    }

    public void r0() {
    }

    public void g0(Configuration configuration) {
    }

    class j implements Function1 {

        class b implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function0 f59939b;

            b(Function0 function0) {
                this.f59939b = function0;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f59939b.invoke();
            }
        }

        class c implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function0 f59941b;

            c(Function0 function0) {
                this.f59941b = function0;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f59941b.invoke();
            }
        }

        j() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(Function0 function0) {
            Activity activityO = net.easyconn.carman.b.n().o();
            if (Config.isSdk() && m2.e.b().f()) {
                a aVar = new a(function0);
                h0.this.f59905p = aVar;
                if (!SpUtil.contains(net.easyconn.carman.common.base.x.a(), "token_psn")) {
                    if (h0.F().E() != null) {
                        h0.F().E().g().onError(101811, "Please bind the vehicle");
                    }
                    return null;
                }
                Application applicationA = net.easyconn.carman.common.base.x.a();
                m5.b bVar = m5.b.MAPBOX_MAP;
                if (SpUtil.getBoolean(applicationA, bVar.value, true)) {
                    h0.this.p(new String[]{bVar.value}, aVar);
                    return null;
                }
                Application applicationA2 = net.easyconn.carman.common.base.x.a();
                m5.b bVar2 = m5.b.MAPBOX_GROUP;
                if (SpUtil.getBoolean(applicationA2, bVar2.value, true)) {
                    h0.this.p(new String[]{bVar2.value}, aVar);
                    return null;
                }
                activityO.runOnUiThread(new b(function0));
                h0.this.o(new String[]{bVar2.value});
            } else {
                activityO.runOnUiThread(new c(function0));
            }
            return null;
        }

        class a implements net.easyconn.carman.common.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function0 f59934a;

            /* JADX INFO: renamed from: q2.h0$j$a$a, reason: collision with other inner class name */
            class RunnableC0336a implements Runnable {
                RunnableC0336a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.f59934a.invoke();
                }
            }

            class b implements Runnable {
                b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    h0 h0Var = h0.this;
                    h0Var.p(new String[]{m5.b.MAPBOX_GROUP.value}, h0Var.f59905p);
                }
            }

            class c implements Runnable {
                c() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.f59934a.invoke();
                }
            }

            a(Function0 function0) {
                this.f59934a = function0;
            }

            @Override // net.easyconn.carman.common.g
            public void a(int i7, String str) {
                if (h0.this.f59902m != null) {
                    h0.this.f59902m.g().a(i7, str);
                }
            }

            @Override // net.easyconn.carman.common.g
            public void f(AcquireRightResponse acquireRightResponse, String str) {
                for (AcquireRightModel acquireRightModel : acquireRightResponse.function_list) {
                    if (acquireRightModel.function_code.equals(m5.b.MAPBOX_MAP.value)) {
                        net.easyconn.carman.j.p(new b());
                    } else if (acquireRightModel.function_code.equals(m5.b.MAPBOX_GROUP.value)) {
                        net.easyconn.carman.j.q(new c(), 200L);
                    }
                }
                if (h0.this.f59902m != null) {
                    h0.this.f59902m.g().f(acquireRightResponse, str);
                }
            }

            @Override // net.easyconn.carman.common.g
            public void onError(int i7, String str) {
                if (i7 == 0) {
                    net.easyconn.carman.j.q(new RunnableC0336a(), 200L);
                }
                if (h0.this.f59902m != null) {
                    h0.this.f59902m.g().onError(i7, str);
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
        }
    }

    class f implements net.easyconn.carman.common.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f59921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f59922b;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.f59921a.invoke();
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h0 h0Var = h0.this;
                h0Var.p(new String[]{m5.b.MAPBOX_TRACK.value}, h0Var.f59905p);
            }
        }

        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.f59921a.invoke();
            }
        }

        f(Function0 function0, int i7) {
            this.f59921a = function0;
            this.f59922b = i7;
        }

        @Override // net.easyconn.carman.common.g
        public void a(int i7, String str) {
            if (h0.this.f59902m != null) {
                h0.this.f59902m.g().a(i7, str);
            }
        }

        @Override // net.easyconn.carman.common.g
        public void f(AcquireRightResponse acquireRightResponse, String str) {
            for (AcquireRightModel acquireRightModel : acquireRightResponse.function_list) {
                if (acquireRightModel.function_code.equals(m5.b.MAPBOX_MAP.value)) {
                    net.easyconn.carman.j.p(new b());
                } else if (acquireRightModel.function_code.equals(m5.b.MAPBOX_TRACK.value)) {
                    net.easyconn.carman.j.q(new c(), this.f59922b);
                }
            }
            if (h0.this.f59902m != null) {
                h0.this.f59902m.g().f(acquireRightResponse, str);
            }
        }

        @Override // net.easyconn.carman.common.g
        public void onError(int i7, String str) {
            if (i7 == 0) {
                net.easyconn.carman.j.q(new a(), this.f59922b);
            }
            if (h0.this.f59902m != null) {
                h0.this.f59902m.g().onError(i7, str);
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
    }
}
