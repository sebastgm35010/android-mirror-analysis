package net.easyconn.carman.common.base;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.os.Handler;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.carmanlib.R;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.EncodeQuality;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.Protocol;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class c0 implements i, MediaProjectionKeeper.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static MediaProjection f54201o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f54203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f54204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f54205c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageReader f54210h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final o0 f54199m = o0.z();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f54200n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final HashMap f54202p = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54206d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f54207e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Point f54208f = new Point();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicBoolean f54213k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicBoolean f54214l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.b0 f54211i = net.easyconn.carman.sdk_communication.h0.k(x.a()).m();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.e0 f54212j = net.easyconn.carman.sdk_communication.h0.k(x.a()).n();

    class a implements z0 {
        a() {
        }

        @Override // net.easyconn.carman.common.base.z0
        public void a(MediaProjection mediaProjection, int i7) {
            L.d("MediaProjectImageAvailableListener", "startMediaProjectionService result :" + mediaProjection + " code:" + i7);
            if (mediaProjection == null) {
                MediaProjectionKeeper.e().q(i.a.CANCEL);
            } else {
                MediaProjectionKeeper.e().q(i.a.GRANT);
            }
            c0.this.f54213k.set(false);
        }

        @Override // net.easyconn.carman.common.base.z0
        public void b() {
            c0.this.f54213k.set(false);
        }
    }

    private c0(int i7) {
        this.f54205c = i7;
        MediaProjectionKeeper.e().b(this);
    }

    private int A() {
        if (net.easyconn.carman.sdk.f.j().z()) {
            L.i("MediaProjectImageAvailableListener", "third app presentation is show");
            return 64;
        }
        o0 o0Var = f54199m;
        if (!o0Var.T() && !BuildConfigBridge.getImpl().isPxcFloatMirror()) {
            return 1;
        }
        if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
            return 4;
        }
        if (o0Var.x(this.f54205c) != null) {
            return 0;
        }
        j jVar = o0Var.f54567l;
        if (jVar != null && jVar.y() && !this.f54211i.c0()) {
            return 2;
        }
        if (this.f54214l.get()) {
            L.e("MediaProjectImageAvailableListener", "quit !");
            return 8;
        }
        if (o0Var.t() <= 0) {
            return 0;
        }
        L.e("MediaProjectImageAvailableListener", "Image Cover !");
        return 16;
    }

    private synchronized void j() {
        if (this.f54214l.get()) {
            L.w("MediaProjectImageAvailableListener", "_release() return because quit.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f54206d = 0;
        net.easyconn.carman.common.h.q();
        m();
        if (MediaProjectionKeeper.e().h() == i.a.CANCEL) {
            MediaProjectionKeeper.e().q(null);
        }
        this.f54209g = 0;
        this.f54214l.set(true);
        L.d("MediaProjectImageAvailableListener", "_release() cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    private Bitmap l(int i7, int i8, int i9, int i10, ByteBuffer byteBuffer) {
        DisplayMetrics displayMetrics = x.a().getResources().getDisplayMetrics();
        Bitmap bitmapE = f54199m.G0() ? net.easyconn.carman.common.h.e(i7, i8, i9, i10, byteBuffer) : net.easyconn.carman.common.h.g(displayMetrics, (i9 / i10) + i7, i8);
        bitmapE.copyPixelsFromBuffer(byteBuffer.duplicate());
        Paint paint = new Paint(1);
        Canvas canvas = new Canvas(bitmapE);
        String string = x.a().getString(R.string.please_operation_phone);
        float f7 = displayMetrics.density;
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-1);
        textPaint.setTextSize(f7 * 8.0f);
        StaticLayout staticLayout = new StaticLayout(string, textPaint, i7, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        int height = (int) (bitmapE.getHeight() - (staticLayout.getHeight() * 2.5f));
        paint.setColor(Color.argb(178, 0, 0, 0));
        canvas.drawRect(0.0f, bitmapE.getHeight() - (staticLayout.getHeight() * 4), bitmapE.getWidth(), bitmapE.getHeight(), paint);
        this.f54209g = height;
        canvas.translate(0.0f, height);
        staticLayout.draw(canvas);
        return bitmapE;
    }

    private void m() {
        try {
            if (this.f54210h != null) {
                L.d("MediaProjectImageAvailableListener", "closeImageReader() mImageReader:" + this.f54210h);
                this.f54210h.close();
                this.f54210h = null;
            }
        } catch (Throwable th) {
            L.e("MediaProjectImageAvailableListener", th);
        }
    }

    private Surface n(int i7, int i8) {
        try {
            if (this.f54210h == null) {
                this.f54210h = ImageReader.newInstance(i7, i8, 1, 2);
            }
            this.f54210h.setOnImageAvailableListener(this, new Handler(f54199m.y().getLooper()));
            return this.f54210h.getSurface();
        } catch (Exception e7) {
            throw new SecurityException(e7);
        }
    }

    public static int o() {
        return f54200n;
    }

    public static synchronized c0 p(int i7) {
        c0 c0Var;
        HashMap map = f54202p;
        c0Var = (c0) map.get(Integer.valueOf(i7));
        if (c0Var == null) {
            c0Var = new c0(i7);
            map.put(Integer.valueOf(i7), c0Var);
        }
        return c0Var;
    }

    public static MediaProjection q() {
        return MediaProjectionKeeper.e().f();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d4  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00d4, please report this as an issue */
    private void s() {
        int i7;
        int iF;
        String strT;
        boolean zP;
        int iHeight;
        int iK;
        l lVarE;
        int i8;
        Application applicationA = x.a();
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(applicationA).m();
        net.easyconn.carman.sdk_communication.f0 f0VarO = net.easyconn.carman.sdk_communication.h0.k(applicationA).o();
        Protocol.ReqConfigCapture reqConfigCaptureA = o0.z().A();
        if (reqConfigCaptureA != null) {
            Point cacheVideoSize = reqConfigCaptureA.getCacheVideoSize();
            iF = cacheVideoSize.x;
            i7 = cacheVideoSize.y;
        } else if (f0VarO.n()) {
            int iE = f0VarO.E();
            iF = f0VarO.F();
            i7 = iE;
        } else {
            i7 = 0;
            iF = 0;
        }
        Point point = new Point(iF, i7);
        int iMax = Math.max(point.x, point.y);
        int iMin = Math.min(point.x, point.y);
        if (b0VarM.M() != null) {
            zP = b0VarM.M().p();
            iHeight = b0VarM.M().u();
            strT = b0VarM.M().t();
        } else {
            strT = "";
            zP = false;
            iHeight = 0;
        }
        boolean zIsMirrorLand = OrientationManager.get().isMirrorLand();
        if (!zP || iHeight <= 0) {
            iK = f1.k(strT, iMin, iMax, zIsMirrorLand);
            if (iHeight > 0 && Math.abs(iK - iHeight) / iK <= 0.2f) {
            }
            lVarE = s.i().e();
            if (this.f54212j.n() && lVarE != null) {
                iK = lVarE.f54338e;
            }
            i8 = SpUtil.getInt(x.a(), "SP_DPI", 0);
            if (i8 > 0) {
                L.d("MediaProjectImageAvailableListener", "debug finalDpi=" + i8);
                iK = i8;
            }
            f54200n = iK;
            L.d("MediaProjectImageAvailableListener", "finalDpi= coverDpi = " + iK);
        }
        EncodeQuality encodeQualityW = o0.z().w();
        if (encodeQualityW == EncodeQuality.LOW) {
            iHeight = (encodeQualityW.height() * iHeight) / EncodeQuality.MIDDLE.height();
        }
        iK = iHeight;
        lVarE = s.i().e();
        if (this.f54212j.n()) {
            iK = lVarE.f54338e;
        }
        i8 = SpUtil.getInt(x.a(), "SP_DPI", 0);
        if (i8 > 0) {
            L.d("MediaProjectImageAvailableListener", "debug finalDpi=" + i8);
            iK = i8;
        }
        f54200n = iK;
        L.d("MediaProjectImageAvailableListener", "finalDpi= coverDpi = " + iK);
    }

    private boolean t() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i7, int i8) {
        OrientationManager.get().setMirrorOrientation(OrientationManager.calculateMirrorOrientation(i7, i8, this.f54205c), "MediaProjectImageAvailableListener-initVirtualDisplay()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        f54199m.f54567l.D(h1.TRUE_MIRROR, this.f54205c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w() {
        boolean zQ = net.easyconn.carman.b.n().q();
        L.d("MediaProjectImageAvailableListener", "isAppStarted = " + zQ);
        if (zQ) {
            return;
        }
        x0.i().r(true, "MediaProjectImageAvailableListener");
    }

    public static synchronized void y(MediaProjection mediaProjection) {
        try {
            boolean zIsPipeSdk = BuildConfigBridge.getImpl().isPipeSdk();
            f54201o = mediaProjection;
            if (mediaProjection == null) {
                x0.i().q();
            } else {
                x0.i().h();
                L.d("MediaProjectImageAvailableListener", "setMediaProjection: sMediaProjection not null, wait projection image!");
            }
            L.d("MediaProjectImageAvailableListener", "isPipeSdk:" + zIsPipeSdk + ", setMediaProjection() sMediaProjection: " + f54201o);
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean z() {
        j jVar;
        o0 o0Var = f54199m;
        if (o0Var.N() || !o0Var.P() || !o0Var.T()) {
            return false;
        }
        j jVar2 = o0Var.f54567l;
        if (jVar2 != null && jVar2.g()) {
            return false;
        }
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = this.f54211i.M();
        if (this.f54211i.n() && ecp_c2p_client_infoM != null && ecp_c2p_client_infoM.Q() && 1 == ecp_c2p_client_infoM.H()) {
            return false;
        }
        boolean z6 = SpUtil.getBoolean(x.a(), SPConstant.SP_ACCESSIBILITY_CONTROL, false);
        if (ecp_c2p_client_infoM != null) {
            if (this.f54211i.R0() && (jVar = o0Var.f54567l) != null && jVar.u()) {
                return false;
            }
            if (z6 && ecp_c2p_client_infoM.Z()) {
                j jVar3 = o0Var.f54567l;
                return (jVar3 == null || jVar3.f()) ? false : true;
            }
        }
        return !o0Var.S() && o0Var.r() == -1;
    }

    @Override // net.easyconn.carman.common.base.i
    public void a(Point point) {
        this.f54208f.set(point.x, point.y);
    }

    @Override // net.easyconn.carman.common.base.MediaProjectionKeeper.c
    public void b() {
        L.d("MediaProjectImageAvailableListener", "onCapturedStop()");
    }

    @Override // net.easyconn.carman.common.base.i
    public synchronized int c() {
        final int i7;
        int i8;
        l lVarE;
        if (MediaProjectionKeeper.e().f() == null) {
            L.e("MediaProjectImageAvailableListener", "init with null projection service");
            return -1;
        }
        o0 o0Var = f54199m;
        if (o0Var.f54567l == null) {
            L.e("MediaProjectImageAvailableListener", "init with null mCurrentActivity");
            return -2;
        }
        if (ChannelUtil.isJSBD28Channel() || ChannelUtil.isJSBD30Channel()) {
            this.f54206d = 64;
        }
        net.easyconn.carman.sdk_communication.e0 e0Var = this.f54212j;
        if (e0Var == null || !e0Var.n() || (lVarE = s.i().e()) == null) {
            i7 = 0;
            i8 = 0;
        } else {
            i8 = lVarE.f54334a;
            i7 = lVarE.f54335b;
        }
        if (this.f54212j.n()) {
            l lVarE2 = s.i().e();
            if (lVarE2 != null) {
                i8 = lVarE2.f54334a;
                i7 = lVarE2.f54335b;
            }
        } else {
            Protocol.ReqConfigCapture reqConfigCaptureB = o0Var.B(this.f54205c);
            if (reqConfigCaptureB != null) {
                Point deviceVideoSize = reqConfigCaptureB.getDeviceVideoSize();
                i8 = deviceVideoSize.x;
                i7 = deviceVideoSize.y;
            }
        }
        final int i9 = i8;
        if (i7 != 0 && i9 != 0) {
            int i10 = x.a().getResources().getDisplayMetrics().densityDpi;
            s();
            L.d("MediaProjectImageAvailableListener", String.format("initVirtualDisplay() displayId:%s, size(%s*%s), densityDpi:%s , coverDpi ", Integer.valueOf(this.f54205c), Integer.valueOf(i9), Integer.valueOf(i7), Integer.valueOf(i10), Integer.valueOf(f54200n)));
            o0Var.m("ready mirror");
            try {
                VirtualDisplay virtualDisplayC = MediaProjectionKeeper.e().c(i9, i7, i10, n(i9, i7), 2);
                L.d("MediaProjectImageAvailableListener", "initVirtualDisplay() mVirtualDisplay:" + virtualDisplayC);
                if (virtualDisplayC == null) {
                    L.e("MediaProjectImageAvailableListener", "sMediaProjection null");
                    MediaProjectionKeeper.e().p(null);
                    return -4;
                }
                if (this.f54211i.j0()) {
                    net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.a0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f54184b.u(i9, i7);
                        }
                    });
                }
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54198b.v();
                    }
                });
                this.f54214l.set(false);
                return 0;
            } catch (SecurityException e7) {
                L.e("MediaProjectImageAvailableListener", e7);
                if (this.f54211i.d0() && this.f54211i.U0()) {
                    MediaProjectionKeeper.e().p(null);
                    return -4;
                }
                L.d("MediaProjectImageAvailableListener", "initVirtualDisplay() Invalid media projection switch split");
                MediaProjection mediaProjectionF = MediaProjectionKeeper.e().f();
                if (mediaProjectionF != null) {
                    mediaProjectionF.stop();
                }
                MediaProjectionKeeper.e().p(null);
                o0.z().C0(false);
                return 0;
            }
        }
        return -3;
    }

    @Override // net.easyconn.carman.common.base.i
    public i.a d() {
        return MediaProjectionKeeper.e().g();
    }

    @Override // net.easyconn.carman.common.base.i
    public void e(Integer num) {
        this.f54207e = num;
    }

    @Override // net.easyconn.carman.common.base.MediaProjectionKeeper.c
    public void f(boolean z6) {
        L.d("MediaProjectImageAvailableListener", "onCapturedContentVisibilityChanged: " + z6);
        if (z6) {
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.common.base.z
                @Override // java.lang.Runnable
                public final void run() {
                    c0.w();
                }
            }, 50L);
        } else {
            x0.i().r(false, "MediaProjectImageAvailableListener");
        }
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public synchronized void onImageAvailable(ImageReader imageReader) {
        if (imageReader != this.f54210h) {
            L.i("MediaProjectImageAvailableListener", "ImageListener::onImageAvailable reader != mImageReader");
            return;
        }
        if (imageReader == null) {
            L.e("MediaProjectImageAvailableListener", "image reader is null!");
            return;
        }
        try {
            Image imageAcquireLatestImage = imageReader.acquireLatestImage();
            if (imageAcquireLatestImage == null) {
                L.i("MediaProjectImageAvailableListener", "image == null!");
                return;
            }
            x0.i().g();
            try {
                if (this.f54214l.get()) {
                    L.i("MediaProjectImageAvailableListener", "mQuit is true!");
                    try {
                        imageAcquireLatestImage.close();
                    } catch (Throwable th) {
                        L.e("MediaProjectImageAvailableListener", th);
                    }
                    return;
                }
                Image.Plane plane = imageAcquireLatestImage.getPlanes()[0];
                ByteBuffer buffer = plane.getBuffer();
                if (buffer == null) {
                    L.i("MediaProjectImageAvailableListener", "buffer is null!");
                    try {
                        imageAcquireLatestImage.close();
                    } catch (Throwable th2) {
                        L.e("MediaProjectImageAvailableListener", th2);
                    }
                    return;
                }
                x0.i().q();
                x0.i().s();
                if (this.f54212j.n()) {
                    s.i().v(imageAcquireLatestImage);
                    try {
                        imageAcquireLatestImage.close();
                    } catch (Throwable th3) {
                        L.e("MediaProjectImageAvailableListener", th3);
                    }
                    return;
                }
                int width = imageAcquireLatestImage.getWidth();
                int height = imageAcquireLatestImage.getHeight();
                int pixelStride = plane.getPixelStride();
                int rowStride = plane.getRowStride() - (pixelStride * width);
                int iA = A();
                if (iA > 0) {
                    L.d("MediaProjectImageAvailableListener", "skip this img, " + iA);
                    try {
                        imageAcquireLatestImage.close();
                    } catch (Throwable th4) {
                        L.e("MediaProjectImageAvailableListener", th4);
                    }
                    return;
                }
                if (!z()) {
                    this.f54203a = true;
                    this.f54209g = 0;
                } else if (this.f54203a) {
                    this.f54204b = System.currentTimeMillis();
                    this.f54203a = false;
                    int i7 = this.f54206d;
                    if (i7 > 0) {
                        f54199m.x(this.f54205c).m(net.easyconn.carman.common.h.l(width, height, rowStride, pixelStride, buffer, i7), null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "mirror-scaleNaviBar");
                    } else if (t()) {
                        f54199m.x(this.f54205c).m(net.easyconn.carman.common.h.a(width, height, rowStride, pixelStride, buffer), null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "mirror-scaleNaviBar");
                    } else {
                        f54199m.x(this.f54205c).m(null, buffer, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "mirror");
                    }
                } else if (System.currentTimeMillis() - this.f54204b > 500) {
                    Bitmap bitmapL = l(width, height, rowStride, pixelStride, buffer);
                    if (this.f54214l.get()) {
                        L.e("MediaProjectImageAvailableListener", "quit");
                        net.easyconn.carman.common.h.o(bitmapL);
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th5) {
                            L.e("MediaProjectImageAvailableListener", th5);
                        }
                        return;
                    }
                    if (this.f54206d > 0) {
                        net.easyconn.carman.common.h.o(bitmapL);
                        f54199m.x(this.f54205c).m(net.easyconn.carman.common.h.m(bitmapL, this.f54206d), null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "mirror_add_text-scaleNaviBar");
                    } else {
                        try {
                            if (t()) {
                                bitmapL = net.easyconn.carman.common.h.c(bitmapL, (width * 1.0f) / height, rowStride);
                            }
                            f54199m.x(this.f54205c).m(bitmapL, null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "mirror_add_text");
                            net.easyconn.carman.common.h.o(bitmapL);
                        } catch (Throwable th6) {
                            net.easyconn.carman.common.h.o(bitmapL);
                            throw th6;
                        }
                    }
                    try {
                        imageAcquireLatestImage.close();
                    } catch (Throwable th7) {
                        L.e("MediaProjectImageAvailableListener", th7);
                    }
                    return;
                }
                if (this.f54214l.get()) {
                    L.v("MediaProjectImageAvailableListener", "skip by quit!");
                } else {
                    o0 o0Var = f54199m;
                    if (o0Var.G0()) {
                        Bitmap bitmapE = net.easyconn.carman.common.h.e(width, height, rowStride, pixelStride, buffer);
                        if (this.f54206d <= 0 || bitmapE == null) {
                            try {
                                if (t() && bitmapE != null) {
                                    bitmapE = net.easyconn.carman.common.h.c(bitmapE, (width * 1.0f) / height, rowStride);
                                }
                                o0Var.x(this.f54205c).m(bitmapE, null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "mirror_add_print");
                                net.easyconn.carman.common.h.o(bitmapE);
                            } catch (Throwable th8) {
                                net.easyconn.carman.common.h.o(bitmapE);
                                throw th8;
                            }
                        } else {
                            net.easyconn.carman.common.h.o(bitmapE);
                            o0Var.x(this.f54205c).m(net.easyconn.carman.common.h.m(bitmapE, this.f54206d), null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "mirror_add_print-scaleNaviBar");
                        }
                    } else if (f2.b.e().d0()) {
                        Bitmap bitmapD = net.easyconn.carman.common.h.d(width, height, rowStride, pixelStride, buffer);
                        if (this.f54206d > 0) {
                            net.easyconn.carman.common.h.o(bitmapD);
                            o0Var.x(this.f54205c).m(net.easyconn.carman.common.h.m(bitmapD, this.f54206d), null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "showEncodeFps-scaleNaviBar");
                        } else {
                            try {
                                if (t()) {
                                    bitmapD = net.easyconn.carman.common.h.c(bitmapD, (width * 1.0f) / height, rowStride);
                                }
                                o0Var.x(this.f54205c).m(bitmapD, null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "showEncodeFps");
                                net.easyconn.carman.common.h.o(bitmapD);
                            } catch (Throwable th9) {
                                net.easyconn.carman.common.h.o(bitmapD);
                                throw th9;
                            }
                        }
                    } else {
                        int i8 = this.f54206d;
                        if (i8 > 0) {
                            o0Var.x(this.f54205c).m(net.easyconn.carman.common.h.l(width, height, rowStride, pixelStride, buffer, i8), null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "mirror2-scaleNaviBar");
                        } else if (t()) {
                            o0Var.x(this.f54205c).m(net.easyconn.carman.common.h.a(width, height, rowStride, pixelStride, buffer), null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "mirror2");
                        } else {
                            o0Var.x(this.f54205c).m(null, buffer, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54205c).h(), false, this.f54205c, "mirror2");
                        }
                    }
                }
                try {
                    imageAcquireLatestImage.close();
                } catch (Throwable th10) {
                    L.e("MediaProjectImageAvailableListener", th10);
                }
                return;
            } catch (Throwable th11) {
                try {
                    L.e("MediaProjectImageAvailableListener", th11);
                    try {
                        imageAcquireLatestImage.close();
                        imageAcquireLatestImage = null;
                    } catch (Throwable th12) {
                        L.e("MediaProjectImageAvailableListener", th12);
                    }
                    if (imageAcquireLatestImage != null) {
                    }
                    return;
                } catch (Throwable th13) {
                    try {
                        imageAcquireLatestImage.close();
                        throw th13;
                    } catch (Throwable th14) {
                        L.e("MediaProjectImageAvailableListener", th14);
                        throw th13;
                    }
                }
            }
            throw th;
        } catch (Throwable th15) {
            L.e("MediaProjectImageAvailableListener", th15);
            f54199m.M0();
        }
    }

    public int r() {
        return this.f54209g;
    }

    @Override // net.easyconn.carman.common.base.i
    public void release() {
        boolean z6 = true;
        boolean z7 = this.f54211i.n() || this.f54212j.n();
        if (this.f54205c == 0 && z7) {
            z6 = false;
        }
        x(z6);
    }

    @Override // net.easyconn.carman.common.base.i
    public void requestPermission() {
        if (MediaProjectionKeeper.e().f() != null) {
            return;
        }
        if (this.f54213k.get()) {
            L.d("MediaProjectImageAvailableListener", "mRequestMediaProjectPermissionCalled!!");
            return;
        }
        o0 o0Var = f54199m;
        j jVar = o0Var.f54567l;
        if (jVar == null) {
            L.d("MediaProjectImageAvailableListener", "mActivityLifecycle is null!!");
            return;
        }
        if (jVar.y() && o0Var.f54567l.i()) {
            L.e("MediaProjectImageAvailableListener", "mirror type is covering!");
            return;
        }
        this.f54213k.set(true);
        MediaProjectionKeeper.e().q(i.a.WAITING);
        L.d("MediaProjectImageAvailableListener", "mRequestMediaProjectPermissionCalled.set(true)");
        o0Var.f54567l.C(new a());
    }

    public void x(boolean z6) {
        j();
        if (z6) {
            MediaProjectionKeeper.e().m();
        }
    }
}
