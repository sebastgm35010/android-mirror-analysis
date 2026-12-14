package net.easyconn.carman.common.base;

import android.graphics.Point;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.logging.type.LogSeverity;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.Protocol;
import net.easyconn.carman.utils.ScreenBrightnessUtils;

/* JADX INFO: loaded from: classes7.dex */
public class p1 implements i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f54609o = "p1";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final o0 f54610p = o0.z();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static i.a f54611q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static p1 f54612r;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageReader f54617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.b0 f54618f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Runnable f54624l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Runnable f54625m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private net.easyconn.carman.sdk.a f54626n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f54613a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f54614b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Point f54615c = new Point();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f54619g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f54620h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Handler f54621i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f54622j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f54623k = false;

    private p1() {
        net.easyconn.carman.sdk_communication.h0.k(x.a()).o();
        this.f54618f = net.easyconn.carman.sdk_communication.h0.k(x.a()).m();
    }

    private int g(int i7, int i8, int i9, int i10, int i11) {
        return i7 <= i8 * i9 ? i10 : g(i7, i8 + 40, i9 + 40, i10 + i11, i11);
    }

    private int h(int i7, int i8, boolean z6) {
        return g(i7 * i8, LogSeverity.EMERGENCY_VALUE, 480, 200, ((float) i7) / ((float) i8) < 0.5f ? 8 : 12);
    }

    public static synchronized p1 i() {
        try {
            if (f54612r == null) {
                f54612r = new p1();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54612r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(int i7, int i8) {
        OrientationManager.get().setMirrorOrientation(OrientationManager.calculateMirrorOrientation(i7, i8, this.f54613a), "SystemImageAvailableListener-initVirtualDisplay()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(MediaProjection mediaProjection, int i7) {
        L.d(f54609o, "startMediaProjectionService result :" + mediaProjection + " code:" + i7);
        if (mediaProjection == null) {
            f54611q = i.a.CANCEL;
        } else {
            f54611q = i.a.GRANT;
        }
        this.f54619g.set(false);
    }

    private int m() {
        if (net.easyconn.carman.sdk.f.j().z()) {
            L.i(f54609o, "third app presentation is show");
            return 64;
        }
        o0 o0Var = f54610p;
        if (o0Var.T()) {
            return 1;
        }
        if (o0Var.x(this.f54613a) != null) {
            return 0;
        }
        j jVar = o0Var.f54567l;
        if (jVar != null && jVar.y() && !this.f54618f.c0()) {
            return 2;
        }
        if (ScreenBrightnessUtils.isScreenOffOrLocked() && !o0Var.k()) {
            return 4;
        }
        if (this.f54620h.get()) {
            L.e(f54609o, "quit !");
            return 8;
        }
        if (o0Var.t() <= 0) {
            return 0;
        }
        L.e(f54609o, "Image Cover !");
        return 16;
    }

    @Override // net.easyconn.carman.common.base.i
    public void a(Point point) {
        this.f54615c.set(point.x, point.y);
    }

    @Override // net.easyconn.carman.common.base.i
    public synchronized int c() {
        return j();
    }

    @Override // net.easyconn.carman.common.base.i
    public i.a d() {
        return f54610p.k() ? i.a.GRANT : i.a.WAITING;
    }

    @Override // net.easyconn.carman.common.base.i
    public void e(Integer num) {
        this.f54614b = num;
    }

    public synchronized int j() {
        final int i7;
        final int iF;
        int i8;
        try {
            net.easyconn.carman.sdk_communication.h0 h0VarK = net.easyconn.carman.sdk_communication.h0.k(x.a());
            Protocol.ReqConfigCapture reqConfigCaptureB = o0.z().B(this.f54613a);
            if (reqConfigCaptureB != null) {
                Point deviceVideoSize = reqConfigCaptureB.getDeviceVideoSize();
                iF = deviceVideoSize.x;
                i7 = deviceVideoSize.y;
            } else if (h0VarK.o().n()) {
                int iE = h0VarK.o().E();
                iF = h0VarK.o().F();
                i7 = iE;
            } else {
                i7 = 0;
                iF = 0;
            }
            int iMax = Math.max(i7, iF);
            int iMin = Math.min(i7, iF);
            boolean z6 = OrientationManager.calculateMirrorOrientation(iF, i7, this.f54613a) == 1;
            int iU = this.f54618f.M() != null ? this.f54618f.M().u() : 0;
            int iH = h(iMin, iMax, z6);
            if (iU <= 0 || Math.abs(iH - iU) / iH > 0.2f) {
                iU = iH;
            }
            if (iU <= 250) {
                i8 = PsExtractor.VIDEO_STREAM_MASK;
            } else {
                i8 = iU < 380 ? 320 : 440;
            }
            MediaProjectionKeeper.e().r(0);
            String str = f54609o;
            L.d(str, String.format(Locale.ENGLISH, "create System Virtual Display ImageReader (%d*%d), deviceWidth:%s deviceHeight:%s dpi:%s isLand:%s ", Integer.valueOf(iF), Integer.valueOf(i7), Integer.valueOf(iF), Integer.valueOf(i7), Integer.valueOf(i8), Boolean.FALSE));
            ImageReader imageReader = this.f54617e;
            if (imageReader == null || imageReader.getWidth() != iF || this.f54617e.getHeight() != i7) {
                if (this.f54617e != null) {
                    L.d(str, "release old " + this.f54617e);
                    this.f54617e.close();
                }
                this.f54617e = ImageReader.newInstance(iF, i7, 1, 2);
            }
            this.f54617e.setOnImageAvailableListener(this, new Handler(f54610p.y().getLooper()));
            Surface surface = this.f54617e.getSurface();
            o0.z().F0(this.f54613a, new Point(iF, i7));
            net.easyconn.carman.sdk.a aVar = new net.easyconn.carman.sdk.a();
            this.f54626n = aVar;
            aVar.g(new Point(iF, i7));
            this.f54626n.h(iF);
            this.f54626n.e(i7);
            this.f54626n.d(i8);
            this.f54626n.f(surface);
            net.easyconn.carman.sdk.f.j().w(this.f54626n);
            this.f54620h.set(false);
            Runnable runnable = this.f54624l;
            if (runnable != null) {
                this.f54621i.post(runnable);
            } else {
                L.d(str, "mOnDisplayCreateRunnable is null");
            }
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.n1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54547b.k(iF, i7);
                }
            });
        } catch (Throwable th) {
            throw th;
        }
        return 0;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public synchronized void onImageAvailable(ImageReader imageReader) {
        try {
            if (imageReader != this.f54617e) {
                L.i(f54609o, "ImageListener::onImageAvailable reader != mImageReader");
                return;
            }
            if (imageReader == null) {
                L.e(f54609o, "image reader is null!");
                return;
            }
            try {
                Image imageAcquireLatestImage = imageReader.acquireLatestImage();
                if (imageAcquireLatestImage == null) {
                    L.i(f54609o, "image == null!");
                    return;
                }
                try {
                    if (this.f54620h.get()) {
                        L.i(f54609o, "mQuit is true!");
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th) {
                            L.e(f54609o, th);
                        }
                        return;
                    }
                    Image.Plane plane = imageAcquireLatestImage.getPlanes()[0];
                    ByteBuffer buffer = plane.getBuffer();
                    if (buffer == null) {
                        L.i(f54609o, "buffer is null!");
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th2) {
                            L.e(f54609o, th2);
                        }
                        return;
                    }
                    int width = imageAcquireLatestImage.getWidth();
                    int height = imageAcquireLatestImage.getHeight();
                    int pixelStride = plane.getPixelStride();
                    int rowStride = plane.getRowStride() - (pixelStride * width);
                    int iM = m();
                    if (iM <= 0) {
                        o0 o0Var = f54610p;
                        o0Var.x(this.f54613a).m(null, buffer, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54613a).E(o0Var.U()), false, this.f54613a, "system");
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th3) {
                            L.e(f54609o, th3);
                        }
                        return;
                    }
                    L.d(f54609o, "skip this img, " + iM);
                    try {
                        imageAcquireLatestImage.close();
                    } catch (Throwable th4) {
                        L.e(f54609o, th4);
                    }
                    return;
                } catch (Throwable th5) {
                    try {
                        L.e(f54609o, th5);
                        try {
                            imageAcquireLatestImage.close();
                            imageAcquireLatestImage = null;
                        } catch (Throwable th6) {
                            L.e(f54609o, th6);
                        }
                        if (imageAcquireLatestImage != null) {
                        }
                        return;
                    } catch (Throwable th7) {
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th8) {
                            L.e(f54609o, th8);
                        }
                        throw th7;
                    }
                }
                throw th;
            } catch (Throwable th9) {
                L.e(f54609o, th9);
                f54610p.M0();
            }
        } catch (Throwable th10) {
            throw th10;
        }
    }

    @Override // net.easyconn.carman.common.base.i
    public synchronized void release() {
        try {
            try {
                this.f54620h.set(true);
                try {
                    if (this.f54617e != null && !this.f54618f.n()) {
                        this.f54617e.close();
                        this.f54617e = null;
                    }
                } catch (Throwable th) {
                    L.e(f54609o, th);
                }
                if (f54610p.k()) {
                    Runnable runnable = this.f54625m;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.f54622j = false;
                }
            } catch (Throwable th2) {
                L.e(f54609o, th2);
            }
            if (f54611q == i.a.CANCEL) {
                f54611q = null;
            }
            this.f54616d = 0;
            L.d(f54609o, "release startApp " + this.f54622j + ", startServiced " + this.f54623k);
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // net.easyconn.carman.common.base.i
    public void requestPermission() {
        if (this.f54619g.get()) {
            L.d(f54609o, "mRequestMediaProjectPermissionCalled!!");
            return;
        }
        o0 o0Var = f54610p;
        j jVar = o0Var.f54567l;
        if (jVar == null) {
            L.d(f54609o, "mActivityLifecycle is null!!");
            return;
        }
        if (jVar.y() && o0Var.f54567l.i()) {
            L.e(f54609o, "mirror type is covering!");
            return;
        }
        this.f54619g.set(true);
        f54611q = i.a.WAITING;
        L.d(f54609o, "mRequestMediaProjectPermissionCalled.set(true)");
        o0Var.f54567l.C(new z0() { // from class: net.easyconn.carman.common.base.o1
            @Override // net.easyconn.carman.common.base.z0
            public final void a(MediaProjection mediaProjection, int i7) {
                this.f54587a.l(mediaProjection, i7);
            }
        });
    }
}
