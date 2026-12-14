package net.easyconn.carman.common.base;

import android.hardware.display.VirtualDisplay;
import android.hardware.display.VirtualDisplayConfig;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.Surface;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class MediaProjectionKeeper extends MediaProjection.Callback {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static MediaProjectionKeeper f54155m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaProjection f54156a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i.a f54158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HandlerThread f54159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f54160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private VirtualDisplay f54161f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f54165j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f54166k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Surface f54167l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54157b = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f54162g = new b(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f54163h = new ArrayList();

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProjectionType {
    }

    class a extends Handler {
        a(MediaProjectionKeeper mediaProjectionKeeper, Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            L.d("MediaProjectionKeeper", "what = " + message.what + ",obj = " + message.obj);
        }
    }

    private static class b extends VirtualDisplay.Callback {
        private b() {
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onPaused() {
            super.onPaused();
            L.d("MediaProjectionKeeper", "VirtualDisplay onPaused");
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onResumed() {
            super.onResumed();
            L.d("MediaProjectionKeeper", "VirtualDisplay onResumed");
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onStopped() {
            super.onStopped();
            L.d("MediaProjectionKeeper", "VirtualDisplay onStopped");
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public interface c {
        void b();

        void f(boolean z6);
    }

    private MediaProjectionKeeper() {
        HandlerThread handlerThread = new HandlerThread("SplitMirror");
        this.f54159d = handlerThread;
        handlerThread.start();
        this.f54160e = new a(this, handlerThread.getLooper());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    private static VirtualDisplay a(MediaProjection mediaProjection, int i7, int i8, int i9, Surface surface, VirtualDisplay.Callback callback, Handler handler) {
        VirtualDisplay virtualDisplay;
        if (Build.VERSION.SDK_INT >= 34 && Build.BRAND.equals("TECNO")) {
            try {
                Method declaredMethod = MediaProjection.class.getDeclaredMethod("createVirtualDisplay", s0.a(), VirtualDisplay.Callback.class, Handler.class);
                declaredMethod.setAccessible(true);
                r0.a();
                try {
                    VirtualDisplayConfig.Builder builderA = q0.a("Split-Mirror", i7, i8, i9);
                    builderA.setFlags(16);
                    try {
                        builderA.setSurface(surface);
                        try {
                            try {
                                virtualDisplay = (VirtualDisplay) declaredMethod.invoke(mediaProjection, builderA, callback, handler);
                            } catch (Throwable th) {
                                th = th;
                                th.printStackTrace();
                                virtualDisplay = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th.printStackTrace();
                        virtualDisplay = null;
                        if (virtualDisplay == null) {
                            return mediaProjection.createVirtualDisplay("Split-Mirror", i7, i8, i9, 16, surface, callback, handler);
                        }
                        return virtualDisplay;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th.printStackTrace();
                    virtualDisplay = null;
                    if (virtualDisplay == null) {
                        return mediaProjection.createVirtualDisplay("Split-Mirror", i7, i8, i9, 16, surface, callback, handler);
                    }
                    return virtualDisplay;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (virtualDisplay == null) {
                return mediaProjection.createVirtualDisplay("Split-Mirror", i7, i8, i9, 16, surface, callback, handler);
            }
            return virtualDisplay;
        }
        virtualDisplay = null;
        if (virtualDisplay == null) {
            return mediaProjection.createVirtualDisplay("Split-Mirror", i7, i8, i9, 16, surface, callback, handler);
        }
        return virtualDisplay;
    }

    private VirtualDisplay d(int i7, int i8, int i9, Surface surface, int i10, boolean z6) {
        if (this.f54156a == null) {
            return null;
        }
        if (i() && z6) {
            m();
        }
        this.f54164i = i7;
        this.f54165j = i8;
        this.f54166k = i9;
        this.f54167l = surface;
        if (this.f54161f == null) {
            L.d("MediaProjectionKeeper", "startMirror() createVirtualDisplay width:" + i7 + ", height:" + i8 + ", densityDpi:" + i9 + ", surface:" + surface + "virtualDisplay" + this.f54161f);
            try {
                this.f54161f = a(this.f54156a, i7, i8, i9, surface, this.f54162g, this.f54160e);
            } catch (Exception e7) {
                L.e("MediaProjectionKeeper", "e = " + e7);
            }
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.f54161f.getDisplay().getMetrics(displayMetrics);
            int i11 = displayMetrics.densityDpi == i9 ? i9 + 4 : i9;
            o();
            this.f54161f.resize(i7, i8, i11);
            this.f54161f.setSurface(surface);
            L.d("MediaProjectionKeeper", "startMirror() resize width:" + i7 + ", height:" + i8 + ", densityDpi:" + i9 + ", surface:" + surface + "virtualDisplay" + this.f54161f);
        }
        r(i10);
        return this.f54161f;
    }

    public static MediaProjectionKeeper e() {
        if (f54155m == null) {
            synchronized (MediaProjectionKeeper.class) {
                try {
                    if (f54155m == null) {
                        f54155m = new MediaProjectionKeeper();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54155m;
    }

    private static boolean i() {
        return Build.VERSION.SDK_INT < 34;
    }

    private void j(boolean z6) {
        synchronized ("visible_lock") {
            try {
                for (c cVar : this.f54163h) {
                    if (cVar != null) {
                        cVar.f(z6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void k() {
        synchronized ("visible_lock") {
            try {
                for (c cVar : this.f54163h) {
                    if (cVar != null) {
                        cVar.b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void s(MediaProjection mediaProjection) {
        m();
        if (mediaProjection != null) {
            mediaProjection.stop();
            try {
                mediaProjection.unregisterCallback(this);
            } catch (Exception e7) {
                L.e("MediaProjectionKeeper", e7);
            }
            L.d("MediaProjectionKeeper", "setMediaProjection = null unregisterCallback");
        }
    }

    public void b(c cVar) {
        synchronized ("visible_lock") {
            try {
                if (!this.f54163h.contains(cVar)) {
                    this.f54163h.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public VirtualDisplay c(int i7, int i8, int i9, Surface surface, int i10) {
        return d(i7, i8, i9, surface, i10, true);
    }

    public MediaProjection f() {
        return this.f54156a;
    }

    public i.a g() {
        L.ps("MediaProjectionKeeper", "getPermission() sMediaProjection: " + this.f54156a + ", mPermissionStatus:" + this.f54158c);
        return this.f54156a != null ? i.a.GRANT : this.f54158c;
    }

    public i.a h() {
        return this.f54158c;
    }

    public void l() {
        L.d("MediaProjectionKeeper", "release sMediaProjection = " + this.f54156a);
        MediaProjection mediaProjection = this.f54156a;
        if (mediaProjection != null) {
            mediaProjection.stop();
        }
        try {
            MediaProjection mediaProjection2 = this.f54156a;
            if (mediaProjection2 != null) {
                mediaProjection2.unregisterCallback(this);
            }
        } catch (Exception e7) {
            L.d("MediaProjectionKeeper", "release " + e7);
        }
        this.f54156a = null;
        this.f54167l = null;
    }

    public void m() {
        VirtualDisplay virtualDisplay = this.f54161f;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.f54161f = null;
        }
        if (this.f54158c == i.a.CANCEL) {
            this.f54158c = null;
        }
    }

    public void n(c cVar) {
        synchronized ("visible_lock") {
            this.f54163h.remove(cVar);
        }
    }

    public void o() {
        VirtualDisplay virtualDisplay = this.f54161f;
        if (virtualDisplay != null) {
            virtualDisplay.setSurface(null);
        }
    }

    @Override // android.media.projection.MediaProjection.Callback
    public void onCapturedContentVisibilityChanged(boolean z6) {
        L.d("MediaProjectionKeeper", "onCapturedContentVisibilityChanged isVisible:" + z6 + "mediaProjections.size() = " + this.f54163h.size());
        j(z6);
    }

    @Override // android.media.projection.MediaProjection.Callback
    public void onStop() {
        super.onStop();
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(x.a()).m();
        boolean zN = b0VarM.n();
        boolean zI = o0.I();
        L.d("MediaProjectionKeeper", "setMediaProjection() fromStop pxcConnected:" + zN + ", isDataReceiving:" + zI);
        if (zN && zI && this.f54157b == 2) {
            b0VarM.e1("MediaProjection.Callback stop()");
            if (o0.z().f54567l != null) {
                o0.z().f54567l.z();
            }
        }
        k();
        l();
        p(null);
        L.d("MediaProjectionKeeper", "onStop mediaProjections.size() = " + this.f54163h.size());
    }

    public void p(MediaProjection mediaProjection) {
        c0.y(mediaProjection);
        z1.A().f(mediaProjection);
        MediaProjection mediaProjection2 = this.f54156a;
        this.f54156a = mediaProjection;
        if (mediaProjection != null) {
            mediaProjection.registerCallback(this, new Handler(o0.z().y().getLooper()));
            x0.i().h();
        } else {
            s(mediaProjection2);
            x0.i().q();
            q(i.a.WAITING);
        }
    }

    public void q(i.a aVar) {
        this.f54158c = aVar;
    }

    public void r(int i7) {
        L.d("MediaProjectionKeeper", "setProjectionType projectionType:" + i7);
        this.f54157b = i7;
    }
}
