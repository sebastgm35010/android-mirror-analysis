package net.easyconn.carman;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.core.view.ViewCompat;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;
import net.easyconn.carman.utils.ScreenUtils;

/* JADX INFO: loaded from: classes7.dex */
public class h1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f55486e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e2 f55487f = new e2(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile h1 f55488g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Point f55489a = f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Point f55490b = d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DisplayMetrics f55491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextPaint f55492d;

    private static class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f55493b;

        private b() {
            this.f55493b = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!net.easyconn.carman.common.base.o0.z().T() && !net.easyconn.carman.common.base.z1.A().b()) {
                L.d("MirrorCoverImageManager", "skip not true mirror");
                return;
            }
            if (net.easyconn.carman.sdk.f.j().z()) {
                L.v("MirrorCoverImageManager", "third app show, skip send lock bitmap");
                return;
            }
            if (this.f55493b) {
                return;
            }
            this.f55493b = true;
            try {
                try {
                    Bitmap bitmapC = h1.e().c();
                    L.d("MirrorCoverImageManager", "send StartMirrorFailRunnable");
                    net.easyconn.carman.sdk_communication.m.a().e(Integer.MAX_VALUE);
                    net.easyconn.carman.sdk_communication.m.a().c(Integer.MAX_VALUE, bitmapC);
                    net.easyconn.carman.common.h.f();
                    net.easyconn.carman.common.h.o(bitmapC);
                } catch (Exception e7) {
                    L.e("MirrorCoverImageManager", "StartMirrorFailRunnable error" + e7);
                }
            } finally {
                this.f55493b = false;
            }
        }
    }

    private h1() {
    }

    private int a(int i7, DisplayMetrics displayMetrics) {
        return (int) TypedValue.applyDimension(1, i7, displayMetrics);
    }

    private Point d() {
        Point point = new Point();
        Application applicationA = net.easyconn.carman.common.base.x.a();
        int screenWidth = ScreenUtils.getScreenWidth(applicationA);
        int screenHeight = ScreenUtils.getScreenHeight(applicationA);
        point.x = screenWidth;
        point.y = screenHeight;
        Protocol.ReqConfigCapture reqConfigCaptureA = net.easyconn.carman.common.base.o0.z().A();
        if (reqConfigCaptureA != null) {
            short deviceWidth = reqConfigCaptureA.getDeviceWidth();
            short deviceHeight = reqConfigCaptureA.getDeviceHeight();
            point.x = deviceWidth;
            point.y = deviceHeight;
        }
        return point;
    }

    public static h1 e() {
        if (f55488g == null) {
            synchronized (h1.class) {
                try {
                    if (f55488g == null) {
                        f55488g = new h1();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f55488g;
    }

    private Point f() {
        Point point = new Point();
        Application applicationA = net.easyconn.carman.common.base.x.a();
        int screenWidth = ScreenUtils.getScreenWidth(applicationA);
        int screenHeight = ScreenUtils.getScreenHeight(applicationA);
        point.x = screenWidth;
        point.y = screenHeight;
        float fMin = (Math.min(screenWidth, screenHeight) * 1.0f) / Math.max(screenWidth, screenHeight);
        Protocol.ReqConfigCapture reqConfigCaptureA = net.easyconn.carman.common.base.o0.z().A();
        if (reqConfigCaptureA != null) {
            short deviceWidth = reqConfigCaptureA.getDeviceWidth();
            short deviceHeight = reqConfigCaptureA.getDeviceHeight();
            float f7 = deviceWidth;
            float f8 = deviceHeight;
            float f9 = (1.0f * f7) / f8;
            point.x = deviceWidth;
            point.y = deviceHeight;
            boolean z6 = f9 >= fMin;
            if (!OpenMirrorAppBridge.getImpl().isFloatMirror()) {
                return point;
            }
            if (z6) {
                point.x = (int) (fMin * f8);
            } else {
                point.y = (int) (f7 / fMin);
            }
        }
        return point;
    }

    private void g() {
        int iO = net.easyconn.carman.common.base.c0.o();
        Application applicationA = net.easyconn.carman.common.base.x.a();
        if (this.f55489a == null) {
            this.f55489a = f();
        }
        if (this.f55490b == null) {
            this.f55490b = d();
        }
        if (this.f55491c == null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.f55491c = displayMetrics;
            displayMetrics.setTo(applicationA.getResources().getDisplayMetrics());
            DisplayMetrics displayMetrics2 = this.f55491c;
            Point point = this.f55490b;
            displayMetrics2.widthPixels = point.x;
            displayMetrics2.heightPixels = point.y;
            displayMetrics2.densityDpi = iO;
            float f7 = iO / 160.0f;
            displayMetrics2.density = f7;
            double d7 = iO;
            displayMetrics2.xdpi = (float) Math.sqrt(Math.pow(d7, 2.0d) / 2.0d);
            this.f55491c.ydpi = (float) Math.sqrt(Math.pow(d7, 2.0d) / 2.0d);
            this.f55491c.scaledDensity = f7;
        }
        if (this.f55492d == null) {
            TextPaint textPaint = new TextPaint(1);
            this.f55492d = textPaint;
            textPaint.setTextAlign(Paint.Align.LEFT);
            this.f55492d.setColor(-1);
            this.f55492d.setAntiAlias(true);
        }
    }

    private int j(int i7, DisplayMetrics displayMetrics) {
        return (int) TypedValue.applyDimension(2, i7, displayMetrics);
    }

    public Bitmap b(Context context, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        g();
        this.f55492d.setColor(-1);
        this.f55492d.setTextSize(j(OpenMirrorAppBridge.getImpl().isFloatMirror() ? 14 : 16, this.f55491c));
        DisplayMetrics displayMetrics = this.f55491c;
        Bitmap bitmapG = net.easyconn.carman.common.h.g(displayMetrics, displayMetrics.widthPixels, displayMetrics.heightPixels);
        String string = context.getString(net.easyconn.carman.carmanlib.R.string.locked_tips_2);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        int width = this.f55489a.x;
        if (width == 0) {
            width = bitmapG.getWidth();
        }
        int iA = a(20, this.f55491c);
        StaticLayout staticLayout = new StaticLayout(string, this.f55492d, (width - iA) - iA, alignment, 1.2f, 0.0f, false);
        int width2 = (bitmapG.getWidth() - a(30, this.f55491c)) / 2;
        int height = ((bitmapG.getHeight() - (a(30, this.f55491c) * 2)) - staticLayout.getHeight()) / 2;
        Canvas canvas = new Canvas(bitmapG);
        canvas.setDensity(this.f55491c.densityDpi);
        canvas.drawColor(OpenMirrorAppBridge.getImpl().isFloatMirror() ? Color.parseColor("#313F53") : ViewCompat.MEASURED_STATE_MASK);
        Rect rect = new Rect();
        rect.left = width2;
        rect.top = height;
        rect.right = width2 + a(30, this.f55491c);
        rect.bottom = a(30, this.f55491c) + height;
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f55492d);
        canvas.translate((bitmapG.getWidth() - staticLayout.getWidth()) / 2.0f, height + (a(30, this.f55491c) * 2));
        staticLayout.draw(canvas);
        return bitmapG;
    }

    public Bitmap c() {
        g();
        DisplayMetrics displayMetrics = this.f55491c;
        Bitmap bitmapG = net.easyconn.carman.common.h.g(displayMetrics, displayMetrics.widthPixels, displayMetrics.heightPixels);
        Canvas canvas = new Canvas(bitmapG);
        canvas.drawColor(OpenMirrorAppBridge.getImpl().isFloatMirror() ? Color.parseColor("#313F53") : ViewCompat.MEASURED_STATE_MASK);
        this.f55492d.setTextSize(TypedValue.applyDimension(2, OpenMirrorAppBridge.getImpl().isFloatMirror() ? 14.0f : 16.0f, this.f55491c));
        String string = net.easyconn.carman.common.base.x.a().getString(net.easyconn.carman.common.R.string.easyconn_mirror_fail_for_single_app);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        int width = this.f55489a.x;
        if (width == 0) {
            width = bitmapG.getWidth();
        }
        int iApplyDimension = (int) (OpenMirrorAppBridge.getImpl().isFloatMirror() ? TypedValue.applyDimension(2, 20.0f, this.f55491c) : TypedValue.applyDimension(2, 32.0f, this.f55491c));
        StaticLayout staticLayout = new StaticLayout(string, this.f55492d, (width - iApplyDimension) - iApplyDimension, alignment, 1.2f, 0.0f, false);
        canvas.translate((bitmapG.getWidth() - staticLayout.getWidth()) / 2.0f, ((bitmapG.getHeight() - staticLayout.getHeight()) / 2.0f) - 20.0f);
        staticLayout.draw(canvas);
        return bitmapG;
    }

    public void h() {
        if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().n()) {
            j.i().n(f55486e);
        }
    }

    public void i() {
        this.f55489a = null;
        this.f55490b = null;
        this.f55491c = null;
        this.f55492d = null;
    }

    public void k() {
        if (l2.z.k()) {
            L.d("MirrorCoverImageManager", "skip send fail when locked");
        } else if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().n()) {
            j.i().g(f55486e, 1000);
        }
    }

    public void l() {
        if (net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().n()) {
            j.i().n(f55486e);
            j.i().f(f55487f);
        }
    }
}
