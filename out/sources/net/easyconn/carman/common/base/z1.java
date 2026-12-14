package net.easyconn.carman.common.base;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.projection.MediaProjection;
import net.easyconn.carman.bridge.RotationBridge;
import net.easyconn.carman.bridge.RotationBridgeInterface;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.ScreenBrightnessUtils;

/* JADX INFO: loaded from: classes7.dex */
public class z1 implements a2, a1 {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static volatile z1 f54773n0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f54775f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f54776g0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private s1 f54779j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private a1 f54780k0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54774b = false;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f54777h0 = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f54778i0 = false;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final ScreenBrightnessUtils.OnScreenStateUpdateListener f54781l0 = new a();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final RotationBridgeInterface.OnPhoneRotationChangedCallback f54782m0 = new b();

    class a implements ScreenBrightnessUtils.OnScreenStateUpdateListener {
        a() {
        }

        @Override // net.easyconn.carman.utils.ScreenBrightnessUtils.OnScreenStateUpdateListener
        public void whenScreenOff() {
            if (z1.this.f54779j0 != null) {
                z1.this.f54779j0.F();
            }
        }

        @Override // net.easyconn.carman.utils.ScreenBrightnessUtils.OnScreenStateUpdateListener
        public void whenScreenUserPresent() {
            if (z1.this.f54779j0 != null) {
                z1.this.f54779j0.G();
            }
        }
    }

    class b implements RotationBridgeInterface.OnPhoneRotationChangedCallback {
        b() {
        }

        @Override // net.easyconn.carman.bridge.RotationBridgeInterface.OnPhoneRotationChangedCallback
        public void onRotationChanged(int i7) {
            L.d("SplitMirrorManager", "onRotationChanged() rotation:" + z1.z(i7) + " displayOrientation:" + i7);
            z1.this.f54777h0 = i7;
            if (i7 == 0 || i7 == 2) {
                z1.this.K(1);
            } else if (i7 == 1 || i7 == 3) {
                z1.this.K(2);
            }
        }
    }

    private z1() {
    }

