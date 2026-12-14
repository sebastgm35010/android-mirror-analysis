package com.huawei.hms.scankit;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.api.IOnErrorCallback;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.EnumC0549d;
import com.huawei.hms.scankit.p.C0567c;
import com.huawei.hms.scankit.p.C0581fb;
import com.huawei.hms.scankit.p.C0591i;
import com.huawei.hms.scankit.p.C0593ib;
import com.huawei.hms.scankit.p.C0595j;
import com.huawei.hms.scankit.p.C0603l;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0556f implements InterfaceC0557g, i, InterfaceC0558h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f43871a = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C0593ib f43872b;
    private IObjectWrapper A;
    private A B;
    private IOnResultCallback C;
    private IOnErrorCallback G;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f43874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f43875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f43876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f43877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HandlerC0545a f43878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private B f43879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C0591i f43880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewfinderView f43881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextureView f43882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextureView.SurfaceTextureListener f43883m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Collection<BarcodeFormat> f43884n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Map<EnumC0549d, ?> f43885o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f43886p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f43888r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f43890t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f43894x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f43895y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f43896z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile C0581fb f43873c = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f43889s = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f43891u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f43892v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f43893w = true;
    private boolean D = false;
    private boolean E = false;
    private boolean H = true;
    private boolean I = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f43887q = false;
    private boolean F = false;

    public C0556f(Context context, TextureView textureView, ViewfinderView viewfinderView, Rect rect, int i7, IObjectWrapper iObjectWrapper, boolean z6, String str, boolean z7) {
        this.f43877g = context;
        this.f43881k = viewfinderView;
        this.A = iObjectWrapper;
        this.f43882l = textureView;
        this.f43874d = rect;
        this.f43875e = i7;
        this.f43876f = z6;
        this.f43888r = str;
        this.f43895y = z7;
    }

    private void j() {
        HandlerC0545a handlerC0545a = this.f43878h;
        if (handlerC0545a != null) {
            handlerC0545a.e();
            this.f43878h = null;
        }
        this.f43882l.setSurfaceTextureListener(null);
        this.f43880j.l();
    }

    public void e() {
        this.F = true;
        if (this.D) {
            return;
        }
        j();
    }

    public void f() {
        TextureView textureView;
        TextureView textureView2;
        this.F = false;
        try {
            this.f43873c = new C0581fb((Bundle) ObjectWrapper.unwrap(this.A), this.f43888r);
            this.f43873c.b();
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f43871a, "RuntimeException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f43871a, "Exception");
        }
        if (!this.D && !this.f43887q && (textureView2 = this.f43882l) != null) {
            textureView2.setSurfaceTextureListener(this.f43883m);
            if (this.f43887q) {
                a(this.f43882l);
            } else {
                this.f43882l.setSurfaceTextureListener(this.f43883m);
            }
        }
        if (this.E && this.f43877g.checkPermission("android.permission.CAMERA", Process.myPid(), Process.myUid()) == 0 && (textureView = this.f43882l) != null) {
            this.E = false;
            a(textureView);
        }
    }

    public void g() {
        this.F = false;
        TextureView textureView = this.f43882l;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(this.f43883m);
            this.D = true;
            if (this.f43887q) {
                a(this.f43882l);
            } else {
                this.f43882l.setSurfaceTextureListener(this.f43883m);
            }
        }
    }

    public void h() {
        this.F = true;
        if (this.f43873c != null) {
            this.f43873c.c();
        }
        this.f43873c = null;
        if (this.D) {
            j();
        }
    }

    public void i() {
        try {
            C0591i c0591i = this.f43880j;
            if (c0591i != null) {
                c0591i.c(1);
            }
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f43871a, "RuntimeException in reset zoomValue");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f43871a, "Exception in reset zoomValue");
        }
    }

    public void c() {
        this.F = false;
        try {
            f43872b = new C0593ib((Bundle) ObjectWrapper.unwrap(this.A), this.f43888r);
            f43872b.a("single");
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f43871a, "RuntimeException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f43871a, "Exception");
        }
        if (this.f43877g.getPackageManager() != null && !this.f43877g.getPackageManager().hasSystemFeature("android.hardware.camera")) {
            Log.e("scankit", "has no camera");
            return;
        }
        C0567c c0567cA = a(this.f43877g);
        Log.i(f43871a, "onCreate: CameraManageOncreate");
        this.f43880j = new C0591i(this.f43877g, c0567cA);
        new Thread(new RunnableC0552b(this)).start();
        this.f43880j.a(new C0553c(this));
        this.f43883m = new TextureViewSurfaceTextureListenerC0554d(this);
        this.f43879i = new C0555e(this);
    }

    public void d() {
        this.F = true;
        this.f43880j.k();
        f43872b.f44427l.a();
        f43872b = null;
    }

    private float b(MotionEvent motionEvent) {
        float x6 = motionEvent.getX(0) - motionEvent.getX(1);
        float y6 = motionEvent.getY(0) - motionEvent.getY(1);
        double dSqrt = Math.sqrt((x6 * x6) + (y6 * y6));
        if (Double.isInfinite(dSqrt) || Double.isNaN(dSqrt)) {
            return 0.0f;
        }
        return BigDecimal.valueOf(dSqrt).floatValue();
    }

    public boolean a(MotionEvent motionEvent) {
        if (!this.f43889s || this.f43880j.f().a() < C0591i.b.CAMERA_OPENED.a() || motionEvent.getPointerCount() <= 1) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 2) {
            float fB = b(motionEvent);
            float f7 = this.f43890t;
            if (fB > f7 + 6.0f) {
                a(true, this.f43880j);
            } else if (fB < f7 - 6.0f) {
                a(false, this.f43880j);
            } else {
                com.huawei.hms.scankit.util.a.c("CaptureHelper", "MotionEvent.ACTION_MOVE no handleZoom");
            }
            this.f43890t = fB;
        } else if (action == 5) {
            this.f43890t = b(motionEvent);
        }
        return true;
    }

    public void b(boolean z6) {
        this.H = z6;
    }

    public boolean b() {
        return this.I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TextureView textureView) {
        if (textureView != null && textureView.getSurfaceTexture() != null) {
            try {
                this.f43880j.a(textureView);
                this.f43880j.a(Collections.singletonList(new C0595j.a(new Rect(-150, -150, 150, 150), 1000)));
                try {
                    this.f43880j.n();
                } catch (Exception unused) {
                    com.huawei.hms.scankit.util.a.b(f43871a, "initCamera() get exception");
                }
                if (this.f43878h == null) {
                    HandlerC0545a handlerC0545a = new HandlerC0545a(this.f43877g, this.f43881k, this.f43879i, this.f43884n, this.f43885o, this.f43886p, this.f43880j, this.f43874d, this.f43875e, this.f43895y, this.H);
                    this.f43878h = handlerC0545a;
                    handlerC0545a.c(this.f43894x);
                    this.f43878h.a(this.f43896z);
                    this.f43878h.b(this.f43891u);
                    this.f43878h.a(this.B);
                    return;
                }
                return;
            } catch (Exception e7) {
                if (this.f43873c != null) {
                    this.f43873c.c(-1002);
                }
                com.huawei.hms.scankit.util.a.a(f43871a, "initCamera IOException", e7);
                return;
            }
        }
        com.huawei.hms.scankit.util.a.d(f43871a, "initCamera() no surface view");
    }

    private void a(boolean z6, C0591i c0591i) {
        try {
            C0603l c0603lG = c0591i.g();
            if (c0591i.j()) {
                int iC = c0603lG.c();
                int iB = c0603lG.b();
                if (z6 && iB < iC) {
                    iB++;
                } else if (iB > 0) {
                    iB--;
                } else {
                    com.huawei.hms.scankit.util.a.c(f43871a, "handleZoom  zoom not change");
                }
                c0591i.c(iB);
                return;
            }
            com.huawei.hms.scankit.util.a.c(f43871a, "zoom not supported");
        } catch (RuntimeException unused) {
            Log.e(f43871a, "handleZoom: RuntimeException");
        }
    }

    public void a(HmsScan[] hmsScanArr, Bitmap bitmap) {
        com.huawei.hms.scankit.util.a.a("scan-time", "decode time:" + System.currentTimeMillis());
        try {
            String str = f43871a;
            com.huawei.hms.scankit.util.a.c(str, "result onResult");
            if (this.B.a()) {
                com.huawei.hms.scankit.util.a.c(str, "result intercepted");
                return;
            }
            if (this.f43873c != null) {
                this.f43873c.a(hmsScanArr);
            }
            if (!this.f43876f) {
                hmsScanArr = com.huawei.hms.scankit.util.b.a(hmsScanArr);
            }
            if (this.B != null) {
                if (this.f43881k != null && hmsScanArr.length > 0 && hmsScanArr[0] != null) {
                    com.huawei.hms.scankit.util.a.c(str, "result draw result point");
                    if (this.f43877g instanceof Activity) {
                        this.f43881k.a(hmsScanArr[0].getBorderRect(), com.huawei.hms.scankit.util.b.c((Activity) this.f43877g), this.f43880j.e());
                    }
                    this.F = false;
                }
                this.B.a(hmsScanArr);
            }
            if (this.C != null) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("result callback end: pauseStatus");
                    sb.append(this.F);
                    com.huawei.hms.scankit.util.a.c(str, sb.toString());
                    if (this.F) {
                        return;
                    }
                    if (this.f43896z && hmsScanArr != null && hmsScanArr.length > 0 && hmsScanArr[0] != null) {
                        Context context = this.f43877g;
                        if (context instanceof Activity) {
                            hmsScanArr[0].originalBitmap = com.huawei.hms.scankit.util.b.a(bitmap, ((Activity) context).getWindowManager().getDefaultDisplay().getRotation());
                        }
                    }
                    this.C.onResult(hmsScanArr);
                } catch (RemoteException e7) {
                    if (this.f43873c != null) {
                        this.f43873c.c(-1003);
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("onResult  RemoteException  e:");
                    sb2.append(e7);
                    com.huawei.hms.scankit.util.a.d("CaptureHelper", sb2.toString());
                }
            }
        } catch (RuntimeException e8) {
            Log.e(f43871a, "onResult:RuntimeException " + e8);
        } catch (Exception e9) {
            Log.e(f43871a, "onResult:Exception: " + e9);
        }
    }

    public C0556f a(boolean z6) {
        this.f43896z = z6;
        HandlerC0545a handlerC0545a = this.f43878h;
        if (handlerC0545a != null) {
            handlerC0545a.a(z6);
        }
        return this;
    }

    public C0556f a(A a7) {
        this.B = a7;
        return this;
    }

    public void a(IOnResultCallback iOnResultCallback) {
        this.C = iOnResultCallback;
    }

    public C0591i a() {
        return this.f43880j;
    }

    public void a(IOnErrorCallback iOnErrorCallback) {
        this.G = iOnErrorCallback;
    }

    private C0567c a(Context context) {
        C0567c c0567cA;
        Activity activity = (Activity) context;
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        Log.i(f43871a, "initCameraConfig:false");
        if (rotation == 0) {
            c0567cA = new C0567c.a().a(new Point(1920, 1080)).a(1).b(90).b(false).a(true).a();
        } else if (rotation == 1) {
            c0567cA = new C0567c.a().a(new Point(1920, 1080)).a(1).b(0).b(false).a(true).a();
        } else if (rotation == 2) {
            c0567cA = new C0567c.a().a(new Point(1920, 1080)).a(1).b(SubsamplingScaleImageView.ORIENTATION_270).b(false).a(true).a();
        } else if (rotation != 3) {
            c0567cA = new C0567c.a().a(new Point(1920, 1080)).a(1).b(90).b(false).a(true).a();
        } else {
            c0567cA = new C0567c.a().a(new Point(1920, 1080)).a(1).b(180).b(false).a(true).a();
        }
        if (com.huawei.hms.scankit.util.b.e(context) || com.huawei.hms.scankit.util.b.b(activity) || com.huawei.hms.scankit.util.b.d(context)) {
            c0567cA.a(new Point(1080, 1080));
            this.I = true;
        }
        if ("ceres-c3".equals(Build.DEVICE)) {
            c0567cA = new C0567c.a().a(new Point(1080, 1920)).a(1).b(false).a(true).a();
        }
        boolean zA = com.huawei.hms.scankit.util.b.a();
        boolean zC = com.huawei.hms.scankit.util.b.c();
        if ((!com.huawei.hms.scankit.util.b.d(context) || zA) && (!com.huawei.hms.scankit.util.b.b(activity) || zC)) {
            return c0567cA;
        }
        C0567c c0567cA2 = new C0567c.a().a(new Point(1080, 1080)).a(1).b(90).b(false).a(true).a();
        this.I = true;
        return c0567cA2;
    }
}
