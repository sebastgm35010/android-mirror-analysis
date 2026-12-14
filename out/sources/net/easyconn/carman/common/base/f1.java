package net.easyconn.carman.common.base;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Display;
import android.view.Surface;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.logging.type.LogSeverity;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.CarDpiUtils;
import net.easyconn.carman.utils.EncodeQuality;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.Protocol;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class f1 implements i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final HashMap f54244n = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f54247c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageReader f54251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private VirtualDisplay f54252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Display f54253i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f54245a = o0.z();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f54248d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Point f54249e = new Point();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f54250f = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicBoolean f54256l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final k f54257m = k.f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.b0 f54254j = net.easyconn.carman.sdk_communication.h0.k(x.a()).m();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.f0 f54255k = net.easyconn.carman.sdk_communication.h0.k(x.a()).o();

    private class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        AtomicBoolean f54258b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        int f54259f0;

        private b() {
            this.f54258b = new AtomicBoolean(false);
            this.f54259f0 = -1;
        }

        public void a() {
            this.f54259f0 = -1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f54258b.set(true);
            try {
                this.f54259f0 = -1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iN = f1.this.n();
                if (!f1.this.f54256l.get()) {
                    this.f54259f0 = iN;
                }
                L.d("PresentationImageAvailableListener", "CreateVirtualDisplayRunnable " + this.f54259f0 + " cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } finally {
                this.f54258b.set(false);
            }
        }
    }

    private f1(int i7) {
        this.f54246b = i7;
    }

    private synchronized void h() {
        if (this.f54256l.get()) {
            L.w("PresentationImageAvailableListener", "_release() return because quit.");
            return;
        }
        if (this.f54246b == 0) {
            k.f().release();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ImageReader imageReader = this.f54251g;
        if (imageReader != null && Build.VERSION.SDK_INT >= 28) {
            imageReader.discardFreeBuffers();
        }
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.d1
            @Override // java.lang.Runnable
            public final void run() {
                this.f54231b.r();
            }
        });
        this.f54256l.set(true);
        this.f54250f.a();
        L.ps("PresentationImageAvailableListener", "_release() cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    private static int j(int i7, int i8, int i9, int i10, int i11) {
        return i7 <= i8 * i9 ? i10 : j(i7, i8 + 40, i9 + 40, i10 + i11, i11);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0234  */
    public static int k(String str, int i7, int i8, boolean z6) {
        int i9;
        Protocol.ReqConfigCaptureExtend reqConfigCaptureExtendC;
        L.d("PresentationImageAvailableListener", "calculateDpi: min=" + i7 + " ,max=" + i8 + " ,isLand=" + z6 + " ,channel=" + str);
        int dpiFromChannel = net.easyconn.carman.sdk_communication.b0.Y(str) ? 160 : (!net.easyconn.carman.sdk_communication.b0.X(str) || z6) ? -1 : 160;
        if (str.equals("47701")) {
            L.d("PresentationImageAvailableListener", "calculateDpi: 360");
            dpiFromChannel = 360;
        }
        if (str.equals("29132")) {
            L.d("PresentationImageAvailableListener", "calculateDpi: 480");
            dpiFromChannel = 480;
        }
        if (str.equals("30802")) {
            L.d("PresentationImageAvailableListener", "calculateDpi: channel=30802, return 184");
            dpiFromChannel = 184;
        }
        if (str.equals("9995")) {
            L.d("PresentationImageAvailableListener", "calculateDpi: 296");
            dpiFromChannel = 296;
        }
        boolean zEquals = str.equals("346");
        int i10 = PsExtractor.VIDEO_STREAM_MASK;
        if (zEquals) {
            L.d("PresentationImageAvailableListener", "calculateDpi: 240");
            dpiFromChannel = 240;
        }
        if (str.equals("349")) {
            L.d("PresentationImageAvailableListener", "calculateDpi: 260");
            dpiFromChannel = MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED;
        }
        if (str.equals("44001")) {
            L.d("PresentationImageAvailableListener", "calculateDpi: 180");
            dpiFromChannel = 180;
        }
        if (str.equals("39907")) {
            L.d("PresentationImageAvailableListener", "calculateDpi: 216");
            dpiFromChannel = 216;
        }
        if (dpiFromChannel == -1) {
            dpiFromChannel = CarDpiUtils.getDpiFromChannel(str);
            L.d("PresentationImageAvailableListener", "getDpiFromChannel: " + dpiFromChannel);
        }
        if (dpiFromChannel != -1) {
            L.d("PresentationImageAvailableListener", "calculateDpi: fix by channel -》 finalDpi = " + dpiFromChannel);
            return dpiFromChannel;
        }
        if (i8 != 1024 || i7 != 592) {
            i10 = dpiFromChannel;
        }
        if (z6) {
            if (i8 == 1920 && i7 == 720) {
                i10 = 320;
            }
            if (i8 == 1280 && i7 == 720) {
                i10 = 288;
            }
            if (i8 == 1920 && i7 == 1072) {
                i10 = 320;
            }
            if (i8 == 800 && i7 == 480) {
                i10 = PsExtractor.AUDIO_STREAM;
            }
        } else if (i8 == 1600 && i7 == 1392) {
            i10 = 320;
        }
        if (i10 != -1) {
            L.d("PresentationImageAvailableListener", "calculateDpi: fix by max min  -》 finalDpi = " + i10);
            return i10;
        }
        if (!OrientationManager.isScreenCircle()) {
            float f7 = i7 / i8;
            if (z6) {
                if (f7 >= 0.5f || net.easyconn.carman.sdk_communication.h0.k(x.a()).m().w0()) {
                    i9 = 12;
                } else {
                    i9 = 8;
                }
            } else if (f7 >= 0.85f) {
                i9 = 4;
            } else {
                i9 = 8;
            }
            return j(i7 * i8, LogSeverity.EMERGENCY_VALUE, 480, 200, i9);
        }
        Protocol.ViewAreaConfig viewAreaConfigD = o0.z().D();
        if (viewAreaConfigD != null && viewAreaConfigD.getScreenPhysicsSize() != null && (reqConfigCaptureExtendC = o0.z().C()) != null && reqConfigCaptureExtendC.getViewAreaConfig() != null && reqConfigCaptureExtendC.getViewAreaConfig().getViewAreas() != null && reqConfigCaptureExtendC.getViewAreaConfig().getViewAreas().size() > 0) {
            Protocol.ViewArea viewArea = reqConfigCaptureExtendC.getViewAreaConfig().getViewAreas().get(0);
            Protocol.ScreenPhysicsSize screenPhysicsSize = reqConfigCaptureExtendC.getViewAreaConfig().getScreenPhysicsSize();
            L.d("PresentationImageAvailableListener", String.format("calculateDpi: viewArea = %s   screenPhysicsSize = %s", viewArea.toString(), screenPhysicsSize));
            if (screenPhysicsSize != null && screenPhysicsSize.getPhysWidth() > 0.0f && screenPhysicsSize.getPhysHeight() > 0.0f) {
                double width = viewArea.getWidth() / screenPhysicsSize.getPhysWidth();
                L.d("PresentationImageAvailableListener", "calculateDpi: dpi = " + width);
                return (int) width;
            }
            if (viewArea.getSafeArea() != null) {
                i8 = Math.max(viewArea.getSafeArea().getHeight(), viewArea.getSafeArea().getWidth());
                i7 = Math.min(viewArea.getSafeArea().getHeight(), viewArea.getSafeArea().getWidth());
            }
        }
        return l(str, i7, i8);
    }

    private static int l(String str, int i7, int i8) {
        return 140;
    }

    public static synchronized f1 o(int i7) {
        f1 f1Var;
        HashMap map = f54244n;
        f1Var = (f1) map.get(Integer.valueOf(i7));
        if (f1Var == null) {
            f1Var = new f1(i7);
            map.put(Integer.valueOf(i7), f1Var);
        }
        return f1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        j jVar;
        j jVar2 = this.f54245a.f54567l;
        if (jVar2 != null) {
            jVar2.A(this.f54246b);
            int i7 = this.f54246b;
            if (i7 != 0 || (jVar = this.f54245a.f54567l) == null) {
                return;
            }
            jVar.D(h1.STANDARD, i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        try {
            j jVar = this.f54245a.f54567l;
            if (jVar != null) {
                jVar.lightScreenAndDarkLater();
                this.f54245a.f54567l.D(this.f54254j.L(), this.f54246b);
                this.f54245a.f54567l.s(this.f54253i, this.f54246b, this.f54247c);
            }
        } catch (Exception e7) {
            L.e("PresentationImageAvailableListener", e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(boolean z6, CountDownLatch countDownLatch) {
        j jVar = this.f54245a.f54567l;
        if (jVar != null) {
            try {
                jVar.q(this.f54246b);
            } catch (Exception e7) {
                L.e("PresentationImageAvailableListener", e7);
            }
            if (z6) {
                this.f54245a.f54567l.l(this.f54246b);
            }
        }
        countDownLatch.countDown();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:15:0x0039, B:17:0x003d, B:25:0x0080, B:27:0x0090, B:37:0x00a7, B:28:0x0094, B:29:0x0097, B:41:0x00c5, B:24:0x007b, B:14:0x0034, B:30:0x0098, B:36:0x00a6, B:35:0x00a3, B:18:0x0056, B:21:0x005c, B:5:0x0008, B:8:0x0010), top: B:46:0x0001, inners: #0, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 A[Catch: all -> 0x0031, TryCatch #1 {, blocks: (B:3:0x0001, B:15:0x0039, B:17:0x003d, B:25:0x0080, B:27:0x0090, B:37:0x00a7, B:28:0x0094, B:29:0x0097, B:41:0x00c5, B:24:0x007b, B:14:0x0034, B:30:0x0098, B:36:0x00a6, B:35:0x00a3, B:18:0x0056, B:21:0x005c, B:5:0x0008, B:8:0x0010), top: B:46:0x0001, inners: #0, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0090 A[Catch: all -> 0x0031, TryCatch #1 {, blocks: (B:3:0x0001, B:15:0x0039, B:17:0x003d, B:25:0x0080, B:27:0x0090, B:37:0x00a7, B:28:0x0094, B:29:0x0097, B:41:0x00c5, B:24:0x007b, B:14:0x0034, B:30:0x0098, B:36:0x00a6, B:35:0x00a3, B:18:0x0056, B:21:0x005c, B:5:0x0008, B:8:0x0010), top: B:46:0x0001, inners: #0, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0094 A[Catch: all -> 0x0031, TryCatch #1 {, blocks: (B:3:0x0001, B:15:0x0039, B:17:0x003d, B:25:0x0080, B:27:0x0090, B:37:0x00a7, B:28:0x0094, B:29:0x0097, B:41:0x00c5, B:24:0x007b, B:14:0x0034, B:30:0x0098, B:36:0x00a6, B:35:0x00a3, B:18:0x0056, B:21:0x005c, B:5:0x0008, B:8:0x0010), top: B:46:0x0001, inners: #0, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private synchronized void v(final boolean z6) {
        Display display;
        final CountDownLatch countDownLatch;
        Runnable runnable;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            VirtualDisplay virtualDisplay = this.f54252h;
            if (virtualDisplay != null) {
                L.d("PresentationImageAvailableListener", String.format("mPresentationVirtualDisplay(%s) release()", Integer.valueOf(virtualDisplay.getDisplay().getDisplayId())));
                this.f54252h.release();
                this.f54252h = null;
                display = this.f54253i;
                if (display != null) {
                    L.d("PresentationImageAvailableListener", String.format("mDisplay(%s) set null", Integer.valueOf(display.getDisplayId())));
                    this.f54253i = null;
                }
                try {
                    if (this.f54251g != null) {
                        L.d("PresentationImageAvailableListener", this.f54251g + " close()");
                        this.f54251g.close();
                        this.f54251g = null;
                        countDownLatch = new CountDownLatch(1);
                        runnable = new Runnable() { // from class: net.easyconn.carman.common.base.c1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f54216b.t(z6, countDownLatch);
                            }
                        };
                        if (net.easyconn.carman.j.m()) {
                            runnable.run();
                        } else {
                            net.easyconn.carman.j.p(runnable);
                            synchronized (countDownLatch) {
                                try {
                                    countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                                } catch (InterruptedException e7) {
                                    e7.printStackTrace();
                                }
                            }
                        }
                        L.e("PresentationImageAvailableListener", "releaseOnPXCDisconnected() cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    } else {
                        countDownLatch = new CountDownLatch(1);
                        runnable = new Runnable() { // from class: net.easyconn.carman.common.base.c1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f54216b.t(z6, countDownLatch);
                            }
                        };
                        if (net.easyconn.carman.j.m()) {
                            runnable.run();
                        } else {
                            net.easyconn.carman.j.p(runnable);
                            synchronized (countDownLatch) {
                                countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                            }
                        }
                        L.e("PresentationImageAvailableListener", "releaseOnPXCDisconnected() cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                } catch (Throwable th) {
                    L.e("PresentationImageAvailableListener", th);
                }
            } else {
                display = this.f54253i;
                if (display != null) {
                    L.d("PresentationImageAvailableListener", String.format("mDisplay(%s) set null", Integer.valueOf(display.getDisplayId())));
                    this.f54253i = null;
                }
                if (this.f54251g != null) {
                    L.d("PresentationImageAvailableListener", this.f54251g + " close()");
                    this.f54251g.close();
                    this.f54251g = null;
                    countDownLatch = new CountDownLatch(1);
                    runnable = new Runnable() { // from class: net.easyconn.carman.common.base.c1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f54216b.t(z6, countDownLatch);
                        }
                    };
                    if (net.easyconn.carman.j.m()) {
                        runnable.run();
                    } else {
                        net.easyconn.carman.j.p(runnable);
                        synchronized (countDownLatch) {
                            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                        }
                    }
                    L.e("PresentationImageAvailableListener", "releaseOnPXCDisconnected() cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                } else {
                    countDownLatch = new CountDownLatch(1);
                    runnable = new Runnable() { // from class: net.easyconn.carman.common.base.c1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f54216b.t(z6, countDownLatch);
                        }
                    };
                    if (net.easyconn.carman.j.m()) {
                        runnable.run();
                    } else {
                        net.easyconn.carman.j.p(runnable);
                        synchronized (countDownLatch) {
                            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                        }
                    }
                    L.e("PresentationImageAvailableListener", "releaseOnPXCDisconnected() cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            }
        } catch (Throwable th2) {
            L.e("PresentationImageAvailableListener", th2);
        }
        throw th;
    }

    @Override // net.easyconn.carman.common.base.i
    public void a(Point point) {
        this.f54249e.set(point.x, point.y);
    }

    @Override // net.easyconn.carman.common.base.i
    public synchronized int c() {
        L.d("PresentationImageAvailableListener", "initVirtualDisplay " + this.f54250f.f54259f0);
        return this.f54250f.f54259f0;
    }

    @Override // net.easyconn.carman.common.base.i
    public i.a d() {
        return this.f54250f.f54259f0 == 0 ? i.a.GRANT : i.a.WAITING;
    }

    @Override // net.easyconn.carman.common.base.i
    public void e(Integer num) {
        this.f54248d = num;
    }

    public void m() {
        this.f54250f.a();
        this.f54250f.f54258b.set(false);
        L.d("PresentationImageAvailableListener", "cancelCreateVirtualDisplay");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b7 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f7 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0111  */
    /* JADX WARN: Code duplicated, block: B:41:0x011e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0136  */
    /* JADX WARN: Code duplicated, block: B:45:0x0171 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x017f A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01a3 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01c6 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x01cc A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0230 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0234 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0248 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:71:0x024b A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x026c A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:77:0x026f A[Catch: all -> 0x0042, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0277 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:91:0x02e2 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0001, B:5:0x0038, B:13:0x005c, B:17:0x0080, B:21:0x00a3, B:23:0x00b7, B:27:0x00dd, B:29:0x00e7, B:39:0x0112, B:41:0x011e, B:43:0x0137, B:45:0x0171, B:48:0x017f, B:50:0x01a3, B:51:0x01c2, B:53:0x01c6, B:54:0x01c8, B:56:0x01cc, B:57:0x0211, B:59:0x0215, B:61:0x021b, B:62:0x022c, B:64:0x0230, B:66:0x0234, B:71:0x024b, B:72:0x0268, B:77:0x026f, B:82:0x027b, B:84:0x0299, B:86:0x029f, B:87:0x02a2, B:89:0x02de, B:92:0x02e7, B:91:0x02e2, B:32:0x00f7, B:34:0x00fd, B:9:0x0045, B:11:0x004d), top: B:100:0x0001 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x011e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x017f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x01a3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0248, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x024b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x026c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x0277, please report this as an issue */
    public synchronized int n() {
        int iE;
        int i7;
        int iF;
        int iMax;
        int iMin;
        boolean z6;
        int iU;
        String strT;
        boolean zP;
        int iK;
        int i8;
        int i9;
        int i10;
        ImageReader imageReader;
        ImageReader imageReader2;
        h1 h1VarL;
        VirtualDisplay virtualDisplay;
        Display display;
        Surface surface;
        DisplayManager displayManager;
        j jVar;
        int width;
        try {
            this.f54247c = this.f54254j.P(this.f54246b);
            L.d("PresentationImageAvailableListener", "createVirtualDisplayReal() displayId:" + this.f54246b + ", productType:" + this.f54247c);
            Protocol.ReqConfigCapture reqConfigCaptureB = this.f54245a.B(this.f54246b);
            if (reqConfigCaptureB == null) {
                if (this.f54255k.n()) {
                    iE = this.f54255k.E();
                    iF = this.f54255k.F();
                } else {
                    iE = 0;
                    i7 = 0;
                }
                L.d("PresentationImageAvailableListener", "createVirtualDisplayReal: deviceHeight =" + iE + " deviceWidth=" + i7);
                if (iE != 0 && i7 != 0) {
                    Point point = new Point(i7, iE);
                    iMax = Math.max(point.x, point.y);
                    iMin = Math.min(point.x, point.y);
                    if (OrientationManager.calculateMirrorOrientation(i7, iE, this.f54246b) == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    o0.D = OrientationManager.calculateHomeCardSize(z6, iMax, iMin);
                    o0.E = OrientationManager.calculateHomeCardGrid(z6, iMax, iMin);
                    if (this.f54254j.M() != null) {
                        zP = this.f54254j.M().p();
                        iU = this.f54254j.M().u();
                        strT = this.f54254j.M().t();
                    } else {
                        iU = 0;
                        strT = "";
                        zP = false;
                    }
                    if (zP || iU <= 0) {
                        iK = k(strT, iMin, iMax, z6);
                        if (iU > 0 || Math.abs(iK - iU) / iK > 0.2f) {
                            i8 = iK;
                        } else {
                            i8 = iK;
                            iK = iU;
                        }
                    } else {
                        EncodeQuality encodeQualityW = this.f54245a.w();
                        iK = encodeQualityW == EncodeQuality.LOW ? (encodeQualityW.height() * iU) / EncodeQuality.MIDDLE.height() : iU;
                        i8 = 0;
                    }
                    i9 = SpUtil.getInt(x.a(), "SP_DPI", 0);
                    if (i9 > 0) {
                        L.d("PresentationImageAvailableListener", " createVirtualDisplayReal debug finalDpi=" + i9);
                        i10 = i9;
                    } else {
                        i10 = iK;
                    }
                    L.d("PresentationImageAvailableListener", String.format("createVirtualDisplayReal: enableDpi:%s clientInfoDpi:%s calculateDpi:%s finalDpi:%s w:%s h:%s", Boolean.valueOf(zP), Integer.valueOf(iU), Integer.valueOf(i8), Integer.valueOf(i10), Integer.valueOf(i7), Integer.valueOf(iE)));
                    imageReader = this.f54251g;
                    if (imageReader != null) {
                        width = imageReader.getWidth();
                        int height = this.f54251g.getHeight();
                        if (width == i7 || height != iE) {
                            L.d("PresentationImageAvailableListener", "createVirtualDisplayReal: release old " + this.f54251g);
                            this.f54251g.close();
                            this.f54251g = null;
                            if (this.f54252h != null) {
                                L.d("PresentationImageAvailableListener", "createVirtualDisplayReal: release old " + this.f54252h);
                                this.f54252h.release();
                                this.f54252h = null;
                            }
                            if (this.f54253i != null) {
                                this.f54253i = null;
                            }
                        }
                    }
                    if (this.f54251g == null) {
                        L.d("PresentationImageAvailableListener", String.format("createVirtualDisplayReal: createVirtualDisplay width:%s height:%s dpi:%s isLand:%s homeCardSize:%s", Integer.valueOf(i7), Integer.valueOf(iE), Integer.valueOf(i10), Boolean.valueOf(z6), Integer.valueOf(o0.D)));
                        ImageReader imageReaderNewInstance = ImageReader.newInstance(i7, iE, 1, 2);
                        this.f54251g = imageReaderNewInstance;
                        imageReaderNewInstance.setOnImageAvailableListener(this, new Handler(this.f54245a.y().getLooper()));
                    }
                    if (this.f54253i == null && (jVar = this.f54245a.f54567l) != null) {
                        this.f54253i = jVar.k(this.f54246b, i7, iE, i10, this.f54251g.getSurface());
                    }
                    if (this.f54253i == null) {
                        if (this.f54252h == null) {
                            surface = this.f54251g.getSurface();
                            displayManager = (DisplayManager) x.a().getSystemService("display");
                            if (displayManager == null) {
                                return -7;
                            }
                            this.f54252h = displayManager.createVirtualDisplay("ext-display" + this.f54246b, i7, iE, i10, surface, 2);
                        }
                        virtualDisplay = this.f54252h;
                        if (virtualDisplay == null) {
                            return -8;
                        }
                        display = virtualDisplay.getDisplay();
                        this.f54253i = display;
                        if (display == null) {
                            return -9;
                        }
                    }
                    MediaProjectionKeeper.e().r(0);
                    this.f54245a.F0(this.f54246b, new Point(i7, iE));
                    this.f54245a.m("ready split");
                    imageReader2 = this.f54251g;
                    if (imageReader2 != null && Build.VERSION.SDK_INT >= 28) {
                        imageReader2.discardFreeBuffers();
                    }
                    k.f().l(i7, iE);
                    net.easyconn.carman.sdk.a aVar = new net.easyconn.carman.sdk.a();
                    aVar.g(new Point(i7, iE));
                    aVar.d(i10);
                    net.easyconn.carman.sdk.f.j().w(aVar);
                    OrientationManager.get().setMirrorSize(i7, iE);
                    OrientationManager.get().setMirrorOrientation(OrientationManager.calculateMirrorOrientation(i7, iE, this.f54246b), "PresetationImageAvailableListener-initVirtualDisplay()");
                    h1VarL = this.f54254j.L();
                    if (h1VarL != null || h1VarL == h1.TRUE_MIRROR) {
                        this.f54254j.W();
                    }
                    net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.e1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f54240b.s();
                        }
                    });
                    this.f54256l.set(false);
                    return 0;
                }
                return -3;
            }
            Point cacheVideoSize = reqConfigCaptureB.getCacheVideoSize();
            iF = cacheVideoSize.x;
            iE = cacheVideoSize.y;
            i7 = iF;
            L.d("PresentationImageAvailableListener", "createVirtualDisplayReal: deviceHeight =" + iE + " deviceWidth=" + i7);
            if (iE != 0) {
                Point point2 = new Point(i7, iE);
                iMax = Math.max(point2.x, point2.y);
                iMin = Math.min(point2.x, point2.y);
                if (OrientationManager.calculateMirrorOrientation(i7, iE, this.f54246b) == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                o0.D = OrientationManager.calculateHomeCardSize(z6, iMax, iMin);
                o0.E = OrientationManager.calculateHomeCardGrid(z6, iMax, iMin);
                if (this.f54254j.M() != null) {
                    zP = this.f54254j.M().p();
                    iU = this.f54254j.M().u();
                    strT = this.f54254j.M().t();
                } else {
                    iU = 0;
                    strT = "";
                    zP = false;
                }
                if (zP) {
                    iK = k(strT, iMin, iMax, z6);
                    if (iU > 0) {
                        i8 = iK;
                    } else {
                        i8 = iK;
                    }
                } else {
                    iK = k(strT, iMin, iMax, z6);
                    if (iU > 0) {
                        i8 = iK;
                    } else {
                        i8 = iK;
                    }
                }
                i9 = SpUtil.getInt(x.a(), "SP_DPI", 0);
                if (i9 > 0) {
                    L.d("PresentationImageAvailableListener", " createVirtualDisplayReal debug finalDpi=" + i9);
                    i10 = i9;
                } else {
                    i10 = iK;
                }
                L.d("PresentationImageAvailableListener", String.format("createVirtualDisplayReal: enableDpi:%s clientInfoDpi:%s calculateDpi:%s finalDpi:%s w:%s h:%s", Boolean.valueOf(zP), Integer.valueOf(iU), Integer.valueOf(i8), Integer.valueOf(i10), Integer.valueOf(i7), Integer.valueOf(iE)));
                imageReader = this.f54251g;
                if (imageReader != null) {
                    width = imageReader.getWidth();
                    int height2 = this.f54251g.getHeight();
                    if (width == i7) {
                        L.d("PresentationImageAvailableListener", "createVirtualDisplayReal: release old " + this.f54251g);
                        this.f54251g.close();
                        this.f54251g = null;
                        if (this.f54252h != null) {
                            L.d("PresentationImageAvailableListener", "createVirtualDisplayReal: release old " + this.f54252h);
                            this.f54252h.release();
                            this.f54252h = null;
                        }
                        if (this.f54253i != null) {
                            this.f54253i = null;
                        }
                    } else {
                        L.d("PresentationImageAvailableListener", "createVirtualDisplayReal: release old " + this.f54251g);
                        this.f54251g.close();
                        this.f54251g = null;
                        if (this.f54252h != null) {
                            L.d("PresentationImageAvailableListener", "createVirtualDisplayReal: release old " + this.f54252h);
                            this.f54252h.release();
                            this.f54252h = null;
                        }
                        if (this.f54253i != null) {
                            this.f54253i = null;
                        }
                    }
                }
                if (this.f54251g == null) {
                    L.d("PresentationImageAvailableListener", String.format("createVirtualDisplayReal: createVirtualDisplay width:%s height:%s dpi:%s isLand:%s homeCardSize:%s", Integer.valueOf(i7), Integer.valueOf(iE), Integer.valueOf(i10), Boolean.valueOf(z6), Integer.valueOf(o0.D)));
                    ImageReader imageReaderNewInstance2 = ImageReader.newInstance(i7, iE, 1, 2);
                    this.f54251g = imageReaderNewInstance2;
                    imageReaderNewInstance2.setOnImageAvailableListener(this, new Handler(this.f54245a.y().getLooper()));
                }
                if (this.f54253i == null) {
                    this.f54253i = jVar.k(this.f54246b, i7, iE, i10, this.f54251g.getSurface());
                }
                if (this.f54253i == null) {
                    if (this.f54252h == null) {
                        surface = this.f54251g.getSurface();
                        displayManager = (DisplayManager) x.a().getSystemService("display");
                        if (displayManager == null) {
                            return -7;
                        }
                        this.f54252h = displayManager.createVirtualDisplay("ext-display" + this.f54246b, i7, iE, i10, surface, 2);
                    }
                    virtualDisplay = this.f54252h;
                    if (virtualDisplay == null) {
                        return -8;
                    }
                    display = virtualDisplay.getDisplay();
                    this.f54253i = display;
                    if (display == null) {
                        return -9;
                    }
                }
                MediaProjectionKeeper.e().r(0);
                this.f54245a.F0(this.f54246b, new Point(i7, iE));
                this.f54245a.m("ready split");
                imageReader2 = this.f54251g;
                if (imageReader2 != null) {
                    imageReader2.discardFreeBuffers();
                }
                k.f().l(i7, iE);
                net.easyconn.carman.sdk.a aVar2 = new net.easyconn.carman.sdk.a();
                aVar2.g(new Point(i7, iE));
                aVar2.d(i10);
                net.easyconn.carman.sdk.f.j().w(aVar2);
                OrientationManager.get().setMirrorSize(i7, iE);
                OrientationManager.get().setMirrorOrientation(OrientationManager.calculateMirrorOrientation(i7, iE, this.f54246b), "PresetationImageAvailableListener-initVirtualDisplay()");
                h1VarL = this.f54254j.L();
                if (h1VarL != null) {
                    this.f54254j.W();
                } else {
                    this.f54254j.W();
                }
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54240b.s();
                    }
                });
                this.f54256l.set(false);
                return 0;
            }
            return -3;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public synchronized void onImageAvailable(ImageReader imageReader) {
        Bitmap bitmapG;
        if (imageReader != this.f54251g) {
            L.i("PresentationImageAvailableListener", "ImageListener::onImageAvailable reader != mPresentationImageReader");
            return;
        }
        if (imageReader == null) {
            L.e("PresentationImageAvailableListener", "image reader is null!");
            return;
        }
        try {
            Image imageAcquireLatestImage = imageReader.acquireLatestImage();
            try {
                if (this.f54256l.get()) {
                    if (imageAcquireLatestImage != null) {
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th) {
                            L.e("PresentationImageAvailableListener", th);
                        }
                    }
                    return;
                }
                if (imageAcquireLatestImage == null) {
                    L.i("PresentationImageAvailableListener", "image == null!");
                    if (imageAcquireLatestImage != null) {
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th2) {
                            L.e("PresentationImageAvailableListener", th2);
                        }
                    }
                    return;
                }
                j jVar = this.f54245a.f54567l;
                if (jVar != null && jVar.E()) {
                    L.e("PresentationImageAvailableListener", "mirror type is stand!");
                    try {
                        imageAcquireLatestImage.close();
                    } catch (Throwable th3) {
                        L.e("PresentationImageAvailableListener", th3);
                    }
                    return;
                }
                if (net.easyconn.carman.sdk.f.j().z()) {
                    L.i("PresentationImageAvailableListener", "third app presentation is show");
                    try {
                        imageAcquireLatestImage.close();
                    } catch (Throwable th4) {
                        L.e("PresentationImageAvailableListener", th4);
                    }
                    return;
                }
                Image.Plane plane = imageAcquireLatestImage.getPlanes()[0];
                ByteBuffer buffer = plane.getBuffer();
                if (buffer == null) {
                    try {
                        imageAcquireLatestImage.close();
                    } catch (Throwable th5) {
                        L.e("PresentationImageAvailableListener", th5);
                    }
                    return;
                }
                int width = imageAcquireLatestImage.getWidth();
                int height = imageAcquireLatestImage.getHeight();
                int pixelStride = plane.getPixelStride();
                int rowStride = plane.getRowStride() - (pixelStride * width);
                j jVar2 = this.f54245a.f54567l;
                if (jVar2 == null || !jVar2.H(this.f54246b)) {
                    L.d("PresentationImageAvailableListener", "Wait Presentation Show");
                } else {
                    if (this.f54245a.t() >= 3) {
                        L.e("PresentationImageAvailableListener", "drop image because covering!");
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th6) {
                            L.e("PresentationImageAvailableListener", th6);
                        }
                        return;
                    }
                    if (this.f54257m.g()) {
                        if (this.f54245a.G0()) {
                            bitmapG = net.easyconn.carman.common.h.e(width, height, rowStride, pixelStride, buffer);
                        } else {
                            bitmapG = net.easyconn.carman.common.h.g(x.a().getResources().getDisplayMetrics(), width + (rowStride / pixelStride), height);
                            bitmapG.copyPixelsFromBuffer(buffer);
                        }
                        try {
                            k.f().o(bitmapG, rowStride / pixelStride);
                            net.easyconn.carman.common.h.o(bitmapG);
                        } catch (Throwable th7) {
                            net.easyconn.carman.common.h.o(bitmapG);
                            throw th7;
                        }
                    } else if (this.f54245a.G0()) {
                        Bitmap bitmapE = net.easyconn.carman.common.h.e(width, height, rowStride, pixelStride, buffer);
                        try {
                            this.f54245a.x(this.f54246b).m(bitmapE, null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54246b).h(), false, this.f54246b, "Presentation_add_print2");
                            net.easyconn.carman.common.h.o(bitmapE);
                        } catch (Throwable th8) {
                            net.easyconn.carman.common.h.o(bitmapE);
                            throw th8;
                        }
                    } else if (f2.b.e().d0()) {
                        Bitmap bitmapD = net.easyconn.carman.common.h.d(width, height, rowStride, pixelStride, buffer);
                        try {
                            this.f54245a.x(this.f54246b).m(bitmapD, null, width, height, rowStride, pixelStride, net.easyconn.carman.w.n(this.f54246b).h(), false, this.f54246b, "showEncodeFps");
                            net.easyconn.carman.common.h.o(bitmapD);
                        } catch (Throwable th9) {
                            net.easyconn.carman.common.h.o(bitmapD);
                            throw th9;
                        }
                    } else {
                        Protocol.ReqConfigCapture reqConfigCaptureB = o0.z().B(this.f54246b);
                        this.f54245a.x(this.f54246b).m(null, buffer, width, height, rowStride, pixelStride, (reqConfigCaptureB == null || reqConfigCaptureB.getWantEncoder() != 1) ? net.easyconn.carman.w.n(this.f54246b).E(this.f54245a.U()) : 0, false, this.f54246b, "Presentation");
                    }
                }
                try {
                    imageAcquireLatestImage.close();
                } catch (Throwable th10) {
                    L.e("PresentationImageAvailableListener", th10);
                }
                return;
            } catch (Throwable th11) {
                try {
                    L.e("PresentationImageAvailableListener", th11);
                    if (imageAcquireLatestImage != null) {
                        try {
                            imageAcquireLatestImage.close();
                            imageAcquireLatestImage = null;
                        } catch (Throwable unused) {
                            L.e("PresentationImageAvailableListener", th11);
                            if (imageAcquireLatestImage != null) {
                                imageAcquireLatestImage.close();
                            }
                            return;
                        }
                    }
                    if (imageAcquireLatestImage != null) {
                    }
                    return;
                } catch (Throwable th12) {
                    if (imageAcquireLatestImage != null) {
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th13) {
                            L.e("PresentationImageAvailableListener", th13);
                        }
                    }
                    throw th12;
                }
            }
        } catch (Throwable th14) {
            L.e("PresentationImageAvailableListener", th14);
            return;
        }
        throw th;
    }

    public Integer p() {
        return this.f54248d;
    }

    public Point q() {
        return this.f54249e;
    }

    @Override // net.easyconn.carman.common.base.i
    public synchronized void release() {
        try {
            u((this.f54246b == 0 && this.f54254j.n()) ? false : true, false);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // net.easyconn.carman.common.base.i
    public void requestPermission() {
        if (!this.f54250f.f54258b.get() && this.f54250f.f54259f0 == -1) {
            net.easyconn.carman.j.i().h(this.f54250f);
        }
        L.d("PresentationImageAvailableListener", "requestPermission~!!");
    }

    public synchronized void u(boolean z6, boolean z7) {
        h();
        if (z6) {
            v(z7);
        }
    }
}