    public static a2 A() {
        if (f54773n0 == null) {
            synchronized (z1.class) {
                try {
                    if (f54773n0 == null) {
                        f54773n0 = new z1();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54773n0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Bitmap bitmap) {
        a1 a1Var = this.f54780k0;
        if (a1Var != null) {
            a1Var.g(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(Rect rect, boolean z6, b2 b2Var, boolean z7) {
        a1 a1Var = this.f54780k0;
        if (a1Var != null) {
            a1Var.m(rect, z6, b2Var, z7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(boolean z6, b2 b2Var, boolean z7) {
        a1 a1Var = this.f54780k0;
        if (a1Var != null) {
            a1Var.j(z6, b2Var, z7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(boolean z6) {
        s1 s1Var = this.f54779j0;
        if (s1Var != null) {
            s1Var.z(z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(int i7) {
        s1 s1Var = this.f54779j0;
        if (s1Var != null) {
            s1Var.B(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(boolean z6) {
        s1 s1Var = this.f54779j0;
        if (s1Var != null) {
            s1Var.E(z6, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(final int i7) {
        L.d("SplitMirrorManager", "setOrientation() orientation:" + i7);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.v1
            @Override // java.lang.Runnable
            public final void run() {
                this.f54721b.F(i7);
            }
        });
    }

    public static String z(int i7) {
        if (i7 == 1) {
            return "ROTATION_90";
        }
        if (i7 != 2) {
            return i7 != 3 ? "ROTATION_0" : "ROTATION_270";
        }
        return "ROTATION_180";
    }

    public void H(r1 r1Var) {
        L.d("SplitMirrorManager", "reInitSplitDisplay() " + r1Var + "mManager = " + this.f54779j0);
        s1 s1Var = this.f54779j0;
        if (s1Var != null) {
            s1Var.w(r1Var);
        }
    }

    public void I() {
        s1 s1Var = this.f54779j0;
        if (s1Var != null) {
            s1Var.y();
        }
    }

    public void J(boolean z6, int i7, boolean z7) {
        L.d("SplitMirrorManager", "setClientSupportOverlay() supportOverlay:" + z6 + ", productType:" + i7 + ", isLand:" + z7);
        this.f54774b = z6;
        this.f54775f0 = i7;
        this.f54776g0 = z7;
    }

    public void L(int i7, int i8) {
        this.f54778i0 = ((float) i7) / ((float) i8) >= 1.6666666f;
        L.d("SplitMirrorManager", "setRVSize() width:" + i7 + ", height:" + i8 + ", screenSizeSupportSplitMirror:" + this.f54778i0);
    }

    @Override // net.easyconn.carman.common.base.a2
    public void a(final boolean z6) {
        L.d("SplitMirrorManager", "stopMirror() useAnim:" + z6);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.u1
            @Override // java.lang.Runnable
            public final void run() {
                this.f54690b.G(z6);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.a2
    public boolean b() {
        s1 s1Var = this.f54779j0;
        boolean zV = s1Var != null ? s1Var.v() : false;
        L.d("SplitMirrorManager", "onMirroring: " + zV);
        return zV;
    }

    @Override // net.easyconn.carman.common.base.a2
    public boolean c() {
        s1 s1Var = this.f54779j0;
        return s1Var != null && s1Var.n();
    }

    @Override // net.easyconn.carman.common.base.a2
    public void d() {
        a(true);
    }

    @Override // net.easyconn.carman.common.base.a2
    public b2 e() {
        s1 s1Var = this.f54779j0;
        if (s1Var != null) {
            return s1Var.t();
        }
        return null;
    }

    @Override // net.easyconn.carman.common.base.a2
    public void f(MediaProjection mediaProjection) {
        L.d("SplitMirrorManager", "setMediaProjection() mediaProjection:" + mediaProjection);
        s1 s1Var = this.f54779j0;
        if (s1Var != null) {
            s1Var.A(mediaProjection);
        }
    }

    @Override // net.easyconn.carman.common.base.a1
    public void g(final Bitmap bitmap) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.y1
            @Override // java.lang.Runnable
            public final void run() {
                this.f54750b.B(bitmap);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.a2
    public int getOrientation() {
        s1 s1Var = this.f54779j0;
        if (s1Var != null) {
            return s1Var.r();
        }
        return 1;
    }

    @Override // net.easyconn.carman.common.base.a2
    public int h() {
        return this.f54777h0;
    }

    @Override // net.easyconn.carman.common.base.a2
    public void i(r1 r1Var) {
        if (this.f54779j0 != null) {
            L.e("SplitMirrorManager", "initSplitDisplay() return because mManager:" + this.f54779j0);
            return;
        }
        L.d("SplitMirrorManager", "initSplitDisplay() " + r1Var);
        this.f54779j0 = new s1(r1Var, this);
        RotationBridge.getImpl().addPhoneRotationChangedCallback(x.a(), this.f54782m0);
        ScreenBrightnessUtils.addScreenListener(this.f54781l0);
    }

    @Override // net.easyconn.carman.common.base.a1
    public void j(final boolean z6, final b2 b2Var, final boolean z7) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.x1
            @Override // java.lang.Runnable
            public final void run() {
                this.f54743b.D(z6, b2Var, z7);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.a2
    public void k(a1 a1Var) {
        this.f54780k0 = a1Var;
    }

    @Override // net.easyconn.carman.common.base.a2
    public void l(final boolean z6) {
        L.d("SplitMirrorManager", "restartMirror() useAnim:" + z6);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.t1
            @Override // java.lang.Runnable
            public final void run() {
                this.f54685b.E(z6);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.a1
    public void m(final Rect rect, final boolean z6, final b2 b2Var, final boolean z7) {
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.w1
            @Override // java.lang.Runnable
            public final void run() {
                this.f54726b.C(rect, z6, b2Var, z7);
            }
        });
    }

    @Override // net.easyconn.carman.common.base.a2
    public void n(b2 b2Var) {
        L.d("SplitMirrorManager", "setSplitMirrorPosition() position:" + b2Var);
        s1 s1Var = this.f54779j0;
        if (s1Var != null) {
            s1Var.C(b2Var);
        }
    }

    @Override // net.easyconn.carman.common.base.a2
    public void o() {
        l(true);
    }

    @Override // net.easyconn.carman.common.base.a2
    public boolean p() {
        if (net.easyconn.carman.sdk_communication.h0.k(x.a()).m().d0()) {
            return false;
        }
        if (f2.b.e().x() && this.f54775f0 == 0 && this.f54776g0) {
            return true;
        }
        if (this.f54774b) {
            return this.f54778i0;
        }
        return false;
    }

    @Override // net.easyconn.carman.common.base.a2
    public void release() {
        L.d("SplitMirrorManager", "release() mManager:" + this.f54779j0);
        s1 s1Var = this.f54779j0;
        if (s1Var != null) {
            s1Var.x();
            this.f54779j0 = null;
        }
        RotationBridge.getImpl().removePhoneRotationChangedCallback(this.f54782m0);
        ScreenBrightnessUtils.removeScreenListener(this.f54781l0);
    }
}
