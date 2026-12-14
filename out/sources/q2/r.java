package q2;

import android.accessibilityservice.AccessibilityService;
import android.app.Activity;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.easyconn.carman.TrueMirrorService;
import net.easyconn.carman.accessibility.AccessibilityResultService;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.c2;
import net.easyconn.carman.common.ForegroundService;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.MediaProjectionKeeper;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.common.base.b3;
import net.easyconn.carman.common.base.g1;
import net.easyconn.carman.common.base.h1;
import net.easyconn.carman.common.base.mirror.MirrorBasePresentation;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.u2;
import net.easyconn.carman.common.base.x0;
import net.easyconn.carman.common.base.z0;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.httpapi.HttpPsnApiBase;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.i1;
import net.easyconn.carman.mirror.MirrorManagerAppCard;
import net.easyconn.carman.mirror.MirrorPresentation;
import net.easyconn.carman.mirror.VirtualMapPresentation;
import net.easyconn.carman.mirror.vm.VM2RomPresenter;
import net.easyconn.carman.mirror.vm.VmFlowManager;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.sdk_communication.u0;
import net.easyconn.carman.utils.AppCommonInfoPrinter;
import net.easyconn.carman.utils.BacKMirrorTools;
import net.easyconn.carman.utils.BleConnectPresenter;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.ChannelAndConfig;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.DisplayUtils;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.KeyCodeEventUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OverSeaChannelUtils;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.PermissionRequestManager;
import net.easyconn.carman.utils.ProjectionFloatWindowUtil;
import net.easyconn.carman.utils.ReflectUtil;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import net.easyconn.carman.utils.SpUtil;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class r implements ScreenBrightnessUtils.OnScreenStateUpdateListener {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static h1 f59964s0 = h1.STANDARD;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.easyconn.carman.common.base.o0 f59965b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.h0 f59966f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.b0 f59967g0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private long f59972l0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private d f59974n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.q f59975o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final net.easyconn.carman.common.base.j f59976p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final e f59977q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    protected Bitmap f59978r0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final q2.a f59968h0 = new q2.a();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final HashMap f59969i0 = new HashMap();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final net.easyconn.carman.d f59970j0 = new net.easyconn.carman.d();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f59971k0 = true;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final ConcurrentMap f59973m0 = new ConcurrentHashMap();

    private class c implements c2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f59985b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private d f59986f0;

        class a implements BluetoothProfile.ServiceListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f59988a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ BluetoothAdapter f59989b;

            a(int i7, BluetoothAdapter bluetoothAdapter) {
                this.f59988a = i7;
                this.f59989b = bluetoothAdapter;
            }

            /* JADX WARN: Code duplicated, block: B:31:0x00e1  */
            /* JADX WARN: Code duplicated, block: B:32:0x0103  */
            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceConnected(int i7, BluetoothProfile bluetoothProfile) {
                boolean z6;
                L.d("EcBridge", "BluetoothStateRunnable: setProfile onServiceConnected: profile=" + i7 + " ,setProfile=" + this.f59988a);
                try {
                    if (i7 == this.f59988a) {
                        L.d("EcBridge", "BluetoothStateRunnable: profile==BluetoothProfile.setProfile");
                        try {
                            List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
                            if (connectedDevices != null && connectedDevices.size() > 0) {
                                Iterator<BluetoothDevice> it = connectedDevices.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        BluetoothDevice next = it.next();
                                        L.d("EcBridge", "BluetoothStateRunnable: check bt mac:" + next.getAddress() + " == " + c.this.f59986f0.f59994d);
                                        if (next.getAddress().equalsIgnoreCase(c.this.f59986f0.f59994d)) {
                                            z6 = true;
                                            break;
                                        }
                                    }
                                }
                                L.d("EcBridge", "BluetoothStateRunnable: setProfile onServiceConnected: findMatch=" + z6);
                                this.f59989b.closeProfileProxy(i7, bluetoothProfile);
                                if (z6) {
                                    r.this.f59973m0.remove(c.this.f59986f0);
                                    ReflectUtil.onReceiveBluetoothIsConnected(true);
                                    c cVar = c.this;
                                    r.this.M(4099, cVar.f59986f0);
                                    return;
                                }
                                r.this.N();
                                ReflectUtil.onReceiveBluetoothIsConnected(false);
                                c cVar2 = c.this;
                                r.this.M(4098, cVar2.f59986f0);
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("BluetoothStateRunnable: proxy.getConnectedDevices.size = ");
                            sb.append(connectedDevices == null ? null : Integer.valueOf(connectedDevices.size()));
                            L.w("EcBridge", sb.toString());
                        } catch (Exception e7) {
                            L.e("EcBridge", "getConnectedDevices error:" + e7);
                        }
                    } else {
                        L.w("EcBridge", "BluetoothStateRunnable: profile!=BluetoothProfile.setProfile");
                    }
                    z6 = false;
                    L.d("EcBridge", "BluetoothStateRunnable: setProfile onServiceConnected: findMatch=" + z6);
                    this.f59989b.closeProfileProxy(i7, bluetoothProfile);
                    if (z6) {
                        r.this.f59973m0.remove(c.this.f59986f0);
                        ReflectUtil.onReceiveBluetoothIsConnected(true);
                        c cVar3 = c.this;
                        r.this.M(4099, cVar3.f59986f0);
                        return;
                    }
                    r.this.N();
                    ReflectUtil.onReceiveBluetoothIsConnected(false);
                    c cVar4 = c.this;
                    r.this.M(4098, cVar4.f59986f0);
                } catch (Throwable th) {
                    L.d("EcBridge", "BluetoothStateRunnable: setProfile onServiceConnected: findMatch=false");
                    this.f59989b.closeProfileProxy(i7, bluetoothProfile);
                    r.this.N();
                    ReflectUtil.onReceiveBluetoothIsConnected(false);
                    c cVar5 = c.this;
                    r.this.M(4098, cVar5.f59986f0);
                    throw th;
                }
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceDisconnected(int i7) {
                L.w("EcBridge", "BluetoothStateRunnable: A2DP onServiceDisconnected:");
            }
        }

        private c() {
        }

        private boolean b(BluetoothAdapter bluetoothAdapter, int i7) {
            if (bluetoothAdapter.getProfileConnectionState(i7) != 2) {
                L.d("EcBridge", "BluetoothStateRunnable: getProfileConnectionState == STATE_DISCONNECT setProfile = " + i7);
                return true;
            }
            L.d("EcBridge", "BluetoothStateRunnable: getProfileConnectionState == STATE_CONNECTED");
            try {
                if (bluetoothAdapter.getProfileProxy(net.easyconn.carman.common.base.x.a(), new a(i7, bluetoothAdapter), i7)) {
                    L.d("EcBridge", "BluetoothStateRunnable: getProfileProxy by BluetoothProfile.setProfile return true ");
                } else {
                    L.w("EcBridge", "BluetoothStateRunnable: getProfileProxy by BluetoothProfile.A2DP return false ");
                    r.this.N();
                    ReflectUtil.onReceiveBluetoothIsConnected(false);
                    r.this.M(4098, this.f59986f0);
                }
            } catch (Throwable th) {
                L.e("EcBridge", th, "mBluetoothAdapter.getProfileProxy by BluetoothProfile.setProfile exception");
                r.this.N();
                ReflectUtil.onReceiveBluetoothIsConnected(false);
                r.this.M(4098, this.f59986f0);
            }
            return false;
        }

        @Override // net.easyconn.carman.c2
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void f(d dVar) {
            this.f59986f0 = dVar;
            this.f59985b = 10;
            L.d("EcBridge", "BluetoothStateRunnable: setParameter: macInfo=" + dVar + " ,hash=" + hashCode());
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("EcBridge", "BluetoothStateRunnable: run: mMaxTry=" + this.f59985b + " hash=" + hashCode());
            if (this.f59985b == 0) {
                r.this.N();
                ReflectUtil.onReceiveBluetoothIsConnected(false);
                r.this.M(4098, this.f59986f0);
                return;
            }
            BluetoothAdapter defaultBluetoothAdapter = BluetoothUtil.getDefaultBluetoothAdapter();
            if (defaultBluetoothAdapter == null || !defaultBluetoothAdapter.isEnabled()) {
                L.w("EcBridge", "BluetoothStateRunnable: mBluetoothAdapter is null");
                r.this.N();
                r.this.M(4097, this.f59986f0);
                return;
            }
            if (r.I()) {
                r.this.N();
                r.this.M(4096, this.f59986f0);
                ReflectUtil.onReceiveRequestBluetoothPermission(this.f59986f0.f59993c);
                L.w("EcBridge", "BluetoothStateRunnable: Bluetooth check Permission not grant");
                return;
            }
            if (net.easyconn.carman.common.bluetoothpair.p.N().W(this.f59986f0.f59994d)) {
                r.this.f59973m0.remove(this.f59986f0);
                ReflectUtil.onReceiveBluetoothIsConnected(true);
                r.this.M(4099, this.f59986f0);
                L.w("EcBridge", "BluetoothStateRunnable: Bluetooth isGoalDeviceConnect");
                return;
            }
            this.f59985b--;
            if (b(defaultBluetoothAdapter, 4) && b(defaultBluetoothAdapter, 2) && b(defaultBluetoothAdapter, 1) && b(defaultBluetoothAdapter, 19)) {
                L.d("EcBridge", "BluetoothStateRunnable: getProfileConnectionState != STATE_CONNECTED, executeDelay 200");
                net.easyconn.carman.j.i().g(this, 200);
            }
        }

        /* synthetic */ c(r rVar, a aVar) {
            this();
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f59991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f59992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f59993c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final String f59994d;

        d(String str, String str2, String str3, String str4) {
            this.f59991a = str;
            this.f59992b = str2;
            this.f59993c = str3;
            this.f59994d = str4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return Objects.equals(this.f59992b, dVar.f59992b) && Objects.equals(this.f59994d, dVar.f59994d);
        }

        public int hashCode() {
            return Objects.hash(this.f59992b, this.f59994d);
        }
    }

    public r() {
        a aVar = new a();
        this.f59975o0 = aVar;
        b bVar = new b();
        this.f59976p0 = bVar;
        this.f59977q0 = new e(this, null);
        this.f59978r0 = null;
        net.easyconn.carman.sdk_communication.h0 h0VarK = net.easyconn.carman.sdk_communication.h0.k(y());
        this.f59966f0 = h0VarK;
        h0VarK.t(aVar);
        this.f59967g0 = h0VarK.m();
        net.easyconn.carman.common.base.o0 o0VarZ = net.easyconn.carman.common.base.o0.z();
        this.f59965b = o0VarZ;
        o0VarZ.y0(bVar);
        ScreenBrightnessUtils.initWakeLockAndKeyguardLock(y());
        ScreenBrightnessUtils.addScreenListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(boolean z6, boolean z7) {
        if (!this.f59966f0.u(z6)) {
            if (z7) {
                net.easyconn.carman.common.bluetoothpair.p.N().I0(y());
            }
            L.d("EcBridge", "PxcService startListen failure");
            return;
        }
        L.d("EcBridge", "PxcService startListen success");
        if (z6) {
            net.easyconn.carman.sdk_communication.s.D().G(y());
            net.easyconn.carman.sdk_communication.s.D();
            if (net.easyconn.carman.sdk_communication.s.A(false).isEmpty()) {
                return;
            }
            net.easyconn.carman.sdk_communication.s.D().z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object G() {
        this.f59965b.B0(c2.a.c(y()).g(y()));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(boolean z6, boolean z7) {
        if (this.f59965b.H0(z6)) {
            L.d("EcBridge", "MediaProjectService startListen success");
        } else {
            if (z7) {
                net.easyconn.carman.common.bluetoothpair.p.N().I0(y());
            }
            L.d("EcBridge", "MediaProjectService startListen failure");
        }
        this.f59965b.B0(c2.a.c(y()).g(y()));
        c2.a.c(y()).b("key_inner_project_tips", new Callable() { // from class: q2.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f59886b.G();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean I() {
        boolean z6 = false;
        if (f2.a.b() < 31) {
            L.d("EcBridge", "needBluetoothPermission: false");
            return false;
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 31 || PermissionCheck.checkPermissionGrant(y(), "android.permission.BLUETOOTH_CONNECT")) {
            if ((i7 < 31 || f2.a.b() < 31) && !PermissionCheck.checkPermissionGrant(y(), "android.permission.BLUETOOTH") && !PermissionCheck.checkPermissionGrant(y(), "android.permission.BLUETOOTH_PRIVILEGED")) {
                L.w("EcBridge", "needBluetoothPermission: Manifest.permission.BLUETOOTH");
            }
            L.d("EcBridge", "needBluetoothPermission: " + z6 + " ,SDK_INT=" + i7 + " ,appTargetSdkVersion=" + f2.a.b());
            return z6;
        }
        L.w("EcBridge", "needBluetoothPermission: Manifest.permission.BLUETOOTH_CONNECT");
        z6 = true;
        L.d("EcBridge", "needBluetoothPermission: " + z6 + " ,SDK_INT=" + i7 + " ,appTargetSdkVersion=" + f2.a.b());
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(int i7, String str) {
        j4.w wVar = new j4.w(y());
        wVar.a(i7, str);
        this.f59967g0.e(wVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(int i7, d dVar) {
        this.f59973m0.remove(dVar);
        L(i7, dVar.f59992b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        this.f59967g0.e(new j4.q(y()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MirrorBasePresentation O(Display display, int i7) {
        MirrorBasePresentation mirrorBasePresentation = (MirrorBasePresentation) this.f59969i0.get(Integer.valueOf(i7));
        if (mirrorBasePresentation != null) {
            try {
                if (mirrorBasePresentation.getDisplay() != display) {
                    L.i("EcBridge", "Dismissing presentation because the current route no longer has a presentation display.");
                    mirrorBasePresentation.dismiss();
                    mirrorBasePresentation = null;
                }
            } catch (Throwable th) {
                L.e("EcBridge", th);
            }
        }
        L.i("EcBridge", "initPresentation() mPresentation: " + mirrorBasePresentation + " presentationDisplay: " + display);
        if (mirrorBasePresentation != null || display == null) {
            mirrorBasePresentation.j();
            return mirrorBasePresentation;
        }
        MirrorBasePresentation mirrorBasePresentationW = w(y(), display, R.style.PresentationDialogNew, i7);
        try {
            mirrorBasePresentationW.show();
            this.f59969i0.put(Integer.valueOf(i7), mirrorBasePresentationW);
            return mirrorBasePresentationW;
        } catch (WindowManager.InvalidDisplayException e7) {
            L.d("EcBridge", "Couldn't show presentation!  Display was removed in the meantime.");
            L.e("EcBridge", e7);
            return null;
        }
    }

    private void Q(final boolean z6, final boolean z7) {
        net.easyconn.carman.j.i().f(new Runnable() { // from class: q2.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f59878b.F(z7, z6);
            }
        });
    }

    private void R(final boolean z6, final boolean z7) {
        net.easyconn.carman.j.i().f(new Runnable() { // from class: q2.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f59883b.H(z7, z6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(h1 h1Var) {
        if (h1Var == h1.TRUE_MIRROR) {
            this.f59972l0 = System.currentTimeMillis();
            return;
        }
        if (h1Var != h1.SPLIT_SCREEN || this.f59972l0 == 0) {
            return;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.f59972l0) / 1000;
        this.f59972l0 = 0L;
        HashMap map = new HashMap();
        map.put("type", net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().U0() ? "悬浮镜像" : "普通镜像");
        map.put("time", String.valueOf(jCurrentTimeMillis));
        i1.onAction(NewMotion.MIRROR_TIME.value, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(String str) {
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (!SpUtil.getChannel(applicationA).equalsIgnoreCase(str)) {
            SpUtil.remove(applicationA, "canNotScreenThrowing");
            SpUtil.remove(applicationA, "canControlAndScreenThrowing");
        }
        ChannelAndConfig.initChannel(applicationA, str);
        net.easyconn.carman.mirror.vm.c0.l0().U0(str);
        x3.a.i().k(str);
    }

    private MirrorBasePresentation w(Context context, Display display, int i7, int i8) {
        L.d("EcBridge", "createMirrorPresentation() ");
        return E() ? new VirtualMapPresentation(context, display, i7) : new MirrorPresentation(context, display, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Context y() {
        return net.easyconn.carman.common.base.x.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    public Bitmap z(Context context) throws Throwable {
        Throwable th;
        InputStream inputStreamOpen;
        try {
            try {
                inputStreamOpen = context.getResources().getAssets().open("locker.png");
                try {
                    new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.ARGB_8888;
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused) {
                        }
                    }
                    return bitmapDecodeStream;
                } catch (IOException e7) {
                    e = e7;
                    L.e("EcBridge", e);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (context != 0) {
                    try {
                        context.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            context = 0;
            if (context != 0) {
                context.close();
            }
            throw th;
        }
    }

    public MirrorBasePresentation A() {
        return (MirrorBasePresentation) this.f59969i0.get(Integer.valueOf(net.easyconn.carman.common.base.o0.z().u()));
    }

    public boolean B() {
        if (Config.isSdk()) {
            return this.f59971k0;
        }
        return true;
    }

    public boolean C() {
        return f59964s0 == h1.SPLIT_SCREEN;
    }

    public boolean D() {
        return f59964s0 == h1.TRUE_MIRROR;
    }

    public boolean E() {
        return f59964s0 == h1.VIRTUAL_MAP;
    }

    public void J() {
        ScreenBrightnessUtils.removeScreenListener(this);
        ScreenBrightnessUtils.onDestroy();
        this.f59970j0.b();
        Bitmap bitmap = this.f59978r0;
        if (bitmap != null) {
            bitmap.recycle();
            this.f59978r0 = null;
        }
    }

    public synchronized void K(int i7, String str) {
        try {
            MirrorBasePresentation mirrorBasePresentation = (MirrorBasePresentation) this.f59969i0.get(Integer.valueOf(i7));
            if (mirrorBasePresentation != null) {
                L.d("EcBridge", String.format("releasePresentation %s from -> %s displayId:%s", mirrorBasePresentation, str, Integer.valueOf(i7)));
                mirrorBasePresentation.dismiss();
                this.f59969i0.remove(Integer.valueOf(i7));
            }
            net.easyconn.carman.common.base.mirror.l0.d().q();
        } catch (Throwable th) {
            L.e("EcBridge", th);
        }
    }

    public void P(boolean z6) {
        if (!B()) {
            L.w("EcBridge", "skip startListen because not allow mirror");
            return;
        }
        boolean zF = c2.a.c(y()).f(y());
        Q(z6, zF);
        R(z6, zF);
    }

    public void S() {
        L.d("EcBridge", "stopListener()");
        this.f59966f0.r();
        this.f59965b.M0();
        this.f59965b.k0();
        this.f59965b.l0();
        net.easyconn.carman.sdk.f.j().release();
    }

    public void V() {
        if (!ScreenBrightnessUtils.isScreenOffOrLocked() || this.f59977q0.f59995b || !net.easyconn.carman.common.base.o0.I()) {
            L.d("EcBridge", "ScreenOffRunnable running or not connecting.");
        } else if (!net.easyconn.carman.common.base.o0.z().T()) {
            L.d("EcBridge", "not supportScreenTouch! skip update lock timer");
        } else {
            net.easyconn.carman.h1.e().h();
            net.easyconn.carman.j.i().f(this.f59977q0);
        }
    }

    @Override // net.easyconn.carman.utils.ScreenBrightnessUtils.OnScreenStateUpdateListener
    public void whenScreenUserPresent() {
        net.easyconn.carman.mirror.vm.q.e().f("whenUserPresent", false);
    }

    public Bitmap x() {
        Context contextY = y();
        DisplayMetrics displayMetrics = contextY.getResources().getDisplayMetrics();
        float f7 = contextY.getResources().getDisplayMetrics().density;
        if (this.f59978r0 == null) {
            this.f59978r0 = z(contextY);
        }
        Bitmap bitmapG = net.easyconn.carman.common.h.g(displayMetrics, 1080, 1080);
        Canvas canvas = new Canvas(bitmapG);
        Rect rect = new Rect(0, 0, 1080, 1080);
        Paint paint = new Paint(1);
        canvas.drawRect(rect, paint);
        if (this.f59978r0 != null) {
            canvas.drawBitmap(this.f59978r0, (bitmapG.getWidth() - this.f59978r0.getWidth()) / 2, (int) (((bitmapG.getHeight() - this.f59978r0.getHeight()) * 2.0f) / 3.0f), paint);
        }
        paint.setColor(-1);
        String str = new SimpleDateFormat("HH:mm", Locale.ENGLISH).format(Calendar.getInstance().getTime());
        paint.setTextSize((int) (f7 * 60.0f));
        Rect rect2 = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect2);
        canvas.drawText(str, (bitmapG.getWidth() - rect2.width()) / 2, (bitmapG.getHeight() / 2) - rect2.height(), paint);
        return bitmapG;
    }

    private class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f59995b;

        private e() {
            this.f59995b = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmapX;
            if (!net.easyconn.carman.common.base.o0.z().T()) {
                L.d("EcBridge", "skip not true mirror");
                return;
            }
            if (net.easyconn.carman.sdk.f.j().z()) {
                L.v("EcBridge", "third app show, skip send lock bitmap");
                return;
            }
            if (this.f59995b) {
                return;
            }
            this.f59995b = true;
            try {
                try {
                    if (ScreenBrightnessUtils.isScreenOffOrLocked() && net.easyconn.carman.common.base.o0.I()) {
                        Application applicationA = net.easyconn.carman.common.base.x.a();
                        if (OpenMirrorAppBridge.getImpl().isFloatMirror()) {
                            r rVar = r.this;
                            if (rVar.f59978r0 == null) {
                                rVar.f59978r0 = rVar.z(applicationA);
                            }
                            bitmapX = net.easyconn.carman.h1.e().b(applicationA, r.this.f59978r0);
                        } else {
                            bitmapX = r.this.x();
                        }
                        L.d("EcBridge", "send lock bitmap");
                        if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
                            net.easyconn.carman.sdk_communication.m.a().e(Integer.MAX_VALUE);
                            net.easyconn.carman.sdk_communication.m.a().c(Integer.MAX_VALUE, bitmapX);
                        }
                        net.easyconn.carman.common.h.o(bitmapX);
                    }
                } catch (Exception e7) {
                    L.e("EcBridge", e7);
                }
            } finally {
                this.f59995b = false;
            }
        }

        /* synthetic */ e(r rVar, a aVar) {
            this();
        }
    }

    @Override // net.easyconn.carman.utils.ScreenBrightnessUtils.OnScreenStateUpdateListener
    public void whenScreenOff() {
    }

    class b extends l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f59983a = false;

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void N() {
            ForegroundService.C(r.y());
            ProjectionFloatWindowUtil.get().checkAddFloatView();
            KeyCodeEventUtil.onProjectionConnectStatusChange(true);
            PermissionRequestManager.getManager().onProjectionStateChanged(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void O() {
            ForegroundService.D(r.y());
            KeyCodeEventUtil.onProjectionConnectStatusChange(false);
        }

        @Override // net.easyconn.carman.common.base.j
        public void B(boolean z6) {
            L.d("EcBridge", "onProjectionConnectStatusChange: " + z6);
            if (z6) {
                ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().M();
                if (ecp_c2p_client_infoM != null) {
                    l2.e0.e(ecp_c2p_client_infoM.t(), z1.A().p());
                }
                OpenAndSafeDriveAppState.getInstance().onEasyConnect(true);
                ReflectUtil.onEasyConnect();
                net.easyconn.carman.j.p(new Runnable() { // from class: q2.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        r.b.N();
                    }
                });
            } else {
                MirrorBasePresentation.n();
                DisplayUtils.reset();
                ReflectUtil.onEasyDisconnect();
                k2.b.q(200, r.y());
                VmFlowManager.K().x("onProjectionConnectStatusChange disConnected");
                net.easyconn.carman.j.p(new Runnable() { // from class: q2.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        r.b.O();
                    }
                });
                PermissionRequestManager.getManager().onProjectionStateChanged(false);
                if (net.easyconn.carman.common.base.o0.z().H()) {
                    net.easyconn.carman.common.base.o0.z().C0(false);
                    if (Build.VERSION.SDK_INT >= 35) {
                        TrueMirrorService.v(15);
                        L.d("EcBridge", "onProjectionTypeChanged setMediaProjection null for android 15 type");
                    }
                }
                if (net.easyconn.carman.common.base.o0.z().T() && (!x0.i().j() || !net.easyconn.carman.common.base.o0.z().l())) {
                    TrueMirrorService.v(17);
                    net.easyconn.carman.h1.e().l();
                    net.easyconn.carman.common.base.o0.z().N0();
                }
            }
            r.this.f59970j0.e(z6);
            net.easyconn.carman.common.bluetoothpair.p.N().q0(z6);
        }

        @Override // net.easyconn.carman.common.base.j
        public void C(z0 z0Var) {
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO instanceof BaseActivity) {
                L.d("EcBridge", "requestMediaProjection: " + ((BaseActivity) activityO).x());
                TrueMirrorService.o(activityO, z0Var);
            }
        }

        @Override // net.easyconn.carman.common.base.j
        public void D(h1 h1Var, int i7) {
            r.this.f59970j0.g(h1Var, i7);
            if (r.f59964s0 == h1Var && this.f59983a == OpenMirrorAppBridge.getImpl().isFloatMirror()) {
                L.d("EcBridge", "mirror type is same,skip " + h1Var + ", isFloatMirror = " + this.f59983a);
                return;
            }
            h1 h1Var2 = h1.TRUE_MIRROR;
            if (h1Var == h1Var2) {
                this.f59983a = OpenMirrorAppBridge.getImpl().isFloatMirror();
            }
            r.this.T(h1Var);
            h1 unused = r.f59964s0 = h1Var;
            String linkChannel = ChannelUtil.getLinkChannel(r.y());
            L.d("EcBridge", String.format("switchView() %s mPresentation: %s", r.f59964s0, (MirrorBasePresentation) r.this.f59969i0.get(Integer.valueOf(i7))));
            L.d("EcBridge", "onProjectionTypeChanged, mirrorType: " + r.f59964s0 + ", isFloatMirror = " + this.f59983a);
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m();
            if ((h1Var == h1Var2 || h1Var == h1.SPLIT_SCREEN) && ((b0VarM.d0() || b0VarM.U0()) && !ChannelUtil.isSHLK01Channel(linkChannel))) {
                L.d("EcBridge", "onProjectionTypeChanged, inferProjectionScreenType");
                b0VarM.W();
            }
            boolean z6 = false;
            if (h1Var == h1Var2) {
                r.this.K(i7, "switchView mirrorType: " + r.f59964s0);
                ReflectUtil.ecMirrorProjectionSuccess();
                VmFlowManager.K().q0("onProjectionTypeChanged TRUE_MIRROR", false);
            } else if (h1Var == h1.SPLIT_SCREEN) {
                L.d("EcBridge", "COVER switch other invoke popAllFragment");
                DrivingModeUtils.setMirrorFrom(null);
                VmFlowManager.K().x("onProjectionTypeChanged SPLIT_SCREEN");
                if (k2.b.m() && !z1.A().b()) {
                    k2.b.q(60, r.y());
                }
            }
            if (h1Var == h1.SPLIT_SCREEN && !z1.A().b()) {
                z6 = true;
            }
            if (Build.VERSION.SDK_INT >= 35 && ((z6 || h1Var == h1.VIRTUAL_MAP) && !ChannelUtil.isSHLK01Channel(linkChannel))) {
                TrueMirrorService.v(15);
                x0.i().r(true, "stopMediaProjection");
                L.d("EcBridge", "onProjectionTypeChanged setMediaProjection null for android 15 type = " + h1Var);
            }
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO instanceof BaseActivity) {
                ((BaseActivity) activityO).u0(h1Var);
            }
        }

        @Override // net.easyconn.carman.common.base.j
        public boolean F() {
            return net.easyconn.carman.common.base.mirror.l0.d().g();
        }

        @Override // net.easyconn.carman.common.base.j
        public boolean H(int i7) {
            MirrorBasePresentation mirrorBasePresentation = (MirrorBasePresentation) r.this.f59969i0.get(Integer.valueOf(i7));
            if (mirrorBasePresentation == null) {
                L.d("EcBridge", "mirrorBasePresentation is null");
                return false;
            }
            if (mirrorBasePresentation.d() == i7) {
                return mirrorBasePresentation.isShowing();
            }
            L.d("EcBridge", "mirrorBasePresentation id " + mirrorBasePresentation.d() + "!=" + i7);
            return false;
        }

        @Override // net.easyconn.carman.common.base.j
        public AccessibilityService I() {
            return AccessibilityResultService.a();
        }

        @Override // net.easyconn.carman.common.base.j
        public void e() {
            net.easyconn.carman.common.base.mirror.l0.d().f();
            Application applicationA = net.easyconn.carman.common.base.x.a();
            if (net.easyconn.carman.sdk_communication.h0.k(applicationA).m().M() == null) {
                SpUtil.put(applicationA, "sp_flavor", 4);
                OverSeaHelper.setSwitchOnPXCConnect(applicationA);
                SpUtil.put(applicationA, "sp_youtube_open", 0);
                Activity activityO = net.easyconn.carman.b.n().o();
                if (activityO instanceof BaseActivity) {
                    ((BaseActivity) activityO).C0();
                }
            }
        }

        @Override // net.easyconn.carman.common.base.j
        public boolean f() {
            return h1.a.d(net.easyconn.carman.common.base.x.a());
        }

        @Override // net.easyconn.carman.common.base.j
        public boolean i() {
            return r.this.C();
        }

        @Override // net.easyconn.carman.common.base.j
        public void l(int i7) {
            L.d("EcBridge", "onCarOrientationChanged");
            r.this.K(i7, "onCarOrientationChanged");
        }

        @Override // net.easyconn.carman.common.base.j
        public void m(int i7) {
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO != null) {
                activityO.onBackPressed();
            }
        }

        @Override // net.easyconn.carman.common.base.j
        public void o() {
            net.easyconn.carman.common.base.x.a();
        }

        @Override // net.easyconn.carman.common.base.j
        public void p(MotionEvent motionEvent, int i7) {
            if (g()) {
                L.d("EcBridge", "skip touch event when is virtual map");
                return;
            }
            MirrorBasePresentation mirrorBasePresentation = (MirrorBasePresentation) r.this.f59969i0.get(Integer.valueOf(i7));
            if (mirrorBasePresentation == null || !mirrorBasePresentation.isShowing()) {
                return;
            }
            mirrorBasePresentation.dispatchTouchEvent(motionEvent);
            L.d("EcBridge", "Presentation.dispatchTouchEvent");
        }

        @Override // net.easyconn.carman.common.base.j
        public void q(int i7) {
            r.this.K(i7, "onReleaseSystemDisplay");
        }

        @Override // net.easyconn.carman.common.base.j
        public void r() {
            ForegroundService.C(r.y());
        }

        @Override // net.easyconn.carman.common.base.j
        public void s(Display display, int i7, int i8) {
            L.d("EcBridge", "onAttachedDisplayToWindow");
            MirrorManagerAppCard.setShowCard(!z1.A().p());
            r.this.O(display, i7);
        }

        @Override // net.easyconn.carman.common.base.j
        public View t(int i7) {
            MirrorBasePresentation mirrorBasePresentation = (MirrorBasePresentation) r.this.f59969i0.get(Integer.valueOf(i7));
            if (mirrorBasePresentation == null || !mirrorBasePresentation.isShowing()) {
                return null;
            }
            return mirrorBasePresentation.f();
        }

        @Override // net.easyconn.carman.common.base.j
        public boolean y() {
            Activity activityO = net.easyconn.carman.b.n().o();
            return activityO instanceof BaseActivity ? ((BaseActivity) activityO).x() : net.easyconn.carman.b.n().q();
        }

        @Override // net.easyconn.carman.common.base.j
        public void K(g1 g1Var) {
        }
    }

    class a extends net.easyconn.carman.sdk_communication.r0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f59979d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final u0 f59980e = new C0337a();

        /* JADX INFO: renamed from: q2.r$a$a, reason: collision with other inner class name */
        class C0337a extends u0 {
            C0337a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Application applicationA = net.easyconn.carman.common.base.x.a();
                r.this.f59966f0.m().A(this);
                if (a.this.f59979d == 4112) {
                    a.this.f59979d = 4113;
                    MusicPlayerStatusManager.getInstance(applicationA).abandonAudioFocusBySelf(2, null);
                    MusicPlayerStatusManager.getInstance(applicationA).resumePlayByReversingCar();
                }
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void X0() {
            MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorStandardDialog.class);
            if (mirrorStandardDialog != null) {
                mirrorStandardDialog.setContent(R.string.scan_error_hint_5g);
                mirrorStandardDialog.setCenterEnterText(R.string.dialog_sure);
                mirrorStandardDialog.show();
                u2.x(r.y()).u();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Y0() {
            ReflectUtil.ecPXCConnected();
            ForegroundService.A(r.y());
            ProjectionFloatWindowUtil.get().checkAddFloatView();
            net.easyconn.carman.f.d().g();
            KeyCodeEventUtil.onPxcConnectStatusChanged(true);
            net.easyconn.carman.sdk_communication.s.D().v();
            ClientVerify.clearRefuseList();
            r.this.f59968h0.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void Z0() {
            ReflectUtil.ecPXCDisconnected();
            VM2RomPresenter vM2RomPresenter = VM2RomPresenter.f56034i;
            vM2RomPresenter.j(null);
            vM2RomPresenter.m(net.easyconn.carman.common.base.x.a());
            k2.b.s("REASON_PXC_DISCONNECT");
            ForegroundService.B(r.y());
            TrueMirrorService.v(12);
            ProjectionFloatWindowUtil.get().checkRemoveFloatView();
            k2.b.q(200, r.y());
            net.easyconn.carman.f.d().h();
            KeyCodeEventUtil.onPxcConnectStatusChanged(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a1() {
            if (net.easyconn.carman.j.j()) {
                return;
            }
            net.easyconn.carman.common.base.o0.z().H0(c2.a.c(r.y()).f(r.y()));
            net.easyconn.carman.common.base.o0.z().K0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b1(ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
            ChannelUtil.initLinkChannel(r.y(), ecp_c2p_client_info.t());
            r.this.U(ecp_c2p_client_info.t());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d1(ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
            r.this.f59968h0.b(ecp_c2p_client_info);
            r.this.f59968h0.run();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e1() {
            OverSeaHelper.getInstance().getOverSeaResponse();
            OverSeaHelper.getInstance().getCustommadeResponse();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void f1(ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
            ReflectUtil.onReceiveHuid(ecp_c2p_client_info.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void g1(Activity activity) {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setAction("net.easyconn.carman.home");
            l2.g.u(activity, intent);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void A0() {
            L.d("EcBridge", "onReceiveSwitchToMainPage");
            final Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO != null) {
                activityO.runOnUiThread(new Runnable() { // from class: q2.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        r.a.g1(activityO);
                    }
                });
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void B() {
            net.easyconn.carman.sdk_communication.h0.k(r.y()).m().J();
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void B0(int i7, int i8) {
            try {
                BacKMirrorTools.INSTANCE.onReceiveInputSelection(i7, i8);
            } catch (Exception e7) {
                L.d("EcBridge", "exception = " + e7);
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void C0(boolean z6, boolean z7, boolean z8) {
            net.easyconn.carman.sdk_communication.h0.k(r.y()).m().K0(z6);
            net.easyconn.carman.sdk_communication.h0.k(r.y()).m().L0(z7);
            net.easyconn.carman.sdk_communication.h0.k(r.y()).m().G0(z8);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void D(final ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
            Context contextY = r.y();
            OverSeaHelper.setSwitchOnPXCConnect(contextY);
            net.easyconn.carman.j.i().f(new Runnable() { // from class: q2.h
                @Override // java.lang.Runnable
                public final void run() {
                    r.a.e1();
                }
            });
            SpUtil.putActiveType(contextY, "pxc");
            if ((Config.isSdk() && m2.e.b().f()) || m2.e.b().e()) {
                new HttpPsnApiBase(h0.F().E().g()).requestToken(HttpConstants.LOGIN, true);
            }
            net.easyconn.carman.j.p(new Runnable() { // from class: q2.i
                @Override // java.lang.Runnable
                public final void run() {
                    r.a.f1(ecp_c2p_client_info);
                }
            });
            if (OverSeaChannelUtils.isNBJLChannel(ecp_c2p_client_info.t())) {
                SpUtil.setProjectQualityType(contextY, true);
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void E0(JSONObject jSONObject) {
            net.easyconn.carman.common.ftp.p.E().a0(jSONObject);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void G() {
            net.easyconn.carman.sdk_communication.h0.k(r.y()).m().K0(false);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void H(int i7, int i8) {
            BacKMirrorTools.INSTANCE.onReceiveInputTextAction(i7, i8);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void J(String str, String str2, String str3) {
            net.easyconn.carman.common.bluetoothpair.s sVar = new net.easyconn.carman.common.bluetoothpair.s();
            sVar.e(str2);
            sVar.f(str);
            sVar.g(str3);
            net.easyconn.carman.common.bluetoothpair.p.N().z0(sVar);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void P(boolean z6) {
            L.d("EcBridge", "onPxcForCarConnectChanged: " + z6);
            if (z6) {
                EventBus.getDefault().post(new g2.a(1905));
                net.easyconn.carman.sdk_communication.u.e().start();
                net.easyconn.carman.j.p(new Runnable() { // from class: q2.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59960b.Y0();
                    }
                });
                return;
            }
            EventBus.getDefault().post(new g2.a(1904));
            net.easyconn.carman.j.p(new Runnable() { // from class: q2.p
                @Override // java.lang.Runnable
                public final void run() {
                    r.a.Z0();
                }
            });
            AppCommonInfoPrinter.printAntiDisconnectInfo(ProjectionFloatWindowUtil.get().isFloatViewShowing());
            OrientationManager.get().setMirrorOrientation(0, "onPxcForCarDisconnect");
            net.easyconn.carman.common.base.mirror.l0.d().q();
            DrivingModeUtils.setMirrorFrom(null);
            OverSeaHelper.removeCarDesktopData();
            z2.b.f().d();
            if (Build.VERSION.SDK_INT >= 34) {
                MediaProjectionKeeper.e().p(null);
            }
            h1 unused = r.f59964s0 = h1.STANDARD;
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void Q(int i7, int i8) {
            L.d("EcBridge", "onReceiveSwitchToAppPage: " + i7);
            r.this.f59970j0.c(i7);
            if (i7 == 101 && OpenMirrorAppBridge.getImpl().isFloatMirror() && !net.easyconn.carman.common.base.o0.z().T() && net.easyconn.carman.common.base.o0.I() && (net.easyconn.carman.common.base.mirror.h.f().k() instanceof net.easyconn.carman.permission.s)) {
                r.this.K(0, "switch page ECP_APP_PAGE_PHONE_SCREEN ");
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void S(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
            net.easyconn.carman.sdk_communication.h0.k(r.y()).m().D0(z10);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void U(h4.o oVar) {
            if (oVar == null) {
                L.d("EcBridge", "receive customRequestData null");
                return;
            }
            if (oVar.k() != -2) {
                if (Config.isSdk()) {
                    ReflectUtil.onReceiveCustomProtocol(oVar.k(), oVar.i());
                    return;
                }
                return;
            }
            byte[] bArrI = oVar.i();
            if (bArrI.length > 0) {
                L.d("EcBridge", "receive CUSTOM_HEART_BEAT: " + oVar + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + new String(bArrI, StandardCharsets.UTF_8));
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void b0(String str) {
            BacKMirrorTools.INSTANCE.onReceiveInputTextChange(str);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void e(int i7, int i8) {
            net.easyconn.carman.sdk_communication.t tVar = new net.easyconn.carman.sdk_communication.t();
            int iD = tVar.d(i7);
            int iC = tVar.c(i8);
            L.d("EcBridge", "receive key: " + i7 + " type: " + i8);
            if (iD == 0 && iC == 0) {
                net.easyconn.carman.sdk_communication.u.e().d(tVar);
            } else {
                L.d("EcBridge", "add fail!!!");
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void f0(String str, String str2, int i7, int i8) {
            net.easyconn.carman.common.ftp.p.E().l0(str, str2, i7, i8);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void g(int i7) {
            net.easyconn.carman.sdk_communication.h0.k(r.y()).m().J0(i7);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public boolean i0() {
            boolean z6 = true;
            w2.a.i().n(true);
            Context contextY = r.y();
            boolean zIsOpenNetWork = NetUtils.isOpenNetWork(contextY);
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(contextY).m();
            if (!Config.isSdk()) {
                boolean zH = c2.a.c(contextY).h(contextY);
                L.d("EcBridge", "isNetOpen: " + zIsOpenNetWork + ", isNetShareSwitchOpen: " + zH);
                if (!zH) {
                    w2.a.i().k(false);
                    return false;
                }
                if (!w2.a.i().j()) {
                    w2.a.i().o(b0VarM.M());
                }
                z6 = zIsOpenNetWork && w2.a.i().j();
                w2.a.i().k(z6);
            } else {
                if (!m2.e.h().J()) {
                    return zIsOpenNetWork;
                }
                if (!w2.a.i().j()) {
                    w2.a.i().o(b0VarM.M());
                }
                if (!zIsOpenNetWork || !w2.a.i().j()) {
                    z6 = false;
                }
            }
            return z6;
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void j() {
            r.this.P(false);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void l0() {
            if (net.easyconn.carman.b.n().o() instanceof BaseActivity) {
                net.easyconn.carman.j.p(new Runnable() { // from class: q2.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        r.a.X0();
                    }
                });
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void m(JSONObject jSONObject) {
            this.f59979d = jSONObject.optInt("reversing", 0);
            Application applicationA = net.easyconn.carman.common.base.x.a();
            int i7 = this.f59979d;
            if (i7 == 4112) {
                MusicPlayerStatusManager.getInstance(applicationA).requestAudioFocusBySelf(3, 2, null);
                MusicPlayerStatusManager.getInstance(applicationA).pausePlayByReversingCar();
                r.this.f59966f0.m().d(this.f59980e);
            } else if (i7 == 4113) {
                MusicPlayerStatusManager.getInstance(applicationA).abandonAudioFocusBySelf(2, null);
                MusicPlayerStatusManager.getInstance(applicationA).resumePlayByReversingCar();
            }
            int iOptInt = jSONObject.optInt("bluetooth", 0);
            if (iOptInt == 4130 || iOptInt == 4131) {
                net.easyconn.carman.common.bluetoothpair.p.N().w0("onReceiveCarInfo");
            } else {
                net.easyconn.carman.common.bluetoothpair.p.N().p0(null, -1, false);
            }
            if (jSONObject.has("bluetooth")) {
                net.easyconn.carman.common.bluetoothpair.p.N().A0(iOptInt);
            }
            if (jSONObject.has("bluetooth") && jSONObject.optInt("bluetooth") == 4130) {
                v("", r.this.f59967g0.M() != null ? r.this.f59967g0.M().r() : null, "", "");
            }
            int iOptInt2 = jSONObject.optInt("drivingMode", -1);
            if (iOptInt2 == 4112) {
                DrivingModeUtils.openDrivingMode(applicationA);
                DrivingModeUtils.isOpen = true;
                net.easyconn.carman.common.base.mirror.l0.d().c();
                EventBus.getDefault().post("event_car_info_driving");
                return;
            }
            if (iOptInt2 == 4113) {
                DrivingModeUtils.isOpen = false;
                net.easyconn.carman.common.base.mirror.l0.d().c();
                EventBus.getDefault().post("event_car_info_stop");
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void n0(String str, int i7) {
            super.n0(str, i7);
            L.e("EcBridge", "onVerifyFlavorFailure: " + i7);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void q(boolean z6) {
            if (z6) {
                net.easyconn.carman.j.i().f(new Runnable() { // from class: q2.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        r.a.a1();
                    }
                });
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void s(int i7) {
            KeyCodeEventUtil.onReceiveNotifyBleHidStatus(i7);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void t() {
            L.d("EcBridge", "onReceiveSwitchFront: " + net.easyconn.carman.common.base.o0.z().T());
            if (net.easyconn.carman.common.base.o0.z().T()) {
                net.easyconn.carman.common.base.o0.z().C0(false);
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void u(JSONObject jSONObject) {
            net.easyconn.carman.common.ftp.p.E().b0(jSONObject);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void v(String str, String str2, String str3, String str4) {
            L.d("EcBridge", "onReceiveBluetoothConnected: carBtName=" + str + " ,carBtMac=" + str2 + " ,phoneBtName=" + str3 + " ,phoneBtMac=" + str4);
            if (str2 == null || str2.length() == 0) {
                L.d("EcBridge", "onReceiveBluetoothConnected: carBtMac is null!");
                return;
            }
            r.this.f59974n0 = new d(str3, str4, str, str2);
            BluetoothAdapter defaultBluetoothAdapter = BluetoothUtil.getDefaultBluetoothAdapter();
            if (defaultBluetoothAdapter == null || !defaultBluetoothAdapter.isEnabled()) {
                L.w("EcBridge", "onReceiveBluetoothConnected: mBluetoothAdapter is null");
                r.this.N();
                r.this.L(4097, str4);
                ReflectUtil.onReceiveRequestBluetoothEnable(str);
                return;
            }
            if (r.I()) {
                r.this.N();
                r.this.L(4096, str4);
                ReflectUtil.onReceiveRequestBluetoothPermission(str);
                L.w("EcBridge", "onReceiveBluetoothConnected: Bluetooth check Permission not grant");
                return;
            }
            d dVar = new d(str3, str4, str, str2);
            c cVar = (c) r.this.f59973m0.get(dVar);
            if (cVar == null) {
                cVar = new c(r.this, null);
                cVar.f(dVar);
            }
            r.this.f59973m0.put(dVar, cVar);
            net.easyconn.carman.j.i().n(cVar);
            net.easyconn.carman.j.i().f(cVar);
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public int w(final ECP_C2P_CLIENT_INFO ecp_c2p_client_info) throws Throwable {
            BleConnectPresenter.getInstance().reset();
            String strW = ecp_c2p_client_info.w();
            String strI = ecp_c2p_client_info.I();
            String strX = ecp_c2p_client_info.x();
            if (ecp_c2p_client_info.H() == 6 && !r.this.f59966f0.m().k0() && !b3.d()) {
                if (!b3.a()) {
                    b3.c(true);
                    r.this.f59975o0.l0();
                }
                a3.e(r.y());
                r.this.f59975o0.h0();
                return -2147483644;
            }
            int iCheckHUID = ClientVerify.checkHUID(r.y(), strW, strI, strX);
            if (iCheckHUID != 1) {
                if (iCheckHUID == -1) {
                    u2.x(r.y()).u();
                    return -2147483644;
                }
                if (iCheckHUID == Integer.MAX_VALUE) {
                    return -2147483643;
                }
                net.easyconn.carman.j.p(new Runnable() { // from class: q2.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59955b.d1(ecp_c2p_client_info);
                    }
                });
                return -2147483643;
            }
            ClientVerify.savePXCVersion(r.y(), ecp_c2p_client_info.z());
            ClientVerify.saveHUID(r.y(), strW);
            SpUtil.put(r.y(), "support_ota", Boolean.valueOf(ecp_c2p_client_info.T()));
            w2.a.i().n(false);
            try {
                HashMap map = new HashMap();
                map.put("speechEngineType", Integer.valueOf(ecp_c2p_client_info.G()));
                ecp_c2p_client_info.b0(map);
                net.easyconn.carman.j.i().f(new Runnable() { // from class: q2.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59947b.b1(ecp_c2p_client_info);
                    }
                });
                net.easyconn.carman.j.p(new Runnable() { // from class: q2.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        KeyCodeEventUtil.onReceiveClientInfo(ecp_c2p_client_info);
                    }
                });
                return 0;
            } catch (Exception unused) {
                return C.RATE_UNSET_INT;
            }
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void x() {
            super.x();
            h0.F().t();
        }

        @Override // net.easyconn.carman.sdk_communication.r0, net.easyconn.carman.sdk_communication.q
        public void v0(String str, String str2) {
        }
    }
}
