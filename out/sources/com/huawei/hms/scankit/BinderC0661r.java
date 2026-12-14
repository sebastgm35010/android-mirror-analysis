package com.huawei.hms.scankit;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.OrientationEventListener;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.hmsscankit.DetailRect;
import com.huawei.hms.hmsscankit.api.IOnErrorCallback;
import com.huawei.hms.hmsscankit.api.IOnLightCallback;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.hmsscankit.api.IRemoteViewDelegate;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.scankit.p.C0593ib;
import com.umeng.analytics.pro.bc;
import java.util.Iterator;

/* JADX INFO: renamed from: com.huawei.hms.scankit.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class BinderC0661r extends IRemoteViewDelegate.Stub implements A, SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44643a = "r";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static boolean f44644b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f44646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Context f44647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ProviderRemoteView f44648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected TextureView f44649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected C0556f f44650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected IOnResultCallback f44651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected SensorManager f44652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected View.OnClickListener f44653k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Boolean f44656n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected AlertDialog f44657o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Rect f44658p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IObjectWrapper f44659q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f44660r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private OrientationEventListener f44661s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f44662t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f44663u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected IOnLightCallback f44665w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected LinearLayout f44666x;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile C0593ib f44645c = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f44654l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final Float f44655m = Float.valueOf(40.0f);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected boolean f44664v = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f44667y = false;

    public BinderC0661r(Context context, int i7, Object obj, IObjectWrapper iObjectWrapper, boolean z6, boolean z7, boolean z8) {
        this.f44646d = 0;
        this.f44660r = false;
        this.f44647e = context;
        this.f44646d = i7;
        this.f44659q = iObjectWrapper;
        if (obj instanceof Rect) {
            this.f44658p = (Rect) obj;
        } else {
            this.f44658p = null;
        }
        this.f44660r = z6;
        this.f44662t = z7;
        this.f44663u = z8;
    }

    protected boolean b() {
        try {
            return this.f44650h.a().h().equals("torch");
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f44643a, "getFlashStatusRuntimeException");
            return false;
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f44643a, "getFlashStatusException");
            return false;
        }
    }

    protected void c() {
        Object systemService = this.f44647e.getSystemService(bc.ac);
        if (systemService instanceof SensorManager) {
            SensorManager sensorManager = (SensorManager) systemService;
            this.f44652j = sensorManager;
            Iterator<Sensor> it = sensorManager.getSensorList(-1).iterator();
            while (it.hasNext()) {
                if (5 == it.next().getType()) {
                    this.f44654l = true;
                    return;
                }
            }
        }
    }

    protected ProviderRemoteView d() {
        return new ProviderRemoteView(DynamicModuleInitializer.getContext() == null ? this.f44647e : DynamicModuleInitializer.getContext(), true);
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public HmsScan[] decodeWithBitmap(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Bundle bundle = (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) ? new Bundle() : (Bundle) ObjectWrapper.unwrap(iObjectWrapper2);
        if (this.f44645c == null) {
            try {
                this.f44645c = new C0593ib(bundle, DetailRect.PHOTO_MODE);
            } catch (RuntimeException unused) {
                com.huawei.hms.scankit.util.a.b(f44643a, "RuntimeException");
            } catch (Exception unused2) {
                com.huawei.hms.scankit.util.a.b(f44643a, "Exception");
            }
        }
        return a(iObjectWrapper, iObjectWrapper2);
    }

    protected void e() {
        ProviderRemoteView providerRemoteViewD = d();
        this.f44648f = providerRemoteViewD;
        TextureView textureView = (TextureView) providerRemoteViewD.findViewById(R.id.surfaceView);
        this.f44649g = textureView;
        C0556f c0556f = new C0556f(this.f44647e, textureView, null, this.f44658p, this.f44646d, this.f44659q, this.f44660r, "CustomizedView", true);
        this.f44650h = c0556f;
        c0556f.b(this.f44663u);
        c();
        a(true);
    }

    protected void f() {
        try {
            C0556f c0556f = this.f44650h;
            if (c0556f == null || c0556f.a() == null) {
                return;
            }
            this.f44650h.a().a("off");
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f44643a, "offFlashRuntimeException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f44643a, "offFlashException");
        }
    }

    public void g() {
        try {
            C0556f c0556f = this.f44650h;
            if (c0556f == null || c0556f.a() == null) {
                return;
            }
            this.f44650h.a().a("torch");
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f44643a, "openFlashRuntimeException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f44643a, "openFlashException");
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public boolean getLightStatus() throws RemoteException {
        return b();
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public IObjectWrapper getView() {
        return ObjectWrapper.wrap(this.f44648f);
    }

    protected void h() {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this.f44647e).create();
        this.f44657o = alertDialogCreate;
        alertDialogCreate.show();
        View viewInflate = LayoutInflater.from(DynamicModuleInitializer.getContext() == null ? this.f44647e : DynamicModuleInitializer.getContext()).inflate(R.layout.scankit_dialog_layout, (ViewGroup) null);
        Window window = this.f44657o.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.y = 60;
        window.setAttributes(attributes);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setContentView(viewInflate);
        window.setGravity(80);
        viewInflate.findViewById(R.id.dialog_sure_btn).setOnClickListener(new q(this));
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i7) {
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onCreate(Bundle bundle) {
        Context context = this.f44647e;
        if ((context instanceof Activity) && ((Activity) context).getWindow() != null) {
            ((Activity) this.f44647e).getWindow().setFlags(16777216, 16777216);
        }
        Context context2 = this.f44647e;
        if (context2 != null && context2.getPackageManager() != null) {
            this.f44664v = this.f44647e.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
        }
        e();
        this.f44650h.a(this);
        this.f44648f.setOnTouchListener(new o(this));
        IOnResultCallback iOnResultCallback = this.f44651i;
        if (iOnResultCallback != null) {
            this.f44650h.a(iOnResultCallback);
        }
        this.f44650h.a(this.f44662t);
        this.f44650h.c();
        p pVar = new p(this, this.f44647e);
        this.f44661s = pVar;
        if (pVar.canDetectOrientation()) {
            this.f44661s.enable();
        } else {
            this.f44661s.disable();
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onDestroy() {
        try {
            this.f44650h.d();
            OrientationEventListener orientationEventListener = this.f44661s;
            if (orientationEventListener != null && orientationEventListener.canDetectOrientation()) {
                this.f44661s.disable();
            }
            if (this.f44647e != null) {
                this.f44647e = null;
            }
            AlertDialog alertDialog = this.f44657o;
            if (alertDialog == null || !alertDialog.isShowing()) {
                return;
            }
            this.f44657o.dismiss();
            this.f44657o = null;
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f44643a, "onDestroyRuntimeException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f44643a, "onDestroyException");
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onPause() {
        try {
            this.f44650h.e();
            this.f44652j.unregisterListener(this);
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f44643a, "onPauseRuntimeException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f44643a, "onPauseException");
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onResume() {
        try {
            this.f44650h.f();
            SensorManager sensorManager = this.f44652j;
            sensorManager.registerListener(this, sensorManager.getDefaultSensor(5), 2);
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f44643a, "onResumeRuntimeException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f44643a, "onResumeException");
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.f44654l && sensorEvent.sensor.getType() == 5 && this.f44664v) {
            Boolean boolValueOf = Boolean.valueOf(sensorEvent.values[0] > this.f44655m.floatValue());
            this.f44656n = boolValueOf;
            if (!boolValueOf.booleanValue()) {
                LinearLayout linearLayout = this.f44666x;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                IOnLightCallback iOnLightCallback = this.f44665w;
                if (iOnLightCallback != null) {
                    try {
                        iOnLightCallback.onVisibleChanged(true);
                        return;
                    } catch (RemoteException unused) {
                        com.huawei.hms.scankit.util.a.d(f44643a, "onSensorChanged RemoteException");
                        return;
                    }
                }
                return;
            }
            if (sensorEvent.values[0] > 600.0f) {
                if (this.f44666x != null && !b()) {
                    this.f44666x.setVisibility(8);
                }
                IOnLightCallback iOnLightCallback2 = this.f44665w;
                if (iOnLightCallback2 != null) {
                    try {
                        iOnLightCallback2.onVisibleChanged(false);
                    } catch (RemoteException unused2) {
                        com.huawei.hms.scankit.util.a.d(f44643a, "onSensorChanged RemoteException");
                    }
                }
            }
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onStart() {
        try {
            this.f44650h.g();
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f44643a, "onStartRuntimeException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f44643a, "onStartException");
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void onStop() {
        try {
            this.f44650h.h();
        } catch (RuntimeException unused) {
            com.huawei.hms.scankit.util.a.b(f44643a, "onStopRuntimeException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b(f44643a, "onStopException");
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void pauseContinuouslyScan() throws RemoteException {
        C0556f c0556f = this.f44650h;
        if (c0556f != null) {
            c0556f.i();
        }
        this.f44667y = true;
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void resumeContinuouslyScan() throws RemoteException {
        this.f44667y = false;
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnClickListener(IObjectWrapper iObjectWrapper) {
        if (iObjectWrapper != null) {
            this.f44653k = (View.OnClickListener) ObjectWrapper.unwrap(iObjectWrapper);
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnErrorCallback(IOnErrorCallback iOnErrorCallback) throws RemoteException {
        C0556f c0556f = this.f44650h;
        if (c0556f != null) {
            c0556f.a(iOnErrorCallback);
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnLightVisbleCallBack(IOnLightCallback iOnLightCallback) throws RemoteException {
        this.f44665w = iOnLightCallback;
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void setOnResultCallback(IOnResultCallback iOnResultCallback) {
        this.f44651i = iOnResultCallback;
        C0556f c0556f = this.f44650h;
        if (c0556f != null) {
            c0556f.a(iOnResultCallback);
        }
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void turnOffLight() throws RemoteException {
        f();
    }

    @Override // com.huawei.hms.hmsscankit.api.IRemoteViewDelegate
    public void turnOnLight() throws RemoteException {
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7) {
        C0556f c0556f = this.f44650h;
        if (c0556f == null || c0556f.a() == null || i7 == this.f44650h.a().d()) {
            return;
        }
        this.f44650h.a().a(i7);
        if (this.f44650h.a().i()) {
            a(false);
        }
    }

    private static Point a(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (!com.huawei.hms.scankit.util.b.e(context) && !com.huawei.hms.scankit.util.b.d(context)) {
            defaultDisplay.getRealSize(point);
        } else {
            Log.i(f44643a, "initSurfaceView: is in MultiWindowMode");
            defaultDisplay.getSize(point);
        }
        return point;
    }

    protected void a(Point point, boolean z6) {
        int i7;
        int i8;
        float f7;
        float f8;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f44649g.getLayoutParams();
        float f9 = point.x;
        float f10 = point.y;
        boolean zA = com.huawei.hms.scankit.util.b.a();
        com.huawei.hms.scankit.util.a.c(f44643a, "initSurfaceViewSize: isPortraitScreen: " + com.huawei.hms.scankit.util.b.c((Activity) this.f44647e) + " inMultiWindow: " + com.huawei.hms.scankit.util.b.e(this.f44647e) + " isInMultiWindowFreeform: " + com.huawei.hms.scankit.util.b.b((Activity) this.f44647e) + " isPadOrFold: " + com.huawei.hms.scankit.util.b.i(this.f44647e) + " isFoldStateExpand: " + com.huawei.hms.scankit.util.b.g(this.f44647e) + " isPad: " + com.huawei.hms.scankit.util.b.h(this.f44647e) + " inMagicWindow: " + com.huawei.hms.scankit.util.b.d(this.f44647e) + " ignore: " + zA + " screen: " + point.toString() + " width: " + layoutParams.width + " height: " + layoutParams.height + " inMagicWindow " + com.huawei.hms.scankit.util.b.d(this.f44647e) + " ignore " + zA + " isInit " + z6 + " isSpecialExpectSize " + this.f44650h.b());
        if (!com.huawei.hms.scankit.util.b.c((Activity) this.f44647e) && (!com.huawei.hms.scankit.util.b.d(this.f44647e) || (com.huawei.hms.scankit.util.b.d(this.f44647e) && zA))) {
            f44644b = true;
            float f11 = 1280.0f;
            if (z6 && (com.huawei.hms.scankit.util.b.e(this.f44647e) || com.huawei.hms.scankit.util.b.b((Activity) this.f44647e) || com.huawei.hms.scankit.util.b.d(this.f44647e))) {
                f7 = 1280.0f;
                f8 = 1280.0f;
            } else {
                f7 = 1920.0f;
                f8 = 1080.0f;
            }
            if (this.f44650h.b()) {
                f8 = 1280.0f;
            } else {
                f11 = f7;
            }
            float f12 = f9 / f11;
            float f13 = f10 / f8;
            if (f12 > f13) {
                layoutParams.width = -1;
                layoutParams.height = (int) (f8 * f12);
                layoutParams.gravity = 17;
            } else {
                layoutParams.height = -1;
                layoutParams.width = (int) (f11 * f13);
                layoutParams.gravity = 17;
            }
        } else {
            f44644b = false;
            int i9 = 1280;
            if ("ceres-c3".equals(Build.DEVICE)) {
                i7 = 1280;
                i8 = 1280;
            } else {
                i7 = 1080;
                i8 = 1920;
            }
            if (z6 && (com.huawei.hms.scankit.util.b.e(this.f44647e) || com.huawei.hms.scankit.util.b.b((Activity) this.f44647e) || com.huawei.hms.scankit.util.b.d(this.f44647e))) {
                i7 = 1280;
                i8 = 1280;
            }
            if (this.f44650h.b()) {
                i8 = 1280;
            } else {
                i9 = i7;
            }
            float f14 = i9;
            float f15 = f9 / f14;
            float f16 = i8;
            float f17 = f10 / f16;
            if (f15 > f17) {
                layoutParams.width = -1;
                layoutParams.height = (int) (f16 * f15);
                layoutParams.gravity = 17;
            } else {
                layoutParams.height = -1;
                layoutParams.width = (int) (f14 * f17);
                layoutParams.gravity = 17;
            }
        }
        this.f44649g.setLayoutParams(layoutParams);
    }

    protected void a(boolean z6) {
        try {
            if (this.f44647e.getSystemService("window") != null) {
                a(a(this.f44647e), z6);
            }
        } catch (NullPointerException unused) {
            com.huawei.hms.scankit.util.a.d(f44643a, "initSurfaceView: nullpoint");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.d(f44643a, "initSurfaceView: Exception");
        }
    }

    @Override // com.huawei.hms.scankit.A
    public boolean a(HmsScan[] hmsScanArr) {
        AlertDialog alertDialog;
        if (hmsScanArr == null || hmsScanArr.length <= 0 || (alertDialog = this.f44657o) == null || !alertDialog.isShowing()) {
            return false;
        }
        this.f44657o.dismiss();
        return false;
    }

    @Override // com.huawei.hms.scankit.A
    public boolean a() {
        return this.f44667y;
    }

    private HmsScan[] a(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        boolean z6;
        int iB;
        if (iObjectWrapper == null) {
            com.huawei.hms.scankit.util.a.b("ScankitRemoteS", "bitmap is null");
            return new HmsScan[0];
        }
        if (iObjectWrapper2 == null || !(ObjectWrapper.unwrap(iObjectWrapper2) instanceof Bundle)) {
            z6 = false;
            iB = 0;
        } else {
            iB = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.FORMAT_FLAG);
            int i7 = ((Bundle) ObjectWrapper.unwrap(iObjectWrapper2)).getInt(DetailRect.TYPE_TRANS, 0);
            DetailRect.HMSSCAN_SDK_VALUE = i7;
            z6 = i7 >= 2;
            if (z6) {
                iB = com.huawei.hms.scankit.util.b.b(iB);
            }
        }
        HmsScan[] hmsScanArrB = D.a().b((Bitmap) ObjectWrapper.unwrap(iObjectWrapper), iB, true, this.f44645c);
        if (!z6) {
            hmsScanArrB = com.huawei.hms.scankit.util.b.a(hmsScanArrB);
        }
        if (hmsScanArrB.length == 0) {
            h();
        } else {
            HmsScan hmsScan = hmsScanArrB[0];
            if (hmsScan != null && TextUtils.isEmpty(hmsScan.originalValue)) {
                h();
            }
        }
        return hmsScanArrB;
    }
}
