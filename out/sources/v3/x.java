package v3;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.Image;
import android.media.ImageReader;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.search.result.SearchAddress;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import net.easyconn.carman.PermissionFragment;
import net.easyconn.carman.animal.AVLoadingIndicatorView;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.bridge.VM2Bridge;
import net.easyconn.carman.bridge.VmFloatBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.e2;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.i1;
import net.easyconn.carman.mirror.VM2MirrorControlLayout;
import net.easyconn.carman.mirror.vm.VM2AppApi;
import net.easyconn.carman.mirror.vm.VM2RomPresenter;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.ActivityResultApi;
import net.easyconn.carman.utils.AppIconCacheContainer;
import net.easyconn.carman.utils.AppIconLoadListener;
import net.easyconn.carman.utils.BacKMirrorTools;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.FloatUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.ScreenBrightnessUtils;

/* JADX INFO: loaded from: classes7.dex */
public class x extends e2 {
    public static long Q0 = 0;
    private static HandlerThread S0 = null;
    private static ImageReader U0 = null;
    private static Bitmap V0 = null;
    private static Matrix W0 = null;
    private static String X0 = "";
    private static BigDecimal Y0;
    private static net.easyconn.carman.mirror.vm.i.c Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private static String f60554a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static long f60555b1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ViewGroup f60560i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ViewGroup f60561j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private VM2MirrorControlLayout f60562k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private ConstraintLayout f60563l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private AVLoadingIndicatorView f60564m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private ImageView f60565n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private TextView f60566o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ImageView f60567p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private l2.n f60568q0;
    public static Object R0 = new Object();
    private static final Object T0 = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f60556b = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f60557f0 = true;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f60558g0 = 0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f60559h0 = 0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private ScheduledExecutorService f60569r0 = null;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private ScheduledFuture f60570s0 = null;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private String f60571t0 = "";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f60572u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f60573v0 = 0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private String f60574w0 = "";

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f60575x0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f60576y0 = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private String f60577z0 = "";
    private int A0 = 0;
    private int B0 = 0;
    VM2Bridge.SurfaceInfo C0 = null;
    private boolean D0 = false;
    private final View.OnLayoutChangeListener E0 = new f();
    private final net.easyconn.carman.mirror.vm.i.b F0 = new g();
    private final VM2MirrorControlLayout.b G0 = new h();
    private final VM2Bridge.IMEListener H0 = new i();
    private final BacKMirrorTools.EditFinishCallBack I0 = new j();
    private long J0 = 0;
    private final BacKMirrorTools.EditFinishCallBack K0 = new k();
    private final net.easyconn.carman.mirror.vm.f L0 = new l();
    private final f5.d M0 = new m();
    ReentrantLock N0 = new ReentrantLock();
    private Object O0 = new Object();
    private boolean P0 = false;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            x.this.f60567p0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            x.this.A0();
        }
    }

    class b implements View.OnTouchListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f60579b;

        b(float f7) {
            this.f60579b = f7;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            VM2Bridge.getImpl().touchInSurface(x.this.O0(motionEvent, this.f60579b));
            return true;
        }
    }

    class c implements ImageReader.OnImageAvailableListener {

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f60582b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ int f60583f0;

            a(int i7, int i8) {
                this.f60582b = i7;
                this.f60583f0 = i8;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (x.T0) {
                    try {
                        if (x.V0 != null && !x.V0.isRecycled() && x.this.f60567p0 != null && x.this.f60567p0.isShown()) {
                            x xVar = x.this;
                            xVar.P0(this.f60582b, this.f60583f0, xVar.f60567p0);
                            x.this.f60567p0.setImageBitmap(x.V0);
                            if (x.this.f60563l0.getVisibility() == 0) {
                                x.this.f60563l0.setVisibility(8);
                                x.this.f60564m0.f();
                                L.d("VM2AppImageLayer", "onImageAvailable: av_loading.hide()");
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        c() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            synchronized (x.T0) {
                try {
                    Image imageAcquireNextImage = imageReader.acquireNextImage();
                    if (imageAcquireNextImage != null) {
                        if (x.U0 != null && !TextUtils.isEmpty(x.X0) && x.this.E0(imageAcquireNextImage)) {
                            x.this.u0(imageAcquireNextImage);
                            if (x.V0 != null && !x.V0.isRecycled()) {
                                net.easyconn.carman.j.p(new a(imageAcquireNextImage.getWidth(), imageAcquireNextImage.getHeight()));
                            }
                        }
                        imageAcquireNextImage.close();
                    }
                } catch (Throwable th) {
                    L.e("VM2AppImageLayer", th, "onImageAvailable: error!");
                }
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ VM2Bridge.SurfaceInfo f60585b;

        d(VM2Bridge.SurfaceInfo surfaceInfo) {
            this.f60585b = surfaceInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("VM2AppImageLayer", "initDisplayView: showInSurface: ");
            VM2Bridge.getImpl().showInSurface(this.f60585b);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            L.d("VM2AppImageLayer", "initDisplayView: launchApkByVirtualDisplay: " + x.f60554a1);
            String unused = x.X0 = x.f60554a1;
            VM2Bridge.getImpl().launchApkByVirtualDisplay(x.f60554a1);
        }
    }

    class f implements View.OnLayoutChangeListener {
        f() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            Rect rect = new Rect(0, 0, x.this.f60561j0.getWidth(), x.this.f60561j0.getHeight());
            L.d(x.this.TAG(), "mLayoutNavi onLayoutChange: " + rect);
            x.this.f60562k0.layoutDefault(rect);
        }
    }

    class g implements net.easyconn.carman.mirror.vm.i.b {
        g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(BigDecimal bigDecimal, net.easyconn.carman.mirror.vm.i.c cVar) {
            if (x.this.f60562k0 != null) {
                x.this.f60562k0.setDpiRatio(bigDecimal);
                x.this.f60562k0.setResolutionType(cVar);
            }
        }

        @Override // net.easyconn.carman.mirror.vm.i.b
        public void a(String str, final net.easyconn.carman.mirror.vm.i.c cVar, final BigDecimal bigDecimal) {
            L.d(x.this.TAG(), "onQueryResolutionDpiEnd: " + bigDecimal + " ," + cVar);
            net.easyconn.carman.j.p(new Runnable() { // from class: v3.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60612b.c(bigDecimal, cVar);
                }
            });
        }
    }

    class h implements VM2MirrorControlLayout.b {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                L.d("VM2AppImageLayer", "mExecutor run: onBackClick");
                x.this.y0(false, false);
                long jUptimeMillis = SystemClock.uptimeMillis();
                KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, 0, 4, 0);
                VM2Bridge.getImpl().onKeyEvent(keyEvent, keyEvent.getKeyCode(), 0);
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e7) {
                    L.e("VM2AppImageLayer", e7, "onBackClick sleep");
                }
                KeyEvent keyEvent2 = new KeyEvent(jUptimeMillis, SystemClock.uptimeMillis(), 1, 4, 0);
                VM2Bridge.getImpl().onKeyEvent(keyEvent2, keyEvent2.getKeyCode(), 0);
            }
        }

        h() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(long j7) {
            x.this.f60560i0.destroyDrawingCache();
            net.easyconn.carman.common.base.mirror.h.f().a(new n0());
            L.d(x.this.TAG(), "onUploadClick cost: " + (SystemClock.uptimeMillis() - j7));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(Bitmap bitmap, final long j7) throws Throwable {
            l2.b.b(bitmap);
            net.easyconn.carman.j.p(new Runnable() { // from class: v3.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60352b.i(j7);
                }
            });
        }

        @Override // net.easyconn.carman.mirror.VM2MirrorControlLayout.b
        public void a() {
            L.d(x.this.TAG(), "onHomeClick:");
            net.easyconn.carman.common.base.mirror.f fVarE = net.easyconn.carman.common.base.mirror.h.f().e("VM2LauncherLayer");
            L.d(x.this.TAG(), "onHomeClick: layerVmLauncher=" + fVarE);
            if (fVarE == null) {
                m0.L(null);
            } else {
                net.easyconn.carman.common.base.mirror.h.f().u(fVarE);
            }
        }

        @Override // net.easyconn.carman.mirror.VM2MirrorControlLayout.b
        public void b() {
            L.d(x.this.TAG(), "onRecentClick:");
        }

        @Override // net.easyconn.carman.mirror.VM2MirrorControlLayout.b
        public void c(BigDecimal bigDecimal) throws Throwable {
            L.d(x.this.TAG(), "onDpiConfirm: dpiRatio=" + bigDecimal + ", mLastDpiRatio=" + x.Y0);
            if (bigDecimal.equals(x.Y0)) {
                return;
            }
            net.easyconn.carman.mirror.vm.i.c().f(x.f60554a1, bigDecimal);
            net.easyconn.carman.common.base.mirror.v.j("修改Dpi后请重启应用");
            VM2RomPresenter.f56034i.j(x.f60554a1);
            x.this.finish();
        }

        @Override // net.easyconn.carman.mirror.VM2MirrorControlLayout.b
        public void d(net.easyconn.carman.mirror.vm.i.c cVar) {
            L.d(x.this.TAG(), "onResolutionConfirm: type=" + cVar + ", mLastResolutionType=" + x.Z0);
            if (cVar != x.Z0) {
                net.easyconn.carman.mirror.vm.i.c().g(x.f60554a1, cVar);
                VM2RomPresenter.f56034i.j(x.f60554a1);
                x.this.finish();
            }
        }

        @Override // net.easyconn.carman.mirror.VM2MirrorControlLayout.b
        public void e() {
            final long jUptimeMillis = SystemClock.uptimeMillis();
            x.this.f60560i0.buildDrawingCache();
            final Bitmap drawingCache = x.this.f60560i0.getDrawingCache();
            net.easyconn.carman.j.s(new Runnable() { // from class: v3.z
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f60620b.j(drawingCache, jUptimeMillis);
                }
            });
        }

        @Override // net.easyconn.carman.mirror.VM2MirrorControlLayout.b
        public void f() throws Throwable {
            L.d(x.this.TAG(), "onQueryResolutionAndDpi: ");
            net.easyconn.carman.mirror.vm.i.c().h(x.f60554a1);
        }

        @Override // net.easyconn.carman.mirror.VM2MirrorControlLayout.b
        public void onBackClick() {
            L.d(x.this.TAG(), "onBackClick:");
            if (x.this.f60569r0 == null) {
                return;
            }
            x.this.f60569r0.submit(new a());
        }
    }

    class i implements VM2Bridge.IMEListener {

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f60593b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ String f60594f0;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            final /* synthetic */ int f60595g0;

            a(int i7, String str, int i8) {
                this.f60593b = i7;
                this.f60594f0 = str;
                this.f60595g0 = i8;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f60593b == -1) {
                    L.d("VM2AppImageLayer", "mExecutor run: DEF_EVENT_IME_CLIENTCLOSE");
                    x.this.y0(true, false);
                } else {
                    L.d("VM2AppImageLayer", "mExecutor run: showSoftInput");
                    x.this.Q0(this.f60594f0, this.f60593b, this.f60595g0);
                }
            }
        }

        i() {
        }

        @Override // net.easyconn.carman.bridge.VM2Bridge.IMEListener
        public void onIMEText(String str, int i7, int i8) {
            L.e("VM2AppImageLayer", "onIMEText:" + str + SearchAddress.SEPARATOR + i7 + SearchAddress.SEPARATOR + i8 + ", this=" + this);
            if (x.this.f60569r0 == null) {
                return;
            }
            if (i7 == -90001) {
                L.e("VM2AppImageLayer", "FAN:VS:[onBind][onIMEText][pkgName=" + x.f60554a1 + "][001]");
                x.this.N0(i8);
                return;
            }
            if (-10 == i7) {
                L.d("VM2AppImageLayer", "onIMEText: DEF_EVENT_IME_SHOW_TOAST");
                if (1 == i8) {
                    net.easyconn.carman.common.base.mirror.v.i(x.this.getContext(), str, 3000);
                    return;
                } else {
                    net.easyconn.carman.common.base.mirror.v.i(x.this.getContext(), str, 2000);
                    return;
                }
            }
            if (-11 == i7) {
                L.d("VM2AppImageLayer", "onIMEText: DEF_EVENT_IME_CANCEL_TOAST");
                return;
            }
            if (x.this.f60570s0 != null && !x.this.f60570s0.isDone()) {
                L.d("VM2AppImageLayer", "onIMEText: mControlInputFuture.cancel");
                x.this.f60570s0.cancel(true);
            }
            x xVar = x.this;
            xVar.f60570s0 = xVar.f60569r0.schedule(new a(i7, str, i8), 100L, TimeUnit.MILLISECONDS);
        }
    }

    class j extends o {

        class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f60598b;

            a(String str) {
                this.f60598b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                L.d("VM2AppImageLayer", "mExecutor run: onTextChanged: " + this.f60598b);
                x.this.f60577z0 = this.f60598b;
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f60600b;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ int f60601f0;

            b(int i7, int i8) {
                this.f60600b = i7;
                this.f60601f0 = i8;
            }

            /* JADX WARN: Code duplicated, block: B:12:0x010e  */
            /* JADX WARN: Code duplicated, block: B:14:0x0117 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:17:0x0122 A[Catch: Exception -> 0x0150, TryCatch #0 {Exception -> 0x0150, blocks: (B:15:0x0118, B:17:0x0122, B:20:0x0152, B:22:0x015c, B:23:0x018e), top: B:28:0x0118 }] */
            /* JADX WARN: Code duplicated, block: B:20:0x0152 A[Catch: Exception -> 0x0150, TryCatch #0 {Exception -> 0x0150, blocks: (B:15:0x0118, B:17:0x0122, B:20:0x0152, B:22:0x015c, B:23:0x018e), top: B:28:0x0118 }] */
            /* JADX WARN: Code duplicated, block: B:22:0x015c A[Catch: Exception -> 0x0150, TryCatch #0 {Exception -> 0x0150, blocks: (B:15:0x0118, B:17:0x0122, B:20:0x0152, B:22:0x015c, B:23:0x018e), top: B:28:0x0118 }] */
            /* JADX WARN: Code duplicated, block: B:23:0x018e A[Catch: Exception -> 0x0150, TRY_LEAVE, TryCatch #0 {Exception -> 0x0150, blocks: (B:15:0x0118, B:17:0x0122, B:20:0x0152, B:22:0x015c, B:23:0x018e), top: B:28:0x0118 }] */
            /* JADX WARN: Code duplicated, block: B:28:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Instruction removed from duplicated block: B:17:0x0122, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:22:0x015c, please report this as an issue */
            @Override // java.lang.Runnable
            public void run() {
                boolean z6;
                String str;
                String str2;
                L.d("VM2AppImageLayer", "mExecutor run: onSelectionChange: mSyncFromCarText=" + x.this.f60577z0 + ", start=" + this.f60600b + ", end=" + this.f60601f0 + "\n, mLastSyncFromCarText=" + x.this.f60574w0 + ", mLastSyncFromCarSelectStart=" + x.this.f60575x0 + ", mLastSyncFromCarSelectEnd=" + x.this.f60576y0);
                x.this.A0 = this.f60600b;
                x.this.B0 = this.f60601f0;
                if (!TextUtils.equals(x.this.f60577z0, x.this.f60574w0)) {
                    if (TextUtils.equals(x.this.f60577z0, x.this.f60571t0)) {
                        L.d("VM2AppImageLayer", "onSelectionChange: return same with mSyncFromVMText");
                    } else {
                        z6 = true;
                    }
                    str = x.this.f60574w0;
                    str2 = x.this.f60577z0;
                    L.d("VM2AppImageLayer", "onSelectionChange: oldText=" + str + ", newText=" + str2 + ", start=" + this.f60600b + ", end=" + this.f60601f0);
                    x.this.f60574w0 = str2;
                    x.this.f60575x0 = this.f60600b;
                    x.this.f60576y0 = this.f60601f0;
                    if (x.this.D0) {
                        x.this.f60571t0 = str2;
                    }
                    if (z6) {
                        try {
                            if (str2.length() > str.length()) {
                                String strSubstring = str2.substring(this.f60600b - (str2.length() - str.length()), this.f60600b);
                                L.d("VM2AppImageLayer", "onSelectionChange: addedText=" + strSubstring);
                                VM2Bridge.getImpl().setIMEText(strSubstring, 0, 0);
                            } else if (str2.length() < str.length()) {
                                int i7 = this.f60600b;
                                L.d("VM2AppImageLayer", "onSelectionChange: removedText=" + str.substring(i7, (str.length() - str2.length()) + i7));
                                VM2Bridge.getImpl().setIMEText("", 1001, 67);
                            } else {
                                L.d("VM2AppImageLayer", "onSelectionChange: text len equal");
                            }
                        } catch (Exception e7) {
                            L.e("VM2AppImageLayer", e7, "onSelectionChange: Exception");
                            return;
                        }
                    }
                    return;
                }
                L.d("VM2AppImageLayer", "onSelectionChange: return same with mLastSyncFromCarText");
                z6 = false;
                str = x.this.f60574w0;
                str2 = x.this.f60577z0;
                L.d("VM2AppImageLayer", "onSelectionChange: oldText=" + str + ", newText=" + str2 + ", start=" + this.f60600b + ", end=" + this.f60601f0);
                x.this.f60574w0 = str2;
                x.this.f60575x0 = this.f60600b;
                x.this.f60576y0 = this.f60601f0;
                if (x.this.D0) {
                    x.this.f60571t0 = str2;
                }
                if (z6) {
                    return;
                }
                if (str2.length() > str.length()) {
                    String strSubstring2 = str2.substring(this.f60600b - (str2.length() - str.length()), this.f60600b);
                    L.d("VM2AppImageLayer", "onSelectionChange: addedText=" + strSubstring2);
                    VM2Bridge.getImpl().setIMEText(strSubstring2, 0, 0);
                } else if (str2.length() < str.length()) {
                    int i8 = this.f60600b;
                    L.d("VM2AppImageLayer", "onSelectionChange: removedText=" + str.substring(i8, (str.length() - str2.length()) + i8));
                    VM2Bridge.getImpl().setIMEText("", 1001, 67);
                } else {
                    L.d("VM2AppImageLayer", "onSelectionChange: text len equal");
                }
            }
        }

        j() {
            super(x.this, null);
        }

        @Override // v3.x.o, net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onSelectionChange(int i7, int i8) {
            L.d("VM2AppImageLayer", "onSelectionChange: start=" + i7 + ", end=" + i8);
            if (x.this.f60569r0 == null) {
                return;
            }
            x.this.f60569r0.submit(new b(i7, i8));
        }

        @Override // v3.x.o, net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onTextChanged(String str) {
            x.this.J0 = System.currentTimeMillis();
            L.d("VM2AppImageLayer", "onTextChanged: " + str);
            if (x.this.f60569r0 == null) {
                return;
            }
            x.this.f60569r0.submit(new a(str));
        }
    }

    class k extends o {
        k() {
            super(x.this, null);
        }

        @Override // v3.x.o, net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
            x.this.J0 = System.currentTimeMillis();
            L.d("VM2AppImageLayer", "onTextChanged: s=" + ((Object) charSequence) + " ,start=" + i7 + " ,before=" + i8 + " ,count=" + i9);
            if (!x.this.D0 && TextUtils.equals(x.this.f60571t0, charSequence) && i8 == 0) {
                L.d("VM2AppImageLayer", "onTextChanged: return mTextSyncFromVM=" + x.this.f60571t0);
                return;
            }
            if (i9 > 0) {
                VM2Bridge.getImpl().setIMEText(charSequence.subSequence(i7, i9 + i7).toString(), 0, i8);
            } else {
                if (i9 != 0 || i8 <= 0) {
                    return;
                }
                VM2Bridge.getImpl().setIMEText("", 1001, 67);
            }
        }
    }

    class l extends net.easyconn.carman.mirror.vm.f {
        l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            x.this.z0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g() {
            x.this.K0();
        }

        @Override // net.easyconn.carman.mirror.vm.f
        public void a(String str, boolean z6) {
            if (!TextUtils.equals(str, x.f60554a1)) {
                L.w("VM2AppImageLayer", "onInstallAppStatusChanged: packageName=" + str + " not match");
                VM2RomPresenter.f56034i.j(x.f60554a1);
                x.this.finish();
                return;
            }
            if (z6) {
                net.easyconn.carman.j.p(new Runnable() { // from class: v3.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60357b.f();
                    }
                });
                return;
            }
            L.w("VM2AppImageLayer", "onInstallAppStatusChanged: packageName=" + str + " install failed");
            VM2RomPresenter.f56034i.j(x.f60554a1);
            x.this.finish();
        }

        @Override // net.easyconn.carman.mirror.vm.f
        public void c() {
            net.easyconn.carman.j.p(new Runnable() { // from class: v3.c0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60393b.g();
                }
            });
        }
    }

    class n implements AppIconLoadListener {
        n() {
        }

        @Override // net.easyconn.carman.utils.AppIconLoadListener
        public void onAppIconLoad(Bitmap bitmap) {
            x.this.f60565n0.setImageBitmap(bitmap);
        }
    }

    private class o implements BacKMirrorTools.EditFinishCallBack {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                L.d("VM2AppImageLayer", "mExecutor run: onHideSoftInput: ");
                x.this.y0(false, true);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                L.d("VM2AppImageLayer", "mExecutor run: onEditDown: ");
                VM2Bridge.getImpl().setIMEText("", 1001, 66);
                x.this.y0(true, true);
            }
        }

        private o() {
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public boolean getShadeState() {
            return false;
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onEditDown() {
            L.ps("VM2AppImageLayer", "onEditDown: ");
            if (x.this.f60569r0 == null) {
                return;
            }
            x.this.f60569r0.submit(new b());
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onHideSoftInput() {
            L.d("VM2AppImageLayer", "onHideSoftInput: ");
            if (x.this.f60569r0 == null) {
                return;
            }
            x.this.f60569r0.submit(new a());
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public Void onItemClick(int i7) {
            return null;
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public Void onLoadMore() {
            return null;
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        /* synthetic */ o(x xVar, f fVar) {
            this();
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onTextChanged(String str) {
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void setShadeState(boolean z6) {
        }

        @Override // net.easyconn.carman.utils.BacKMirrorTools.EditFinishCallBack
        public void onSelectionChange(int i7, int i8) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x0208  */
    /* JADX WARN: Code duplicated, block: B:72:0x0217  */
    /* JADX WARN: Code duplicated, block: B:73:0x021b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0220  */
    /* JADX WARN: Code duplicated, block: B:77:0x0222  */
    public void A0() {
        int i7;
        float f7;
        float f8;
        int iIntValue;
        int i8;
        int i9;
        float f9;
        double d7;
        int taskId;
        Bitmap bitmap;
        ImageView imageView;
        this.f60561j0.setVisibility(OpenMirrorAppBridge.getImpl().isFloatMirror() ? 8 : 0);
        int measuredWidth = this.f60567p0.getMeasuredWidth();
        int measuredHeight = this.f60567p0.getMeasuredHeight();
        L.e("VM2AppImageLayer", "initDisplayView() measuredWidth:" + measuredWidth + ", measuredHeight:" + measuredHeight + ", isFloatMirror: " + OpenMirrorAppBridge.getImpl().isFloatMirror());
        Display defaultDisplay = ((WindowManager) net.easyconn.carman.common.base.x.a().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        L.d("VM2AppImageLayer", "initDisplayView: phoneWidth:" + point.x + ", phoneHeight:" + point.y + " ,phoneDpi:" + displayMetrics.densityDpi);
        double d8 = (double) measuredWidth;
        double d9 = (double) measuredHeight;
        double d10 = 1.4d * d9;
        float f10 = 0.6f;
        if (d8 < d10) {
            float fX0 = x0(measuredWidth, measuredHeight);
            if (OpenMirrorAppBridge.getImpl().isFloatMirror()) {
                f10 = fX0;
            } else if (fX0 > 2.0f) {
                f10 = 2.0f;
            } else if (fX0 >= 0.6d) {
                f10 = fX0;
            }
            i8 = (int) (measuredWidth * f10);
            i9 = (int) (measuredHeight * f10);
            int iMax = (int) (Math.max(0.95f, f10 / fX0) * displayMetrics.densityDpi);
            BigDecimal bigDecimalD = net.easyconn.carman.mirror.vm.i.c().d();
            Y0 = bigDecimalD;
            int iIntValue2 = bigDecimalD.multiply(BigDecimal.valueOf(iMax)).intValue();
            L.d("VM2AppImageLayer", "mDisplayView: dpi=" + iMax + ", dpiRatio=" + bigDecimalD + ", scale_dpi=" + iIntValue2);
            iIntValue = iIntValue2;
        } else {
            float f11 = 400.0f;
            if (TextUtils.equals(f60554a1, "com.tencent.qqlive")) {
                if (d8 >= d9 * 2.5d) {
                    f8 = 1170.0f / measuredHeight;
                }
                f7 = 400.0f;
                i7 = 240;
                if (f8 == 0.0f) {
                    f9 = (i7 * f7) / (measuredHeight * 160.0f);
                    d7 = f9;
                    if (d7 > 2.3d) {
                        f10 = 2.3f;
                    } else if (d7 >= 0.6d) {
                        f10 = f9;
                    }
                } else {
                    f10 = f8;
                }
                BigDecimal bigDecimalD2 = net.easyconn.carman.mirror.vm.i.c().d();
                Y0 = bigDecimalD2;
                iIntValue = bigDecimalD2.multiply(BigDecimal.valueOf(i7)).intValue();
                L.d("VM2AppImageLayer", "mDisplayView: swdp=" + f7 + ", dpi=" + i7 + ", dpiRatio=" + bigDecimalD2 + ", scale_dpi=" + iIntValue);
                StringBuilder sb = new StringBuilder();
                sb.append("initDisplayView: scale=");
                sb.append(f10);
                L.d("VM2AppImageLayer", sb.toString());
                i8 = (int) (((float) measuredWidth) * f10);
                i9 = (int) (((float) measuredHeight) * f10);
            } else {
                i7 = 360;
                if (!TextUtils.equals(f60554a1, "com.autonavi.minimap")) {
                    if (TextUtils.equals(f60554a1, "com.baidu.BaiduMap")) {
                        i7 = 560;
                        f7 = 400.0f;
                        f8 = (560 * 400.0f) / (measuredHeight * 160.0f);
                    } else {
                        f7 = 600.0f;
                        if (TextUtils.equals(f60554a1, "com.netease.cloudmusic")) {
                            f8 = 0.0f;
                            i7 = 240;
                        } else if (TextUtils.equals(f60554a1, "com.ximalaya.ting.android")) {
                            f11 = 350.0f;
                        } else if (!TextUtils.equals(f60554a1, "tv.danmaku.bili")) {
                            if (TextUtils.equals(f60554a1, "tv.danmaku.bilibilihd")) {
                                i7 = 480;
                            } else if (!TextUtils.equals(f60554a1, "com.appshare.android.ilisten.hd")) {
                                if (TextUtils.equals(f60554a1, "com.ss.android.ugc.aweme")) {
                                    i7 = 480;
                                    f8 = 0.0f;
                                } else if (TextUtils.equals(f60554a1, "ru.yandex.yandexmaps") || TextUtils.equals(f60554a1, "com.waze")) {
                                    i7 = 560;
                                }
                            }
                        }
                    }
                    if (f8 == 0.0f) {
                        f9 = (i7 * f7) / (measuredHeight * 160.0f);
                        d7 = f9;
                        if (d7 > 2.3d) {
                            f10 = 2.3f;
                        } else if (d7 >= 0.6d) {
                            f10 = f9;
                        }
                    } else {
                        f10 = f8;
                    }
                    BigDecimal bigDecimalD3 = net.easyconn.carman.mirror.vm.i.c().d();
                    Y0 = bigDecimalD3;
                    iIntValue = bigDecimalD3.multiply(BigDecimal.valueOf(i7)).intValue();
                    L.d("VM2AppImageLayer", "mDisplayView: swdp=" + f7 + ", dpi=" + i7 + ", dpiRatio=" + bigDecimalD3 + ", scale_dpi=" + iIntValue);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("initDisplayView: scale=");
                    sb2.append(f10);
                    L.d("VM2AppImageLayer", sb2.toString());
                    i8 = (int) (((float) measuredWidth) * f10);
                    i9 = (int) (((float) measuredHeight) * f10);
                } else if (d8 < 1.2d * d9) {
                    f11 = 680.0f;
                } else if (d8 < d10) {
                    f11 = 570.0f;
                } else if (d8 < 1.6d * d9) {
                    f11 = 490.0f;
                } else if (d8 < d9 * 1.8d) {
                    f11 = 430.0f;
                }
                f8 = 0.0f;
                f7 = f11;
                if (f8 == 0.0f) {
                    f9 = (i7 * f7) / (measuredHeight * 160.0f);
                    d7 = f9;
                    if (d7 > 2.3d) {
                        f10 = 2.3f;
                    } else if (d7 >= 0.6d) {
                        f10 = f9;
                    }
                } else {
                    f10 = f8;
                }
                BigDecimal bigDecimalD4 = net.easyconn.carman.mirror.vm.i.c().d();
                Y0 = bigDecimalD4;
                iIntValue = bigDecimalD4.multiply(BigDecimal.valueOf(i7)).intValue();
                L.d("VM2AppImageLayer", "mDisplayView: swdp=" + f7 + ", dpi=" + i7 + ", dpiRatio=" + bigDecimalD4 + ", scale_dpi=" + iIntValue);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("initDisplayView: scale=");
                sb3.append(f10);
                L.d("VM2AppImageLayer", sb3.toString());
                i8 = (int) (((float) measuredWidth) * f10);
                i9 = (int) (((float) measuredHeight) * f10);
            }
            f8 = 0.0f;
            f7 = 400.0f;
            i7 = 240;
            if (f8 == 0.0f) {
                f9 = (i7 * f7) / (measuredHeight * 160.0f);
                d7 = f9;
                if (d7 > 2.3d) {
                    f10 = 2.3f;
                } else if (d7 >= 0.6d) {
                    f10 = f9;
                }
            } else {
                f10 = f8;
            }
            BigDecimal bigDecimalD5 = net.easyconn.carman.mirror.vm.i.c().d();
            Y0 = bigDecimalD5;
            iIntValue = bigDecimalD5.multiply(BigDecimal.valueOf(i7)).intValue();
            L.d("VM2AppImageLayer", "mDisplayView: swdp=" + f7 + ", dpi=" + i7 + ", dpiRatio=" + bigDecimalD5 + ", scale_dpi=" + iIntValue);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("initDisplayView: scale=");
            sb4.append(f10);
            L.d("VM2AppImageLayer", sb4.toString());
            i8 = (int) (((float) measuredWidth) * f10);
            i9 = (int) (((float) measuredHeight) * f10);
        }
        float f12 = iIntValue;
        L.d("VM2AppImageLayer", "mDisplayView: width=" + i8 + ", height=" + i9 + ", scale=" + f10 + ", dpi=" + iIntValue + ", inch=" + (((float) Math.sqrt((i8 * i8) + (i9 * i9))) / f12) + ", displayMinDp=" + ((int) ((Math.min(i8, i9) * 160.0f) / f12)));
        this.f60567p0.setOnTouchListener(new b(f10));
        VM2Bridge.getImpl().setIMEListener(this.H0);
        StringBuilder sb5 = new StringBuilder();
        sb5.append("initDisplayView: mLastPkgName=");
        sb5.append(X0);
        sb5.append(", pkgName=");
        sb5.append(f60554a1);
        L.d("VM2AppImageLayer", sb5.toString());
        if (!TextUtils.isEmpty(X0) && !TextUtils.equals(f60554a1, X0)) {
            this.f60567p0.setImageBitmap(null);
            VM2RomPresenter.f56034i.j(X0);
        }
        c cVar = new c();
        if (S0 == null) {
            L.w("VM2AppImageLayer", "initDisplayView: mOnImageAvailableThread is null, return!");
            return;
        }
        ImageReader imageReader = U0;
        if (imageReader == null) {
            ImageReader imageReaderNewInstance = ImageReader.newInstance(i8, i9, 1, 12);
            U0 = imageReaderNewInstance;
            imageReaderNewInstance.setOnImageAvailableListener(cVar, new Handler(S0.getLooper()));
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO != null) {
                taskId = activityO.getTaskId();
            } else {
                L.e("VM2AppImageLayer", "initDisplayView topActivity is null");
                taskId = 0;
            }
            VM2Bridge.SurfaceInfo surfaceInfo = new VM2Bridge.SurfaceInfo(i8, i9, iIntValue, taskId, U0.getSurface());
            this.C0 = surfaceInfo;
            net.easyconn.carman.j.q(new d(surfaceInfo), 100L);
            net.easyconn.carman.j.q(new e(), 300L);
            return;
        }
        imageReader.setOnImageAvailableListener(cVar, new Handler(S0.getLooper()));
        synchronized (T0) {
            try {
                if (W0 != null && (bitmap = V0) != null && !bitmap.isRecycled() && (imageView = this.f60567p0) != null && imageView.isShown()) {
                    this.f60567p0.setScaleType(ImageView.ScaleType.MATRIX);
                    this.f60567p0.setImageMatrix(W0);
                    this.f60567p0.setImageBitmap(V0);
                    L.d("VM2AppImageLayer", "initDisplayView: mDisplayView.setImageBitmap(mCacheBitmap)");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f60563l0.getVisibility() == 0) {
            this.f60563l0.setVisibility(8);
            this.f60564m0.f();
            L.d("VM2AppImageLayer", "initDisplayView: av_loading.hide()");
        }
        L.w("VM2AppImageLayer", "initDisplayView: mImageReader not null, return!");
    }

    private void B0() {
        int i7;
        float f7;
        float f8;
        net.easyconn.carman.mirror.vm.i.c cVarE = net.easyconn.carman.mirror.vm.i.c().e();
        Z0 = cVarE;
        int i8 = this.f60558g0;
        int i9 = this.f60559h0;
        L.e("VM2AppImageLayer", "initDisplayViewChangeSize() fullscreen measuredWidth:" + i8 + ", measuredHeight:" + i9);
        if (cVarE == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_2X1) {
            i7 = i9 * 2;
        } else {
            if (cVarE == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_16X9) {
                f7 = i9 * 16;
                f8 = 9.0f;
            } else if (cVarE == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_4X3) {
                f7 = i9 * 4;
                f8 = 3.0f;
            } else if (cVarE == net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_3X4) {
                f7 = i9 * 3;
                f8 = 4.0f;
            } else {
                i7 = i8;
            }
            i7 = (int) (f7 / f8);
        }
        int iMin = Math.min(i7, i8);
        L.e("VM2AppImageLayer", "initDisplayViewChangeSize() changeSize measuredWidth:" + iMin + ", measuredHeight:" + i9);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f60567p0.getLayoutParams();
        layoutParams.dimensionRatio = "W," + iMin + ":" + i9;
        this.f60567p0.setLayoutParams(layoutParams);
        this.f60567p0.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    private void C0(String str) {
        if (TextUtils.isEmpty(f60554a1)) {
            net.easyconn.carman.mirror.vm.k.a(h2.a.VM2_ROM_START);
        }
        f60554a1 = str;
        L.d("VM2AppImageLayer", "initPkg: pkgName:" + f60554a1 + SearchAddress.SEPARATOR + this);
        this.f60563l0.setVisibility(0);
        this.f60564m0.i();
        this.f60567p0.setImageBitmap(null);
        HandlerThread handlerThread = S0;
        if (handlerThread == null || !handlerThread.isAlive()) {
            HandlerThread handlerThread2 = new HandlerThread("onImageAvailableThread");
            S0 = handlerThread2;
            handlerThread2.start();
            L.d("VM2AppImageLayer", "initPkg: mOnImageAvailableThread.start() " + S0);
        }
        AppIconCacheContainer.getInstance().getLocalAppIconWithBitmap(getContext(), f60554a1, (AppIconLoadListener) new n(), true, (String) null);
        for (WhiteAndBlackAppListResponse.AppListBean appListBean : VM2AppApi.f56023d.f()) {
            if (appListBean.getPackageName().equals(f60554a1)) {
                this.f60566o0.setText(appListBean.getAppName() + "\n" + getContext().getString(R.string.trying_to_loading));
            }
        }
        this.f60562k0.setPackageName(f60554a1);
        if (VM2RomPresenter.f56034i.g()) {
            K0();
        }
    }

    public static boolean D0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "").matches("\\d+");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E0(Image image) {
        if (this.f60556b != 0 && image.getTimestamp() - this.f60556b <= 25000000) {
            return false;
        }
        this.f60556b = image.getTimestamp();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(float f7) {
        this.f60558g0 = this.f60567p0.getMeasuredWidth();
        this.f60559h0 = this.f60567p0.getMeasuredHeight();
        L.d("VM2AppImageLayer", "init: mFullScreenDisplayViewWidth:" + this.f60558g0 + ", mFullScreenDisplayViewHeight:" + this.f60559h0);
        if (f7 > 1.0f) {
            B0();
        } else {
            A0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G0(String str) {
        if (VmFloatBridge.getImpl().isFloatMirror()) {
            t0(str);
        } else {
            L.w("VM2AppImageLayer", "skip add not float mirror");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H0() {
        synchronized (T0) {
            try {
                L.d("VM2AppImageLayer", "releaseImageReader: mLastPkgName=" + X0 + ", mImageReader=" + U0);
                X0 = "";
                ImageReader imageReader = U0;
                if (imageReader != null) {
                    imageReader.setOnImageAvailableListener(null, null);
                    U0.close();
                    U0 = null;
                }
                HandlerThread handlerThread = S0;
                if (handlerThread != null) {
                    if (handlerThread.isAlive()) {
                        S0.quitSafely();
                    }
                    L.d("VM2AppImageLayer", "releaseImageReader: mOnImageAvailableThread.quit" + S0);
                    S0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0() {
        C0(f60554a1);
    }

    public static void J0(final String str) {
        if (SystemClock.uptimeMillis() - f60555b1 <= 600) {
            L.d("VM2AppImageLayer", "skip fast click");
            return;
        }
        f60555b1 = SystemClock.uptimeMillis();
        z1.A().d();
        if (!ActivityResultApi.isAllPermissionGranted(net.easyconn.carman.common.base.x.a())) {
            L.d("VM2AppImageLayer", "launchApp: need permission");
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO instanceof BaseActivity) {
                ((BaseActivity) activityO).R(new PermissionFragment(), true);
                return;
            }
            return;
        }
        if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.please_unlock_screen);
            return;
        }
        net.easyconn.carman.common.base.mirror.f fVarK = net.easyconn.carman.common.base.mirror.h.f().k();
        L.d("VM2AppImageLayer", "launchApp: top=" + fVarK + ", packageName=" + str + " ,mLastPkgName=" + X0 + ", pkgName=" + f60554a1);
        boolean z6 = fVarK instanceof x;
        if (z6 && TextUtils.equals(str, f60554a1)) {
            L.d("VM2AppImageLayer", "VM2AppLayer already at the top level");
            return;
        }
        if (!TextUtils.equals(str, f60554a1)) {
            VM2RomPresenter.f56034i.j(X0);
        }
        Runnable runnable = new Runnable() { // from class: v3.t
            @Override // java.lang.Runnable
            public final void run() {
                x.G0(str);
            }
        };
        boolean zA1 = net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().a1();
        boolean zB = z1.A().b();
        boolean zIsShowFloatKey = FloatUtils.isShowFloatKey();
        L.d("VM2AppImageLayer", "launchApp->supportFloating:" + zA1 + ", SplitMirroring:" + zB + ", isShowFloat:" + zIsShowFloatKey);
        if (zIsShowFloatKey && zA1 && !zB) {
            FloatUtils.runOnVmFloatStatus(runnable);
        } else if (z6) {
            ((x) fVarK).C0(str);
        } else {
            t0(str);
        }
        i1.onAction(h2.a.VM2_APP_START, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0() {
        VM2RomPresenter vM2RomPresenter = VM2RomPresenter.f56034i;
        if (vM2RomPresenter.f(f60554a1)) {
            z0();
        } else {
            vM2RomPresenter.e(f60554a1);
        }
    }

    public static void L0() {
        net.easyconn.carman.j.p(new Runnable() { // from class: v3.w
            @Override // java.lang.Runnable
            public final void run() {
                x.H0();
            }
        });
    }

    private static void M0() {
        if (V0 != null) {
            L.d("VM2AppImageLayer", "releaseMemory: " + V0);
            if (!V0.isRecycled()) {
                V0.recycle();
            }
            V0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0095 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:8:0x0077, B:10:0x007f, B:17:0x0095, B:19:0x00a6, B:15:0x008f), top: B:26:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00a6 A[Catch: all -> 0x008d, TRY_LEAVE, TryCatch #0 {all -> 0x008d, blocks: (B:8:0x0077, B:10:0x007f, B:17:0x0095, B:19:0x00a6, B:15:0x008f), top: B:26:0x0077 }] */
    public int N0(int i7) {
        ImageView imageView;
        if (!this.P0) {
            L.e("VM2AppImageLayer", "FAN:VS:[initDisplayView][mOnIMETextUTCStamp=" + Q0 + ",UTC=" + SystemClock.uptimeMillis() + ",interval=" + (SystemClock.uptimeMillis() - Q0) + "][000]");
        }
        int i8 = -1;
        if (this.N0.tryLock()) {
            L.e("VM2AppImageLayer", "FAN:VS:[onBind][initDisplayView][mOnIMETextUTCStamp=" + Q0 + ",UTC=" + SystemClock.uptimeMillis() + ",interval=" + (SystemClock.uptimeMillis() - Q0) + "][001]");
            try {
                if (Q0 > 0 && SystemClock.uptimeMillis() - Q0 > 50) {
                    Q0 = SystemClock.uptimeMillis();
                    VM2RomPresenter.f56034i.j(f60554a1);
                    imageView = this.f60567p0;
                    if (imageView != null) {
                        imageView.post(new Runnable() { // from class: v3.v
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f60549b.I0();
                            }
                        });
                    }
                    i8 = 0;
                } else if (Q0 <= 0) {
                    Q0 = SystemClock.uptimeMillis();
                    VM2RomPresenter.f56034i.j(f60554a1);
                    imageView = this.f60567p0;
                    if (imageView != null) {
                        imageView.post(new Runnable() { // from class: v3.v
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f60549b.I0();
                            }
                        });
                    }
                    i8 = 0;
                }
            } finally {
                this.N0.unlock();
            }
        } else {
            L.e("VM2AppImageLayer", "FAN:VS:[onBind][initDisplayView][mOnIMETextUTCStamp=" + Q0 + "][002]");
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MotionEvent O0(MotionEvent motionEvent, float f7) {
        if (f7 == 1.0f) {
            return motionEvent;
        }
        motionEvent.setLocation(motionEvent.getX() * f7, motionEvent.getY() * f7);
        return motionEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P0(int i7, int i8, ImageView imageView) {
        if (!this.f60557f0 || imageView == null) {
            return;
        }
        Matrix matrix = new Matrix();
        float width = imageView.getWidth() / i7;
        float height = imageView.getHeight() / i8;
        Display defaultDisplay = ((WindowManager) net.easyconn.carman.common.base.x.a().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        float f7 = displayMetrics.densityDpi;
        float f8 = f7 / getResources().getDisplayMetrics().densityDpi;
        L.d(TAG(), "setViewMatrix: _imageview.getWidth()=" + imageView.getWidth() + " ,_image.getWidth()=" + i7);
        L.d(TAG(), "setViewMatrix: _imageview.getHeight()=" + imageView.getHeight() + " ,_image.getHeight()=" + i8);
        L.d(TAG(), "setViewMatrix: phoneDpi=" + f7 + " ,presentationDpi=" + getResources().getDisplayMetrics().densityDpi);
        L.d(TAG(), "setViewMatrix: fw=" + width + " ,fh=" + height + " ,fdpi=" + f8);
        matrix.setScale(width, height);
        L.d(TAG(), "setViewMatrix: setScale: " + width + SearchAddress.SEPARATOR + height);
        W0 = matrix;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        imageView.setImageMatrix(matrix);
        this.f60557f0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q0(String str, int i7, int i8) {
        L.d("VM2AppImageLayer", "showSoftInput: text=" + str + ", i=" + i7 + ", i1=" + i8);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.J0;
        if (jCurrentTimeMillis < 500) {
            L.w("VM2AppImageLayer", "showSoftInput: return, interval=" + jCurrentTimeMillis);
            return;
        }
        if (net.easyconn.carman.common.bluetoothpair.p.N().T()) {
            L.w("VM2AppImageLayer", "showSoftInput: isBluetoothCoverShowing, return!");
        } else if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().S0()) {
            R0(str, i7, i8);
        } else {
            S0(str, i7, i8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    private void R0(String str, int i7, int i8) {
        boolean z6;
        l2.n nVar;
        L.d("VM2AppImageLayer", "showSoftInputInCar: mSyncFromVMText=" + this.f60571t0 + "\n, mLastSyncFromCarText=" + this.f60574w0 + ", mLastSyncFromCarSelectStart=" + this.f60575x0 + ", mLastSyncFromCarSelectEnd=" + this.f60576y0 + "\n, mSyncFromCarText=" + this.f60577z0 + ", mSyncFromCarSelectStart=" + this.A0 + ", mSyncFromCarSelectEnd=" + this.B0);
        if (!TextUtils.isEmpty(this.f60571t0) && TextUtils.equals(this.f60571t0, str) && i7 == this.f60572u0 && i8 == this.f60573v0) {
            L.d("VM2AppImageLayer", "showSoftInputInCar: same with last vm send, not send to car!");
        } else {
            if (TextUtils.isEmpty(this.f60577z0) || !((TextUtils.equals(str, this.f60574w0) && i7 == this.f60575x0 && i8 == this.f60576y0) || (TextUtils.equals(str, this.f60577z0) && i7 == this.A0 && i8 == this.B0))) {
                if (D0(this.f60577z0) && D0(str)) {
                    L.d("VM2AppImageLayer", "showSoftInputInCar: input phone number, not send to car!");
                } else {
                    z6 = true;
                }
                if (TextUtils.isEmpty(this.f60577z0) && TextUtils.isEmpty(this.f60574w0)) {
                    this.f60574w0 = str;
                    this.f60577z0 = str;
                }
                this.f60571t0 = str;
                this.D0 = i7 == -3;
                if (z6) {
                    nVar = this.f60568q0;
                    if (nVar != null) {
                        nVar.b(str);
                    } else {
                        this.f60568q0 = new l2.n(getContext(), str);
                    }
                    if (i7 >= 0 || i7 > str.length() || i8 < 0 || i8 > str.length()) {
                        this.f60568q0.setSelection(str.length(), str.length());
                    } else {
                        this.f60568q0.setSelection(i7, i8);
                    }
                    L.d(TAG(), "showSoftInputInCar: registSoftInput getText=" + ((Object) this.f60568q0.getText()) + ", getMSelectionStart=" + this.f60568q0.j() + ", getMSelectionEnd=" + this.f60568q0.i() + ", getInputType=" + this.f60568q0.getInputType());
                    BacKMirrorTools.INSTANCE.registSoftInput(this.f60568q0, this.I0);
                }
            }
            L.d("VM2AppImageLayer", "showSoftInputInCar: same with carInput, not send to car!");
        }
        z6 = false;
        if (TextUtils.isEmpty(this.f60577z0)) {
            this.f60574w0 = str;
            this.f60577z0 = str;
        }
        this.f60571t0 = str;
        this.D0 = i7 == -3;
        if (z6) {
            nVar = this.f60568q0;
            if (nVar != null) {
                nVar.b(str);
            } else {
                this.f60568q0 = new l2.n(getContext(), str);
            }
            if (i7 >= 0) {
                this.f60568q0.setSelection(str.length(), str.length());
            } else {
                this.f60568q0.setSelection(str.length(), str.length());
            }
            L.d(TAG(), "showSoftInputInCar: registSoftInput getText=" + ((Object) this.f60568q0.getText()) + ", getMSelectionStart=" + this.f60568q0.j() + ", getMSelectionEnd=" + this.f60568q0.i() + ", getInputType=" + this.f60568q0.getInputType());
            BacKMirrorTools.INSTANCE.registSoftInput(this.f60568q0, this.I0);
        }
    }

    private void S0(String str, int i7, int i8) {
        this.f60571t0 = str;
        this.D0 = i7 == -3;
        l2.n nVar = this.f60568q0;
        if (nVar != null) {
            nVar.b(str);
        } else {
            this.f60568q0 = new l2.n(getContext(), str);
        }
        if (i7 < 0 || i7 > str.length() || i8 < 0 || i8 > str.length()) {
            this.f60568q0.setSelection(str.length(), str.length());
        } else {
            this.f60568q0.setSelection(i7, i8);
        }
        L.d(TAG(), "showSoftInputInPhone: registSoftInput getText=" + ((Object) this.f60568q0.getText()) + ", getMSelectionStart=" + this.f60568q0.j() + ", getMSelectionEnd=" + this.f60568q0.i() + ", getInputType=" + this.f60568q0.getInputType());
        BacKMirrorTools.INSTANCE.registSoftInput(this.f60568q0, this.K0);
        net.easyconn.carman.common.base.mirror.v.e(R.string.back_mirror_no_input);
    }

    private static void t0(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("pkgName", str);
        net.easyconn.carman.common.base.mirror.h.f().b(new x(), bundle);
        OpenMirrorAppBridge.getImpl().callbackTwinSpaceAppLaunch(str);
        VM2RomPresenter.f56034i.l(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(Image image) {
        int width = image.getWidth();
        int height = image.getHeight();
        Image.Plane plane = image.getPlanes()[0];
        ByteBuffer buffer = plane.getBuffer();
        int pixelStride = plane.getPixelStride();
        Bitmap bitmapV0 = v0(width + ((plane.getRowStride() - (pixelStride * width)) / pixelStride), height);
        if (bitmapV0 != null) {
            bitmapV0.copyPixelsFromBuffer(buffer);
        }
    }

    private Bitmap v0(int i7, int i8) {
        Bitmap bitmap = V0;
        if (bitmap == null || bitmap.isRecycled() || V0.getWidth() != i7 || V0.getHeight() != i8) {
            M0();
            this.f60557f0 = true;
            V0 = Bitmap.createBitmap(getResources().getDisplayMetrics(), i7, i8, Bitmap.Config.ARGB_8888);
            L.d("VM2AppImageLayer", "getBitmapFromCache: createBitmap width=" + i7 + " ,height=" + i8);
        }
        return V0;
    }

    private float x0(int i7, int i8) {
        Display defaultDisplay = ((WindowManager) net.easyconn.carman.common.base.x.a().getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        L.d("VM2AppImageLayer", "phoneRealSize:" + point + ", displaySize:" + i7 + "x" + i8);
        int iMax = Math.max(point.x, point.y);
        int iMin = Math.min(point.x, point.y);
        if (i7 <= i8) {
            iMin = iMax;
            iMax = iMin;
        }
        if (iMax <= i7 && iMin <= i8) {
            return 1.0f;
        }
        float f7 = (iMax * 1.0f) / i7;
        float f8 = (iMin * 1.0f) / i8;
        float fMax = Math.max(f7, f8);
        L.d("VM2AppImageLayer", "wScale:" + f7 + ", hScale:" + f8);
        return fMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(boolean z6, boolean z7) {
        L.d("VM2AppImageLayer", "hideSoftInput: fromVM=" + z6 + ", fromCar=" + z7);
        if (!z7) {
            BacKMirrorTools.INSTANCE.unRegitSoftInput();
        }
        this.f60571t0 = "";
        this.f60577z0 = "";
        this.f60574w0 = "";
        this.f60572u0 = 0;
        this.f60573v0 = 0;
        this.f60575x0 = 0;
        this.f60576y0 = 0;
        this.A0 = 0;
        this.B0 = 0;
        if (z6) {
            return;
        }
        VM2Bridge.getImpl().setIMEText("", 1000, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0() {
        final float mirrorRatio = OrientationManager.get().getMirrorRatio();
        L.d("VM2AppImageLayer", "init: getLayoutId: car display width:height = " + mirrorRatio);
        if (mirrorRatio > 1.0f) {
            net.easyconn.carman.mirror.vm.i.c().i(this.F0);
            this.G0.f();
        }
        if (this.f60558g0 == 0) {
            this.f60567p0.post(new Runnable() { // from class: v3.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60546b.F0(mirrorRatio);
                }
            });
        } else if (mirrorRatio > 1.0f) {
            B0();
        } else {
            A0();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "VM2AppImageLayer";
    }

    @Override // net.easyconn.carman.common.base.e2, net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return OpenMirrorAppBridge.getImpl().isFloatMirror() ? R.id.mirror_full_container : super.containerId();
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.layer_vm2_app_image;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean onBackPressed() {
        if (!OpenMirrorAppBridge.getImpl().isFloatMirror()) {
            return super.onBackPressed();
        }
        L.d("VM2AppImageLayer", "onBackPressed: isFloatMirror return true");
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        Bundle arguments = getArguments();
        if (arguments == null) {
            finish();
            return;
        }
        L.d("VM2AppImageLayer", "onCreate() " + this);
        VM2RomPresenter.f56034i.k(this.L0);
        this.f60569r0 = Executors.newSingleThreadScheduledExecutor();
        this.f60560i0 = (ViewGroup) view.findViewById(net.easyconn.carman.ec.R.id.cl_root);
        this.f60567p0 = (ImageView) view.findViewById(net.easyconn.carman.ec.R.id.image_view);
        this.f60564m0 = (AVLoadingIndicatorView) view.findViewById(net.easyconn.carman.ec.R.id.av_loading);
        this.f60563l0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.cl_loading);
        ImageView imageView = (ImageView) view.findViewById(net.easyconn.carman.ec.R.id.iv_loading);
        this.f60565n0 = imageView;
        OutlineProvider.clipRoundRect(imageView, getResources().getDimension(net.easyconn.carman.theme.dark.R.dimen.r_2));
        this.f60566o0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_app_name);
        this.f60564m0.setIndicator(new j1.a());
        ViewGroup viewGroup = (ViewGroup) view.findViewById(net.easyconn.carman.ec.R.id.layoutNavi);
        this.f60561j0 = viewGroup;
        viewGroup.addOnLayoutChangeListener(this.E0);
        VM2MirrorControlLayout vM2MirrorControlLayout = (VM2MirrorControlLayout) view.findViewById(net.easyconn.carman.ec.R.id.layout_control);
        this.f60562k0 = vM2MirrorControlLayout;
        vM2MirrorControlLayout.setOnActionListener(this.G0);
        this.f60562k0.setBtHomeVisible(true);
        InstallAppBroadcastReceiver.h(this.M0);
        net.easyconn.carman.mirror.vm.k.f56186d.c();
        C0(arguments.getString("pkgName"));
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        L.d(TAG(), "onDestroy() " + this);
        VM2RomPresenter.f56034i.o(this.L0);
        net.easyconn.carman.mirror.vm.k.f56186d.d();
        InstallAppBroadcastReceiver.j(this.M0);
        ScheduledFuture scheduledFuture = this.f60570s0;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            this.f60570s0.cancel(true);
            this.f60570s0 = null;
        }
        this.f60569r0.shutdown();
        this.f60569r0 = null;
        this.f60567p0.setImageBitmap(null);
        this.f60567p0 = null;
        this.f60557f0 = true;
        y0(false, false);
        VM2Bridge.getImpl().setIMEListener(null);
        if (Config.supportCustomFloatNaviBar()) {
            this.f60562k0.setOnActionListener(null);
            this.f60561j0.removeOnLayoutChangeListener(this.E0);
            L.d(TAG(), "removeOnLayoutChangeListener mFloatOnLayoutChangeListener");
        }
        super.onDestroy();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        L.d("VM2AppImageLayer", "onResume() isFloatMirror: " + OpenMirrorAppBridge.getImpl().isFloatMirror());
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStart() {
        super.onSplitMirrorStart();
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onSplitMirrorStop() {
        super.onSplitMirrorStop();
    }

    public String w0() {
        return f60554a1;
    }

    class m implements f5.d {
        m() {
        }

        @Override // f5.d
        public int getInstallActionOrder() {
            return 0;
        }

        @Override // f5.d
        public void onPackageRemove(AppInfo appInfo) {
            if (TextUtils.equals(x.f60554a1, appInfo.getPackage_name())) {
                net.easyconn.carman.common.base.mirror.v.e(R.string.install_app_on_phone);
                VM2RomPresenter.f56034i.j(x.f60554a1);
                x.this.finish();
            }
        }

        @Override // f5.d
        public void onPackageAdd(AppInfo appInfo) {
        }
    }
}
